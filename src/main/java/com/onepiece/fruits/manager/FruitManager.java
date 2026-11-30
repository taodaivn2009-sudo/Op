package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.ExtraLogiaFruits;
import com.onepiece.fruits.fruit.ExtraParameciaFruitsA;
import com.onepiece.fruits.fruit.ExtraParameciaFruitsB;
import com.onepiece.fruits.fruit.ExtraParameciaFruitsC;
import com.onepiece.fruits.fruit.ExtraZoanFruits;
import com.onepiece.fruits.fruit.LogiaFruits;
import com.onepiece.fruits.fruit.ParameciaFruits;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.fruit.SkillEffects;
import com.onepiece.fruits.fruit.SpecialMovieFruits;
import com.onepiece.fruits.fruit.ZoanFruits;
import com.onepiece.fruits.model.FruitRarity;
import com.onepiece.fruits.model.HakiType;
import com.onepiece.fruits.model.PlayerProfile;
import com.onepiece.fruits.race.RaceProgress;
import com.onepiece.fruits.race.RaceType;
import com.onepiece.fruits.storage.SQLiteStorage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.GameMode;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

public final class FruitManager {

    public static final String NO_FRUIT_ID = "none";

    public record FruitOwner(UUID uuid, String playerName) {
    }

    private final OnePiecePlugin plugin;
    private final SQLiteStorage storage;
    private final ItemFactory itemFactory;
    private final Map<String, DevilFruit> registeredFruits = new LinkedHashMap<>();
    private final Map<UUID, PlayerProfile> profiles = new ConcurrentHashMap<>();
    // Sổ đăng ký Trái Ác Quỷ duy nhất toàn server (kể cả người chơi offline, nạp từ SQLite lúc khởi động)
    private final Map<String, FruitOwner> fruitOwners = new ConcurrentHashMap<>();

    public FruitManager(OnePiecePlugin plugin, SQLiteStorage storage, ItemFactory itemFactory) {
        this.plugin = plugin;
        this.storage = storage;
        this.itemFactory = itemFactory;
        registerAllFruits();
        loadInitialFruitOwners();
    }

    private void registerAllFruits() {
        for (DevilFruit f : LogiaFruits.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ExtraLogiaFruits.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ZoanFruits.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ExtraZoanFruits.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ParameciaFruits.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ExtraParameciaFruitsA.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ExtraParameciaFruitsB.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : ExtraParameciaFruitsC.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
        for (DevilFruit f : SpecialMovieFruits.createAll()) {
            registeredFruits.put(f.getId(), f);
        }
    }

    private void loadInitialFruitOwners() {
        fruitOwners.clear();
        for (SQLiteStorage.FruitOwnershipRecord rec : storage.loadAllOwnedFruitsSync()) {
            String fid = rec.fruitId().toLowerCase();
            if (registeredFruits.containsKey(fid)) {
                fruitOwners.putIfAbsent(fid, new FruitOwner(rec.uuid(), rec.playerName()));
            }
        }
    }

    public boolean isUniqueFruitsEnabled() {
        return plugin.getConfig().getBoolean("general.unique-fruits-per-server", true);
    }

    public FruitOwner getFruitOwner(String fruitId) {
        if (fruitId == null || fruitId.isBlank() || NO_FRUIT_ID.equalsIgnoreCase(fruitId)) {
            return null;
        }
        return fruitOwners.get(fruitId.toLowerCase());
    }

    public boolean isFruitOwned(String fruitId) {
        return isUniqueFruitsEnabled() && getFruitOwner(fruitId) != null;
    }

    public boolean isFruitOwnedByOther(String fruitId, UUID requesterUuid) {
        if (!isUniqueFruitsEnabled()) return false;
        FruitOwner owner = getFruitOwner(fruitId);
        return owner != null && !owner.uuid().equals(requesterUuid);
    }

    public int getOwnedFruitCount() {
        return fruitOwners.size();
    }

    public List<DevilFruit> getAvailableFruits() {
        if (!isUniqueFruitsEnabled()) {
            return new ArrayList<>(registeredFruits.values());
        }
        List<DevilFruit> available = new ArrayList<>();
        for (DevilFruit fruit : registeredFruits.values()) {
            if (!fruitOwners.containsKey(fruit.getId().toLowerCase())) {
                available.add(fruit);
            }
        }
        return available;
    }

    private void releaseFruitForPlayer(UUID uuid, String oldFruitId) {
        if (uuid == null || oldFruitId == null || oldFruitId.isBlank() || NO_FRUIT_ID.equalsIgnoreCase(oldFruitId)) {
            return;
        }
        String key = oldFruitId.toLowerCase();
        FruitOwner existing = fruitOwners.get(key);
        if (existing != null && existing.uuid().equals(uuid)) {
            fruitOwners.remove(key);
        }
    }

    private void claimFruitForPlayer(UUID uuid, String playerName, String fruitId) {
        if (uuid == null || fruitId == null || fruitId.isBlank() || NO_FRUIT_ID.equalsIgnoreCase(fruitId)) {
            return;
        }
        String safeName = (playerName != null && !playerName.isBlank()) ? playerName : uuid.toString().substring(0, 8);
        fruitOwners.put(fruitId.toLowerCase(), new FruitOwner(uuid, safeName));
    }

    /**
     * Thu hồi Trái Ác Quỷ từ chủ sở hữu hiện tại (kể cả khi đang offline) khi Admin dùng cờ force.
     */
    public boolean revokeFruitFromCurrentOwner(String fruitId, String reasonNotice) {
        if (fruitId == null) return false;
        FruitOwner owner = fruitOwners.remove(fruitId.toLowerCase());
        if (owner == null) return false;

        Player onlineOwner = Bukkit.getPlayer(owner.uuid());
        if (onlineOwner != null && onlineOwner.isOnline()) {
            PlayerProfile oldProf = profiles.get(owner.uuid());
            if (oldProf != null && fruitId.equalsIgnoreCase(oldProf.getFruitId())) {
                oldProf.resetFruitProgressionOnly();
                disableFruitFlightSafely(onlineOwner, oldProf);
                if (plugin.getVisualAuraManager() != null) {
                    plugin.getVisualAuraManager().forceRefresh(onlineOwner, oldProf);
                }
                storage.saveProfileAsync(oldProf);
                syncPlayerPluginItems(onlineOwner, oldProf);
                if (reasonNotice != null && !reasonNotice.isBlank()) {
                    onlineOwner.sendMessage(plugin.prefix().append(Component.text(reasonNotice, NamedTextColor.YELLOW)));
                }
            }
        } else {
            storage.clearOfflinePlayerFruitAsync(owner.uuid());
        }
        return true;
    }

    public int getRegisteredFruitCount() {
        return registeredFruits.size();
    }

    public DevilFruit getFruit(String id) {
        if (id == null) return null;
        return registeredFruits.get(id.toLowerCase());
    }

    public Collection<DevilFruit> getAllFruits() {
        return Collections.unmodifiableCollection(registeredFruits.values());
    }

    public List<String> getAllFruitIds() {
        return new ArrayList<>(registeredFruits.keySet());
    }

    public DevilFruit getRandomFruit() {
        List<DevilFruit> list = getAvailableFruits();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(ThreadLocalRandom.current().nextInt(list.size()));
    }

    /**
     * Quay số Trái Ác Quỷ chưa có chủ theo độ hiếm cấu hình (70% Thường, 25% Hiếm, 5% Huyền Thoại).
     * Trả về null nếu toàn bộ 141 Trái Ác Quỷ trên server đều đã có người sở hữu.
     */
    public DevilFruit getWeightedRandomFruit() {
        List<DevilFruit> available = getAvailableFruits();
        if (available.isEmpty()) {
            return null;
        }
        int commonW = Math.max(0, plugin.getConfig().getInt("starter-rarity-weights.common", 70));
        int rareW = Math.max(0, plugin.getConfig().getInt("starter-rarity-weights.rare", 25));
        int legW = Math.max(0, plugin.getConfig().getInt("starter-rarity-weights.legendary", 5));
        int total = commonW + rareW + legW;
        if (total <= 0) {
            return available.get(ThreadLocalRandom.current().nextInt(available.size()));
        }
        int roll = ThreadLocalRandom.current().nextInt(total);
        FruitRarity targetRarity;
        if (roll < commonW) {
            targetRarity = FruitRarity.COMMON;
        } else if (roll < commonW + rareW) {
            targetRarity = FruitRarity.RARE;
        } else {
            targetRarity = FruitRarity.LEGENDARY;
        }

        List<DevilFruit> pool = new ArrayList<>();
        for (DevilFruit fruit : available) {
            if (fruit.getRarity() == targetRarity) {
                pool.add(fruit);
            }
        }
        if (pool.isEmpty()) {
            return available.get(ThreadLocalRandom.current().nextInt(available.size()));
        }
        return pool.get(ThreadLocalRandom.current().nextInt(pool.size()));
    }

    public PlayerProfile getCachedProfile(UUID uuid) {
        return profiles.get(uuid);
    }

    public void loadProfileForOnlinePlayer(Player player) {
        int maxDodges = plugin.getConfig().getInt("haki.observation.max-dodges", 3);
        double baseMaxStamina = plugin.getConfig().getDouble("stamina.max", 100.0);

        storage.loadProfileAsync(player.getUniqueId(), player.getName(), maxDodges).thenAccept(opt ->
                Bukkit.getScheduler().runTask(plugin, () -> {
                    if (!player.isOnline()) return;
                    if (opt.isPresent()) {
                        PlayerProfile loaded = opt.get();
                        loaded.setPlayerName(player.getName());
                        String savedId = loaded.getFruitId();
                        if (!NO_FRUIT_ID.equalsIgnoreCase(savedId) && getFruit(savedId) == null) {
                            DevilFruit replacement = getWeightedRandomFruit();
                            loaded.setFruitId(replacement != null ? replacement.getId() : NO_FRUIT_ID);
                            storage.saveProfileAsync(loaded);
                        }
                        if (!NO_FRUIT_ID.equalsIgnoreCase(loaded.getFruitId())) {
                            claimFruitForPlayer(player.getUniqueId(), player.getName(), loaded.getFruitId());
                        }
                        profiles.put(player.getUniqueId(), loaded);
                        if (plugin.getRaceManager() != null) {
                            plugin.getRaceManager().loadAllProgressForPlayer(player.getUniqueId(), loaded.getRaceId());
                        }
                        applyPhysicalStats(player, loaded);
                        syncPlayerPluginItems(player, loaded);
                        promptRaceSelectionIfNeeded(player, loaded);
                    } else {
                        // Giai đoạn 1: Người chơi mới tự động nhận ngẫu nhiên 1 Trái chưa có chủ (70/25/5) ở Thông Thạo 0
                        DevilFruit picked = getWeightedRandomFruit();
                        String starterFruitId = picked != null ? picked.getId() : NO_FRUIT_ID;
                        PlayerProfile created = PlayerProfile.createNewStarter(
                                player.getUniqueId(),
                                player.getName(),
                                starterFruitId,
                                baseMaxStamina,
                                maxDodges
                        );
                        if (picked != null) {
                            claimFruitForPlayer(player.getUniqueId(), player.getName(), picked.getId());
                        }
                        profiles.put(player.getUniqueId(), created);
                        storage.saveProfileAsync(created);
                        if (plugin.getRaceManager() != null) {
                            plugin.getRaceManager().loadAllProgressForPlayer(player.getUniqueId(), created.getRaceId());
                        }
                        applyPhysicalStats(player, created);
                        syncPlayerPluginItems(player, created);
                        if (picked != null) {
                            announceFruitReceived(player, picked, true);
                        } else {
                            player.sendMessage(plugin.prefix().append(
                                    Component.text("Toàn bộ " + getRegisteredFruitCount() + " Trái Ác Quỷ trên server hiện đã có chủ sở hữu! Bạn có thể chiến đấu bằng Haki, Vũ Khí và Chủng Tộc.", NamedTextColor.YELLOW)
                            ));
                        }
                        promptRaceSelectionIfNeeded(player, created);
                    }
                })
        );
    }

    private void promptRaceSelectionIfNeeded(Player player, PlayerProfile profile) {
        if (profile.hasChosenRace() && profile.hasRace()) {
            return;
        }
        player.sendMessage(plugin.prefix().append(
                Component.text("Bạn chưa chọn Chủng Tộc! Đang mở bảng chọn 1 trong 10 Chủng Tộc MIỄN PHÍ 1 LẦN (hoặc gõ /race bất cứ lúc nào).", NamedTextColor.GOLD)
        ));
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            if (player.isOnline() && plugin.getRaceGUI() != null) {
                PlayerProfile latest = profiles.get(player.getUniqueId());
                if (latest != null && (!latest.hasChosenRace() || !latest.hasRace())) {
                    plugin.getRaceGUI().openSelection(player, false);
                }
            }
        }, 30L);
    }

    /**
     * Đồng bộ Thuộc Tính Thể Lực (Thể Chất -> Máu tối đa, Thể Lực -> Stamina tối đa) & Chỉ số Chủng Tộc.
     */
    public void applyPhysicalStats(Player player, PlayerProfile profile) {
        double baseMaxStamina = plugin.getConfig().getDouble("stamina.max", 100.0);
        double targetMaxStamina = baseMaxStamina + (profile.getStaminaStat() * 15.0);
        profile.setMaxStamina(targetMaxStamina);

        double raceHpMult = plugin.getRaceManager() != null
                ? plugin.getRaceManager().getRaceMaxHealthMultiplier(profile)
                : 1.0;

        AttributeInstance maxHpAttr = player.getAttribute(Attribute.MAX_HEALTH);
        if (maxHpAttr != null) {
            double targetMaxHp = Math.round((20.0 + (profile.getVitality() * 2.0)) * raceHpMult * 2.0) / 2.0;
            if (Math.abs(maxHpAttr.getBaseValue() - targetMaxHp) > 0.01) {
                maxHpAttr.setBaseValue(targetMaxHp);
                if (player.getHealth() > targetMaxHp) {
                    player.setHealth(targetMaxHp);
                }
            }
        }
        if (plugin.getRaceManager() != null) {
            plugin.getRaceManager().applyRaceAttributes(player, profile);
        } else if (plugin.getVisualAuraManager() != null) {
            plugin.getVisualAuraManager().updatePlayerScale(player, profile);
        }
    }

    public boolean assignFruit(Player target, DevilFruit fruit, boolean isFirstJoin) {
        return assignFruit(target, fruit, isFirstJoin, false);
    }

    public boolean assignFruit(Player target, DevilFruit fruit, boolean isFirstJoin, boolean forceTransfer) {
        if (target == null || fruit == null) return false;
        if (isFruitOwnedByOther(fruit.getId(), target.getUniqueId())) {
            if (!forceTransfer) {
                return false;
            }
            revokeFruitFromCurrentOwner(fruit.getId(),
                    "Admin đã chuyển quyền sở hữu trái " + fruit.getJapaneseName() + " sang người chơi khác.");
        }

        PlayerProfile profile = profiles.get(target.getUniqueId());
        double baseMaxStamina = plugin.getConfig().getDouble("stamina.max", 100.0);
        int maxDodges = plugin.getConfig().getInt("haki.observation.max-dodges", 3);
        if (profile == null) {
            profile = PlayerProfile.createNewStarter(target.getUniqueId(), target.getName(), fruit.getId(), baseMaxStamina, maxDodges);
            profiles.put(target.getUniqueId(), profile);
        } else {
            releaseFruitForPlayer(target.getUniqueId(), profile.getFruitId());
            disableFruitFlightSafely(target, profile);
            profile.setFruitId(fruit.getId());
            profile.setFruitMastery(0);
            profile.setFruitMasteryXp(0.0);
        }
        claimFruitForPlayer(target.getUniqueId(), target.getName(), fruit.getId());
        applyPhysicalStats(target, profile);
        if (plugin.getVisualAuraManager() != null) {
            plugin.getVisualAuraManager().forceRefresh(target, profile);
        }
        storage.saveProfileAsync(profile);
        syncPlayerPluginItems(target, profile);
        announceFruitReceived(target, fruit, isFirstJoin);
        return true;
    }

    /**
     * Ăn Trái Ác Quỷ vật lý nhặt từ rương/Boss/Supply Drop.
     * Kiểm tra quy tắc 1 Trái = 1 Người Sở Hữu toàn server trước khi tiêu thụ item.
     */
    public boolean eatPhysicalFruit(Player player, DevilFruit fruit, ItemStack handItem) {
        PlayerProfile profile = profiles.get(player.getUniqueId());
        if (profile == null) {
            player.sendMessage(plugin.prefix().append(Component.text("Dữ liệu của bạn đang được nạp...", NamedTextColor.YELLOW)));
            return false;
        }
        DevilFruit current = getFruit(profile.getFruitId());
        if (current != null) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 0.9f);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Không thể ăn 2 Trái Ác Quỷ cùng lúc! Bạn đang sở hữu ", NamedTextColor.RED)
                            .append(Component.text(current.getJapaneseName(), current.getType().getColor()))
                            .append(Component.text(". Hãy dùng Tinh Chất Đá Biển để tẩy trái trước!", NamedTextColor.YELLOW))
            ));
            player.sendActionBar(Component.text("Đã có Trái Ác Quỷ! Dùng Tinh Chất Đá Biển để tẩy trước.", NamedTextColor.RED));
            return false;
        }

        if (isFruitOwnedByOther(fruit.getId(), player.getUniqueId())) {
            FruitOwner owner = getFruitOwner(fruit.getId());
            String ownerName = owner != null ? owner.playerName() : "người chơi khác";
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 0.8f);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Không thể ăn! Trái ", NamedTextColor.RED)
                            .append(Component.text(fruit.getJapaneseName(), fruit.getType().getColor()))
                            .append(Component.text(" hiện đã thuộc quyền sở hữu của ", NamedTextColor.RED))
                            .append(Component.text(ownerName, NamedTextColor.GOLD))
                            .append(Component.text(" trên server (chỉ giải phóng khi chủ sở hữu tẩy trái bằng Đá Biển hoặc Admin xóa).", NamedTextColor.GRAY))
            ));
            player.sendActionBar(Component.text("Trái này đã có người sở hữu (" + ownerName + ")!", NamedTextColor.RED));
            return false;
        }

        // Tiêu thụ 1 Trái Ác Quỷ vật lý
        if (handItem.getAmount() > 1) {
            handItem.setAmount(handItem.getAmount() - 1);
        } else {
            player.getInventory().setItemInMainHand(null);
        }

        player.getWorld().spawnParticle(Particle.TOTEM_OF_UNDYING, player.getLocation().add(0, 1.0, 0), 32, 0.5, 0.8, 0.5, 0.12);
        assignFruit(player, fruit, false, false);
        return true;
    }

    public void announceFruitReceived(Player player, DevilFruit fruit, boolean firstJoin) {
        Title title = Title.title(
                Component.text(fruit.getVietnameseName(), fruit.getType().getColor()),
                Component.text(fruit.getJapaneseName() + " • [" + fruit.getRarity().getDisplayName() + "]", fruit.getRarity().getColor()),
                Title.Times.times(Duration.ofMillis(400), Duration.ofSeconds(3), Duration.ofMillis(600))
        );
        player.showTitle(title);
        player.playSound(player.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 0.9f, 1.0f);

        String intro = firstJoin
                ? "Chào mừng tới Đại Hải Trình! Bạn vừa nhận Trái Ác Quỷ khởi đầu: "
                : "Bạn vừa sở hữu sức mạnh Trái Ác Quỷ mới: ";
        player.sendMessage(plugin.prefix()
                .append(Component.text(intro, NamedTextColor.WHITE))
                .append(Component.text(fruit.getJapaneseName() + " (" + fruit.getVietnameseName() + ") ", fruit.getType().getColor()))
                .append(Component.text("[" + fruit.getRarity().getDisplayName() + "]", fruit.getRarity().getColor())));
        player.sendMessage(plugin.prefix()
                .append(Component.text("Nội tại: ", NamedTextColor.YELLOW))
                .append(Component.text(fruit.getPassiveSummary(), NamedTextColor.GRAY)));
        player.sendMessage(plugin.prefix()
                .append(Component.text("Thông Thạo hiện tại: Lv.0 (mở sẵn 2 chiêu đầu hồi nhanh • cứ lên 1 cấp mở 1 chiêu mới, +8% sát thương & -5% hồi chiêu). Dùng ", NamedTextColor.AQUA))
                .append(Component.text("/stats", NamedTextColor.GOLD))
                .append(Component.text(" để xem tiến độ nâng cấp!", NamedTextColor.AQUA)));
    }

    private void disableFruitFlightSafely(Player player, PlayerProfile profile) {
        if (player == null || profile == null) return;
        profile.setFruitFlightGranted(false);
        if (player.getGameMode() != GameMode.CREATIVE
                && player.getGameMode() != GameMode.SPECTATOR
                && !profile.isFlameFlightActive()) {
            player.setFlying(false);
            player.setAllowFlight(false);
        }
    }

    /**
     * Bật/Tắt vĩnh viễn Gear 1/2/3/4 (Boundman/Snakeman)/5 Nika cho Gomu Gomu (KHÔNG hao Stamina),
     * đồng thời tự động hoán đổi đúng 5 vật phẩm kích hoạt trên ô đồ tại chỗ!
     */
    public boolean setGomuGear(Player player, PlayerProfile profile, int targetGear, boolean snakeman, boolean announce) {
        if (player == null || profile == null || !"gomu_gomu".equalsIgnoreCase(profile.getFruitId())) {
            return false;
        }
        int clamped = Math.max(1, Math.min(5, targetGear));
        int maxUnlocked = ParameciaFruits.getMaxUnlockedGomuGear(player, profile);
        if (clamped > maxUnlocked) {
            int reqLv = ParameciaFruits.getRequiredMasteryForGomuGear(clamped);
            player.sendActionBar(Component.text("Cần Thông Thạo Gomu Lv." + reqLv + " để mở khóa Gear " + clamped + "!", NamedTextColor.RED));
            return false;
        }

        if (clamped <= 1) {
            profile.setGomuGearPermanent(1, profile.isGomuSnakeman());
            disableFruitFlightSafely(player, profile);
            if (plugin.getVisualAuraManager() != null) {
                plugin.getVisualAuraManager().forceRefresh(player, profile);
            }
            syncPlayerPluginItems(player, profile);
            if (plugin.getScoreboardManager() != null) {
                plugin.getScoreboardManager().updatePlayer(player, profile);
            }
            if (announce) {
                player.getWorld().playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.8f, 0.75f);
                player.sendActionBar(Component.text("Đã tắt Gear — Trở về Gear 1 (Bộ chiêu cơ bản).", NamedTextColor.GRAY));
            }
            return true;
        }

        profile.setGomuGearPermanent(clamped, snakeman);
        if (clamped >= 4) {
            profile.grantPermanentFruitFlight();
            if (!player.getAllowFlight()) {
                player.setAllowFlight(true);
            }
        } else {
            disableFruitFlightSafely(player, profile);
        }

        switch (clamped) {
            case 2 -> {
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 2, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 60, 1, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 60, 0, true, false));
                SkillEffects.spawnRing(player.getWorld(), player.getLocation(), 2.6, 22, Particle.CLOUD, null);
                SkillEffects.spawnFx(player.getWorld(), player.getLocation().add(0, 1.0, 0), Particle.DUST,
                        new Particle.DustOptions(Color.fromRGB(255, 115, 135), 1.5f), 28, 0.7, 0.9, 0.7, 0.04);
                player.getWorld().playSound(player.getLocation(), Sound.ENTITY_BLAZE_SHOOT, 1.0f, 1.35f);
                if (announce) {
                    if (plugin.getVisualAuraManager() != null) {
                        plugin.getVisualAuraManager().announceTransformation(player, "★ GEAR 2: HƠI NƯỚC ★", "Bật vĩnh viễn • Không hao Stamina • Bộ chiêu Jet!", NamedTextColor.RED);
                    }
                    player.sendActionBar(Component.text("★ ĐÃ BẬT GEAR 2 (Vĩnh viễn • 0 Stamina) — Bộ chiêu Jet!", NamedTextColor.RED));
                }
            }
            case 3 -> {
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 60, 1, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 60, 1, true, false));
                SkillEffects.spawnRing(player.getWorld(), player.getLocation(), 3.0, 24, Particle.EXPLOSION, null);
                player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.85f, 0.95f);
                if (announce) {
                    if (plugin.getVisualAuraManager() != null) {
                        plugin.getVisualAuraManager().announceTransformation(player, "★ GEAR 3: BÓNG XƯƠNG ★", "Bật vĩnh viễn • Không hao Stamina • Bộ chiêu Khổng Lồ!", NamedTextColor.GOLD);
                    }
                    player.sendActionBar(Component.text("★ ĐÃ BẬT GEAR 3 (Vĩnh viễn • 0 Stamina) — Bộ chiêu Khổng Lồ!", NamedTextColor.GOLD));
                }
            }
            case 4 -> {
                player.getWorld().playSound(player.getLocation(), Sound.ENTITY_WARDEN_SONIC_BOOM, 0.9f, snakeman ? 1.3f : 0.85f);
                SkillEffects.spawnRing(player.getWorld(), player.getLocation(), 3.4, 28, Particle.CLOUD, null);
                if (snakeman) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 3, true, false));
                    player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 60, 2, true, false));
                    player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 60, 2, true, false));
                } else {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 60, 2, true, false));
                    player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 60, 1, true, false));
                    player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 60, 1, true, false));
                }
                if (announce) {
                    if (plugin.getVisualAuraManager() != null) {
                        plugin.getVisualAuraManager().announceTransformation(
                                player,
                                snakeman ? "★ GEAR 4: SNAKEMAN ★" : "★ GEAR 4: BOUNDMAN ★",
                                snakeman ? "Bật vĩnh viễn • Bay tự do • Bộ chiêu Tốc Độ Tối Thượng!" : "Bật vĩnh viễn • Bay tự do • Bộ chiêu Kong Gun!",
                                snakeman ? NamedTextColor.LIGHT_PURPLE : NamedTextColor.RED
                        );
                    }
                    player.sendActionBar(Component.text(
                            snakeman ? "★ ĐÃ BẬT GEAR 4 SNAKEMAN (Vĩnh viễn • Bay tự do)!" : "★ ĐÃ BẬT GEAR 4 BOUNDMAN (Vĩnh viễn • Bay tự do)!",
                            snakeman ? NamedTextColor.LIGHT_PURPLE : NamedTextColor.DARK_RED
                    ));
                }
            }
            case 5 -> {
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 3, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 60, 3, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 60, 2, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 60, 3, true, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 60, 1, true, false));
                player.getWorld().strikeLightningEffect(player.getLocation());
                player.getWorld().playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASEDRUM, 1.35f, 0.85f);
                SkillEffects.spawnRing(player.getWorld(), player.getLocation(), 4.4, 32, Particle.CLOUD, null);
                if (announce) {
                    if (plugin.getVisualAuraManager() != null) {
                        plugin.getVisualAuraManager().announceTransformation(
                                player,
                                "☀ GEAR 5: THẦN MẶT TRỜI NIKA ☀",
                                "Bật vĩnh viễn • Bay mây tự do • Bộ chiêu Nika độc quyền!",
                                NamedTextColor.WHITE
                        );
                    }
                    player.sendActionBar(Component.text("☀ ĐÃ BẬT GEAR 5 NIKA (Vĩnh viễn • 0 Stamina • Bộ chiêu Nika)! ☀", NamedTextColor.WHITE));
                }
            }
            default -> {
            }
        }

        if (plugin.getVisualAuraManager() != null) {
            plugin.getVisualAuraManager().forceRefresh(player, profile);
        }
        syncPlayerPluginItems(player, profile);
        if (plugin.getScoreboardManager() != null) {
            plugin.getScoreboardManager().updatePlayer(player, profile);
        }
        return true;
    }

    /**
     * Xử lý bấm Ô #5 (Vật phẩm Điều Khiển Gear duy nhất cho Gomu Gomu):
     * - Chuột phải thường: Bật/Tắt Gear (đang bật Gear 2..5 -> tắt về Gear 1; đang Gear 1 -> bật lại Gear đã chọn).
     * - Shift + Chuột phải: Chuyển vòng giữa các Gear đã mở khóa (Gear 2 -> Gear 3 -> Gear 4 Boundman -> Gear 4 Snakeman -> Gear 5 Nika).
     */
    public void handleGomuGearControllerClick(Player player, boolean sneaking) {
        PlayerProfile profile = profiles.get(player.getUniqueId());
        if (profile == null || !"gomu_gomu".equalsIgnoreCase(profile.getFruitId())) {
            return;
        }
        if (profile.isSubmergedInDeepWater() || profile.isFruitNullified()) {
            player.sendActionBar(Component.text("Không thể bật/đổi Gear khi đang dưới nước sâu hoặc bị khóa năng lực!", NamedTextColor.RED));
            return;
        }
        int maxUnlocked = ParameciaFruits.getMaxUnlockedGomuGear(player, profile);
        if (maxUnlocked < 2) {
            player.sendActionBar(Component.text("Cần Thông Thạo Gomu Lv.1 để mở khóa Gear 2!", NamedTextColor.RED));
            return;
        }

        int currentGear = profile.getActiveGomuGear();
        if (!sneaking) {
            if (currentGear > 1) {
                setGomuGear(player, profile, 1, profile.isGomuSnakeman(), true);
            } else {
                int target = Math.min(maxUnlocked, profile.getPreferredGomuGear());
                if (target < 2) target = maxUnlocked;
                setGomuGear(player, profile, target, profile.isPreferredGomuSnakeman(), true);
            }
            return;
        }

        // Shift + Chuột phải: Chuyển vòng giữa các chế độ Gear đã mở khóa
        List<int[]> modes = new ArrayList<>();
        modes.add(new int[]{2, 0});
        if (maxUnlocked >= 3) modes.add(new int[]{3, 0});
        if (maxUnlocked >= 4) {
            modes.add(new int[]{4, 0}); // Boundman
            modes.add(new int[]{4, 1}); // Snakeman
        }
        if (maxUnlocked >= 5) modes.add(new int[]{5, 0});

        int curIdx = -1;
        int curSnake = profile.isGomuSnakeman() ? 1 : 0;
        for (int i = 0; i < modes.size(); i++) {
            if (modes.get(i)[0] == currentGear && (currentGear != 4 || modes.get(i)[1] == curSnake)) {
                curIdx = i;
                break;
            }
        }
        int nextIdx = (curIdx + 1) % modes.size();
        int[] nextMode = modes.get(nextIdx);
        setGomuGear(player, profile, nextMode[0], nextMode[1] == 1, true);
    }

    /**
     * Xóa sạch Trái Ác Quỷ & Thông Thạo Trái, đồng thời GIẢI PHÓNG trái về kho chung toàn server.
     * GIỮ NGUYÊN Cấp Nhân Vật, Thể Chất, Thể Lực, Cận Chiến, Bounty và Haki.
     */
    public boolean clearFruit(Player target, boolean notifySelf) {
        PlayerProfile profile = profiles.get(target.getUniqueId());
        double baseMaxStamina = plugin.getConfig().getDouble("stamina.max", 100.0);
        int maxDodges = plugin.getConfig().getInt("haki.observation.max-dodges", 3);
        if (profile == null) {
            profile = PlayerProfile.createNewStarter(target.getUniqueId(), target.getName(), NO_FRUIT_ID, baseMaxStamina, maxDodges);
            profiles.put(target.getUniqueId(), profile);
        }
        String oldFruitId = profile.getFruitId();
        DevilFruit oldFruit = getFruit(oldFruitId);
        boolean hadFruit = !NO_FRUIT_ID.equalsIgnoreCase(oldFruitId) && oldFruit != null;
        releaseFruitForPlayer(target.getUniqueId(), oldFruitId);
        disableFruitFlightSafely(target, profile);
        profile.resetFruitProgressionOnly();
        if (plugin.getVisualAuraManager() != null) {
            plugin.getVisualAuraManager().forceRefresh(target, profile);
        }
        storage.saveProfileAsync(profile);
        syncPlayerPluginItems(target, profile);

        target.getWorld().playSound(target.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1.0f, 0.85f);
        target.getWorld().spawnParticle(Particle.CLOUD, target.getLocation().add(0, 1.0, 0), 22, 0.5, 0.6, 0.5, 0.04);

        if (notifySelf) {
            if (hadFruit) {
                target.sendMessage(plugin.prefix().append(
                        Component.text("Đã xóa sạch Trái Ác Quỷ ", NamedTextColor.AQUA)
                                .append(Component.text(oldFruit.getJapaneseName(), oldFruit.getType().getColor()))
                                .append(Component.text(" & giải phóng trái về thế giới! Toàn bộ Cấp độ, Thể lực, Bounty và Haki vẫn được giữ nguyên.", NamedTextColor.AQUA))
                ));
                target.sendActionBar(Component.text("Đã tẩy Trái Ác Quỷ! Trái đã được giải phóng cho server.", NamedTextColor.AQUA));
            } else {
                target.sendActionBar(Component.text("Bạn hiện không mang Trái Ác Quỷ nào.", NamedTextColor.GRAY));
            }
        }
        return hadFruit;
    }

    public void giveFruitRemoverItem(Player player) {
        PlayerInventory inv = player.getInventory();
        for (int slot = 0; slot < inv.getSize(); slot++) {
            if ("REMOVER".equals(itemFactory.getItemRole(inv.getItem(slot)))) {
                inv.setItem(slot, null);
            }
        }
        giveOrDropSafe(player, itemFactory.createFruitRemoverItem());
    }

    /**
     * Đồng bộ Item Chiêu (riêng Gomu Gomu luôn cố định tối đa 5 ô đồ: 4 chiêu theo Gear + 1 nút Điều Khiển Gear
     * thay thế tại chỗ đúng vị trí slot cũ), Item Haki, Chủng Tộc và Sách Bách Khoa.
     */
    public void syncPlayerPluginItems(Player player, PlayerProfile profile) {
        PlayerInventory inv = player.getInventory();
        List<Integer> previousSkillSlots = new ArrayList<>();
        int previousGearToggleSlot = -1;
        Map<String, Integer> previousNamedSlots = new LinkedHashMap<>();

        for (int slot = 0; slot < inv.getSize(); slot++) {
            ItemStack item = inv.getItem(slot);
            if (itemFactory.isPluginProtectedItem(item)) {
                String role = itemFactory.getItemRole(item);
                if ("SKILL".equals(role)) {
                    previousSkillSlots.add(slot);
                } else if ("GOMU_GEAR".equals(role)) {
                    previousGearToggleSlot = slot;
                } else if ("HAKI".equals(role)) {
                    HakiType ht = itemFactory.getHakiType(item);
                    if (ht != null) previousNamedSlots.put("HAKI_" + ht.getId(), slot);
                } else if ("RACE_SKILL".equals(role)) {
                    int rSlot = itemFactory.getRaceSkillSlot(item);
                    if (rSlot >= 1) previousNamedSlots.put("RACE_" + rSlot, slot);
                } else if (role != null) {
                    previousNamedSlots.put(role, slot);
                }
                inv.setItem(slot, null);
            }
        }

        DevilFruit fruit = NO_FRUIT_ID.equalsIgnoreCase(profile.getFruitId())
                ? null
                : getFruit(profile.getFruitId());
        if (fruit != null) {
            if ("gomu_gomu".equalsIgnoreCase(fruit.getId())) {
                // CỐ ĐỊNH TỐI ĐA 5 VẬT PHẨM KÍCH HOẠT: 4 chiêu của Gear hiện tại + 1 vật phẩm Điều Khiển Gear
                int activeGear = profile.getActiveGomuGear();
                int maxUnlockedGear = ParameciaFruits.getMaxUnlockedGomuGear(player, profile);
                if (activeGear > maxUnlockedGear) {
                    activeGear = 1;
                    profile.setGomuGearPermanent(1, profile.isGomuSnakeman());
                }
                boolean bypassUnlock = player.getGameMode() == GameMode.CREATIVE || player.hasPermission("onepiece.admin");
                List<String> gearSkillIds = ParameciaFruits.getGomuSkillIdsForGear(activeGear, profile.isGomuSnakeman());
                int slotCursor = 0;
                for (int i = 0; i < gearSkillIds.size(); i++) {
                    if (activeGear == 1 && !bypassUnlock && !profile.isSkillUnlocked(i)) {
                        continue;
                    }
                    Skill sk = fruit.getSkillById(gearSkillIds.get(i));
                    if (sk == null) continue;
                    int reqMastery = activeGear == 1 ? PlayerProfile.getRequiredMasteryForSkill(i) : ParameciaFruits.getRequiredMasteryForGomuGear(activeGear);
                    ItemStack stack = itemFactory.createSkillItem(fruit, sk, i, true, reqMastery);
                    int targetSlot = slotCursor < previousSkillSlots.size() ? previousSkillSlots.get(slotCursor++) : -1;
                    placeAtSlotOrFallback(player, stack, targetSlot);
                }
                if (maxUnlockedGear >= 2) {
                    ItemStack gearItem = itemFactory.createGomuGearControllerItem(profile, maxUnlockedGear);
                    placeAtSlotOrFallback(player, gearItem, previousGearToggleSlot);
                }
            } else {
                List<Skill> skills = fruit.getSkills();
                int slotCursor = 0;
                for (int i = 0; i < skills.size(); i++) {
                    if (!profile.isSkillUnlocked(i)) {
                        continue;
                    }
                    int reqMastery = PlayerProfile.getRequiredMasteryForSkill(i);
                    ItemStack stack = itemFactory.createSkillItem(fruit, skills.get(i), i, true, reqMastery);
                    int targetSlot = slotCursor < previousSkillSlots.size() ? previousSkillSlots.get(slotCursor++) : -1;
                    placeAtSlotOrFallback(player, stack, targetSlot);
                }
            }
        }

        if (plugin.getConfig().getBoolean("general.give-haki-toggle-items-on-join", true)) {
            if (profile.isArmamentUnlocked()) {
                placeAtSlotOrFallback(player, itemFactory.createHakiItem(HakiType.ARMAMENT), previousNamedSlots.getOrDefault("HAKI_armament", -1));
            }
            if (profile.isObservationUnlocked()) {
                placeAtSlotOrFallback(player, itemFactory.createHakiItem(HakiType.OBSERVATION), previousNamedSlots.getOrDefault("HAKI_observation", -1));
            }
            if (profile.isConquerorUnlocked()) {
                placeAtSlotOrFallback(player, itemFactory.createHakiItem(HakiType.CONQUEROR), previousNamedSlots.getOrDefault("HAKI_conqueror", -1));
            }
        }

        // Cấp các kỹ năng Chủng Tộc đã mở khóa theo bậc Tiến Hóa (I..IV) & Công tắc Flame Mode (Lunarian)
        if (profile.hasRace() && plugin.getRaceManager() != null) {
            RaceType race = RaceType.fromId(profile.getRaceId());
            if (race != null) {
                RaceProgress rp = plugin.getRaceManager().getRaceProgress(player.getUniqueId(), race.getId());
                for (int slot = 1; slot <= 4; slot++) {
                    if (rp.isSkillSlotUnlocked(slot)) {
                        placeAtSlotOrFallback(player, itemFactory.createRaceSkillItem(race, slot), previousNamedSlots.getOrDefault("RACE_" + slot, -1));
                    }
                }
                if (race == RaceType.LUNARIAN) {
                    placeAtSlotOrFallback(player, itemFactory.createFlameModeToggleItem(), previousNamedSlots.getOrDefault("RACE_MODE", -1));
                }
            }
        }

        if (plugin.getConfig().getBoolean("general.give-encyclopedia-book-on-join", true)) {
            placeAtSlotOrFallback(player, itemFactory.createEncyclopediaBookItem(), previousNamedSlots.getOrDefault("BOOK", -1));
        }

        if (player.getGameMode() == GameMode.CREATIVE
                && plugin.getConfig().getBoolean("general.give-creative-remover-in-creative", true)) {
            placeAtSlotOrFallback(player, itemFactory.createFruitRemoverItem(), previousNamedSlots.getOrDefault("REMOVER", -1));
        }

        // Tự động nâng cấp material & gắn lại CustomModelData cho Trái Ác Quỷ / Vũ khí / Vật phẩm cũ trong túi đồ
        itemFactory.refreshExistingLootTextures(player, this);
    }

    private void placeAtSlotOrFallback(Player player, ItemStack stack, int preferredSlot) {
        PlayerInventory inv = player.getInventory();
        if (preferredSlot >= 0 && preferredSlot < inv.getSize()) {
            ItemStack existing = inv.getItem(preferredSlot);
            if (existing == null || existing.getType().isAir()) {
                inv.setItem(preferredSlot, stack);
                return;
            }
        }
        giveOrDropSafe(player, stack);
    }

    private void giveOrDropSafe(Player player, ItemStack stack) {
        PlayerInventory inv = player.getInventory();
        int emptySlot = inv.firstEmpty();
        if (emptySlot != -1) {
            inv.setItem(emptySlot, stack);
        } else {
            inv.addItem(stack);
        }
    }

    public void saveProfileAsync(PlayerProfile profile) {
        if (profile != null) {
            storage.saveProfileAsync(profile);
        }
    }

    public PlayerProfile resetPlayerProfile(Player target) {
        PlayerProfile existing = profiles.get(target.getUniqueId());
        if (existing != null) {
            releaseFruitForPlayer(target.getUniqueId(), existing.getFruitId());
            disableFruitFlightSafely(target, existing);
        }
        double baseMaxStamina = plugin.getConfig().getDouble("stamina.max", 100.0);
        int maxDodges = plugin.getConfig().getInt("haki.observation.max-dodges", 3);
        PlayerProfile fresh = PlayerProfile.createNewStarter(
                target.getUniqueId(),
                target.getName(),
                NO_FRUIT_ID,
                baseMaxStamina,
                maxDodges
        );
        profiles.put(target.getUniqueId(), fresh);
        applyPhysicalStats(target, fresh);
        storage.saveProfileAsync(fresh);
        syncPlayerPluginItems(target, fresh);
        return fresh;
    }

    public void unloadAndSavePlayer(UUID uuid) {
        if (plugin.getRaceManager() != null) {
            plugin.getRaceManager().unloadPlayer(uuid);
        }
        PlayerProfile profile = profiles.remove(uuid);
        if (profile != null) {
            storage.saveProfileAsync(profile);
        }
    }

    public void saveAllOnlineProfilesAsync() {
        storage.saveAllAsync(new ArrayList<>(profiles.values()));
    }

    public void saveAllOnlineProfilesBlocking() {
        for (PlayerProfile profile : profiles.values()) {
            storage.saveProfileSync(profile);
        }
    }
}
