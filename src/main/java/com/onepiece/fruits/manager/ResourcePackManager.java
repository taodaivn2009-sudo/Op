package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.logging.Level;

public final class ResourcePackManager implements Listener {

    private static final String META_RESOURCE = "bundled-packs/pack-meta.properties";
    private static final String JAVA_PACK_RESOURCE = "bundled-packs/onepiece-java-26.3-pack.zip";
    private static final String PE_PACK_RESOURCE = "bundled-packs/onepiece-pe-bedrock-pack.mcpack";
    private static final String GEYSER_MAP_RESOURCE = "bundled-packs/onepiece_mappings.json";
    private static final long MIRROR_CACHE_TTL_MS = 10L * 60L * 1000L;

    public record GeyserSyncResult(boolean geyserFound, boolean packUpdated, boolean mappingUpdated,
                                   boolean customContentEnabled, String summary) {
    }

    private record VerifiedMirror(String url, String sha1, boolean verifiedLive) {
    }

    private static final class PlayerPackSession {
        final List<VerifiedMirror> mirrors;
        final boolean manualRequest;
        int currentIndex;
        UUID activePackUuid;
        long startedAtMs;

        PlayerPackSession(List<VerifiedMirror> mirrors, boolean manualRequest) {
            this.mirrors = mirrors;
            this.manualRequest = manualRequest;
            this.currentIndex = 0;
            this.startedAtMs = System.currentTimeMillis();
        }
    }

    private final OnePiecePlugin plugin;
    private final HttpClient httpClient;
    private final ConcurrentHashMap<UUID, PlayerPackSession> activeSessions = new ConcurrentHashMap<>();

    private String embeddedJavaUrl = "";
    private List<String> embeddedJavaMirrors = List.of();
    private String embeddedJavaSha1 = "";
    private byte[] bundledJavaPackBytes = null;
    private String bundledJavaPackSha1 = "";

    private HttpServer localHttpServer;
    private String localHttpUrl = "";

    private volatile List<VerifiedMirror> cachedVerifiedMirrors = List.of();
    private volatile long cachedMirrorsTimestampMs = 0L;
    private volatile CompletableFuture<List<VerifiedMirror>> inFlightProbe = null;

    private GeyserSyncResult lastGeyserSync = new GeyserSyncResult(false, false, false, false, "Chưa kiểm tra Geyser");

    public ResourcePackManager(OnePiecePlugin plugin) {
        this.plugin = plugin;
        this.httpClient = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(8))
                .build();
        reloadMeta();
    }

    public void reloadMeta() {
        this.embeddedJavaUrl = "";
        this.embeddedJavaMirrors = List.of();
        this.embeddedJavaSha1 = "";
        this.bundledJavaPackBytes = null;
        this.bundledJavaPackSha1 = "";
        this.cachedVerifiedMirrors = List.of();
        this.cachedMirrorsTimestampMs = 0L;
        this.inFlightProbe = null;

        try (InputStream in = plugin.getResource(META_RESOURCE)) {
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                this.embeddedJavaUrl = props.getProperty("java.pack.url", "").trim();
                this.embeddedJavaSha1 = props.getProperty("java.pack.sha1", "").trim().toLowerCase();
                String mirrorsRaw = props.getProperty("java.pack.mirrors", "").trim();
                List<String> parsed = new ArrayList<>();
                if (!mirrorsRaw.isEmpty()) {
                    for (String part : mirrorsRaw.split(",")) {
                        String trimmed = part.trim();
                        if (!trimmed.isEmpty()) {
                            parsed.add(trimmed);
                        }
                    }
                }
                if (!this.embeddedJavaUrl.isEmpty() && !parsed.contains(this.embeddedJavaUrl)) {
                    parsed.add(0, this.embeddedJavaUrl);
                }
                this.embeddedJavaMirrors = List.copyOf(parsed);
            }
        } catch (IOException ex) {
            plugin.getLogger().log(Level.WARNING, "Không thể đọc pack-meta.properties nhúng trong JAR", ex);
        }

        try (InputStream in = plugin.getResource(JAVA_PACK_RESOURCE)) {
            if (in != null) {
                byte[] bytes = in.readAllBytes();
                if (isValidZip(bytes)) {
                    this.bundledJavaPackBytes = bytes;
                    this.bundledJavaPackSha1 = sha1Hex(bytes);
                }
            }
        } catch (Exception ex) {
            plugin.getLogger().log(Level.WARNING, "Không thể đọc gói Java Pack nhúng trong JAR", ex);
        }

        startOrRestartLocalHttpServer();

        // Kiểm tra trước các mirror ở nền ngay khi bật plugin để người chơi đầu tiên vào được gửi ngay lập tức
        if (isAutoEnabled() && !buildCandidateUrls().isEmpty()) {
            resolveVerifiedMirrorsAsync();
        }
    }

    public void shutdown() {
        stopLocalHttpServer();
        activeSessions.clear();
    }

    private void startOrRestartLocalHttpServer() {
        stopLocalHttpServer();
        if (!plugin.getConfig().getBoolean("resource-pack.local-http.enabled", false)) {
            return;
        }
        if (bundledJavaPackBytes == null || bundledJavaPackBytes.length == 0) {
            plugin.getLogger().warning("[OnePiecePack] Đã bật resource-pack.local-http nhưng không tìm thấy gói Java Pack nhúng trong JAR.");
            return;
        }
        String publicHost = plugin.getConfig().getString("resource-pack.local-http.public-host", "").trim();
        if (publicHost.isEmpty()) {
            plugin.getLogger().warning("[OnePiecePack] Hãy điền resource-pack.local-http.public-host (IP/domain server) trong config.yml để bật máy chủ HTTP nội bộ.");
            return;
        }
        int port = Math.max(1024, Math.min(65535, plugin.getConfig().getInt("resource-pack.local-http.port", 25580)));
        String pathSuffix = "/onepiece-pack-" + (bundledJavaPackSha1.length() >= 8 ? bundledJavaPackSha1.substring(0, 8) : "latest") + ".zip";
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
            byte[] payload = bundledJavaPackBytes;
            server.createContext(pathSuffix, (HttpExchange exchange) -> {
                try {
                    String method = exchange.getRequestMethod();
                    exchange.getResponseHeaders().set("Content-Type", "application/zip");
                    exchange.getResponseHeaders().set("Cache-Control", "public, max-age=86400");
                    if ("HEAD".equalsIgnoreCase(method)) {
                        exchange.sendResponseHeaders(200, -1);
                    } else if ("GET".equalsIgnoreCase(method)) {
                        exchange.sendResponseHeaders(200, payload.length);
                        try (OutputStream os = exchange.getResponseBody()) {
                            os.write(payload);
                        }
                    } else {
                        exchange.sendResponseHeaders(405, -1);
                    }
                } finally {
                    exchange.close();
                }
            });
            server.setExecutor(Executors.newFixedThreadPool(2, r -> {
                Thread t = new Thread(r, "OnePiece-PackHTTP");
                t.setDaemon(true);
                return t;
            }));
            server.start();
            this.localHttpServer = server;
            String normalizedHost = publicHost.replaceAll("^https?://", "").replaceAll("/+$", "");
            this.localHttpUrl = "http://" + normalizedHost + ":" + port + pathSuffix;
            plugin.getLogger().info("[OnePiecePack] Máy chủ HTTP nội bộ đang phát Java Resource Pack tại: " + this.localHttpUrl);
        } catch (IOException ex) {
            plugin.getLogger().log(Level.WARNING, "[OnePiecePack] Không thể mở cổng HTTP nội bộ " + port + ": " + ex.getMessage());
            stopLocalHttpServer();
        }
    }

    private void stopLocalHttpServer() {
        if (localHttpServer != null) {
            try {
                localHttpServer.stop(0);
            } catch (Exception ignored) {
            }
            localHttpServer = null;
        }
        localHttpUrl = "";
    }

    private List<String> buildCandidateUrls() {
        Set<String> ordered = new LinkedHashSet<>();
        String override = plugin.getConfig().getString("resource-pack.java-url", "").trim();
        if (!override.isEmpty()) {
            ordered.add(override);
        }
        if (localHttpUrl != null && !localHttpUrl.isEmpty()) {
            ordered.add(localHttpUrl);
        }
        ordered.addAll(embeddedJavaMirrors);
        if (!embeddedJavaUrl.isEmpty()) {
            ordered.add(embeddedJavaUrl);
        }
        return new ArrayList<>(ordered);
    }

    public String getEffectiveJavaUrl() {
        List<VerifiedMirror> verified = cachedVerifiedMirrors;
        if (!verified.isEmpty()) {
            return verified.get(0).url();
        }
        List<String> candidates = buildCandidateUrls();
        return candidates.isEmpty() ? "" : candidates.get(0);
    }

    public String getEffectiveJavaSha1() {
        String overrideSha1 = plugin.getConfig().getString("resource-pack.java-sha1", "").trim().toLowerCase();
        if (isValidSha1(overrideSha1)) {
            return overrideSha1;
        }
        List<VerifiedMirror> verified = cachedVerifiedMirrors;
        if (!verified.isEmpty() && isValidSha1(verified.get(0).sha1())) {
            return verified.get(0).sha1();
        }
        if (isValidSha1(bundledJavaPackSha1) && !localHttpUrl.isEmpty()) {
            return bundledJavaPackSha1;
        }
        return embeddedJavaSha1;
    }

    public int getMirrorCount() {
        List<VerifiedMirror> verified = cachedVerifiedMirrors;
        return !verified.isEmpty() ? verified.size() : buildCandidateUrls().size();
    }

    public String getActiveMirrorSummary() {
        List<VerifiedMirror> verified = cachedVerifiedMirrors;
        if (!verified.isEmpty()) {
            VerifiedMirror primary = verified.get(0);
            return (primary.verifiedLive() ? "Đã xác thực HTTP 200 (" : "Dự phòng (")
                    + verified.size() + " mirror) -> " + primary.url();
        }
        List<String> candidates = buildCandidateUrls();
        return candidates.isEmpty() ? "Chưa có URL" : "Đang kiểm tra " + candidates.size() + " mirror";
    }

    public boolean isAutoEnabled() {
        return plugin.getConfig().getBoolean("resource-pack.enabled", true);
    }

    public boolean isRequired() {
        return plugin.getConfig().getBoolean("resource-pack.required", false);
    }

    public GeyserSyncResult getLastGeyserSync() {
        return lastGeyserSync;
    }

    /**
     * Tự động nhận diện người chơi Bedrock/PE (qua Floodgate API bằng reflection hoặc chuẩn UUID Bedrock).
     */
    public boolean isBedrockPlayer(Player player) {
        if (player == null) return false;
        try {
            Class<?> apiClass = Class.forName("org.geysermc.floodgate.api.FloodgateApi");
            Method getInstance = apiClass.getMethod("getInstance");
            Object api = getInstance.invoke(null);
            if (api != null) {
                Method isFloodgate = apiClass.getMethod("isFloodgatePlayer", UUID.class);
                Object result = isFloodgate.invoke(api, player.getUniqueId());
                if (result instanceof Boolean b && b) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
            // Floodgate không cài đặt trên server thuần Java — dùng kiểm tra dự phòng bên dưới
        }
        return player.getUniqueId().getMostSignificantBits() == 0L;
    }

    /**
     * Tự động đồng bộ gói Bedrock (.mcpack) và Geyser Custom Item mapping từ trong .jar sang thư mục Geyser.
     */
    public GeyserSyncResult syncGeyserPacks() {
        if (!plugin.getConfig().getBoolean("resource-pack.auto-sync-geyser", true)) {
            this.lastGeyserSync = new GeyserSyncResult(false, false, false, false, "Đã tắt auto-sync-geyser trong config.yml");
            return this.lastGeyserSync;
        }

        File geyserDir = resolveGeyserDataFolder();
        if (geyserDir == null) {
            this.lastGeyserSync = new GeyserSyncResult(false, false, false, false, "Không phát hiện Geyser-Spigot/Geyser-Paper (server thuần Java)");
            return this.lastGeyserSync;
        }

        boolean packUpdated = false;
        boolean mappingUpdated = false;
        try {
            Path packsDir = geyserDir.toPath().resolve("packs");
            Path mapDir = geyserDir.toPath().resolve("custom_mappings");
            Files.createDirectories(packsDir);
            Files.createDirectories(mapDir);

            packUpdated = extractResourceIfChanged(PE_PACK_RESOURCE, packsDir.resolve("onepiece-pe-bedrock-pack.mcpack"));
            mappingUpdated = extractResourceIfChanged(GEYSER_MAP_RESOURCE, mapDir.resolve("onepiece_mappings.json"));
        } catch (Exception ex) {
            plugin.getLogger().log(Level.WARNING, "Lỗi khi tự đồng bộ gói PE sang Geyser", ex);
            this.lastGeyserSync = new GeyserSyncResult(true, false, false, false, "Lỗi ghi file sang Geyser: " + ex.getMessage());
            return this.lastGeyserSync;
        }

        boolean customEnabled = checkGeyserCustomContentEnabled(geyserDir.toPath().resolve("config.yml"));
        String summary;
        if (packUpdated || mappingUpdated) {
            summary = "Đã tự đồng bộ gói PE (.mcpack) & mapping mới nhất sang " + geyserDir.getName() + "! (Nếu Geyser đã bật trước đó, hãy restart 1 lần)";
            plugin.getLogger().info("[OnePiecePack] " + summary);
        } else {
            summary = "Gói PE (.mcpack) và mapping trong " + geyserDir.getName() + " đã đồng bộ bản mới nhất.";
            plugin.getLogger().info("[OnePiecePack] " + summary);
        }
        if (!customEnabled) {
            plugin.getLogger().warning("[OnePiecePack] Lưu ý: Hãy đảm bảo 'enable-custom-content: true' trong " + geyserDir.getPath() + "/config.yml để PE hiển thị đầy đủ 216 hình ảnh!");
        }

        this.lastGeyserSync = new GeyserSyncResult(true, packUpdated, mappingUpdated, customEnabled, summary);
        return this.lastGeyserSync;
    }

    private File resolveGeyserDataFolder() {
        for (String name : new String[]{"Geyser-Spigot", "Geyser-Paper", "Geyser-Bukkit"}) {
            Plugin geyser = Bukkit.getPluginManager().getPlugin(name);
            if (geyser != null) {
                return geyser.getDataFolder();
            }
        }
        File pluginsDir = plugin.getDataFolder().getParentFile();
        if (pluginsDir != null && pluginsDir.isDirectory()) {
            for (String dirName : new String[]{"Geyser-Spigot", "Geyser-Paper", "Geyser-Bukkit"}) {
                File candidate = new File(pluginsDir, dirName);
                if (candidate.exists() && candidate.isDirectory()) {
                    return candidate;
                }
            }
            File[] children = pluginsDir.listFiles();
            if (children != null) {
                for (File child : children) {
                    if (child.isDirectory() && child.getName().toLowerCase().startsWith("geyser")) {
                        return child;
                    }
                }
            }
        }
        return null;
    }

    private boolean extractResourceIfChanged(String resourcePath, Path targetFile) throws Exception {
        try (InputStream in = plugin.getResource(resourcePath)) {
            if (in == null) {
                return false;
            }
            byte[] embeddedBytes = in.readAllBytes();
            String newHash = sha1Hex(embeddedBytes);
            if (Files.exists(targetFile)) {
                String currentHash = sha1Hex(Files.readAllBytes(targetFile));
                if (newHash.equalsIgnoreCase(currentHash)) {
                    return false;
                }
            }
            Files.write(targetFile, embeddedBytes);
            return true;
        }
    }

    private boolean checkGeyserCustomContentEnabled(Path geyserConfig) {
        if (!Files.exists(geyserConfig)) {
            return true;
        }
        try {
            String content = Files.readString(geyserConfig, StandardCharsets.UTF_8);
            for (String line : content.split("\\r?\\n")) {
                String trimmed = line.trim();
                if (trimmed.startsWith("#")) continue;
                if (trimmed.startsWith("enable-custom-content:")) {
                    return trimmed.toLowerCase().contains("true");
                }
            }
        } catch (IOException ignored) {
        }
        return true;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (!isAutoEnabled()) {
            return;
        }
        Player player = event.getPlayer();
        if (isBedrockPlayer(player)) {
            return;
        }
        long delayTicks = Math.max(20L, plugin.getConfig().getLong("resource-pack.join-delay-ticks", 60L));
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            if (player.isOnline()) {
                sendPackToPlayer(player, false);
            }
        }, delayTicks);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        activeSessions.remove(event.getPlayer().getUniqueId());
    }

    public void sendPackToPlayer(Player player, boolean manualRequest) {
        if (player == null || !player.isOnline()) return;

        if (isBedrockPlayer(player)) {
            if (manualRequest) {
                player.sendMessage(plugin.prefix().append(
                        Component.text("Bạn đang chơi bản PE/Bedrock — Geyser đã tự động đẩy gói tài nguyên One Piece ngay khi bạn vào server!", NamedTextColor.AQUA)
                ));
            }
            return;
        }

        List<String> candidates = buildCandidateUrls();
        if (candidates.isEmpty()) {
            if (manualRequest) {
                player.sendMessage(plugin.prefix().append(
                        Component.text("Server chưa cấu hình URL gói tài nguyên PC (kiểm tra mục resource-pack trong config.yml hoặc bản build GitHub Releases).", NamedTextColor.YELLOW)
                ));
            }
            return;
        }

        PlayerPackSession existing = activeSessions.get(player.getUniqueId());
        if (!manualRequest && existing != null && (System.currentTimeMillis() - existing.startedAtMs) < 5000L) {
            return;
        }

        if (manualRequest) {
            // Bắt buộc kiểm tra lại mirror tươi mới khi người chơi gõ /pack
            cachedMirrorsTimestampMs = 0L;
            player.sendMessage(plugin.prefix().append(
                    Component.text("Đang kiểm tra máy chủ tải gói tài nguyên OnePieceFruits (216 hình ảnh 16x16)...", NamedTextColor.YELLOW)
            ));
        }

        resolveVerifiedMirrorsAsync().thenAccept(mirrors -> Bukkit.getScheduler().runTask(plugin, () -> {
            if (!player.isOnline()) {
                return;
            }
            if (mirrors.isEmpty()) {
                if (manualRequest) {
                    player.sendMessage(plugin.prefix().append(
                            Component.text("Không tìm thấy đường dẫn Resource Pack hợp lệ lúc này. Hãy báo Admin kiểm tra /opadmin pack status.", NamedTextColor.RED)
                    ));
                }
                return;
            }
            PlayerPackSession session = new PlayerPackSession(mirrors, manualRequest);
            activeSessions.put(player.getUniqueId(), session);
            dispatchCurrentMirror(player, session, manualRequest);
        }));
    }

    private CompletableFuture<List<VerifiedMirror>> resolveVerifiedMirrorsAsync() {
        long now = System.currentTimeMillis();
        List<VerifiedMirror> cached = cachedVerifiedMirrors;
        if (!cached.isEmpty() && (now - cachedMirrorsTimestampMs) < MIRROR_CACHE_TTL_MS) {
            return CompletableFuture.completedFuture(cached);
        }

        CompletableFuture<List<VerifiedMirror>> running = inFlightProbe;
        if (running != null && !running.isDone()) {
            return running;
        }

        List<String> candidates = buildCandidateUrls();
        String configOverrideSha1 = plugin.getConfig().getString("resource-pack.java-sha1", "").trim().toLowerCase();

        CompletableFuture<List<VerifiedMirror>> probe = CompletableFuture.supplyAsync(() -> {
            List<VerifiedMirror> exactMatches = new ArrayList<>();
            List<VerifiedMirror> liveZipFallbacks = new ArrayList<>();
            boolean anyServerNetworkFailure = false;

            for (String url : candidates) {
                if (url.equals(localHttpUrl) && isValidSha1(bundledJavaPackSha1)) {
                    exactMatches.add(new VerifiedMirror(url, bundledJavaPackSha1, true));
                    continue;
                }
                ProbeOutcome outcome = probeMirror(url);
                if (outcome.validZip && isValidSha1(outcome.sha1)) {
                    if (isValidSha1(embeddedJavaSha1) && outcome.sha1.equalsIgnoreCase(embeddedJavaSha1)) {
                        exactMatches.add(new VerifiedMirror(url, outcome.sha1, true));
                    } else {
                        liveZipFallbacks.add(new VerifiedMirror(url, outcome.sha1, true));
                    }
                } else if (outcome.networkError) {
                    anyServerNetworkFailure = true;
                }
            }

            List<VerifiedMirror> result = new ArrayList<>();
            result.addAll(exactMatches);
            result.addAll(liveZipFallbacks);

            // Nếu server không có kết nối ra ngoài (tường lửa host), vẫn gửi các mirror kèm SHA-1 nhúng để máy khách tự tải
            if (result.isEmpty() && anyServerNetworkFailure) {
                String fallbackSha = isValidSha1(configOverrideSha1) ? configOverrideSha1 : embeddedJavaSha1;
                if (isValidSha1(fallbackSha)) {
                    for (String url : candidates) {
                        result.add(new VerifiedMirror(url, fallbackSha, false));
                    }
                }
            }

            if (!result.isEmpty()) {
                this.cachedVerifiedMirrors = List.copyOf(result);
                this.cachedMirrorsTimestampMs = System.currentTimeMillis();
                plugin.getLogger().info("[OnePiecePack] Đã xác thực " + result.size()
                        + " mirror Resource Pack. Ưu tiên: " + result.get(0).url()
                        + " (SHA-1: " + result.get(0).sha1() + ")");
            } else {
                plugin.getLogger().warning("[OnePiecePack] Không thể xác thực bất kỳ URL Resource Pack nào! Hãy kiểm tra kết nối GitHub hoặc bật resource-pack.local-http trong config.yml.");
            }
            return List.copyOf(result);
        });

        this.inFlightProbe = probe;
        return probe;
    }

    private record ProbeOutcome(boolean validZip, String sha1, boolean networkError) {
    }

    private ProbeOutcome probeMirror(String url) {
        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                    .header("User-Agent", "OnePieceFruits-PaperMC/26.3")
                    .timeout(Duration.ofSeconds(10))
                    .GET()
                    .build();
            HttpResponse<byte[]> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofByteArray());
            if (resp.statusCode() >= 200 && resp.statusCode() < 300) {
                byte[] body = resp.body();
                if (isValidZip(body)) {
                    return new ProbeOutcome(true, sha1Hex(body), false);
                }
                plugin.getLogger().warning("[OnePiecePack] Mirror trả về dữ liệu không phải file ZIP hợp lệ: " + url);
                return new ProbeOutcome(false, "", false);
            }
            plugin.getLogger().warning("[OnePiecePack] Mirror trả về HTTP " + resp.statusCode() + ": " + url);
            return new ProbeOutcome(false, "", false);
        } catch (Exception ex) {
            plugin.getLogger().warning("[OnePiecePack] Không thể kiểm tra mirror " + url + ": " + ex.getMessage());
            return new ProbeOutcome(false, "", true);
        }
    }

    private void dispatchCurrentMirror(Player player, PlayerPackSession session, boolean replaceExisting) {
        if (session.currentIndex >= session.mirrors.size()) {
            activeSessions.remove(player.getUniqueId(), session);
            return;
        }
        VerifiedMirror mirror = session.mirrors.get(session.currentIndex);
        UUID packUuid = UUID.nameUUIDFromBytes(
                ("OnePieceFruits-Java-26.3-" + mirror.sha1() + "-" + session.currentIndex).getBytes(StandardCharsets.UTF_8)
        );
        session.activePackUuid = packUuid;
        session.startedAtMs = System.currentTimeMillis();

        try {
            String promptRaw = plugin.getConfig().getString(
                    "resource-pack.prompt-message",
                    "Tải gói tài nguyên OnePieceFruits (216 hình ảnh Trái Ác Quỷ, Chiêu, Chủng Tộc, Vũ Khí & Haki 16x16)?"
            );
            ResourcePackInfo info = ResourcePackInfo.resourcePackInfo()
                    .id(packUuid)
                    .uri(URI.create(mirror.url()))
                    .hash(mirror.sha1().toLowerCase())
                    .build();

            ResourcePackRequest request = ResourcePackRequest.resourcePackRequest()
                    .packs(info)
                    .prompt(Component.text(promptRaw, NamedTextColor.GOLD))
                    .required(isRequired())
                    .replace(replaceExisting)
                    .build();

            player.sendResourcePacks(request);
        } catch (Exception ex) {
            plugin.getLogger().log(Level.WARNING, "Không thể gửi Resource Pack cho " + player.getName() + " (" + mirror.url() + "): " + ex.getMessage());
            tryNextMirrorOrFail(player, session, PlayerResourcePackStatusEvent.Status.INVALID_URL);
        }
    }

    private void tryNextMirrorOrFail(Player player, PlayerPackSession session, PlayerResourcePackStatusEvent.Status status) {
        VerifiedMirror failed = session.currentIndex < session.mirrors.size()
                ? session.mirrors.get(session.currentIndex)
                : null;
        plugin.getLogger().warning("[OnePiecePack] " + player.getName() + " gặp lỗi " + status
                + (failed != null ? " khi tải từ " + failed.url() + " (SHA-1: " + failed.sha1() + ")" : ""));

        if (status != PlayerResourcePackStatusEvent.Status.FAILED_RELOAD
                && session.currentIndex + 1 < session.mirrors.size()) {
            session.currentIndex++;
            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                if (player.isOnline() && activeSessions.get(player.getUniqueId()) == session) {
                    dispatchCurrentMirror(player, session, true);
                }
            }, 10L);
            return;
        }

        activeSessions.remove(player.getUniqueId(), session);
        if (status == PlayerResourcePackStatusEvent.Status.FAILED_RELOAD) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Đã tải xong gói tài nguyên nhưng Minecraft không nạp được (FAILED_RELOAD). Hãy thử lại bằng /pack hoặc kiểm tra phiên bản game 26.3!", NamedTextColor.RED)
            ));
        } else {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Không thể tải gói tài nguyên từ cả " + session.mirrors.size() + " máy chủ dự phòng (" + status.name() + "). Hãy thử lại bằng /pack!", NamedTextColor.RED)
            ));
        }
    }

    @EventHandler
    public void onPackStatus(PlayerResourcePackStatusEvent event) {
        Player player = event.getPlayer();
        PlayerPackSession session = activeSessions.get(player.getUniqueId());
        if (session == null || session.activePackUuid == null || !session.activePackUuid.equals(event.getID())) {
            return;
        }

        switch (event.getStatus()) {
            case SUCCESSFULLY_LOADED -> {
                activeSessions.remove(player.getUniqueId(), session);
                player.sendActionBar(
                        Component.text("✔ Đã tự động nạp gói tài nguyên OnePieceFruits (216 hình ảnh 16x16)!", NamedTextColor.GREEN)
                );
            }
            case DECLINED -> {
                activeSessions.remove(player.getUniqueId(), session);
                if (isRequired()) {
                    String kickMsg = plugin.getConfig().getString(
                            "resource-pack.kick-message",
                            "Server yêu cầu bật gói tài nguyên OnePieceFruits! Hãy bật 'Server Resource Packs: Enabled' rồi vào lại."
                    );
                    player.kick(Component.text(kickMsg, NamedTextColor.RED));
                } else {
                    player.sendMessage(plugin.prefix().append(
                            Component.text("Bạn đã từ chối tải gói tài nguyên. Gõ /pack bất cứ lúc nào để nạp hình ảnh Trái Ác Quỷ 16x16!", NamedTextColor.YELLOW)
                    ));
                }
            }
            case FAILED_DOWNLOAD, INVALID_URL, FAILED_RELOAD -> tryNextMirrorOrFail(player, session, event.getStatus());
            default -> {
            }
        }
    }

    private static boolean isValidZip(byte[] bytes) {
        return bytes != null
                && bytes.length >= 22
                && bytes[0] == 'P'
                && bytes[1] == 'K'
                && bytes[2] == 3
                && bytes[3] == 4;
    }

    private static boolean isValidSha1(String s) {
        return s != null && s.matches("^[0-9a-fA-F]{40}$");
    }

    private static String sha1Hex(byte[] bytes) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        return HexFormat.of().formatHex(md.digest(bytes));
    }
}
