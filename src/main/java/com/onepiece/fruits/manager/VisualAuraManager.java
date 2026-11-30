package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.model.FruitType;
import com.onepiece.fruits.model.PlayerProfile;
import com.onepiece.fruits.race.RaceProgress;
import com.onepiece.fruits.race.RaceType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class VisualAuraManager {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private BukkitTask auraTask;
    private int frame = 0;

    private final Map<UUID, TransformRig> activeRigs = new ConcurrentHashMap<>();
    private final Set<UUID> pluginGlowing = ConcurrentHashMap.newKeySet();

    public VisualAuraManager(OnePiecePlugin plugin, FruitManager fruitManager) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
    }

    public void start() {
        stop();
        if (!plugin.getConfig().getBoolean("races.visual-aura-enabled", true)) {
            return;
        }
        // Chạy mỗi 2 tick (10 khung hình/giây) để mô hình biến hình 3D BlockDisplay & TextDisplay bám mượt theo cơ thể trên cả PC & PE
        this.auraTask = new BukkitRunnable() {
            @Override
            public void run() {
                frame++;
                Set<UUID> onlineIds = ConcurrentHashMap.newKeySet();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    onlineIds.add(player.getUniqueId());
                    if (player.isDead() || !player.isValid()) {
                        cleanupPlayer(player);
                        continue;
                    }
                    PlayerProfile profile = fruitManager.getCachedProfile(player.getUniqueId());
                    if (profile == null) continue;
                    renderAllVisuals(player, profile);
                }
                for (UUID staleId : new ArrayList<>(activeRigs.keySet())) {
                    if (!onlineIds.contains(staleId)) {
                        TransformRig rig = activeRigs.remove(staleId);
                        if (rig != null) rig.removeAll();
                        pluginGlowing.remove(staleId);
                    }
                }
            }
        }.runTaskTimer(plugin, 10L, 2L);
    }

    public void stop() {
        if (auraTask != null) {
            auraTask.cancel();
            auraTask = null;
        }
        for (TransformRig rig : activeRigs.values()) {
            rig.removeAll();
        }
        activeRigs.clear();
        for (UUID id : new ArrayList<>(pluginGlowing)) {
            Player p = Bukkit.getPlayer(id);
            if (p != null && p.isOnline()) {
                p.setGlowing(false);
                if (plugin.getScoreboardManager() != null) {
                    plugin.getScoreboardManager().clearPlayerGlow(p.getName());
                }
            }
        }
        pluginGlowing.clear();
    }

    /**
     * Dọn sạch toàn bộ thực thể 3D BlockDisplay/TextDisplay và viền phát sáng của người chơi khi thoát, chết hoặc tắt dạng.
     */
    public void cleanupPlayer(Player player) {
        if (player == null) return;
        UUID id = player.getUniqueId();
        TransformRig rig = activeRigs.remove(id);
        if (rig != null) {
            rig.removeAll();
        }
        if (pluginGlowing.remove(id)) {
            player.setGlowing(false);
            if (plugin.getScoreboardManager() != null) {
                plugin.getScoreboardManager().clearPlayerGlow(player.getName());
            }
        }
    }

    /**
     * Cập nhật tức thời kích thước, mô hình biến hình 3D, bảng tên dạng trên đầu và viền phát sáng ngay khi bấm chiêu!
     */
    public void forceRefresh(Player player, PlayerProfile profile) {
        if (player == null || !player.isOnline() || player.isDead() || profile == null) return;
        updatePlayerScale(player, profile);
        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());
        Location base = player.getLocation();
        double yawRad = Math.toRadians(base.getYaw());
        Vector forward = new Vector(-Math.sin(yawRad), 0, Math.cos(yawRad)).normalize();
        Vector right = new Vector(-Math.cos(yawRad), 0, -Math.sin(yawRad)).normalize();
        syncTransformationPresentation(player, profile, fruit, base, forward, right);
    }

    /**
     * Hiển thị Title biến hình cho bản thân + thông báo trực quan cho mọi người chơi lân cận trong 28 block.
     */
    public void announceTransformation(Player player, String formTitle, String subtitle, NamedTextColor color) {
        if (player == null || !player.isOnline()) return;
        NamedTextColor safeColor = color != null ? color : NamedTextColor.GOLD;
        Title title = Title.title(
                Component.text(formTitle, safeColor, TextDecoration.BOLD),
                Component.text(subtitle, NamedTextColor.YELLOW),
                Title.Times.times(Duration.ofMillis(150), Duration.ofMillis(1400), Duration.ofMillis(350))
        );
        player.showTitle(title);

        Component nearbyMsg = plugin.prefix()
                .append(Component.text(player.getName(), NamedTextColor.WHITE, TextDecoration.BOLD))
                .append(Component.text(" vừa biến hình thành ", NamedTextColor.GRAY))
                .append(Component.text(formTitle, safeColor, TextDecoration.BOLD))
                .append(Component.text("!", safeColor));
        for (Entity entity : player.getWorld().getNearbyEntities(player.getLocation(), 28.0, 20.0, 28.0)) {
            if (entity instanceof Player other && !other.equals(player)) {
                other.sendMessage(nearbyMsg);
                other.sendActionBar(Component.text("⚡ " + player.getName() + " → " + formTitle, safeColor, TextDecoration.BOLD));
            }
        }
    }

    /**
     * Đồng bộ kích thước cơ thể thật (Attribute.SCALE — Paper 1.21+/26.3, hiển thị tốt cả PC & PE/Geyser)
     * kết hợp giữa Chủng Tộc (Giant 1.35x / Titan 1.65x, Buccaneer 1.18x, Oni 1.12x) và Biến Hình Zoan/Gomu Gear (lên tới 1.80x!).
     */
    public void updatePlayerScale(Player player, PlayerProfile profile) {
        if (player == null || profile == null) return;
        AttributeInstance scaleAttr = player.getAttribute(Attribute.SCALE);
        if (scaleAttr == null) return;

        double targetScale = 1.0;
        RaceType race = RaceType.fromId(profile.getRaceId());
        if (race != null) {
            targetScale = race.getBaseScale();
            if (race == RaceType.GIANT && profile.isTitanFormActive()) {
                targetScale = 1.65;
            } else if (race == RaceType.ONI && profile.isAwakenedDemonActive()) {
                targetScale = Math.max(targetScale, 1.32);
            } else if (race == RaceType.MINK && profile.isSulongActive()) {
                targetScale = Math.max(targetScale, 1.18);
            }
        }

        if (profile.isZoanHybridActive() && !profile.isSubmergedInDeepWater() && !profile.isFruitNullified()) {
            double zoanScale = getZoanScale(profile.getFruitId());
            targetScale = Math.max(targetScale, zoanScale);
        }

        if (!profile.isSubmergedInDeepWater() && !profile.isFruitNullified()) {
            if ("gomu_gomu".equalsIgnoreCase(profile.getFruitId())) {
                int gear = profile.getActiveGomuGear();
                double gearScale = switch (gear) {
                    case 2 -> 1.08;
                    case 3 -> 1.34;
                    case 4 -> profile.isGomuSnakeman() ? 1.28 : 1.45;
                    case 5 -> 1.32;
                    default -> 1.0;
                };
                targetScale = Math.max(targetScale, gearScale);
            }
            String form = profile.getActiveFruitForm();
            if (!form.isEmpty()) {
                double formScale = switch (form) {
                    case "goro_amaru" -> 1.50;
                    case "doku_demon" -> 1.48;
                    case "yuki_monster" -> 1.38;
                    case "gasu_shinokuni" -> 1.32;
                    case "pika_lightform" -> 1.15;
                    case "neko_awakened" -> 1.35;
                    case "giraffe_awakened" -> 1.48;
                    case "seiryu_flame_dragon" -> 1.78;
                    case "mori_forest_god" -> 1.65;
                    case "hito_monster_point" -> 1.75;
                    case "goru_tesoro_giant" -> 1.65;
                    case "gasha_colossus" -> 1.80;
                    case "hana_demonio" -> 1.65;
                    case "ishi_golem" -> 1.85;
                    case "kage_asgard" -> 1.78;
                    case "soru_homies" -> 1.65;
                    case "shiro_big_father" -> 1.85;
                    case "shima_island_giant" -> 1.85;
                    case "deka_colossus" -> 1.85;
                    case "shibo_giant" -> 1.55;
                    case "gocha_colossus" -> 1.60;
                    case "hoya_majin" -> 1.68;
                    case "bisu_soldier_armor" -> 1.50;
                    case "doru_champion" -> 1.48;
                    case "wara_straw_man" -> 1.58;
                    case "riki_champion" -> 1.45;
                    case "moa_100x" -> 1.45;
                    case "tama_niwatori" -> 1.28;
                    case "toshi_nika_future" -> 1.32;
                    default -> 1.22;
                };
                targetScale = Math.max(targetScale, formScale);
            }
        }

        targetScale = Math.max(0.85, Math.min(1.85, targetScale));
        if (Math.abs(scaleAttr.getBaseValue() - targetScale) > 0.01) {
            scaleAttr.setBaseValue(targetScale);
        }
    }

    private double getZoanScale(String fruitId) {
        if (fruitId == null) return 1.0;
        return switch (fruitId.toLowerCase()) {
            case "neko_leopard" -> 1.24;
            case "tori_falcon" -> 1.14;
            case "inu_wolf" -> 1.24;
            case "ushi_giraffe" -> 1.38;
            case "ryu_pteranodon" -> 1.34;
            case "zou_mammoth" -> 1.58;
            case "tori_phoenix" -> 1.22;
            case "uo_seiryu" -> 1.55;
            case "hito_daibutsu" -> 1.80;
            case "inu_okuchi" -> 1.34;
            case "zou_zou" -> 1.48;
            case "ryu_allosaurus" -> 1.42;
            case "ryu_spinosaurus" -> 1.48;
            case "ryu_brachiosaurus" -> 1.65;
            case "ryu_triceratops" -> 1.45;
            case "hebi_orochi" -> 1.55;
            case "hebi_anaconda" -> 1.35;
            case "vegapunk_seiryu" -> 1.55;
            case "hito_onyudo" -> 1.50;
            case "ushi_bison" -> 1.32;
            default -> 1.18;
        };
    }

    private void renderAllVisuals(Player player, PlayerProfile profile) {
        if (frame % 4 == 0) {
            updatePlayerScale(player, profile);
        }

        World world = player.getWorld();
        Location base = player.getLocation();
        double yawRad = Math.toRadians(base.getYaw());
        Vector forward = new Vector(-Math.sin(yawRad), 0, Math.cos(yawRad)).normalize();
        Vector right = new Vector(-Math.cos(yawRad), 0, -Math.sin(yawRad)).normalize();

        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());

        // 0. LỚP HIỂN THỊ BIẾN HÌNH 3D THẬT (BlockDisplay + TextDisplay trên đầu + Viền phát sáng đồng bộ màu) — Chạy 10 FPS!
        syncTransformationPresentation(player, profile, fruit, base, forward, right);

        // Các hiệu ứng hạt bổ trợ chạy ở 5 FPS (mỗi 4 tick) để nhẹ server & mượt cho cả Java PC + Bedrock PE
        if (frame % 2 != 0) {
            return;
        }

        // 1. HIỂN THỊ HAKI (Vũ Trang / Quan Sát / Bá Vương)
        if (profile.isArmamentActive()) {
            renderArmamentHaki(world, base, forward, right, profile.getArmamentLevel());
        }
        if (profile.isObservationActive() && !profile.isSubmergedInDeepWater()) {
            renderObservationHaki(world, base, forward, right);
        }
        if (profile.isConquerorAuraActive()) {
            renderConquerorHakiAura(world, base);
        }

        // 2. HIỂN THỊ TRÁI BIẾN HÌNH ZOAN, GOMU GEARS 2-5, HÌNH THÁI ĐẶC BIỆT & HÀO QUANG LOGIA
        if (fruit != null && !profile.isSubmergedInDeepWater() && !profile.isFruitNullified()) {
            if (profile.isZoanHybridActive() && fruit.getType().isZoan()) {
                renderZoanTransformation(world, base, forward, right, fruit.getId());
            } else if (fruit.getType() == FruitType.LOGIA && frame % 4 == 0) {
                renderLogiaBodyShimmer(world, base, fruit);
            }
            renderFruitFormVisuals(world, base, forward, right, profile, fruit);
        }

        // 3. HIỂN THỊ NGOẠI HÌNH ĐẶC TRƯNG 10 CHỦNG TỘC
        RaceType race = RaceType.fromId(profile.getRaceId());
        if (race != null) {
            RaceProgress rp = plugin.getRaceManager() != null
                    ? plugin.getRaceManager().getRaceProgress(player.getUniqueId(), race.getId())
                    : null;
            int evo = rp != null ? rp.getEvolutionTier() : 1;
            int mastery = rp != null ? rp.getMasteryLevel() : 1;
            renderRaceVisuals(world, base, forward, right, player, profile, race, evo, mastery);
        }
    }

    // =========================================================================
    // 0. HỆ THỐNG BIẾN HÌNH 3D THẬT (BLOCK DISPLAY + TEXT DISPLAY + GLOWING)
    //    HIỂN THỊ RÕ RÀNG CHO CẢ BẢN THÂN (F5) VÀ MỌI NGƯỜI CHƠI KHÁC (PC & PE)
    // =========================================================================
    private void syncTransformationPresentation(Player player, PlayerProfile profile, DevilFruit fruit,
                                                Location base, Vector forward, Vector right) {
        String formKey = resolveActiveFormKey(profile, fruit);
        UUID id = player.getUniqueId();

        if (formKey.isEmpty()) {
            TransformRig existing = activeRigs.remove(id);
            if (existing != null) {
                existing.removeAll();
            }
            if (pluginGlowing.remove(id)) {
                player.setGlowing(false);
                if (plugin.getScoreboardManager() != null) {
                    plugin.getScoreboardManager().clearPlayerGlow(player.getName());
                }
            }
            return;
        }

        FormVisualDef def = getFormVisualDef(formKey);
        if (def == null) {
            return;
        }

        // Bật viền phát sáng toàn thân đúng màu dạng biến hình & đồng bộ lên tất cả Scoreboard!
        pluginGlowing.add(id);
        if (!player.isGlowing()) {
            player.setGlowing(true);
        }
        if (plugin.getScoreboardManager() != null) {
            plugin.getScoreboardManager().syncPlayerGlowColor(player, def.glowColor);
        }

        double scale = 1.0;
        AttributeInstance scaleAttr = player.getAttribute(Attribute.SCALE);
        if (scaleAttr != null) {
            scale = Math.max(0.85, Math.min(1.85, scaleAttr.getValue()));
        }

        TransformRig rig = activeRigs.get(id);
        World world = player.getWorld();
        if (rig == null || !formKey.equals(rig.formKey) || !rig.isValidInWorld(world)) {
            if (rig != null) {
                rig.removeAll();
            }
            rig = spawnTransformRig(world, base, formKey, def);
            activeRigs.put(id, rig);
        }

        updateTransformRigPositions(rig, def, base, forward, right, scale);
    }

    private String resolveActiveFormKey(PlayerProfile profile, DevilFruit fruit) {
        if (fruit != null && !profile.isSubmergedInDeepWater() && !profile.isFruitNullified()) {
            if ("gomu_gomu".equalsIgnoreCase(fruit.getId())) {
                int gear = profile.getActiveGomuGear();
                if (gear == 5) return "gomu_gear5";
                if (gear == 4) return profile.isGomuSnakeman() ? "gomu_gear4_snake" : "gomu_gear4_bound";
                if (gear == 3) return "gomu_gear3";
                if (gear == 2) return "gomu_gear2";
            }
            String specialForm = profile.getActiveFruitForm();
            if (specialForm != null && !specialForm.isEmpty()) {
                return specialForm.toLowerCase();
            }
            if (profile.isZoanHybridActive() && fruit.getType().isZoan()) {
                return "zoan_" + fruit.getId().toLowerCase();
            }
        }
        if (profile.isSulongActive()) return "race_sulong";
        if (profile.isFlameAwakeningActive()) return "race_flame_awakening";
        if (profile.isTitanFormActive()) return "race_titan";
        if (profile.isAwakenedDemonActive()) return "race_oni_demon";
        return "";
    }

    private TransformRig spawnTransformRig(World world, Location base, String formKey, FormVisualDef def) {
        List<BlockDisplay> displays = new ArrayList<>(def.parts.size());
        for (PartSpec part : def.parts) {
            BlockDisplay bd = world.spawn(base, BlockDisplay.class, entity -> {
                entity.setBlock(part.material.createBlockData());
                entity.setPersistent(false);
                entity.setInvulnerable(true);
                entity.setGravity(false);
                entity.setBillboard(Display.Billboard.FIXED);
                entity.setBrightness(new Display.Brightness(15, 15));
                entity.setTeleportDuration(2);
                entity.setViewRange(2.5f);
                entity.setTransformation(buildCenteredTransform(part.sx, part.sy, part.sz, part.tiltZ));
            });
            displays.add(bd);
        }

        TextDisplay banner = world.spawn(base.clone().add(0, 2.5, 0), TextDisplay.class, entity -> {
            entity.text(Component.text(def.bannerText, def.glowColor, TextDecoration.BOLD));
            entity.setPersistent(false);
            entity.setInvulnerable(true);
            entity.setGravity(false);
            entity.setBillboard(Display.Billboard.CENTER);
            entity.setBrightness(new Display.Brightness(15, 15));
            entity.setTeleportDuration(2);
            entity.setViewRange(2.5f);
            entity.setShadowed(true);
            entity.setSeeThrough(false);
            entity.setBackgroundColor(Color.fromARGB(170, 14, 12, 24));
            entity.setTransformation(new Transformation(
                    new Vector3f(0f, 0f, 0f),
                    new AxisAngle4f(),
                    new Vector3f(1.22f, 1.22f, 1.22f),
                    new AxisAngle4f()
            ));
        });

        return new TransformRig(formKey, displays, banner);
    }

    private void updateTransformRigPositions(TransformRig rig, FormVisualDef def,
                                             Location base, Vector forward, Vector right, double scale) {
        float bodyYaw = base.getYaw();
        double flapSin = Math.sin(frame * 0.38);
        double bobSin = Math.sin(frame * 0.25) * 0.08;
        double orbitAngle = frame * 0.22;

        for (int i = 0; i < rig.parts.size() && i < def.parts.size(); i++) {
            BlockDisplay bd = rig.parts.get(i);
            if (!bd.isValid()) continue;
            PartSpec p = def.parts.get(i);

            double rx = p.right;
            double ry = p.up;
            double rz = p.forward;

            switch (p.anim) {
                case WING_LEFT -> {
                    double factor = Math.min(1.8, Math.abs(p.right));
                    ry += flapSin * 0.26 * factor;
                    rz -= Math.abs(flapSin) * 0.14 * factor;
                }
                case WING_RIGHT -> {
                    double factor = Math.min(1.8, Math.abs(p.right));
                    ry += flapSin * 0.26 * factor;
                    rz -= Math.abs(flapSin) * 0.14 * factor;
                }
                case FLOAT_BOB -> ry += Math.sin(frame * 0.28 + i * 0.65) * 0.09;
                case TAIL_SWAY -> rx += Math.sin(frame * 0.34 + i * 0.7) * 0.18 * (i + 1) * 0.35;
                case ORBIT -> {
                    double radius = Math.max(0.75, Math.abs(p.right));
                    double ang = orbitAngle + p.phase;
                    rx = Math.cos(ang) * radius;
                    rz = Math.sin(ang) * radius;
                    ry += Math.sin(ang * 1.5) * 0.12;
                }
                case HALO_RING -> {
                    double radius = Math.max(0.85, Math.abs(p.right));
                    double ang = (frame * 0.12) + p.phase;
                    rx = Math.cos(ang) * radius;
                    ry = p.up + Math.sin(ang) * radius;
                }
                case STATIC -> ry += bobSin * 0.35;
            }

            Location target = base.clone()
                    .add(right.clone().multiply(rx * scale))
                    .add(forward.clone().multiply(rz * scale))
                    .add(0, ry * scale, 0);
            target.setYaw(bodyYaw);
            target.setPitch(0f);
            bd.teleport(target);
        }

        if (rig.banner != null && rig.banner.isValid()) {
            Location tagLoc = base.clone().add(0, (2.48 * scale) + bobSin * 0.4, 0);
            tagLoc.setYaw(bodyYaw);
            tagLoc.setPitch(0f);
            rig.banner.teleport(tagLoc);
        }
    }

    private Transformation buildCenteredTransform(float sx, float sy, float sz, float tiltZRad) {
        return new Transformation(
                new Vector3f(-sx / 2.0f, -sy / 2.0f, -sz / 2.0f),
                new AxisAngle4f(tiltZRad, 0f, 0f, 1f),
                new Vector3f(sx, sy, sz),
                new AxisAngle4f()
        );
    }

    private FormVisualDef getFormVisualDef(String formKey) {
        return switch (formKey) {
            // ======================== GOMU GOMU GEARS 2 -> 5 (SUN GOD NIKA) ========================
            case "gomu_gear5" -> new FormVisualDef("☀ GEAR 5: THẦN MẶT TRỜI NIKA ☀", NamedTextColor.WHITE, List.of(
                    // Tóc xoăn trắng bồng bềnh phát sáng trên đỉnh đầu (cao hơn tầm mắt -> không che góc nhìn thứ nhất)
                    part(Material.WHITE_WOOL, 0.0, 2.06, -0.04, 0.56f, 0.28f, 0.56f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.SNOW_BLOCK, -0.24, 2.16, -0.06, 0.32f, 0.24f, 0.32f, 0.25f, AnimMode.FLOAT_BOB),
                    part(Material.SNOW_BLOCK, 0.24, 2.16, -0.06, 0.32f, 0.24f, 0.32f, -0.25f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_CONCRETE, 0.0, 2.26, -0.10, 0.34f, 0.24f, 0.34f, 0f, AnimMode.FLOAT_BOB),
                    // Dải lụa mây trắng Hagoromo uốn vòng cực nổi bật sau vai
                    part(Material.WHITE_CONCRETE, -1.05, 1.42, -0.24, 0.30f, 0.28f, 0.30f, 0.2f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, -0.82, 1.80, -0.38, 0.34f, 0.30f, 0.34f, 0.35f, AnimMode.FLOAT_BOB),
                    part(Material.QUARTZ_BLOCK, -0.42, 2.08, -0.48, 0.36f, 0.28f, 0.32f, 0.2f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_CONCRETE, 0.0, 2.18, -0.52, 0.42f, 0.30f, 0.32f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.QUARTZ_BLOCK, 0.42, 2.08, -0.48, 0.36f, 0.28f, 0.32f, -0.2f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.82, 1.80, -0.38, 0.34f, 0.30f, 0.34f, -0.35f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_CONCRETE, 1.05, 1.42, -0.24, 0.30f, 0.28f, 0.30f, -0.2f, AnimMode.FLOAT_BOB),
                    // 2 Tia Sáng Mặt Trời / Sét Nika xoay quanh thân
                    orbitPart(Material.GLOWSTONE, 1.08, 1.25, 0.22f, 0.22f, 0.22f, 0.0),
                    orbitPart(Material.GLOWSTONE, 1.08, 1.25, 0.22f, 0.22f, 0.22f, Math.PI)
            ));
            case "gomu_gear4_bound" -> new FormVisualDef("★ GEAR 4: BOUNDMAN ★", NamedTextColor.RED, List.of(
                    // Vai & lưng phồng Haki đen-đỏ đồ sộ + khăn hơi nước trắng
                    part(Material.BLACK_CONCRETE, -0.62, 1.38, -0.18, 0.48f, 0.56f, 0.48f, 0f, AnimMode.STATIC),
                    part(Material.BLACK_CONCRETE, 0.62, 1.38, -0.18, 0.48f, 0.56f, 0.48f, 0f, AnimMode.STATIC),
                    part(Material.RED_NETHER_BRICKS, 0.0, 1.28, -0.40, 0.78f, 0.68f, 0.34f, 0f, AnimMode.STATIC),
                    part(Material.WHITE_WOOL, -0.78, 1.72, -0.34, 0.30f, 0.26f, 0.30f, 0.25f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, -0.38, 1.94, -0.44, 0.32f, 0.26f, 0.30f, 0.12f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.0, 2.02, -0.48, 0.36f, 0.26f, 0.30f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.38, 1.94, -0.44, 0.32f, 0.26f, 0.30f, -0.12f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.78, 1.72, -0.34, 0.30f, 0.26f, 0.30f, -0.25f, AnimMode.FLOAT_BOB)
            ));
            case "gomu_gear4_snake" -> new FormVisualDef("★ GEAR 4: SNAKEMAN ★", NamedTextColor.LIGHT_PURPLE, List.of(
                    part(Material.OBSIDIAN, -0.54, 1.36, -0.18, 0.36f, 0.46f, 0.36f, 0f, AnimMode.STATIC),
                    part(Material.OBSIDIAN, 0.54, 1.36, -0.18, 0.36f, 0.46f, 0.36f, 0f, AnimMode.STATIC),
                    part(Material.PURPLE_CONCRETE, 0.0, 1.30, -0.38, 0.62f, 0.58f, 0.28f, 0f, AnimMode.STATIC),
                    part(Material.WHITE_WOOL, -0.74, 1.75, -0.32, 0.28f, 0.24f, 0.28f, 0.2f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.0, 2.04, -0.46, 0.34f, 0.24f, 0.28f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.74, 1.75, -0.32, 0.28f, 0.24f, 0.28f, -0.2f, AnimMode.FLOAT_BOB)
            ));
            case "gomu_gear3" -> new FormVisualDef("★ GEAR 3: BÓNG XƯƠNG ★", NamedTextColor.GOLD, List.of(
                    // Nắm đấm khổng lồ bọc Haki đen-đỏ bên tay phải
                    part(Material.OBSIDIAN, 0.90, 1.02, 0.42, 0.72f, 0.72f, 0.72f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.RED_CONCRETE, 0.90, 1.02, 0.74, 0.56f, 0.52f, 0.24f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.BLACK_CONCRETE, 0.66, 1.08, 0.10, 0.44f, 0.42f, 0.44f, 0f, AnimMode.STATIC)
            ));
            case "gomu_gear2" -> new FormVisualDef("★ GEAR 2: TĂNG TỐC HƠI NƯỚC ★", NamedTextColor.RED, List.of(
                    part(Material.PINK_STAINED_GLASS, -0.52, 1.48, -0.34, 0.32f, 0.40f, 0.32f, 0.15f, AnimMode.FLOAT_BOB),
                    part(Material.PINK_STAINED_GLASS, 0.52, 1.48, -0.34, 0.32f, 0.40f, 0.32f, -0.15f, AnimMode.FLOAT_BOB),
                    part(Material.RED_STAINED_GLASS, 0.0, 1.56, -0.42, 0.36f, 0.44f, 0.28f, 0f, AnimMode.FLOAT_BOB)
            ));

            // ======================== 10 TRÁI ZOAN & THẦN THOẠI ========================
            case "zoan_tori_phoenix" -> new FormVisualDef("✦ PHƯỢNG HOÀNG LỬA XANH ✦", NamedTextColor.AQUA, List.of(
                    // Đôi cánh lửa xanh vỗ 3D rộng 3.2 block + đuôi phượng
                    part(Material.CYAN_STAINED_GLASS, -0.68, 1.48, -0.38, 0.62f, 0.44f, 0.20f, 0.22f, AnimMode.WING_LEFT),
                    part(Material.SEA_LANTERN, -1.25, 1.72, -0.52, 0.68f, 0.46f, 0.22f, 0.30f, AnimMode.WING_LEFT),
                    part(Material.DIAMOND_BLOCK, -1.80, 1.92, -0.68, 0.58f, 0.34f, 0.18f, 0.36f, AnimMode.WING_LEFT),
                    part(Material.CYAN_STAINED_GLASS, 0.68, 1.48, -0.38, 0.62f, 0.44f, 0.20f, -0.22f, AnimMode.WING_RIGHT),
                    part(Material.SEA_LANTERN, 1.25, 1.72, -0.52, 0.68f, 0.46f, 0.22f, -0.30f, AnimMode.WING_RIGHT),
                    part(Material.DIAMOND_BLOCK, 1.80, 1.92, -0.68, 0.58f, 0.34f, 0.18f, -0.36f, AnimMode.WING_RIGHT),
                    part(Material.SEA_LANTERN, 0.0, 0.85, -0.60, 0.30f, 0.28f, 0.46f, 0f, AnimMode.TAIL_SWAY),
                    part(Material.GOLD_BLOCK, 0.0, 0.72, -1.08, 0.24f, 0.22f, 0.52f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "zoan_uo_seiryu" -> new FormVisualDef("✦ THANH LONG KAIDO ✦", NamedTextColor.AQUA, List.of(
                    // Sừng rồng trắng cong + vảy rồng xanh ngọc sau lưng + mây lửa bay quanh
                    part(Material.QUARTZ_BLOCK, -0.32, 2.08, -0.02, 0.20f, 0.46f, 0.20f, 0.35f, AnimMode.STATIC),
                    part(Material.QUARTZ_BLOCK, 0.32, 2.08, -0.02, 0.20f, 0.46f, 0.20f, -0.35f, AnimMode.STATIC),
                    part(Material.PRISMARINE, 0.0, 1.65, -0.45, 0.40f, 0.52f, 0.34f, 0f, AnimMode.STATIC),
                    part(Material.CYAN_CONCRETE, 0.0, 1.12, -0.52, 0.38f, 0.50f, 0.40f, 0f, AnimMode.STATIC),
                    part(Material.PRISMARINE, 0.0, 0.68, -0.95, 0.30f, 0.32f, 0.68f, 0f, AnimMode.TAIL_SWAY),
                    orbitPart(Material.ORANGE_STAINED_GLASS, 1.15, 1.20, 0.36f, 0.30f, 0.36f, 0.0),
                    orbitPart(Material.MAGMA_BLOCK, 1.15, 1.55, 0.32f, 0.28f, 0.32f, 2.09),
                    orbitPart(Material.ORANGE_STAINED_GLASS, 1.15, 0.90, 0.36f, 0.30f, 0.36f, 4.18)
            ));
            case "seiryu_flame_dragon" -> new FormVisualDef("🔥 HỎA LONG ĐẠI CỰ 🔥", NamedTextColor.GOLD, List.of(
                    part(Material.MAGMA_BLOCK, -0.40, 2.12, -0.02, 0.26f, 0.60f, 0.26f, 0.38f, AnimMode.STATIC),
                    part(Material.MAGMA_BLOCK, 0.40, 2.12, -0.02, 0.26f, 0.60f, 0.26f, -0.38f, AnimMode.STATIC),
                    part(Material.RED_STAINED_GLASS, -0.95, 1.52, -0.45, 0.72f, 0.68f, 0.32f, 0.25f, AnimMode.WING_LEFT),
                    part(Material.ORANGE_STAINED_GLASS, -1.62, 1.82, -0.62, 0.74f, 0.52f, 0.28f, 0.35f, AnimMode.WING_LEFT),
                    part(Material.RED_STAINED_GLASS, 0.95, 1.52, -0.45, 0.72f, 0.68f, 0.32f, -0.25f, AnimMode.WING_RIGHT),
                    part(Material.ORANGE_STAINED_GLASS, 1.62, 1.82, -0.62, 0.74f, 0.52f, 0.28f, -0.35f, AnimMode.WING_RIGHT),
                    orbitPart(Material.MAGMA_BLOCK, 1.28, 1.35, 0.40f, 0.40f, 0.40f, 0.0),
                    orbitPart(Material.GLOWSTONE, 1.28, 1.35, 0.38f, 0.38f, 0.38f, Math.PI / 2.0),
                    orbitPart(Material.MAGMA_BLOCK, 1.28, 1.35, 0.40f, 0.40f, 0.40f, Math.PI),
                    orbitPart(Material.GLOWSTONE, 1.28, 1.35, 0.38f, 0.38f, 0.38f, 3.0 * Math.PI / 2.0)
            ));
            case "zoan_hito_daibutsu" -> new FormVisualDef("✦ ĐẠI PHẬT KIM THÂN ✦", NamedTextColor.GOLD, List.of(
                    // Vòng Phật Quang Kim Thân 8 khối xoay tròn sau gáy + cầu vai vàng
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.75, -0.56, 0.28f, 0.0),
                    haloPart(Material.GLOWSTONE, 1.05, 1.75, -0.56, 0.24f, Math.PI * 0.25),
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.75, -0.56, 0.28f, Math.PI * 0.50),
                    haloPart(Material.GLOWSTONE, 1.05, 1.75, -0.56, 0.24f, Math.PI * 0.75),
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.75, -0.56, 0.28f, Math.PI),
                    haloPart(Material.GLOWSTONE, 1.05, 1.75, -0.56, 0.24f, Math.PI * 1.25),
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.75, -0.56, 0.28f, Math.PI * 1.50),
                    haloPart(Material.GLOWSTONE, 1.05, 1.75, -0.56, 0.24f, Math.PI * 1.75),
                    part(Material.GOLD_BLOCK, -0.66, 1.42, -0.15, 0.42f, 0.44f, 0.42f, 0f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, 0.66, 1.42, -0.15, 0.42f, 0.44f, 0.42f, 0f, AnimMode.STATIC)
            ));
            case "zoan_ryu_pteranodon" -> new FormVisualDef("✦ THẰN LẰN BAY CỔ ĐẠI ✦", NamedTextColor.DARK_RED, List.of(
                    part(Material.BLACKSTONE, -0.72, 1.48, -0.38, 0.66f, 0.46f, 0.20f, 0.20f, AnimMode.WING_LEFT),
                    part(Material.RED_NETHER_BRICKS, -1.32, 1.72, -0.52, 0.72f, 0.42f, 0.20f, 0.28f, AnimMode.WING_LEFT),
                    part(Material.BLACKSTONE, -1.90, 1.88, -0.68, 0.60f, 0.30f, 0.18f, 0.34f, AnimMode.WING_LEFT),
                    part(Material.BLACKSTONE, 0.72, 1.48, -0.38, 0.66f, 0.46f, 0.20f, -0.20f, AnimMode.WING_RIGHT),
                    part(Material.RED_NETHER_BRICKS, 1.32, 1.72, -0.52, 0.72f, 0.42f, 0.20f, -0.28f, AnimMode.WING_RIGHT),
                    part(Material.BLACKSTONE, 1.90, 1.88, -0.68, 0.60f, 0.30f, 0.18f, -0.34f, AnimMode.WING_RIGHT),
                    part(Material.RED_NETHER_BRICKS, 0.0, 2.08, -0.22, 0.24f, 0.32f, 0.56f, 0f, AnimMode.STATIC),
                    part(Material.MAGMA_BLOCK, 0.0, 1.48, -0.46, 0.34f, 0.44f, 0.30f, 0f, AnimMode.FLOAT_BOB)
            ));
            case "zoan_tori_falcon" -> new FormVisualDef("✦ CHIM ƯNG CHIẾN ✦", NamedTextColor.YELLOW, List.of(
                    part(Material.BROWN_TERRACOTTA, -0.62, 1.44, -0.36, 0.58f, 0.40f, 0.18f, 0.20f, AnimMode.WING_LEFT),
                    part(Material.WHITE_CONCRETE, -1.16, 1.66, -0.50, 0.62f, 0.38f, 0.18f, 0.28f, AnimMode.WING_LEFT),
                    part(Material.BROWN_TERRACOTTA, -1.66, 1.82, -0.64, 0.50f, 0.28f, 0.16f, 0.34f, AnimMode.WING_LEFT),
                    part(Material.BROWN_TERRACOTTA, 0.62, 1.44, -0.36, 0.58f, 0.40f, 0.18f, -0.20f, AnimMode.WING_RIGHT),
                    part(Material.WHITE_CONCRETE, 1.16, 1.66, -0.50, 0.62f, 0.38f, 0.18f, -0.28f, AnimMode.WING_RIGHT),
                    part(Material.BROWN_TERRACOTTA, 1.66, 1.82, -0.64, 0.50f, 0.28f, 0.16f, -0.34f, AnimMode.WING_RIGHT)
            ));
            case "zoan_zou_mammoth" -> new FormVisualDef("✦ VOI MA MÚT CỔ ĐẠI ✦", NamedTextColor.GOLD, List.of(
                    // Cặp ngà voi trắng cong vươn hai bên (tránh chính giữa mặt để không che tầm nhìn) + bướu lông nâu
                    part(Material.BONE_BLOCK, -0.56, 1.18, 0.52, 0.24f, 0.24f, 0.52f, 0.18f, AnimMode.STATIC),
                    part(Material.QUARTZ_BLOCK, -0.68, 1.38, 0.96, 0.20f, 0.36f, 0.38f, 0.28f, AnimMode.STATIC),
                    part(Material.BONE_BLOCK, 0.56, 1.18, 0.52, 0.24f, 0.24f, 0.52f, -0.18f, AnimMode.STATIC),
                    part(Material.QUARTZ_BLOCK, 0.68, 1.38, 0.96, 0.20f, 0.36f, 0.38f, -0.28f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, -0.64, 1.44, -0.24, 0.50f, 0.56f, 0.52f, 0f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, 0.64, 1.44, -0.24, 0.50f, 0.56f, 0.52f, 0f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, 0.0, 1.62, -0.44, 0.72f, 0.62f, 0.44f, 0f, AnimMode.STATIC)
            ));
            case "zoan_inu_okuchi" -> new FormVisualDef("✦ THẦN SÓI OKUCHI NO MAKAMI ✦", NamedTextColor.AQUA, List.of(
                    part(Material.SNOW_BLOCK, -0.26, 2.06, -0.02, 0.18f, 0.36f, 0.18f, 0.15f, AnimMode.STATIC),
                    part(Material.SNOW_BLOCK, 0.26, 2.06, -0.02, 0.18f, 0.36f, 0.18f, -0.15f, AnimMode.STATIC),
                    part(Material.PACKED_ICE, -0.82, 1.72, -0.36, 0.30f, 0.26f, 0.28f, 0.25f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_CONCRETE, -0.40, 2.02, -0.46, 0.32f, 0.26f, 0.28f, 0.12f, AnimMode.FLOAT_BOB),
                    part(Material.PACKED_ICE, 0.0, 2.12, -0.50, 0.36f, 0.26f, 0.28f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_CONCRETE, 0.40, 2.02, -0.46, 0.32f, 0.26f, 0.28f, -0.12f, AnimMode.FLOAT_BOB),
                    part(Material.PACKED_ICE, 0.82, 1.72, -0.36, 0.30f, 0.26f, 0.28f, -0.25f, AnimMode.FLOAT_BOB),
                    part(Material.SNOW_BLOCK, 0.0, 0.76, -0.78, 0.30f, 0.30f, 0.62f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "zoan_neko_leopard" -> new FormVisualDef("✦ BÁO ĐỐM BÁN THÚ ✦", NamedTextColor.GOLD, List.of(
                    part(Material.GOLD_BLOCK, -0.26, 2.04, -0.02, 0.18f, 0.30f, 0.18f, 0.18f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, 0.26, 2.04, -0.02, 0.18f, 0.30f, 0.18f, -0.18f, AnimMode.STATIC),
                    part(Material.YELLOW_TERRACOTTA, 0.0, 0.78, -0.56, 0.24f, 0.24f, 0.46f, 0f, AnimMode.TAIL_SWAY),
                    part(Material.BLACK_CONCRETE, 0.0, 0.84, -0.98, 0.22f, 0.22f, 0.44f, 0f, AnimMode.TAIL_SWAY),
                    part(Material.YELLOW_TERRACOTTA, 0.0, 0.94, -1.36, 0.20f, 0.20f, 0.38f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "zoan_inu_wolf" -> new FormVisualDef("✦ BÁN SÓI SĂN MỒI ✦", NamedTextColor.GRAY, List.of(
                    part(Material.GRAY_CONCRETE, -0.26, 2.06, -0.02, 0.18f, 0.34f, 0.18f, 0.15f, AnimMode.STATIC),
                    part(Material.GRAY_CONCRETE, 0.26, 2.06, -0.02, 0.18f, 0.34f, 0.18f, -0.15f, AnimMode.STATIC),
                    part(Material.LIGHT_GRAY_CONCRETE, 0.0, 0.78, -0.56, 0.28f, 0.28f, 0.48f, 0f, AnimMode.TAIL_SWAY),
                    part(Material.GRAY_CONCRETE, 0.0, 0.86, -1.00, 0.26f, 0.26f, 0.48f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "zoan_ushi_giraffe" -> new FormVisualDef("✦ HƯƠU CAO CỔ BÁN THÚ ✦", NamedTextColor.YELLOW, List.of(
                    part(Material.YELLOW_TERRACOTTA, -0.20, 2.08, -0.02, 0.14f, 0.38f, 0.14f, 0.12f, AnimMode.STATIC),
                    part(Material.YELLOW_TERRACOTTA, 0.20, 2.08, -0.02, 0.14f, 0.38f, 0.14f, -0.12f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, -0.22, 2.30, -0.02, 0.18f, 0.16f, 0.18f, 0f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, 0.22, 2.30, -0.02, 0.18f, 0.16f, 0.18f, 0f, AnimMode.STATIC),
                    part(Material.YELLOW_TERRACOTTA, 0.0, 1.50, -0.40, 0.32f, 0.62f, 0.28f, 0f, AnimMode.STATIC)
            ));
            case "neko_awakened", "giraffe_awakened" -> new FormVisualDef("✦ THỨC TỈNH ZOAN HẮC MÂY ✦", NamedTextColor.DARK_RED, List.of(
                    part(Material.OBSIDIAN, -0.96, 1.48, -0.26, 0.30f, 0.28f, 0.30f, 0.20f, AnimMode.FLOAT_BOB),
                    part(Material.BLACK_CONCRETE, -0.68, 1.86, -0.38, 0.34f, 0.30f, 0.32f, 0.30f, AnimMode.FLOAT_BOB),
                    part(Material.RED_NETHER_BRICKS, -0.34, 2.10, -0.48, 0.34f, 0.28f, 0.30f, 0.15f, AnimMode.FLOAT_BOB),
                    part(Material.OBSIDIAN, 0.0, 2.18, -0.52, 0.38f, 0.28f, 0.30f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.RED_NETHER_BRICKS, 0.34, 2.10, -0.48, 0.34f, 0.28f, 0.30f, -0.15f, AnimMode.FLOAT_BOB),
                    part(Material.BLACK_CONCRETE, 0.68, 1.86, -0.38, 0.34f, 0.30f, 0.32f, -0.30f, AnimMode.FLOAT_BOB),
                    part(Material.OBSIDIAN, 0.96, 1.48, -0.26, 0.30f, 0.28f, 0.30f, -0.20f, AnimMode.FLOAT_BOB)
            ));

            // ======================== HÌNH THÁI ĐẶC BIỆT LOGIA / PARAMECIA ========================
            case "goro_amaru" -> new FormVisualDef("⚡ LÔI THẦN AMARU ⚡", NamedTextColor.AQUA, List.of(
                    // Vòng 6 trống sấm Tomoe xoay sau lưng
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.65, -0.54, 0.30f, 0.0),
                    haloPart(Material.SEA_LANTERN, 1.05, 1.65, -0.54, 0.28f, Math.PI / 3.0),
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.65, -0.54, 0.30f, 2.0 * Math.PI / 3.0),
                    haloPart(Material.SEA_LANTERN, 1.05, 1.65, -0.54, 0.28f, Math.PI),
                    haloPart(Material.GOLD_BLOCK, 1.05, 1.65, -0.54, 0.30f, 4.0 * Math.PI / 3.0),
                    haloPart(Material.SEA_LANTERN, 1.05, 1.65, -0.54, 0.28f, 5.0 * Math.PI / 3.0),
                    part(Material.DIAMOND_BLOCK, -0.60, 1.42, -0.18, 0.38f, 0.42f, 0.38f, 0f, AnimMode.STATIC),
                    part(Material.DIAMOND_BLOCK, 0.60, 1.42, -0.18, 0.38f, 0.42f, 0.38f, 0f, AnimMode.STATIC)
            ));
            case "doku_demon" -> new FormVisualDef("☠ QUỶ ĐỘC VENOM DEMON ☠", NamedTextColor.DARK_PURPLE, List.of(
                    part(Material.RED_NETHER_BRICKS, -0.34, 2.08, -0.04, 0.22f, 0.50f, 0.22f, 0.34f, AnimMode.STATIC),
                    part(Material.RED_NETHER_BRICKS, 0.34, 2.08, -0.04, 0.22f, 0.50f, 0.22f, -0.34f, AnimMode.STATIC),
                    part(Material.PURPLE_CONCRETE, 0.0, 1.56, -0.44, 0.68f, 0.72f, 0.34f, 0f, AnimMode.STATIC),
                    orbitPart(Material.AMETHYST_BLOCK, 1.05, 1.25, 0.32f, 0.32f, 0.32f, 0.0),
                    orbitPart(Material.PURPLE_STAINED_GLASS, 1.05, 1.25, 0.34f, 0.34f, 0.34f, Math.PI)
            ));
            case "yuki_monster" -> new FormVisualDef("❄ QUÁI VẬT TUYẾT ❄", NamedTextColor.AQUA, List.of(
                    part(Material.BLUE_ICE, 0.0, 2.08, -0.06, 0.48f, 0.32f, 0.48f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.PACKED_ICE, -0.58, 1.48, -0.22, 0.40f, 0.46f, 0.40f, 0.15f, AnimMode.STATIC),
                    part(Material.PACKED_ICE, 0.58, 1.48, -0.22, 0.40f, 0.46f, 0.40f, -0.15f, AnimMode.STATIC),
                    orbitPart(Material.SNOW_BLOCK, 1.02, 1.30, 0.28f, 0.28f, 0.28f, 0.0),
                    orbitPart(Material.BLUE_ICE, 1.02, 1.30, 0.28f, 0.28f, 0.28f, Math.PI)
            ));
            case "gasu_shinokuni" -> new FormVisualDef("☣ SHINOKUNI KHÍ ĐỘC ☣", NamedTextColor.LIGHT_PURPLE, List.of(
                    part(Material.PURPLE_STAINED_GLASS, 0.0, 2.10, -0.06, 0.52f, 0.34f, 0.52f, 0f, AnimMode.FLOAT_BOB),
                    orbitPart(Material.PURPLE_STAINED_GLASS, 1.05, 1.35, 0.34f, 0.34f, 0.34f, 0.0),
                    orbitPart(Material.AMETHYST_BLOCK, 1.05, 1.35, 0.30f, 0.30f, 0.30f, 2.09),
                    orbitPart(Material.PURPLE_STAINED_GLASS, 1.05, 1.35, 0.34f, 0.34f, 0.34f, 4.18)
            ));
            case "pika_lightform" -> new FormVisualDef("✦ HÓA QUANG ÁNH SÁNG ✦", NamedTextColor.YELLOW, List.of(
                    part(Material.GLOWSTONE, -0.68, 1.48, -0.36, 0.56f, 0.38f, 0.16f, 0.22f, AnimMode.WING_LEFT),
                    part(Material.YELLOW_STAINED_GLASS, -1.24, 1.72, -0.48, 0.62f, 0.34f, 0.16f, 0.32f, AnimMode.WING_LEFT),
                    part(Material.GLOWSTONE, 0.68, 1.48, -0.36, 0.56f, 0.38f, 0.16f, -0.22f, AnimMode.WING_RIGHT),
                    part(Material.YELLOW_STAINED_GLASS, 1.24, 1.72, -0.48, 0.62f, 0.34f, 0.16f, -0.32f, AnimMode.WING_RIGHT)
            ));

            // ======================== THỨC TỈNH CHỦNG TỘC ========================
            case "race_sulong" -> new FormVisualDef("☾ SULONG NGUYỆT SƯ ☾", NamedTextColor.WHITE, List.of(
                    part(Material.WHITE_WOOL, 0.0, 2.08, -0.06, 0.54f, 0.32f, 0.54f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.SEA_LANTERN, -0.36, 1.98, -0.22, 0.26f, 0.36f, 0.26f, 0.2f, AnimMode.FLOAT_BOB),
                    part(Material.SEA_LANTERN, 0.36, 1.98, -0.22, 0.26f, 0.36f, 0.26f, -0.2f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_WOOL, 0.0, 0.80, -0.78, 0.34f, 0.34f, 0.68f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "race_flame_awakening" -> new FormVisualDef("🔥 THỨC TỈNH LUNARIAN 🔥", NamedTextColor.RED, List.of(
                    part(Material.BLACK_CONCRETE, -0.72, 1.50, -0.38, 0.64f, 0.46f, 0.18f, 0.22f, AnimMode.WING_LEFT),
                    part(Material.OBSIDIAN, -1.34, 1.76, -0.54, 0.70f, 0.44f, 0.18f, 0.30f, AnimMode.WING_LEFT),
                    part(Material.BLACK_CONCRETE, 0.72, 1.50, -0.38, 0.64f, 0.46f, 0.18f, -0.22f, AnimMode.WING_RIGHT),
                    part(Material.OBSIDIAN, 1.34, 1.76, -0.54, 0.70f, 0.44f, 0.18f, -0.30f, AnimMode.WING_RIGHT),
                    part(Material.MAGMA_BLOCK, 0.0, 1.50, -0.44, 0.42f, 0.62f, 0.34f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.ORANGE_STAINED_GLASS, 0.0, 1.96, -0.44, 0.34f, 0.46f, 0.28f, 0f, AnimMode.FLOAT_BOB)
            ));
            case "race_titan" -> new FormVisualDef("⚔ CHIẾN THẦN TITAN ⚔", NamedTextColor.GOLD, List.of(
                    part(Material.GOLD_BLOCK, 0.0, 2.08, -0.02, 0.56f, 0.24f, 0.56f, 0f, AnimMode.STATIC),
                    part(Material.RAW_GOLD_BLOCK, -0.68, 1.48, -0.14, 0.48f, 0.48f, 0.48f, 0f, AnimMode.STATIC),
                    part(Material.RAW_GOLD_BLOCK, 0.68, 1.48, -0.14, 0.48f, 0.48f, 0.48f, 0f, AnimMode.STATIC)
            ));
            case "race_oni_demon" -> new FormVisualDef("👹 QUỶ THẦN ONI 👹", NamedTextColor.DARK_RED, List.of(
                    part(Material.RED_NETHER_BRICKS, -0.32, 2.08, -0.02, 0.22f, 0.56f, 0.22f, 0.35f, AnimMode.STATIC),
                    part(Material.RED_NETHER_BRICKS, 0.32, 2.08, -0.02, 0.22f, 0.56f, 0.22f, -0.35f, AnimMode.STATIC),
                    orbitPart(Material.RED_CONCRETE, 1.05, 1.25, 0.30f, 0.30f, 0.30f, 0.0),
                    orbitPart(Material.NETHERRACK, 1.05, 1.25, 0.30f, 0.30f, 0.30f, Math.PI)
            ));

            // ======================== CÁC HÌNH THÁI MỚI (109 TRÁI MỞ RỘNG) ========================
            case "mori_forest_god" -> new FormVisualDef("🌿 THẦN RỪNG MORI MORI 🌿", NamedTextColor.GREEN, List.of(
                    part(Material.OAK_LEAVES, 0.0, 2.16, -0.08, 0.68f, 0.42f, 0.68f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.MOSS_BLOCK, -0.68, 1.52, -0.20, 0.50f, 0.54f, 0.46f, 0.12f, AnimMode.STATIC),
                    part(Material.MOSS_BLOCK, 0.68, 1.52, -0.20, 0.50f, 0.54f, 0.46f, -0.12f, AnimMode.STATIC),
                    orbitPart(Material.EMERALD_BLOCK, 1.12, 1.32, 0.28f, 0.28f, 0.28f, 0.0),
                    orbitPart(Material.OAK_LEAVES, 1.12, 1.32, 0.34f, 0.34f, 0.34f, Math.PI)
            ));
            case "hito_monster_point" -> new FormVisualDef("🦌 MONSTER POINT KHỔNG LỒ 🦌", NamedTextColor.GOLD, List.of(
                    part(Material.BROWN_CONCRETE, -0.38, 2.16, -0.02, 0.22f, 0.62f, 0.22f, 0.38f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, 0.38, 2.16, -0.02, 0.22f, 0.62f, 0.22f, -0.38f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, -0.68, 1.48, -0.20, 0.52f, 0.56f, 0.50f, 0f, AnimMode.STATIC),
                    part(Material.BROWN_CONCRETE, 0.68, 1.48, -0.20, 0.52f, 0.56f, 0.50f, 0f, AnimMode.STATIC)
            ));
            case "zoan_inu_kyubi" -> new FormVisualDef("🦊 CỬU VĨ HỒ THẦN THOẠI 🦊", NamedTextColor.GOLD, List.of(
                    part(Material.ORANGE_CONCRETE, -0.26, 2.06, -0.02, 0.20f, 0.38f, 0.20f, 0.18f, AnimMode.STATIC),
                    part(Material.ORANGE_CONCRETE, 0.26, 2.06, -0.02, 0.20f, 0.38f, 0.20f, -0.18f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, -0.56, 0.92, -0.82, 0.26f, 0.26f, 0.72f, 0.35f, AnimMode.TAIL_SWAY),
                    part(Material.ORANGE_CONCRETE, 0.0, 0.98, -0.92, 0.28f, 0.28f, 0.78f, 0f, AnimMode.TAIL_SWAY),
                    part(Material.GOLD_BLOCK, 0.56, 0.92, -0.82, 0.26f, 0.26f, 0.72f, -0.35f, AnimMode.TAIL_SWAY),
                    orbitPart(Material.GLOWSTONE, 1.05, 1.38, 0.24f, 0.24f, 0.24f, 0.0)
            ));
            case "zoan_hebi_orochi" -> new FormVisualDef("🐍 BÁT KỲ ĐẠI XÀ OROCHI 🐍", NamedTextColor.DARK_PURPLE, List.of(
                    part(Material.EMERALD_BLOCK, -0.66, 1.78, -0.32, 0.30f, 0.52f, 0.34f, 0.25f, AnimMode.FLOAT_BOB),
                    part(Material.EMERALD_BLOCK, 0.0, 2.02, -0.44, 0.34f, 0.56f, 0.36f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.EMERALD_BLOCK, 0.66, 1.78, -0.32, 0.30f, 0.52f, 0.34f, -0.25f, AnimMode.FLOAT_BOB),
                    part(Material.PURPLE_CONCRETE, 0.0, 0.78, -0.88, 0.34f, 0.34f, 0.76f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "zoan_hito_onyudo" -> new FormVisualDef("⛩ ĐẠI SƯ ONYUDO THẦN THOẠI ⛩", NamedTextColor.GOLD, List.of(
                    haloPart(Material.GOLD_BLOCK, 1.00, 1.72, -0.52, 0.26f, 0.0),
                    haloPart(Material.QUARTZ_BLOCK, 1.00, 1.72, -0.52, 0.24f, Math.PI * 0.5),
                    haloPart(Material.GOLD_BLOCK, 1.00, 1.72, -0.52, 0.26f, Math.PI),
                    haloPart(Material.QUARTZ_BLOCK, 1.00, 1.72, -0.52, 0.24f, Math.PI * 1.5),
                    part(Material.RED_CONCRETE, -0.58, 1.44, -0.18, 0.42f, 0.44f, 0.42f, 0f, AnimMode.STATIC),
                    part(Material.RED_CONCRETE, 0.58, 1.44, -0.18, 0.42f, 0.44f, 0.42f, 0f, AnimMode.STATIC)
            ));
            case "zoan_uma_pegasus" -> new FormVisualDef("🪽 THIÊN MÃ PEGASUS 🪽", NamedTextColor.WHITE, List.of(
                    part(Material.WHITE_CONCRETE, -0.68, 1.48, -0.38, 0.62f, 0.42f, 0.18f, 0.22f, AnimMode.WING_LEFT),
                    part(Material.QUARTZ_BLOCK, -1.28, 1.72, -0.52, 0.68f, 0.40f, 0.18f, 0.30f, AnimMode.WING_LEFT),
                    part(Material.WHITE_CONCRETE, 0.68, 1.48, -0.38, 0.62f, 0.42f, 0.18f, -0.22f, AnimMode.WING_RIGHT),
                    part(Material.QUARTZ_BLOCK, 1.28, 1.72, -0.52, 0.68f, 0.40f, 0.18f, -0.30f, AnimMode.WING_RIGHT),
                    part(Material.WHITE_WOOL, 0.0, 0.80, -0.74, 0.28f, 0.28f, 0.58f, 0f, AnimMode.TAIL_SWAY)
            ));
            case "zoan_vegapunk_seiryu", "zoan_pink_seiryu" -> new FormVisualDef("🐉 THANH LONG HỒNG MOMONOSUKE 🐉", NamedTextColor.LIGHT_PURPLE, List.of(
                    part(Material.QUARTZ_BLOCK, -0.32, 2.08, -0.02, 0.20f, 0.46f, 0.20f, 0.35f, AnimMode.STATIC),
                    part(Material.QUARTZ_BLOCK, 0.32, 2.08, -0.02, 0.20f, 0.46f, 0.20f, -0.35f, AnimMode.STATIC),
                    part(Material.PINK_CONCRETE, 0.0, 1.56, -0.46, 0.42f, 0.54f, 0.34f, 0f, AnimMode.STATIC),
                    part(Material.PINK_CONCRETE, 0.0, 0.72, -0.92, 0.30f, 0.30f, 0.68f, 0f, AnimMode.TAIL_SWAY),
                    orbitPart(Material.ORANGE_STAINED_GLASS, 1.12, 1.24, 0.34f, 0.28f, 0.34f, 0.0),
                    orbitPart(Material.GLOWSTONE, 1.12, 1.24, 0.30f, 0.28f, 0.30f, Math.PI)
            ));
            case "goru_tesoro_giant" -> new FormVisualDef("👑 HOÀNG KIM CỰ NHÂN TESORO 👑", NamedTextColor.GOLD, List.of(
                    part(Material.GOLD_BLOCK, -0.68, 1.48, -0.18, 0.54f, 0.58f, 0.52f, 0f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, 0.68, 1.48, -0.18, 0.54f, 0.58f, 0.52f, 0f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, 0.0, 2.12, -0.06, 0.56f, 0.28f, 0.56f, 0f, AnimMode.FLOAT_BOB),
                    orbitPart(Material.GLOWSTONE, 1.18, 1.32, 0.30f, 0.30f, 0.30f, 0.0),
                    orbitPart(Material.GOLD_BLOCK, 1.18, 1.32, 0.30f, 0.30f, 0.30f, Math.PI)
            ));
            case "gasha_colossus" -> new FormVisualDef("⚙ ĐẠI CHIẾN GIÁP BULLET ⚙", NamedTextColor.GRAY, List.of(
                    part(Material.IRON_BLOCK, -0.74, 1.50, -0.20, 0.58f, 0.62f, 0.54f, 0f, AnimMode.STATIC),
                    part(Material.IRON_BLOCK, 0.74, 1.50, -0.20, 0.58f, 0.62f, 0.54f, 0f, AnimMode.STATIC),
                    part(Material.DEEPSLATE, 0.0, 1.62, -0.46, 0.80f, 0.72f, 0.40f, 0f, AnimMode.STATIC),
                    orbitPart(Material.IRON_BLOCK, 1.24, 1.30, 0.34f, 0.34f, 0.34f, 0.0),
                    orbitPart(Material.RED_CONCRETE, 1.24, 1.30, 0.30f, 0.30f, 0.30f, Math.PI)
            ));
            case "hana_demonio" -> new FormVisualDef("😈 DEMONIO FLEUR 😈", NamedTextColor.DARK_RED, List.of(
                    part(Material.RED_NETHER_BRICKS, -0.34, 2.08, -0.02, 0.22f, 0.52f, 0.22f, 0.32f, AnimMode.STATIC),
                    part(Material.RED_NETHER_BRICKS, 0.34, 2.08, -0.02, 0.22f, 0.52f, 0.22f, -0.32f, AnimMode.STATIC),
                    part(Material.RED_CONCRETE, -0.76, 1.52, -0.38, 0.64f, 0.46f, 0.20f, 0.24f, AnimMode.WING_LEFT),
                    part(Material.RED_CONCRETE, 0.76, 1.52, -0.38, 0.64f, 0.46f, 0.20f, -0.24f, AnimMode.WING_RIGHT)
            ));
            case "ishi_golem", "shima_island_giant", "deka_colossus" -> new FormVisualDef("🗿 CỰ NHÂN ĐẠI THẠCH 🗿", NamedTextColor.GRAY, List.of(
                    part(Material.STONE, -0.74, 1.52, -0.22, 0.58f, 0.64f, 0.54f, 0f, AnimMode.STATIC),
                    part(Material.STONE, 0.74, 1.52, -0.22, 0.58f, 0.64f, 0.54f, 0f, AnimMode.STATIC),
                    part(Material.DEEPSLATE, 0.0, 1.68, -0.46, 0.84f, 0.72f, 0.44f, 0f, AnimMode.STATIC)
            ));
            case "kage_asgard" -> new FormVisualDef("👁 SHADOW'S ASGARD 👁", NamedTextColor.DARK_PURPLE, List.of(
                    part(Material.OBSIDIAN, -0.68, 1.48, -0.22, 0.52f, 0.58f, 0.50f, 0f, AnimMode.STATIC),
                    part(Material.OBSIDIAN, 0.68, 1.48, -0.22, 0.52f, 0.58f, 0.50f, 0f, AnimMode.STATIC),
                    orbitPart(Material.PURPLE_CONCRETE, 1.18, 1.35, 0.32f, 0.32f, 0.32f, 0.0),
                    orbitPart(Material.OBSIDIAN, 1.18, 1.35, 0.34f, 0.34f, 0.34f, Math.PI)
            ));
            case "soru_homies" -> new FormVisualDef("☀ LINH HỒN ĐẠI ĐẾ HOMIES ☀", NamedTextColor.LIGHT_PURPLE, List.of(
                    orbitPart(Material.MAGMA_BLOCK, 1.12, 1.62, 0.38f, 0.38f, 0.38f, 0.0),
                    orbitPart(Material.SEA_LANTERN, 1.12, 1.62, 0.38f, 0.38f, 0.38f, Math.PI),
                    part(Material.PINK_CONCRETE, 0.0, 2.10, -0.06, 0.54f, 0.30f, 0.54f, 0f, AnimMode.FLOAT_BOB)
            ));
            case "shiro_big_father" -> new FormVisualDef("🏰 PHÁO ĐÀI BIG FATHER 🏰", NamedTextColor.GOLD, List.of(
                    part(Material.STONE, -0.78, 1.50, -0.22, 0.58f, 0.68f, 0.58f, 0f, AnimMode.STATIC),
                    part(Material.STONE, 0.78, 1.50, -0.22, 0.58f, 0.68f, 0.58f, 0f, AnimMode.STATIC),
                    part(Material.BLACKSTONE, 0.0, 1.62, -0.48, 0.86f, 0.78f, 0.46f, 0f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, 0.0, 2.18, -0.20, 0.52f, 0.32f, 0.52f, 0f, AnimMode.STATIC)
            ));
            case "bisu_soldier_armor", "doru_champion" -> new FormVisualDef("🛡 ĐẠI GIÁP CHIẾN BINH 🛡", NamedTextColor.YELLOW, List.of(
                    part(Material.QUARTZ_BLOCK, -0.62, 1.46, -0.18, 0.48f, 0.52f, 0.46f, 0f, AnimMode.STATIC),
                    part(Material.QUARTZ_BLOCK, 0.62, 1.46, -0.18, 0.48f, 0.52f, 0.46f, 0f, AnimMode.STATIC),
                    part(Material.GOLD_BLOCK, 0.0, 1.48, -0.40, 0.68f, 0.62f, 0.32f, 0f, AnimMode.STATIC)
            ));
            case "hoya_majin" -> new FormVisualDef("🧞 MA THẦN ĐÈN HOYA 🧞", NamedTextColor.AQUA, List.of(
                    haloPart(Material.CYAN_CONCRETE, 1.00, 1.72, -0.50, 0.28f, 0.0),
                    haloPart(Material.GOLD_BLOCK, 1.00, 1.72, -0.50, 0.26f, Math.PI * 0.5),
                    haloPart(Material.CYAN_CONCRETE, 1.00, 1.72, -0.50, 0.28f, Math.PI),
                    haloPart(Material.GOLD_BLOCK, 1.00, 1.72, -0.50, 0.26f, Math.PI * 1.5)
            ));
            case "wara_straw_man" -> new FormVisualDef("🌾 BÙ NHÌN TỬ THẦN 🌾", NamedTextColor.YELLOW, List.of(
                    part(Material.HAY_BLOCK, -0.64, 1.52, -0.22, 0.48f, 0.56f, 0.46f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.HAY_BLOCK, 0.64, 1.52, -0.22, 0.48f, 0.56f, 0.46f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.HAY_BLOCK, 0.0, 2.12, -0.10, 0.56f, 0.38f, 0.56f, 0f, AnimMode.FLOAT_BOB)
            ));
            case "toshi_nika_future" -> new FormVisualDef("☀ TƯƠNG LAI TỰ DO NIKA ☀", NamedTextColor.WHITE, List.of(
                    part(Material.WHITE_WOOL, 0.0, 2.08, -0.04, 0.56f, 0.28f, 0.56f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.PINK_CONCRETE, -0.78, 1.76, -0.36, 0.32f, 0.28f, 0.32f, 0.25f, AnimMode.FLOAT_BOB),
                    part(Material.WHITE_CONCRETE, 0.0, 2.12, -0.48, 0.40f, 0.28f, 0.32f, 0f, AnimMode.FLOAT_BOB),
                    part(Material.PINK_CONCRETE, 0.78, 1.76, -0.36, 0.32f, 0.28f, 0.32f, -0.25f, AnimMode.FLOAT_BOB)
            ));
            default -> {
                if (formKey == null || formKey.isEmpty()) {
                    yield null;
                }
                if (formKey.startsWith("zoan_")) {
                    String label = formKey.substring(5).replace('_', ' ').toUpperCase();
                    yield new FormVisualDef("✦ ZOAN BÁN THÚ: " + label + " ✦", NamedTextColor.GOLD, List.of(
                            part(Material.BONE_BLOCK, -0.28, 2.06, -0.02, 0.18f, 0.36f, 0.18f, 0.22f, AnimMode.STATIC),
                            part(Material.BONE_BLOCK, 0.28, 2.06, -0.02, 0.18f, 0.36f, 0.18f, -0.22f, AnimMode.STATIC),
                            part(Material.BROWN_CONCRETE, 0.0, 0.80, -0.72, 0.26f, 0.26f, 0.58f, 0f, AnimMode.TAIL_SWAY),
                            orbitPart(Material.GOLD_BLOCK, 1.02, 1.28, 0.24f, 0.24f, 0.24f, 0.0)
                    ));
                }
                String label = formKey.replace('_', ' ').toUpperCase();
                yield new FormVisualDef("★ HÌNH THÁI: " + label + " ★", NamedTextColor.LIGHT_PURPLE, List.of(
                        haloPart(Material.AMETHYST_BLOCK, 0.96, 1.68, -0.48, 0.24f, 0.0),
                        haloPart(Material.SEA_LANTERN, 0.96, 1.68, -0.48, 0.22f, Math.PI * 0.5),
                        haloPart(Material.AMETHYST_BLOCK, 0.96, 1.68, -0.48, 0.24f, Math.PI),
                        haloPart(Material.SEA_LANTERN, 0.96, 1.68, -0.48, 0.22f, Math.PI * 1.5),
                        part(Material.AMETHYST_BLOCK, -0.54, 1.44, -0.18, 0.34f, 0.38f, 0.34f, 0f, AnimMode.FLOAT_BOB),
                        part(Material.AMETHYST_BLOCK, 0.54, 1.44, -0.18, 0.34f, 0.38f, 0.34f, 0f, AnimMode.FLOAT_BOB)
                ));
            }
        };
    }

    private static PartSpec part(Material mat, double right, double up, double forward,
                                 float sx, float sy, float sz, float tiltZ, AnimMode anim) {
        return new PartSpec(mat, right, up, forward, sx, sy, sz, tiltZ, anim, 0.0);
    }

    private static PartSpec orbitPart(Material mat, double radius, double up,
                                      float sx, float sy, float sz, double phase) {
        return new PartSpec(mat, radius, up, 0.0, sx, sy, sz, 0f, AnimMode.ORBIT, phase);
    }

    private static PartSpec haloPart(Material mat, double radius, double up, double backForward,
                                     float size, double phase) {
        return new PartSpec(mat, radius, up, backForward, size, size, size * 0.7f, 0f, AnimMode.HALO_RING, phase);
    }

    private enum AnimMode {
        STATIC, WING_LEFT, WING_RIGHT, FLOAT_BOB, TAIL_SWAY, ORBIT, HALO_RING
    }

    private record PartSpec(Material material, double right, double up, double forward,
                            float sx, float sy, float sz, float tiltZ, AnimMode anim, double phase) {
    }

    private record FormVisualDef(String bannerText, NamedTextColor glowColor, List<PartSpec> parts) {
    }

    private static final class TransformRig {
        final String formKey;
        final List<BlockDisplay> parts;
        final TextDisplay banner;

        TransformRig(String formKey, List<BlockDisplay> parts, TextDisplay banner) {
            this.formKey = formKey;
            this.parts = parts;
            this.banner = banner;
        }

        boolean isValidInWorld(World world) {
            if (banner == null || !banner.isValid() || !banner.getWorld().equals(world)) {
                return false;
            }
            for (BlockDisplay bd : parts) {
                if (bd == null || !bd.isValid() || !bd.getWorld().equals(world)) {
                    return false;
                }
            }
            return true;
        }

        void removeAll() {
            for (BlockDisplay bd : parts) {
                if (bd != null && !bd.isDead()) {
                    bd.remove();
                }
            }
            if (banner != null && !banner.isDead()) {
                banner.remove();
            }
        }
    }

    // =========================================================================
    // 1. HAKI VISUALS (KHÁC BIỆT RÕ RỆT VỚI NGƯỜI THƯỜNG)
    // =========================================================================
    private void renderArmamentHaki(World world, Location base, Vector forward, Vector right, int level) {
        Particle.DustOptions pitchBlack = new Particle.DustOptions(Color.fromRGB(16, 12, 22), 1.35f);
        Particle.DustOptions crimson = new Particle.DustOptions(Color.fromRGB(175, 16, 38), 1.15f);

        for (int side : new int[]{-1, 1}) {
            for (double y = 0.72; y <= 1.32; y += 0.22) {
                Location armPt = base.clone()
                        .add(right.clone().multiply(side * 0.44))
                        .add(forward.clone().multiply(0.14))
                        .add(0, y, 0);
                dust(world, armPt, pitchBlack, 2, 0.05);
                if (y <= 0.95) {
                    dust(world, armPt, crimson, 1, 0.06);
                }
            }
        }

        double angle = frame * 0.30;
        for (int i = 0; i < 3; i++) {
            double a = angle + (i * Math.PI * 2.0 / 3.0);
            double h = 0.25 + ((frame * 0.08 + i * 0.55) % 1.45);
            Location pt = base.clone().add(Math.cos(a) * 0.58, h, Math.sin(a) * 0.58);
            dust(world, pt, i == 0 ? crimson : pitchBlack, 1, 0.03);
        }

        if (level >= 5 && frame % 4 == 0) {
            Location fist = base.clone().add(right.clone().multiply(0.45)).add(forward.clone().multiply(0.35)).add(0, 1.0, 0);
            world.spawnParticle(Particle.SQUID_INK, fist, 1, 0.08, 0.08, 0.08, 0.01, null, true);
            dust(world, fist, new Particle.DustOptions(Color.fromRGB(230, 28, 52), 1.25f), 2, 0.08);
        }
    }

    private void renderObservationHaki(World world, Location base, Vector forward, Vector right) {
        Particle.DustOptions cyan = new Particle.DustOptions(Color.fromRGB(45, 225, 255), 0.95f);
        Location brow = base.clone().add(0, 1.62, 0).add(forward.clone().multiply(0.32));
        dust(world, brow.clone().add(right.clone().multiply(0.11)), cyan, 1, 0.01);
        dust(world, brow.clone().add(right.clone().multiply(-0.11)), cyan, 1, 0.01);

        double a = frame * 0.24;
        Location halo1 = base.clone().add(Math.cos(a) * 0.65, 1.75, Math.sin(a) * 0.65);
        Location halo2 = base.clone().add(-Math.cos(a) * 0.65, 1.75, -Math.sin(a) * 0.65);
        dust(world, halo1, cyan, 1, 0.02);
        dust(world, halo2, cyan, 1, 0.02);

        if (frame % 10 == 0) {
            for (int i = 0; i < 12; i++) {
                double ra = (2.0 * Math.PI * i) / 12.0;
                dust(world, base.clone().add(Math.cos(ra) * 1.4, 0.12, Math.sin(ra) * 1.4), cyan, 1, 0.02);
            }
        }
    }

    private void renderConquerorHakiAura(World world, Location base) {
        Particle.DustOptions darkRed = new Particle.DustOptions(Color.fromRGB(190, 12, 32), 1.65f);
        Particle.DustOptions blackBolt = new Particle.DustOptions(Color.fromRGB(14, 6, 16), 1.55f);
        for (int b = 0; b < 4; b++) {
            double ang = (frame * 0.22) + (b * Math.PI / 2.0);
            double r = 1.15 + (b % 2) * 0.55;
            for (double y = 0.2; y <= 2.6; y += 0.45) {
                double zig = Math.sin(y * 3.5 + frame + b) * 0.28;
                Location pt = base.clone().add(Math.cos(ang) * r + zig, y, Math.sin(ang) * r - zig);
                dust(world, pt, (b % 2 == 0) ? darkRed : blackBolt, 1, 0.04);
            }
        }
        world.spawnParticle(Particle.SQUID_INK, base.clone().add(0, 1.1, 0), 3, 0.6, 0.7, 0.6, 0.03, null, true);
    }

    // =========================================================================
    // 2. TRÁI BIẾN HÌNH ZOAN & HÀO QUANG LOGIA (KẾT HỢP HẠT VANILLA CROSS-PLAY)
    // =========================================================================
    private void renderZoanTransformation(World world, Location base, Vector forward, Vector right, String fruitId) {
        double flap = Math.sin(frame * 0.30) * 0.45;
        switch (fruitId.toLowerCase()) {
            case "tori_phoenix" -> {
                Particle.DustOptions aquaFlame = new Particle.DustOptions(Color.fromRGB(35, 220, 255), 1.45f);
                Particle.DustOptions goldCore = new Particle.DustOptions(Color.fromRGB(255, 215, 70), 1.15f);
                drawWings(world, base, forward, right, 1.35, 2.2, flap, aquaFlame, Particle.SOUL_FIRE_FLAME);
                drawTail(world, base, forward, 1.7, 0.55, aquaFlame, goldCore);
            }
            case "ryu_pteranodon" -> {
                Particle.DustOptions wingDark = new Particle.DustOptions(Color.fromRGB(48, 22, 32), 1.55f);
                drawWings(world, base, forward, right, 1.45, 2.35, flap, wingDark, Particle.FLAME);
                world.spawnParticle(Particle.FLAME, base.clone().add(forward.clone().multiply(-0.45)).add(0, 1.65, 0), 5, 0.24, 0.28, 0.24, 0.02, null, true);
            }
            case "tori_falcon" -> {
                Particle.DustOptions brown = new Particle.DustOptions(Color.fromRGB(168, 120, 72), 1.3f);
                drawWings(world, base, forward, right, 1.25, 1.9, flap, brown, Particle.CLOUD);
            }
            case "uo_seiryu" -> {
                Particle.DustOptions dragonScale = new Particle.DustOptions(Color.fromRGB(30, 195, 190), 1.55f);
                Particle.DustOptions flameCloud = new Particle.DustOptions(Color.fromRGB(255, 95, 35), 1.45f);
                double a = frame * 0.24;
                for (int i = 0; i < 6; i++) {
                    double t = a + i * 1.05;
                    double y = 0.4 + (i * 0.38);
                    Location pt = base.clone().add(Math.cos(t) * 1.15, y, Math.sin(t) * 1.15);
                    dust(world, pt, (i % 2 == 0) ? dragonScale : flameCloud, 2, 0.08);
                }
                world.spawnParticle(Particle.FLAME, base.clone().add(0, 1.5, 0), 6, 0.65, 0.55, 0.65, 0.02, null, true);
            }
            case "hito_daibutsu" -> {
                Particle.DustOptions gold = new Particle.DustOptions(Color.fromRGB(255, 212, 42), 1.85f);
                dust(world, base.clone().add(0, 1.5, 0), gold, 8, 0.72);
                world.spawnParticle(Particle.END_ROD, base.clone().add(0, 1.8, 0), 4, 0.65, 0.85, 0.65, 0.015, null, true);
            }
            case "zou_mammoth" -> {
                Particle.DustOptions fur = new Particle.DustOptions(Color.fromRGB(115, 76, 48), 1.55f);
                dust(world, base.clone().add(0, 1.4, 0), fur, 5, 0.6);
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 0.20, 0), 5, 0.65, 0.10, 0.65, 0.015, null, true);
            }
            case "inu_okuchi" -> {
                Particle.DustOptions frostBlue = new Particle.DustOptions(Color.fromRGB(145, 230, 255), 1.35f);
                dust(world, base.clone().add(0, 1.5, 0), frostBlue, 4, 0.55);
                world.spawnParticle(Particle.SNOWFLAKE, base.clone().add(0, 1.3, 0), 6, 0.6, 0.65, 0.6, 0.02, null, true);
            }
            case "neko_leopard" -> {
                Particle.DustOptions leoGold = new Particle.DustOptions(Color.fromRGB(238, 178, 52), 1.3f);
                dust(world, base.clone().add(right.clone().multiply(0.45)).add(0, 1.0, 0), leoGold, 3, 0.12);
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 0.2, 0), 3, 0.4, 0.08, 0.4, 0.01, null, true);
            }
            case "inu_wolf" -> {
                Particle.DustOptions wolfGray = new Particle.DustOptions(Color.fromRGB(130, 138, 150), 1.35f);
                dust(world, base.clone().add(0, 1.1, 0), wolfGray, 4, 0.45);
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 0.25, 0), 3, 0.4, 0.08, 0.4, 0.01, null, true);
            }
            case "ushi_giraffe" -> {
                Particle.DustOptions girGold = new Particle.DustOptions(Color.fromRGB(234, 188, 66), 1.35f);
                dust(world, base.clone().add(0, 1.7, 0), girGold, 4, 0.4);
            }
            default -> {
                dust(world, base.clone().add(0, 1.1, 0), new Particle.DustOptions(Color.fromRGB(220, 170, 60), 1.3f), 4, 0.45);
            }
        }
    }

    private void renderLogiaBodyShimmer(World world, Location base, DevilFruit fruit) {
        Particle p = fruit.getLogiaParticle();
        Location center = base.clone().add(0, 1.05, 0);
        if (p == Particle.DUST) {
            Color c = switch (fruit.getId()) {
                case "suna_suna" -> Color.fromRGB(218, 188, 118);
                case "yami_yami" -> Color.fromRGB(36, 12, 54);
                case "moku_moku" -> Color.fromRGB(205, 212, 220);
                default -> Color.fromRGB(225, 235, 255);
            };
            dust(world, center, new Particle.DustOptions(c, 1.15f), 3, 0.42);
        } else {
            world.spawnParticle(p, center, 3, 0.38, 0.55, 0.38, 0.015, null, true);
        }
    }

    private void renderFruitFormVisuals(World world, Location base, Vector forward, Vector right,
                                        PlayerProfile profile, DevilFruit fruit) {
        // 2A. GOMU GOMU NO MI — FULL GEAR 2 / 3 / 4 (BOUNDMAN & SNAKEMAN) / 5 (THẦN MẶT TRỜI NIKA)
        if ("gomu_gomu".equalsIgnoreCase(fruit.getId())) {
            int gear = profile.getActiveGomuGear();
            if (gear == 2) {
                Particle.DustOptions pinkSteam = new Particle.DustOptions(Color.fromRGB(255, 130, 150), 1.35f);
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 1.0, 0), 7, 0.48, 0.6, 0.48, 0.035, null, true);
                dust(world, base.clone().add(0, 1.15, 0), pinkSteam, 5, 0.48);
            } else if (gear == 3) {
                Particle.DustOptions hakiDark = new Particle.DustOptions(Color.fromRGB(22, 16, 26), 1.75f);
                Particle.DustOptions hakiGold = new Particle.DustOptions(Color.fromRGB(220, 48, 56), 1.45f);
                Location giantFist = base.clone().add(right.clone().multiply(0.95)).add(forward.clone().multiply(0.45)).add(0, 1.15, 0);
                dust(world, giantFist, hakiDark, 7, 0.35);
                dust(world, giantFist, hakiGold, 4, 0.28);
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 0.25, 0), 4, 0.55, 0.12, 0.55, 0.02, null, true);
            } else if (gear == 4) {
                boolean snake = profile.isGomuSnakeman();
                Particle.DustOptions hakiBlack = new Particle.DustOptions(Color.fromRGB(18, 10, 22), 1.55f);
                Particle.DustOptions hakiCrimson = new Particle.DustOptions(snake ? Color.fromRGB(165, 36, 195) : Color.fromRGB(215, 24, 48), 1.45f);
                double ang = frame * (snake ? 0.45 : 0.25);
                for (int i = 0; i < 4; i++) {
                    double a = ang + (i * Math.PI / 2.0);
                    Location pt = base.clone().add(Math.cos(a) * 0.85, 0.55 + (i * 0.38), Math.sin(a) * 0.85);
                    dust(world, pt, (i % 2 == 0) ? hakiBlack : hakiCrimson, 2, 0.06);
                }
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 0.35, 0), 6, 0.58, 0.22, 0.58, 0.035, null, true);
            } else if (gear == 5) {
                // Gear 5 (Sun God Nika): Mây trắng thuần khiết + tia sét trắng-vàng + ánh sáng Thần Mặt Trời!
                Particle.DustOptions nikaWhite = new Particle.DustOptions(Color.fromRGB(252, 252, 255), 1.70f);
                world.spawnParticle(Particle.CLOUD, base.clone().add(0, 1.3, 0), 6, 0.65, 0.65, 0.65, 0.025, null, true);
                world.spawnParticle(Particle.ELECTRIC_SPARK, base.clone().add(0, 1.45, 0), 7, 0.65, 0.70, 0.65, 0.07, null, true);
                world.spawnParticle(Particle.END_ROD, base.clone().add(0, 1.55, 0), 4, 0.6, 0.65, 0.6, 0.025, null, true);
                if (frame % 6 == 0) {
                    drawGroundRing(world, base.clone().add(0, 0.2, 0), 1.85, 16, nikaWhite);
                }
            }
        }

        // 2B. CÁC HÌNH THÁI ĐẶC BIỆT CỦA CÁC TRÁI KHÁC
        String form = profile.getActiveFruitForm();
        if (!form.isEmpty()) {
            switch (form) {
                case "goro_amaru" -> {
                    world.spawnParticle(Particle.ELECTRIC_SPARK, base.clone().add(0, 1.5, 0), 10, 0.75, 0.9, 0.75, 0.08, null, true);
                }
                case "pika_lightform" -> {
                    world.spawnParticle(Particle.END_ROD, base.clone().add(0, 1.1, 0), 6, 0.55, 0.65, 0.55, 0.04, null, true);
                }
                case "doku_demon" -> {
                    Particle.DustOptions demonCrimson = new Particle.DustOptions(Color.fromRGB(185, 16, 72), 1.75f);
                    dust(world, base.clone().add(0, 1.4, 0), demonCrimson, 7, 0.65);
                    world.spawnParticle(Particle.WITCH, base.clone().add(0, 1.2, 0), 8, 0.6, 0.75, 0.6, 0.04, null, true);
                }
                case "yuki_monster" -> {
                    world.spawnParticle(Particle.SNOWFLAKE, base.clone().add(0, 1.3, 0), 10, 0.65, 0.75, 0.65, 0.03, null, true);
                }
                case "gasu_shinokuni" -> {
                    world.spawnParticle(Particle.DRAGON_BREATH, base.clone().add(0, 1.0, 0), 7, 0.55, 0.55, 0.55, 0.025, null, true);
                }
                case "neko_awakened", "giraffe_awakened" -> {
                    world.spawnParticle(Particle.SQUID_INK, base.clone().add(0, 1.4, 0), 4, 0.55, 0.55, 0.55, 0.02, null, true);
                }
                case "seiryu_flame_dragon" -> {
                    world.spawnParticle(Particle.FLAME, base.clone().add(0, 1.6, 0), 12, 0.8, 0.95, 0.8, 0.05, null, true);
                    world.spawnParticle(Particle.LAVA, base.clone().add(0, 1.4, 0), 5, 0.65, 0.65, 0.65, 0.02, null, true);
                }
                default -> {
                }
            }
        }

        // 2C. Hiệu ứng cột nâng đỡ khi đang bay bằng năng lực Trái Ác Quỷ
        if (profile.isFruitFlightActive()) {
            Particle fPart = switch (fruit.getId()) {
                case "moku_moku" -> Particle.LARGE_SMOKE;
                case "gasu_gasu" -> Particle.DRAGON_BREATH;
                case "zushi_zushi" -> Particle.PORTAL;
                case "tori_phoenix" -> Particle.SOUL_FIRE_FLAME;
                case "ryu_pteranodon", "uo_seiryu" -> Particle.FLAME;
                case "pika_pika" -> Particle.END_ROD;
                default -> Particle.CLOUD;
            };
            world.spawnParticle(fPart, base.clone().add(0, 0.2, 0), 5, 0.4, 0.15, 0.4, 0.03, null, true);
        }
    }

    // =========================================================================
    // 3. NGOẠI HÌNH ĐẶC TRƯNG 10 CHỦNG TỘC
    // =========================================================================
    private void renderRaceVisuals(World world, Location base, Vector forward, Vector right,
                                   Player player, PlayerProfile profile, RaceType race, int evo, int mastery) {
        double flap = Math.sin(frame * 0.25) * 0.3;
        switch (race) {
            case LUNARIAN -> {
                Location backFlame = base.clone().add(forward.clone().multiply(-0.42)).add(0, 1.32, 0);
                Particle.DustOptions darkWing = new Particle.DustOptions(Color.fromRGB(26, 22, 30), 1.25f);
                if (frame % 4 == 0 || profile.isFlameFlightActive() || profile.isFlameAwakeningActive()) {
                    drawWings(world, base, forward, right, 1.25, profile.isFlameFlightActive() ? 2.1 : 1.55, flap, darkWing, null);
                }
                if (profile.isLunarianSpeedMode()) {
                    world.spawnParticle(Particle.SMOKE, backFlame, 1, 0.08, 0.1, 0.08, 0.01, null, true);
                    dust(world, backFlame, new Particle.DustOptions(Color.fromRGB(255, 110, 35), 0.85f), 1, 0.06);
                } else {
                    world.spawnParticle(Particle.FLAME, backFlame, 4, 0.14, 0.24, 0.14, 0.02, null, true);
                    world.spawnParticle(Particle.FLAME, backFlame.clone().add(0, 0.35, 0), 2, 0.1, 0.16, 0.1, 0.02, null, true);
                }
                if (profile.isFlameGuardActive()) {
                    drawGroundRing(world, base.clone().add(0, 0.9, 0), 1.15, 10, new Particle.DustOptions(Color.fromRGB(255, 90, 20), 1.35f));
                }
                if (profile.isFlameAwakeningActive()) {
                    world.spawnParticle(Particle.FLAME, base.clone().add(0, 1.2, 0), 6, 0.55, 0.65, 0.55, 0.04, null, true);
                    drawGroundRing(world, base.clone().add(0, 0.15, 0), 1.6, 14, new Particle.DustOptions(Color.fromRGB(255, 185, 35), 1.5f));
                }
            }
            case SKYPIEAN -> {
                if (frame % 4 == 0) {
                    Particle.DustOptions whiteWing = new Particle.DustOptions(Color.fromRGB(246, 250, 255), 1.15f);
                    drawWings(world, base, forward, right, 1.22, 1.35, flap, whiteWing, null);
                }
                if (!player.isOnGround() && player.isSneaking()) {
                    world.spawnParticle(Particle.CLOUD, base.clone().add(0, 0.2, 0), 2, 0.3, 0.05, 0.3, 0.01, null, true);
                }
            }
            case MINK -> {
                if (profile.isSulongActive()) {
                    Particle.DustOptions moonSilver = new Particle.DustOptions(Color.fromRGB(235, 248, 255), 1.55f);
                    Particle.DustOptions elecCyan = new Particle.DustOptions(Color.fromRGB(115, 215, 255), 1.35f);
                    world.spawnParticle(Particle.ELECTRIC_SPARK, base.clone().add(0, 1.1, 0), 7, 0.5, 0.65, 0.5, 0.08, null, true);
                    dust(world, base.clone().add(0, 1.65, 0), moonSilver, 5, 0.42);
                    drawGroundRing(world, base.clone().add(0, 0.15, 0), 1.35, 12, elecCyan);
                } else if (frame % 4 == 0) {
                    world.spawnParticle(Particle.ELECTRIC_SPARK, base.clone().add(0, 1.0, 0), 2, 0.35, 0.45, 0.35, 0.04, null, true);
                    if (evo >= 2 || mastery >= 5) {
                        drawTail(world, base, forward, 0.95, 0.35,
                                new Particle.DustOptions(Color.fromRGB(215, 200, 175), 1.05f),
                                new Particle.DustOptions(Color.fromRGB(120, 210, 255), 1.0f));
                    }
                }
            }
            case FISHMAN -> {
                if (frame % 4 == 0) {
                    Particle.DustOptions seaBlue = new Particle.DustOptions(Color.fromRGB(35, 178, 230), 1.1f);
                    Location backFin = base.clone().add(forward.clone().multiply(-0.38)).add(0, 1.15, 0);
                    dust(world, backFin, seaBlue, 2, 0.12);
                    if (player.isInWater()) {
                        world.spawnParticle(Particle.BUBBLE_POP, base.clone().add(0, 0.9, 0), 3, 0.4, 0.4, 0.4, 0.02, null, true);
                    }
                }
            }
            case THREE_EYE -> {
                Location thirdEye = base.clone().add(0, 1.72, 0).add(forward.clone().multiply(0.30));
                Particle.DustOptions eyeCrimson = new Particle.DustOptions(Color.fromRGB(220, 38, 128), 1.05f);
                dust(world, thirdEye, eyeCrimson, 1, 0.01);
                if (profile.isThirdEyeVisionActive() || profile.isVoiceOfAllThingsActive()) {
                    Particle.DustOptions mystic = new Particle.DustOptions(Color.fromRGB(175, 70, 255), 1.35f);
                    drawGroundRing(world, base.clone().add(0, 1.85, 0), 0.95, 10, mystic);
                }
            }
            case ONI -> {
                Particle.DustOptions hornRed = new Particle.DustOptions(Color.fromRGB(190, 28, 36), 1.25f);
                drawHorns(world, base, forward, right, 2.02, 0.34, hornRed);
                if (profile.isOniRageActive() || profile.isAwakenedDemonActive()) {
                    Particle.DustOptions rageDark = new Particle.DustOptions(Color.fromRGB(125, 10, 22), 1.55f);
                    dust(world, base.clone().add(0, 1.1, 0), rageDark, 6, 0.55);
                    if (profile.isAwakenedDemonActive()) {
                        drawGroundRing(world, base.clone().add(0, 0.15, 0), 1.55, 14, hornRed);
                    }
                }
            }
            case GIANT -> {
                if (profile.isTitanFormActive()) {
                    drawGroundRing(world, base.clone().add(0, 0.18, 0), 1.85, 16, new Particle.DustOptions(Color.fromRGB(235, 175, 45), 1.65f));
                } else if (profile.isIronBodyActive()) {
                    drawGroundRing(world, base.clone().add(0, 1.1, 0), 1.25, 10, new Particle.DustOptions(Color.fromRGB(185, 195, 210), 1.4f));
                }
            }
            case BUCCANEER -> {
                if (profile.isAncientBloodActive() || profile.isIronWillActive()) {
                    drawGroundRing(world, base.clone().add(0, 0.95, 0), 1.25, 12, new Particle.DustOptions(Color.fromRGB(215, 125, 45), 1.45f));
                }
            }
            case LONG_TRIBE -> {
                if (profile.isLongReachActive() || profile.isBodyControlActive()) {
                    Particle.DustOptions windGreen = new Particle.DustOptions(Color.fromRGB(85, 230, 145), 1.2f);
                    dust(world, base.clone().add(right.clone().multiply(0.55)).add(0, 1.0, 0), windGreen, 2, 0.08);
                    dust(world, base.clone().add(right.clone().multiply(-0.55)).add(0, 1.0, 0), windGreen, 2, 0.08);
                }
            }
            case HUMAN -> {
                if (profile.isLimitBreakActive() || profile.isAdaptationActive()) {
                    drawGroundRing(world, base.clone().add(0, 0.2, 0), 1.15, 10, new Particle.DustOptions(Color.fromRGB(255, 224, 90), 1.3f));
                }
            }
        }

        if ((evo >= 4 || mastery >= 6) && frame % 6 == 0) {
            double ang = frame * 0.20;
            Location orbit = base.clone().add(Math.cos(ang) * 0.95, 0.35, Math.sin(ang) * 0.95);
            world.spawnParticle(Particle.END_ROD, orbit, 1, 0.02, 0.02, 0.02, 0.01, null, true);
        }
    }

    // =========================================================================
    // HELPER GEOMETRY FOR 3D WINGS / HORNS / EARS / TAIL / RINGS
    // =========================================================================
    private void drawWings(World world, Location base, Vector forward, Vector right,
                           double shoulderY, double span, double flap,
                           Particle.DustOptions dustOpt, Particle extraParticle) {
        Location back = base.clone().add(forward.clone().multiply(-0.35)).add(0, shoulderY, 0);
        for (int side : new int[]{-1, 1}) {
            for (int step = 1; step <= 5; step++) {
                double t = step / 5.0;
                double out = 0.25 + t * span;
                double lift = Math.sin(t * Math.PI * 0.85) * 0.55 + (flap * t);
                double sweepBack = -0.15 - (t * 0.45);
                Location pt = back.clone()
                        .add(right.clone().multiply(side * out))
                        .add(forward.clone().multiply(sweepBack))
                        .add(0, lift, 0);
                dust(world, pt, dustOpt, 1, 0.04);
                if (extraParticle != null && step >= 3) {
                    world.spawnParticle(extraParticle, pt, 1, 0.04, 0.04, 0.04, 0.01, null, true);
                }
            }
        }
    }

    private void drawHorns(World world, Location base, Vector forward, Vector right,
                           double startY, double height, Particle.DustOptions dustOpt) {
        Location head = base.clone().add(0, startY, 0).add(forward.clone().multiply(0.08));
        for (int side : new int[]{-1, 1}) {
            for (int s = 1; s <= 3; s++) {
                double t = s / 3.0;
                Location pt = head.clone()
                        .add(right.clone().multiply(side * (0.20 + t * 0.26)))
                        .add(forward.clone().multiply(t * 0.14))
                        .add(0, t * height, 0);
                dust(world, pt, dustOpt, 1, 0.02);
            }
        }
    }

    private void drawTail(World world, Location base, Vector forward, double length, double swayAmp,
                          Particle.DustOptions primary, Particle.DustOptions secondary) {
        Vector right = new Vector(-forward.getZ(), 0, forward.getX());
        for (int s = 1; s <= 5; s++) {
            double t = s / 5.0;
            double sway = Math.sin(frame * 0.22 + s * 0.7) * swayAmp * t;
            Location pt = base.clone()
                    .add(forward.clone().multiply(-0.30 - t * length))
                    .add(right.clone().multiply(sway))
                    .add(0, 0.55 + Math.sin(t * Math.PI) * 0.28, 0);
            dust(world, pt, (s % 2 == 0) ? secondary : primary, 1, 0.03);
        }
    }

    private void drawGroundRing(World world, Location center, double radius, int pts, Particle.DustOptions dustOpt) {
        for (int i = 0; i < pts; i++) {
            double a = (2.0 * Math.PI * i) / pts + (frame * 0.10);
            dust(world, center.clone().add(Math.cos(a) * radius, 0, Math.sin(a) * radius), dustOpt, 1, 0.02);
        }
    }

    private void dust(World world, Location loc, Particle.DustOptions opt, int count, double spread) {
        world.spawnParticle(Particle.DUST, loc, count, spread, spread, spread, 0, opt, true);
    }
}
