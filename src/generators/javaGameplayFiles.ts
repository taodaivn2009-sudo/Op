import { ProjectFile } from './javaCoreFiles';

export function generateGameplayFiles(): ProjectFile[] {
  return [
    {
      path: 'src/main/java/com/onepiece/fruits/manager/ProgressionManager.java',
      language: 'java',
      category: 'java',
      description: 'Quản lý tiến trình 4 giai đoạn: Cấp Nhân Vật & Điểm Tiềm Năng, Cấp Thông Thạo Trái (phạt Spawner -90%), Mở khóa Haki qua hành động & Cuộn Bá Vương, Tiền Truy Nã.',
      content: `package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.model.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.text.NumberFormat;
import java.time.Duration;
import java.util.List;
import java.util.Locale;

public final class ProgressionManager {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final HakiManager hakiManager;

    public ProgressionManager(OnePiecePlugin plugin, FruitManager fruitManager, HakiManager hakiManager) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.hakiManager = hakiManager;
    }

    public static String formatBounty(long bounty) {
        return NumberFormat.getNumberInstance(Locale.US).format(Math.max(0L, bounty)) + " Berry";
    }

    public void addCharacterXp(Player player, PlayerProfile profile, double xp) {
        if (profile == null || xp <= 0.0) return;
        profile.setCharacterXp(profile.getCharacterXp() + xp);
        int pointsPerLevel = plugin.getConfig().getInt("progression.points-per-level", 3);
        int levelsGained = 0;

        while (profile.getCharacterXp() >= profile.getXpForNextCharacterLevel()) {
            double needed = profile.getXpForNextCharacterLevel();
            profile.setCharacterXp(profile.getCharacterXp() - needed);
            profile.setCharacterLevel(profile.getCharacterLevel() + 1);
            profile.addStatPoints(pointsPerLevel);
            levelsGained++;
        }

        if (levelsGained > 0) {
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.9f, 1.15f);
            player.sendMessage(plugin.prefix().append(
                    Component.text("LÊN CẤP NHÂN VẬT Lv." + profile.getCharacterLevel()
                            + "! Nhận +" + (levelsGained * pointsPerLevel)
                            + " Điểm Tiềm Năng (Gõ /stats để cộng chỉ số).", NamedTextColor.GREEN)
            ));
            fruitManager.saveProfileAsync(profile);
        }
    }

    /**
     * Chỉ tăng Cấp Thông Thạo khi kết liễu quái bằng chiêu Trái Ác Quỷ.
     * Quái sinh ra từ lồng Spawner bị giảm 90% điểm Thông Thạo (còn 10%) để chống farm AFK.
     */
    public void addFruitMasteryXp(Player player, PlayerProfile profile, double baseXp, boolean fromSpawner) {
        if (profile == null || baseXp <= 0.0) return;
        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());
        if (fruit == null) return;

        double mult = fromSpawner
                ? plugin.getConfig().getDouble("progression.spawner-mastery-multiplier", 0.10)
                : 1.0;
        double gained = baseXp * mult;
        if (gained <= 0.0) return;

        int oldMastery = profile.getFruitMastery();
        profile.setFruitMasteryXp(profile.getFruitMasteryXp() + gained);

        int levelsGained = 0;
        while (profile.getFruitMastery() < 200 && profile.getFruitMasteryXp() >= profile.getXpForNextMasteryLevel()) {
            double needed = profile.getXpForNextMasteryLevel();
            profile.setFruitMasteryXp(profile.getFruitMasteryXp() - needed);
            profile.setFruitMastery(profile.getFruitMastery() + 1);
            levelsGained++;
        }

        if (levelsGained > 0) {
            int newMastery = profile.getFruitMastery();
            int dmgPct = (int) Math.round((profile.getMasteryDamageMultiplier() - 1.0) * 100.0);
            int cdPct = (int) Math.round((1.0 - profile.getMasteryCooldownMultiplier()) * 100.0);
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_CHIME, 0.85f, 1.35f);
            player.sendActionBar(Component.text(
                    String.format("Thông Thạo %s Lv.%d! (+%d%% Sát thương | -%d%% Hồi chiêu)",
                            fruit.getJapaneseName(), newMastery, dmgPct, cdPct),
                    NamedTextColor.GOLD
            ));

            boolean unlockedAnyNewSkill = false;
            List<Skill> skills = fruit.getSkills();
            for (int i = 0; i < skills.size(); i++) {
                int req = PlayerProfile.getRequiredMasteryForSkill(i);
                if (oldMastery < req && newMastery >= req) {
                    unlockedAnyNewSkill = true;
                    Skill sk = skills.get(i);
                    String tierLabel = PlayerProfile.getSkillTierLabel(i);
                    String specialDesc = PlayerProfile.getSpecialAbilitySummary(fruit.getType(), i);
                    player.playSound(player.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 1.0f, 1.15f);
                    player.showTitle(Title.title(
                            Component.text("MỞ KHÓA " + tierLabel.toUpperCase() + "!", NamedTextColor.GOLD),
                            Component.text("Chiêu " + (i + 1) + ": " + sk.getDisplayName(), fruit.getType().getColor()),
                            Title.Times.times(Duration.ofMillis(300), Duration.ofSeconds(3), Duration.ofMillis(500))
                    ));
                    player.sendMessage(plugin.prefix().append(
                            Component.text("Chúc mừng! Đạt Thông Thạo Lv." + newMastery + " — Đã mở khóa ", NamedTextColor.GREEN)
                                    .append(Component.text("[" + tierLabel + "] Chiêu " + (i + 1) + ": " + sk.getDisplayName(), NamedTextColor.GOLD))
                    ));
                    if (specialDesc != null) {
                        player.sendMessage(Component.text("  " + specialDesc, NamedTextColor.LIGHT_PURPLE));
                    }
                }
            }
            if (unlockedAnyNewSkill) {
                fruitManager.syncPlayerPluginItems(player, profile);
            }
            fruitManager.saveProfileAsync(profile);
        }
    }

    public boolean upgradeStat(Player player, PlayerProfile profile, String statType) {
        if (profile.getStatPoints() <= 0) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 0.8f, 1.0f);
            player.sendActionBar(Component.text("Bạn không còn Điểm Tiềm Năng!", NamedTextColor.RED));
            return false;
        }
        int maxStat = plugin.getConfig().getInt("progression.max-stat-level", 50);
        switch (statType.toLowerCase()) {
            case "vitality" -> {
                if (profile.getVitality() >= maxStat) {
                    player.sendActionBar(Component.text("Thể Chất đã đạt cấp tối đa (" + maxStat + ")!", NamedTextColor.YELLOW));
                    return false;
                }
                profile.setVitality(profile.getVitality() + 1);
            }
            case "stamina" -> {
                if (profile.getStaminaStat() >= maxStat) {
                    player.sendActionBar(Component.text("Thể Lực đã đạt cấp tối đa (" + maxStat + ")!", NamedTextColor.YELLOW));
                    return false;
                }
                profile.setStaminaStat(profile.getStaminaStat() + 1);
            }
            case "melee" -> {
                if (profile.getMeleeStat() >= maxStat) {
                    player.sendActionBar(Component.text("Cận Chiến đã đạt cấp tối đa (" + maxStat + ")!", NamedTextColor.YELLOW));
                    return false;
                }
                profile.setMeleeStat(profile.getMeleeStat() + 1);
            }
            default -> {
                return false;
            }
        }
        profile.addStatPoints(-1);
        fruitManager.applyPhysicalStats(player, profile);
        hakiManager.updateStaminaHud(player, profile);
        fruitManager.saveProfileAsync(profile);
        player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.85f, 1.3f);
        return true;
    }

    public void recordMeleeDamage(Player player, PlayerProfile profile, double damage) {
        if (profile == null || damage <= 0.0) return;
        profile.addMeleeDamageDealt(damage);
        checkArmamentUnlock(player, profile);
    }

    public void recordMobKill(Player player, PlayerProfile profile) {
        if (profile == null) return;
        profile.incrementMobsKilled();
        checkArmamentUnlock(player, profile);
    }

    public void checkArmamentUnlock(Player player, PlayerProfile profile) {
        if (profile.isArmamentUnlocked()) return;
        double dmgReq = plugin.getConfig().getDouble("haki-unlock.armament-melee-damage", 500.0);
        int killReq = plugin.getConfig().getInt("haki-unlock.armament-mob-kills", 30);

        if (profile.getMeleeDamageDealt() >= dmgReq || profile.getMobsKilled() >= killReq) {
            profile.setArmamentUnlocked(true);
            fruitManager.saveProfileAsync(profile);
            fruitManager.syncPlayerPluginItems(player, profile);
            player.playSound(player.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 1.0f, 0.9f);
            player.getWorld().spawnParticle(Particle.SOUL_FIRE_FLAME, player.getLocation().add(0, 1.0, 0), 28, 0.5, 0.7, 0.5, 0.06);
            player.showTitle(Title.title(
                    Component.text("THỨC TỈNH HAKI VŨ TRANG!", NamedTextColor.DARK_RED),
                    Component.text("Đã đánh xuyên hệ Logia & tăng sát thương!", NamedTextColor.YELLOW),
                    Title.Times.times(Duration.ofMillis(350), Duration.ofSeconds(3), Duration.ofMillis(600))
            ));
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bạn đã tự thức tỉnh HAKI VŨ TRANG qua chiến đấu! Item Haki đã được thêm vào túi đồ.", NamedTextColor.RED)
            ));
        }
    }

    public void recordDamageTaken(Player player, PlayerProfile profile, double damage) {
        if (profile == null || damage <= 0.0) return;
        profile.addDamageTaken(damage);
        if (profile.isObservationUnlocked()) return;

        double req = plugin.getConfig().getDouble("haki-unlock.observation-damage-taken", 300.0);
        if (profile.getDamageTaken() >= req) {
            profile.setObservationUnlocked(true);
            fruitManager.saveProfileAsync(profile);
            fruitManager.syncPlayerPluginItems(player, profile);
            player.playSound(player.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 1.0f, 1.25f);
            player.getWorld().spawnParticle(Particle.ENCHANT, player.getLocation().add(0, 1.2, 0), 35, 0.6, 0.8, 0.6, 0.1);
            player.showTitle(Title.title(
                    Component.text("THỨC TỈNH HAKI QUAN SÁT!", NamedTextColor.AQUA),
                    Component.text("Né đòn tự động & Radar khoảng cách ActionBar!", NamedTextColor.WHITE),
                    Title.Times.times(Duration.ofMillis(350), Duration.ofSeconds(3), Duration.ofMillis(600))
            ));
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bạn đã tự thức tỉnh HAKI QUAN SÁT sau khi vượt qua ranh giới sinh tử! Item Haki đã được thêm vào túi đồ.", NamedTextColor.AQUA)
            ));
        }
    }

    public boolean unlockConquerorFromScroll(Player player, PlayerProfile profile, ItemStack handItem) {
        if (profile == null) return false;
        if (profile.isConquerorUnlocked()) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 0.9f, 1.0f);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bạn đã thức tỉnh Haki Bá Vương rồi! Hãy giữ Cuộn này để trao đổi với người chơi khác.", NamedTextColor.YELLOW)
            ));
            return false;
        }

        if (handItem.getAmount() > 1) {
            handItem.setAmount(handItem.getAmount() - 1);
        } else {
            player.getInventory().setItemInMainHand(null);
        }

        profile.setConquerorUnlocked(true);
        fruitManager.saveProfileAsync(profile);
        fruitManager.syncPlayerPluginItems(player, profile);

        player.getWorld().strikeLightningEffect(player.getLocation());
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_WARDEN_SONIC_BOOM, 1.1f, 0.7f);
        player.showTitle(Title.title(
                Component.text("HAKI BÁ VƯƠNG THỨC TỈNH!", NamedTextColor.GOLD),
                Component.text("Khí phách của bậc Đế Vương!", NamedTextColor.RED),
                Title.Times.times(Duration.ofMillis(400), Duration.ofSeconds(4), Duration.ofMillis(700))
        ));
        Bukkit.broadcast(plugin.prefix().append(
                Component.text("Hải tặc " + player.getName() + " vừa thức tỉnh HAKI BÁ VƯƠNG!", NamedTextColor.GOLD)
        ));
        return true;
    }

    public void awardBounty(Player player, PlayerProfile profile, long amount, String reason) {
        if (profile == null || amount <= 0L) return;
        profile.addBounty(amount);
        fruitManager.saveProfileAsync(profile);
        player.sendMessage(plugin.prefix().append(
                Component.text("Tiền Truy Nã tăng +" + formatBounty(amount) + " (" + reason + ")! Tổng hiện tại: ", NamedTextColor.GOLD)
                        .append(Component.text(formatBounty(profile.getBounty()), NamedTextColor.YELLOW))
        ));
        if (amount >= 30_000_000L) {
            Bukkit.broadcast(plugin.prefix().append(
                    Component.text("TRUY NÃ MỚI! " + player.getName() + " vừa đạt mức truy nã "
                            + formatBounty(profile.getBounty()) + " (" + reason + ")!", NamedTextColor.GOLD)
            ));
        }
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/gui/StatsGUI.java',
      language: 'java',
      category: 'java',
      description: 'Bảng Kỹ Năng & Thuộc Tính 27 ô (/stats hoặc /skill) tương thích PC & PE, tách rõ Nhóm A (Thể Lực vĩnh viễn + Haki) và Nhóm B (Trái Ác Quỷ + Thông Thạo).',
      content: `package com.onepiece.fruits.gui;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.manager.FruitManager;
import com.onepiece.fruits.manager.ProgressionManager;
import com.onepiece.fruits.model.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public final class StatsGUI implements Listener {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final ProgressionManager progressionManager;

    public StatsGUI(OnePiecePlugin plugin, FruitManager fruitManager, ProgressionManager progressionManager) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.progressionManager = progressionManager;
    }

    public void open(Player player) {
        PlayerProfile profile = fruitManager.getCachedProfile(player.getUniqueId());
        if (profile == null) {
            player.sendMessage(plugin.prefix().append(Component.text("Đang tải hồ sơ của bạn...", NamedTextColor.YELLOW)));
            return;
        }

        StatsHolder holder = new StatsHolder();
        Inventory inv = Bukkit.createInventory(
                holder,
                27,
                Component.text("Thuộc Tính & Kỹ Năng (Điểm: " + profile.getStatPoints() + ")", NamedTextColor.GOLD)
        );
        holder.setInventory(inv);

        // Nền & Vách ngăn giữa Nhóm A (trái) và Nhóm B (phải)
        ItemStack bg = makeGlass(Material.GRAY_STAINED_GLASS_PANE, " ");
        ItemStack divider = makeGlass(Material.YELLOW_STAINED_GLASS_PANE, "§e◀ Thể Lực (Vĩnh Viễn) | Trái Ác Quỷ (Reset khi tẩy) ▶");
        for (int i = 0; i < 27; i++) {
            inv.setItem(i, bg);
        }
        inv.setItem(4, divider);
        inv.setItem(13, divider);
        inv.setItem(22, divider);

        // ============================================================
        // NHÓM A: THUỘC TÍNH THỂ LỰC & HAKI (GIỮ NGUYÊN KHI TẨY TRÁI)
        // ============================================================
        int maxStat = plugin.getConfig().getInt("progression.max-stat-level", 50);

        inv.setItem(1, makeIcon(Material.NETHER_STAR,
                Component.text("NHÓM A: THỂ LỰC (VĨNH VIỄN)", NamedTextColor.GREEN),
                List.of(
                        Component.text("Cấp Nhân Vật: Lv." + profile.getCharacterLevel(), NamedTextColor.GOLD),
                        Component.text(String.format("Kinh nghiệm: %.0f / %.0f XP",
                                profile.getCharacterXp(), profile.getXpForNextCharacterLevel()), NamedTextColor.YELLOW),
                        Component.text("Điểm Tiềm Năng: " + profile.getStatPoints(), NamedTextColor.AQUA),
                        Component.text("Tiền Truy Nã: " + ProgressionManager.formatBounty(profile.getBounty()), NamedTextColor.GOLD),
                        Component.text("✔ Giữ nguyên 100% khi tẩy Trái Ác Quỷ!", NamedTextColor.GREEN)
                )));

        inv.setItem(10, makeIcon(Material.APPLE,
                Component.text("Thể Chất (Vitality): " + profile.getVitality() + "/" + maxStat, NamedTextColor.RED),
                List.of(
                        Component.text("• Máu tối đa: " + (int) (20 + profile.getVitality() * 2) + " HP (+2 HP/điểm)", NamedTextColor.WHITE),
                        Component.text("• Tăng tốc độ hồi máu tự nhiên.", NamedTextColor.GRAY),
                        Component.text(profile.getStatPoints() > 0 ? "[Bấm để cộng +1 Điểm]" : "[Hết Điểm Tiềm Năng]",
                                profile.getStatPoints() > 0 ? NamedTextColor.GREEN : NamedTextColor.DARK_GRAY)
                )));

        inv.setItem(11, makeIcon(Material.SUGAR,
                Component.text("Thể Lực (Stamina): " + profile.getStaminaStat() + "/" + maxStat, NamedTextColor.YELLOW),
                List.of(
                        Component.text("• Stamina tối đa: " + (int) profile.getMaxStamina() + " (+15/điểm)", NamedTextColor.WHITE),
                        Component.text(String.format("• Hồi Stamina: +%.1f/s thưởng thêm", profile.getStaminaStat() * 0.8), NamedTextColor.GRAY),
                        Component.text(profile.getStatPoints() > 0 ? "[Bấm để cộng +1 Điểm]" : "[Hết Điểm Tiềm Năng]",
                                profile.getStatPoints() > 0 ? NamedTextColor.GREEN : NamedTextColor.DARK_GRAY)
                )));

        inv.setItem(12, makeIcon(Material.IRON_SWORD,
                Component.text("Cận Chiến (Melee): " + profile.getMeleeStat() + "/" + maxStat, NamedTextColor.GOLD),
                List.of(
                        Component.text(String.format("• Cộng thêm +%.1f sát thương đánh tay & vũ khí", profile.getMeleeStat() * 0.8), NamedTextColor.WHITE),
                        Component.text("• Tăng mạnh uy lực khi bật Haki Vũ Trang.", NamedTextColor.GRAY),
                        Component.text(profile.getStatPoints() > 0 ? "[Bấm để cộng +1 Điểm]" : "[Hết Điểm Tiềm Năng]",
                                profile.getStatPoints() > 0 ? NamedTextColor.GREEN : NamedTextColor.DARK_GRAY)
                )));

        // Trạng thái 3 Haki (Slots 19, 20, 21)
        double armDmgReq = plugin.getConfig().getDouble("haki-unlock.armament-melee-damage", 500.0);
        int armKillReq = plugin.getConfig().getInt("haki-unlock.armament-mob-kills", 30);
        double obsDmgReq = plugin.getConfig().getDouble("haki-unlock.observation-damage-taken", 300.0);

        inv.setItem(19, makeIcon(profile.isArmamentUnlocked() ? Material.NETHERITE_INGOT : Material.IRON_INGOT,
                Component.text("Haki Vũ Trang " + (profile.isArmamentUnlocked() ? "[ĐÃ MỞ]" : "[CHƯA MỞ]"),
                        profile.isArmamentUnlocked() ? NamedTextColor.DARK_RED : NamedTextColor.GRAY),
                profile.isArmamentUnlocked()
                        ? List.of(
                                Component.text("Cấp: Lv." + profile.getArmamentLevel() + " · Xuyên Logia", NamedTextColor.GREEN),
                                Component.text("Dùng Item Haki hoặc /haki armament", NamedTextColor.YELLOW))
                        : List.of(
                                Component.text("Mở khóa tự động khi đạt 1 trong 2:", NamedTextColor.WHITE),
                                Component.text(String.format("• Sát thương cận chiến: %.0f / %.0f", profile.getMeleeDamageDealt(), armDmgReq), NamedTextColor.YELLOW),
                                Component.text("• Quái đã hạ gục: " + profile.getMobsKilled() + " / " + armKillReq, NamedTextColor.YELLOW))));

        inv.setItem(20, makeIcon(profile.isObservationUnlocked() ? Material.ENDER_EYE : Material.ENDER_PEARL,
                Component.text("Haki Quan Sát " + (profile.isObservationUnlocked() ? "[ĐÃ MỞ]" : "[CHƯA MỞ]"),
                        profile.isObservationUnlocked() ? NamedTextColor.AQUA : NamedTextColor.GRAY),
                profile.isObservationUnlocked()
                        ? List.of(
                                Component.text("Cấp: Lv." + profile.getObservationLevel() + " · Né đòn + Radar", NamedTextColor.GREEN),
                                Component.text("Dùng Item Haki hoặc /haki observation", NamedTextColor.YELLOW))
                        : List.of(
                                Component.text("Mở khóa tự động khi sống sót qua:", NamedTextColor.WHITE),
                                Component.text(String.format("• Sát thương hứng chịu: %.0f / %.0f", profile.getDamageTaken(), obsDmgReq), NamedTextColor.YELLOW))));

        inv.setItem(21, makeIcon(profile.isConquerorUnlocked() ? Material.NETHER_STAR : Material.PAPER,
                Component.text("Haki Bá Vương " + (profile.isConquerorUnlocked() ? "[ĐÃ MỞ]" : "[ENDGAME]"),
                        profile.isConquerorUnlocked() ? NamedTextColor.GOLD : NamedTextColor.GRAY),
                profile.isConquerorUnlocked()
                        ? List.of(
                                Component.text("Cấp: Lv." + profile.getConquerorLevel() + " · Bùng phát áp đảo", NamedTextColor.GREEN),
                                Component.text("Dùng Item Haki hoặc /haki conqueror", NamedTextColor.YELLOW))
                        : List.of(
                                Component.text("Không thể mở bằng farm quái thường!", NamedTextColor.RED),
                                Component.text("Tìm Cuộn Haki Bá Vương từ Boss (Wither,", NamedTextColor.GOLD),
                                Component.text("Warden, Elder Guardian) & Rương Sự Kiện.", NamedTextColor.GOLD))));

        // ============================================================
        // NHÓM B: TRÁI ÁC QUỶ & THÔNG THẠO (XÓA SẠCH KHI TẨY TRÁI)
        // ============================================================
        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());
        if (fruit == null) {
            inv.setItem(6, makeIcon(Material.BARRIER,
                    Component.text("NHÓM B: CHƯA CÓ TRÁI ÁC QUỶ", NamedTextColor.AQUA),
                    List.of(
                            Component.text("Bạn đang ở trạng thái người thường (bơi tự do).", NamedTextColor.WHITE),
                            Component.text("Hãy săn Trái Ác Quỷ từ End City, Bastion,", NamedTextColor.YELLOW),
                            Component.text("Ancient City, Trial Chambers, Boss hoặc Supply Drop!", NamedTextColor.YELLOW)
                    )));
        } else {
            int dmgPct = (int) Math.round((profile.getMasteryDamageMultiplier() - 1.0) * 100.0);
            int cdPct = (int) Math.round((1.0 - profile.getMasteryCooldownMultiplier()) * 100.0);
            inv.setItem(6, makeIcon(fruit.getIconMaterial(),
                    Component.text("NHÓM B: " + fruit.getJapaneseName(), fruit.getType().getColor()),
                    List.of(
                            Component.text(fruit.getVietnameseName() + " [" + fruit.getRarity().getDisplayName() + "]", fruit.getRarity().getColor()),
                            Component.text("Thông Thạo: Lv." + profile.getFruitMastery()
                                    + String.format(" (%.0f/%.0f XP)", profile.getFruitMasteryXp(), profile.getXpForNextMasteryLevel()), NamedTextColor.GOLD),
                            Component.text("Hiệu quả: +" + dmgPct + "% Sát thương | -" + cdPct + "% Hồi chiêu", NamedTextColor.GREEN),
                            Component.text("Cách tăng: Kết liễu quái bằng chiêu Trái (-90% từ Spawner)", NamedTextColor.GRAY),
                            Component.text("⚠ Bị xóa sạch khi tẩy trái bằng Tinh Chất Đá Biển!", NamedTextColor.RED)
                    )));

            int[] skillSlots = {14, 15, 16, 23, 24};
            List<Skill> skills = fruit.getSkills();
            for (int i = 0; i < skills.size() && i < skillSlots.length; i++) {
                Skill sk = skills.get(i);
                int req = PlayerProfile.getRequiredMasteryForSkill(i);
                boolean unlocked = profile.isSkillUnlocked(i);
                String tierLabel = PlayerProfile.getSkillTierLabel(i);
                String specialDesc = PlayerProfile.getSpecialAbilitySummary(fruit.getType(), i);
                double adjCd = DevilFruit.getTierAdjustedBaseCooldown(sk, i);
                double effCd = Math.max(0.8, adjCd * profile.getMasteryCooldownMultiplier());
                double adjSta = DevilFruit.getTierAdjustedStamina(sk, i);
                List<Component> lore = new ArrayList<>();
                lore.add(Component.text("Phân bậc: " + tierLabel, i >= 2 ? NamedTextColor.GOLD : NamedTextColor.AQUA));
                lore.add(Component.text(sk.getDescription(), NamedTextColor.WHITE));
                if (specialDesc != null) {
                    lore.add(Component.text(specialDesc, NamedTextColor.LIGHT_PURPLE));
                }
                lore.add(Component.text(String.format("Hồi chiêu: %.1fs (gốc %.1fs) | Stamina: %.0f", effCd, adjCd, adjSta), NamedTextColor.YELLOW));
                if (unlocked) {
                    lore.add(Component.text(req == 0 ? "✔ MỞ SẴN MẶC ĐỊNH (Lv.0)" : "✔ ĐÃ MỞ KHÓA (Thông Thạo Lv." + req + ")", NamedTextColor.GREEN));
                } else {
                    lore.add(Component.text("✖ CHƯA MỞ KHÓA — Cần Thông Thạo Lv." + req, NamedTextColor.RED));
                    lore.add(Component.text("Hiện tại: Lv." + profile.getFruitMastery() + "/" + req, NamedTextColor.GRAY));
                }
                inv.setItem(skillSlots[i], makeIcon(
                        unlocked ? sk.getIconMaterial() : Material.BARRIER,
                        Component.text("Chiêu " + (i + 1) + ": " + sk.getDisplayName(),
                                unlocked ? fruit.getType().getColor() : NamedTextColor.RED),
                        lore
                ));
            }
        }

        player.openInventory(inv);
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof StatsHolder)) {
            return;
        }
        event.setCancelled(true);
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        PlayerProfile profile = fruitManager.getCachedProfile(player.getUniqueId());
        if (profile == null) return;

        int slot = event.getRawSlot();
        boolean changed = switch (slot) {
            case 10 -> progressionManager.upgradeStat(player, profile, "vitality");
            case 11 -> progressionManager.upgradeStat(player, profile, "stamina");
            case 12 -> progressionManager.upgradeStat(player, profile, "melee");
            default -> false;
        };
        if (changed) {
            open(player);
        }
    }

    private ItemStack makeGlass(Material mat, String title) {
        ItemStack stack = new ItemStack(mat);
        ItemMeta meta = stack.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(title).decoration(TextDecoration.ITALIC, false));
            stack.setItemMeta(meta);
        }
        return stack;
    }

    private ItemStack makeIcon(Material mat, Component name, List<Component> lore) {
        ItemStack stack = new ItemStack(mat);
        ItemMeta meta = stack.getItemMeta();
        if (meta != null) {
            meta.displayName(name.decoration(TextDecoration.ITALIC, false));
            List<Component> clean = new ArrayList<>();
            for (Component c : lore) {
                clean.add(c.decoration(TextDecoration.ITALIC, false));
            }
            meta.lore(clean);
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);
            stack.setItemMeta(meta);
        }
        return stack;
    }

    private static final class StatsHolder implements InventoryHolder {
        private Inventory inventory;

        void setInventory(Inventory inventory) {
            this.inventory = inventory;
        }

        @Override
        public Inventory getInventory() {
            return inventory;
        }
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/gui/SeaPrismConfirmGUI.java',
      language: 'java',
      category: 'java',
      description: 'GUI xác nhận 2 bước (27 ô) khi sử dụng Tinh Chất Đá Biển để tránh người chơi PE bấm nhầm mất Trái Ác Quỷ.',
      content: `package com.onepiece.fruits.gui;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.manager.FruitManager;
import com.onepiece.fruits.manager.ItemFactory;
import com.onepiece.fruits.model.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public final class SeaPrismConfirmGUI implements Listener {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final ItemFactory itemFactory;

    public SeaPrismConfirmGUI(OnePiecePlugin plugin, FruitManager fruitManager, ItemFactory itemFactory) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.itemFactory = itemFactory;
    }

    public void open(Player player) {
        PlayerProfile profile = fruitManager.getCachedProfile(player.getUniqueId());
        if (profile == null) return;

        DevilFruit current = fruitManager.getFruit(profile.getFruitId());
        if (current == null) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 0.9f, 1.0f);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bạn hiện không có Trái Ác Quỷ nào để tẩy! Tinh Chất Đá Biển không bị tiêu hao.", NamedTextColor.GRAY)
            ));
            return;
        }

        ConfirmHolder holder = new ConfirmHolder();
        Inventory inv = Bukkit.createInventory(
                holder,
                27,
                Component.text("Xác Nhận Tẩy Trái Ác Quỷ (Đá Biển)", NamedTextColor.DARK_AQUA)
        );
        holder.setInventory(inv);

        ItemStack bg = makeItem(Material.BLACK_STAINED_GLASS_PANE, Component.text(" "), List.of());
        for (int i = 0; i < 27; i++) {
            inv.setItem(i, bg);
        }

        inv.setItem(13, makeItem(Material.PRISMARINE_CRYSTALS,
                Component.text("TẨY TRÁI: " + current.getJapaneseName(), NamedTextColor.AQUA),
                List.of(
                        Component.text("✖ XÓA VĨNH VIỄN: Trái " + current.getJapaneseName(), NamedTextColor.RED),
                        Component.text("✖ XÓA VĨNH VIỄN: Thông Thạo Lv." + profile.getFruitMastery(), NamedTextColor.RED),
                        Component.text("✔ GIỮ NGUYÊN: Cấp Nhân Vật Lv." + profile.getCharacterLevel() + " & Điểm Tiềm Năng", NamedTextColor.GREEN),
                        Component.text("✔ GIỮ NGUYÊN: Thể Chất, Thể Lực, Cận Chiến", NamedTextColor.GREEN),
                        Component.text("✔ GIỮ NGUYÊN: Tiền Truy Nã & toàn bộ Haki!", NamedTextColor.GREEN)
                )));

        inv.setItem(11, makeItem(Material.LIME_WOOL,
                Component.text("[ĐỒNG Ý XÓA TRÁI ÁC QUỶ]", NamedTextColor.GREEN),
                List.of(
                        Component.text("Tiêu thụ 1 Tinh Chất Đá Biển.", NamedTextColor.YELLOW),
                        Component.text("Bấm để xác nhận xóa trái hiện tại.", NamedTextColor.WHITE)
                )));

        inv.setItem(15, makeItem(Material.RED_WOOL,
                Component.text("[HỦY BỎ]", NamedTextColor.RED),
                List.of(
                        Component.text("Đóng bảng và giữ nguyên Trái Ác Quỷ.", NamedTextColor.GRAY)
                )));

        player.openInventory(inv);
        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.8f, 1.1f);
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof ConfirmHolder)) {
            return;
        }
        event.setCancelled(true);
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        int slot = event.getRawSlot();
        if (slot == 15) {
            player.closeInventory();
            player.sendActionBar(Component.text("Đã hủy tẩy Trái Ác Quỷ.", NamedTextColor.GRAY));
            return;
        }
        if (slot == 11) {
            player.closeInventory();
            if (!consumeOneSeaPrismEssence(player)) {
                player.sendMessage(plugin.prefix().append(
                        Component.text("Không tìm thấy Tinh Chất Đá Biển trong túi đồ của bạn!", NamedTextColor.RED)
                ));
                return;
            }
            fruitManager.clearFruit(player, true);
        }
    }

    private boolean consumeOneSeaPrismEssence(Player player) {
        PlayerInventory inv = player.getInventory();
        for (int i = 0; i < inv.getSize(); i++) {
            ItemStack item = inv.getItem(i);
            if ("SEAPRISM_ESSENCE".equals(itemFactory.getLootRole(item))) {
                if (item.getAmount() > 1) {
                    item.setAmount(item.getAmount() - 1);
                } else {
                    inv.setItem(i, null);
                }
                return true;
            }
        }
        return false;
    }

    private ItemStack makeItem(Material mat, Component name, List<Component> lore) {
        ItemStack stack = new ItemStack(mat);
        ItemMeta meta = stack.getItemMeta();
        if (meta != null) {
            meta.displayName(name.decoration(TextDecoration.ITALIC, false));
            meta.lore(lore.stream().map(c -> c.decoration(TextDecoration.ITALIC, false)).toList());
            stack.setItemMeta(meta);
        }
        return stack;
    }

    private static final class ConfirmHolder implements InventoryHolder {
        private Inventory inventory;

        void setInventory(Inventory inventory) {
            this.inventory = inventory;
        }

        @Override
        public Inventory getInventory() {
            return inventory;
        }
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/gui/ShopGUI.java',
      language: 'java',
      category: 'java',
      description: 'Cửa Hàng Sinh Tồn 27 ô (/shop) cho phép đổi Kim Cương lấy Tinh Chất Đá Biển.',
      content: `package com.onepiece.fruits.gui;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.manager.ItemFactory;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.Map;

public final class ShopGUI implements Listener {

    private final OnePiecePlugin plugin;
    private final ItemFactory itemFactory;

    public ShopGUI(OnePiecePlugin plugin, ItemFactory itemFactory) {
        this.plugin = plugin;
        this.itemFactory = itemFactory;
    }

    public void open(Player player) {
        int diamondCost = Math.max(1, plugin.getConfig().getInt("shop.seaprism-essence-diamond-cost", 16));
        int ticketCost = Math.max(1, plugin.getConfig().getInt("shop.race-reroll-ticket-diamond-cost", 32));
        ShopHolder holder = new ShopHolder();
        Inventory inv = Bukkit.createInventory(holder, 27, Component.text("Cửa Hàng Hải Tặc (/shop)", NamedTextColor.GOLD));
        holder.setInventory(inv);

        ItemStack bg = new ItemStack(Material.CYAN_STAINED_GLASS_PANE);
        ItemMeta bgMeta = bg.getItemMeta();
        if (bgMeta != null) {
            bgMeta.displayName(Component.text(" ").decoration(TextDecoration.ITALIC, false));
            bg.setItemMeta(bgMeta);
        }
        for (int i = 0; i < 27; i++) {
            inv.setItem(i, bg);
        }

        ItemStack essenceIcon = itemFactory.createSeaPrismEssenceItem();
        ItemMeta meta = essenceIcon.getItemMeta();
        if (meta != null) {
            meta.lore(List.of(
                    Component.text("Dùng để mở GUI xác nhận 2 bước tẩy Trái Ác Quỷ.", NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false),
                    Component.text("Giữ nguyên Cấp, Thể Chất, Thể Lực, Cận Chiến, Bounty, Haki & Tộc!", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false),
                    Component.text("Giá mua: " + diamondCost + " Kim Cương (Diamond)", NamedTextColor.AQUA).decoration(TextDecoration.ITALIC, false),
                    Component.text("[Bấm để mua ngay]", NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false)
            ));
            essenceIcon.setItemMeta(meta);
        }
        inv.setItem(11, essenceIcon);

        ItemStack ticketIcon = itemFactory.createRaceRerollTicketItem();
        ItemMeta tMeta = ticketIcon.getItemMeta();
        if (tMeta != null) {
            tMeta.lore(List.of(
                    Component.text("Đổi sang 1 trong 10 Chủng Tộc One Piece bất kỳ.", NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false),
                    Component.text("Giữ nguyên toàn bộ Mastery & Nhiệm vụ của tộc cũ!", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false),
                    Component.text("Giá mua: " + ticketCost + " Kim Cương (Diamond)", NamedTextColor.AQUA).decoration(TextDecoration.ITALIC, false),
                    Component.text("[Bấm để mua ngay]", NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false)
            ));
            ticketIcon.setItemMeta(tMeta);
        }
        inv.setItem(15, ticketIcon);
        player.openInventory(inv);
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof ShopHolder)) {
            return;
        }
        event.setCancelled(true);
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        int slot = event.getRawSlot();
        if (slot != 11 && slot != 15) return;

        boolean buyingTicket = (slot == 15);
        int cost = Math.max(1, plugin.getConfig().getInt(
                buyingTicket ? "shop.race-reroll-ticket-diamond-cost" : "shop.seaprism-essence-diamond-cost",
                buyingTicket ? 32 : 16
        ));
        String itemName = buyingTicket ? "Vé Đổi Chủng Tộc" : "Tinh Chất Đá Biển";
        ItemStack payment = new ItemStack(Material.DIAMOND, cost);
        if (!player.getInventory().containsAtLeast(new ItemStack(Material.DIAMOND), cost)) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 0.9f, 1.0f);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Không đủ Kim Cương! Cần " + cost + " Kim Cương để mua " + itemName + ".", NamedTextColor.RED)
            ));
            return;
        }

        player.getInventory().removeItem(payment);
        ItemStack bought = buyingTicket ? itemFactory.createRaceRerollTicketItem() : itemFactory.createSeaPrismEssenceItem();
        Map<Integer, ItemStack> left = player.getInventory().addItem(bought);
        for (ItemStack drop : left.values()) {
            player.getWorld().dropItemNaturally(player.getLocation(), drop);
        }
        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.85f, 1.3f);
        player.sendMessage(plugin.prefix().append(
                Component.text("Mua thành công 1 " + itemName + " (-" + cost + " Kim Cương)!", buyingTicket ? NamedTextColor.LIGHT_PURPLE : NamedTextColor.AQUA)
        ));
    }

    private static final class ShopHolder implements InventoryHolder {
        private Inventory inventory;

        void setInventory(Inventory inventory) {
            this.inventory = inventory;
        }

        @Override
        public Inventory getInventory() {
            return inventory;
        }
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/manager/SupplyDropManager.java',
      language: 'java',
      category: 'java',
      description: 'Quản lý Rương Sự Kiện (Supply Drop) tự động thả mỗi 2-3 giờ kèm thông báo tọa độ toàn server, chứa Trái Ác Quỷ vật lý, Tinh Chất Đá Biển & Cuộn Haki Bá Vương.',
      content: `package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.concurrent.ThreadLocalRandom;

public final class SupplyDropManager {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final ItemFactory itemFactory;
    private BukkitTask scheduleTask;

    public SupplyDropManager(OnePiecePlugin plugin, FruitManager fruitManager, ItemFactory itemFactory) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.itemFactory = itemFactory;
    }

    public void startScheduler() {
        stopScheduler();
        if (!plugin.getConfig().getBoolean("world-loot.supply-drop.enabled", true)) {
            return;
        }
        long minutes = Math.max(15L, plugin.getConfig().getLong("world-loot.supply-drop.interval-minutes", 150L));
        long periodTicks = minutes * 60L * 20L;
        this.scheduleTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            if (Bukkit.getOnlinePlayers().isEmpty()) {
                return;
            }
            World world = resolveDropWorld();
            if (world != null) {
                spawnSupplyDropNow(world);
            }
        }, periodTicks, periodTicks);
    }

    public void stopScheduler() {
        if (scheduleTask != null) {
            scheduleTask.cancel();
            scheduleTask = null;
        }
    }

    public World resolveDropWorld() {
        String name = plugin.getConfig().getString("world-loot.supply-drop.world", "world");
        World w = Bukkit.getWorld(name);
        if (w != null) return w;
        for (World candidate : Bukkit.getWorlds()) {
            if (candidate.getEnvironment() == World.Environment.NORMAL) {
                return candidate;
            }
        }
        return Bukkit.getWorlds().isEmpty() ? null : Bukkit.getWorlds().get(0);
    }

    public Location spawnSupplyDropNow(World world) {
        if (world == null) return null;
        int radius = Math.max(100, plugin.getConfig().getInt("world-loot.supply-drop.radius-blocks", 1200));
        Location spawn = world.getSpawnLocation();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        Location chosen = null;
        for (int attempt = 0; attempt < 25; attempt++) {
            int x = spawn.getBlockX() + rng.nextInt(-radius, radius + 1);
            int z = spawn.getBlockZ() + rng.nextInt(-radius, radius + 1);
            Block surface = world.getHighestBlockAt(x, z);
            Material surfaceType = surface.getType();
            if (surfaceType.isSolid() && surfaceType != Material.LAVA && surfaceType != Material.WATER && surfaceType != Material.CACTUS) {
                Block above = surface.getRelative(0, 1, 0);
                if (above.getType().isAir()) {
                    chosen = above.getLocation();
                    break;
                }
            }
        }
        if (chosen == null) {
            Block fallback = world.getHighestBlockAt(spawn.getBlockX() + 12, spawn.getBlockZ() + 12);
            chosen = fallback.getRelative(0, 1, 0).getLocation();
        }

        Block chestBlock = chosen.getBlock();
        chestBlock.setType(Material.CHEST);
        if (chestBlock.getState() instanceof Chest chest) {
            chest.customName(Component.text("Rương Kho Báu Sự Kiện (Supply Drop)", NamedTextColor.GOLD));
            chest.update();

            Inventory inv = chest.getBlockInventory();
            DevilFruit fruit = fruitManager.getWeightedRandomFruit();
            if (fruit != null) {
                inv.setItem(13, itemFactory.createPhysicalFruitItem(fruit));
            } else {
                inv.setItem(13, itemFactory.createSeaPrismEssenceItem());
            }

            double essenceChance = plugin.getConfig().getDouble("world-loot.supply-drop.seaprism-essence-chance", 0.50);
            if (rng.nextDouble() < essenceChance) {
                inv.setItem(11, itemFactory.createSeaPrismEssenceItem());
            }

            double scrollChance = plugin.getConfig().getDouble("world-loot.supply-drop.conqueror-scroll-chance", 0.35);
            if (rng.nextDouble() < scrollChance) {
                inv.setItem(15, itemFactory.createConquerorScrollItem());
            }

            inv.setItem(4, new ItemStack(Material.GOLDEN_APPLE, rng.nextInt(2, 5)));
            inv.setItem(22, new ItemStack(Material.DIAMOND, rng.nextInt(4, 11)));
        }

        final Location dropLoc = chosen.clone().add(0.5, 0.5, 0.5);
        Bukkit.broadcast(Component.text("========================================", NamedTextColor.GOLD));
        Bukkit.broadcast(plugin.prefix().append(
                Component.text("RƯƠNG SỰ KIỆN (SUPPLY DROP) VỪA RƠI XUỐNG!", NamedTextColor.GOLD)
        ));
        Bukkit.broadcast(Component.text(
                String.format("  Tọa độ: X=%d, Y=%d, Z=%d (Thế giới: %s)",
                        chosen.getBlockX(), chosen.getBlockY(), chosen.getBlockZ(), world.getName()),
                NamedTextColor.AQUA
        ));
        Bukkit.broadcast(Component.text("  Bên trong chứa Trái Ác Quỷ hiếm & kho báu! Mau tới tranh giành!", NamedTextColor.YELLOW));
        Bukkit.broadcast(Component.text("========================================", NamedTextColor.GOLD));

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.playSound(p.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.5f, 1.25f);
        }

        // Cột hiệu ứng hạt ánh sáng định vị trong 60 giây
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (ticks >= 120 || chestBlock.getType() != Material.CHEST) {
                    cancel();
                    return;
                }
                for (double y = 0.5; y <= 14.0; y += 1.5) {
                    world.spawnParticle(Particle.TOTEM_OF_UNDYING, dropLoc.clone().add(0, y, 0), 3, 0.2, 0.2, 0.2, 0.02);
                }
                ticks++;
            }
        }.runTaskTimer(plugin, 0L, 10L);

        return chosen;
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/listener/WorldLootListener.java',
      language: 'java',
      category: 'java',
      description: 'Xử lý tiến trình giết quái/Boss/PvP, chống farm Thông Thạo từ lồng Spawner (-90%), rơi vật phẩm từ Boss/Drowned và chèn Trái Ác Quỷ vào rương End City/Bastion/Ancient City/Trial Chambers.',
      content: `package com.onepiece.fruits.listener;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.manager.FruitManager;
import com.onepiece.fruits.manager.ItemFactory;
import com.onepiece.fruits.manager.ProgressionManager;
import com.onepiece.fruits.model.PlayerProfile;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Container;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.world.LootGenerateEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.EventExecutor;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Level;

public final class WorldLootListener implements Listener {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final ItemFactory itemFactory;
    private final ProgressionManager progressionManager;
    private final NamespacedKey keyFromSpawner;
    private final NamespacedKey keyLastSkillCaster;
    private final NamespacedKey keyLastSkillTime;
    private final NamespacedKey keyNpcRole;
    private boolean betterStructuresHooked = false;

    public WorldLootListener(OnePiecePlugin plugin, FruitManager fruitManager,
                             ItemFactory itemFactory, ProgressionManager progressionManager) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.itemFactory = itemFactory;
        this.progressionManager = progressionManager;
        this.keyFromSpawner = new NamespacedKey(plugin, "from_spawner");
        this.keyLastSkillCaster = new NamespacedKey(plugin, "last_skill_caster");
        this.keyLastSkillTime = new NamespacedKey(plugin, "last_skill_time");
        this.keyNpcRole = new NamespacedKey(plugin, "op_npc_role");
    }

    /**
     * Tự động kết nối sự kiện ChestFillEvent của plugin BetterStructures (bằng reflection không cần phụ thuộc biên dịch).
     */
    public boolean registerBetterStructuresHook() {
        if (betterStructuresHooked) {
            return true;
        }
        if (Bukkit.getPluginManager().getPlugin("BetterStructures") == null) {
            return false;
        }
        try {
            Class<?> rawEventClass = Class.forName("com.magmaguy.betterstructures.api.ChestFillEvent");
            Class<? extends Event> chestFillEventClass = rawEventClass.asSubclass(Event.class);
            Method getContainerMethod = rawEventClass.getMethod("getContainer");
            Method getTreasureFilenameMethod = rawEventClass.getMethod("getTreasureConfigFilename");

            EventExecutor executor = (listener, event) -> {
                if (!chestFillEventClass.isInstance(event)) {
                    return;
                }
                handleBetterStructuresChestFill(event, getContainerMethod, getTreasureFilenameMethod);
            };

            Bukkit.getPluginManager().registerEvent(
                    chestFillEventClass,
                    this,
                    EventPriority.NORMAL,
                    executor,
                    plugin,
                    true
            );
            this.betterStructuresHooked = true;
            plugin.getLogger().info("[BetterStructures] Đã tự động tích hợp rương loot BetterStructures (Trái Ác Quỷ & Tinh Chất Đá Biển)!");
            return true;
        } catch (Throwable ex) {
            plugin.getLogger().log(Level.WARNING, "[BetterStructures] Phát hiện BetterStructures nhưng không thể đăng ký ChestFillEvent: " + ex.getMessage());
            return false;
        }
    }

    private void handleBetterStructuresChestFill(Event event, Method getContainerMethod, Method getTreasureFilenameMethod) {
        if (!plugin.getConfig().getBoolean("better-structures.enabled", true)) {
            return;
        }
        try {
            Object containerObj = getContainerMethod.invoke(event);
            if (!(containerObj instanceof Container container)) {
                return;
            }
            Object filenameObj = getTreasureFilenameMethod.invoke(event);
            String treasureFile = filenameObj != null ? filenameObj.toString().toLowerCase(Locale.ROOT) : "";

            List<String> filters = plugin.getConfig().getStringList("better-structures.treasure-filter");
            if (!filters.isEmpty()) {
                boolean matched = false;
                for (String f : filters) {
                    if (f != null && !f.isBlank() && treasureFile.contains(f.trim().toLowerCase(Locale.ROOT))) {
                        matched = true;
                        break;
                    }
                }
                if (!matched) {
                    return;
                }
            }

            Inventory snapshotInv = container.getSnapshotInventory();
            ThreadLocalRandom rng = ThreadLocalRandom.current();

            double fruitChance = plugin.getConfig().getDouble("better-structures.fruit-chance", 0.14);
            if (fruitChance > 0.0 && rng.nextDouble() < fruitChance) {
                DevilFruit fruit = fruitManager.getWeightedRandomFruit();
                if (fruit != null) {
                    addToRandomEmptySlot(snapshotInv, itemFactory.createPhysicalFruitItem(fruit), rng);
                }
            }

            double seaprismChance = plugin.getConfig().getDouble("better-structures.seaprism-chance", 0.22);
            if (seaprismChance > 0.0 && rng.nextDouble() < seaprismChance) {
                int maxAmt = Math.max(1, Math.min(16, plugin.getConfig().getInt("better-structures.seaprism-max-amount", 2)));
                int count = rng.nextInt(1, maxAmt + 1);
                ItemStack essence = itemFactory.createSeaPrismEssenceItem();
                essence.setAmount(count);
                addToRandomEmptySlot(snapshotInv, essence, rng);
            }

            double scrollChance = plugin.getConfig().getDouble("better-structures.conqueror-scroll-chance", 0.03);
            if (scrollChance > 0.0 && rng.nextDouble() < scrollChance) {
                addToRandomEmptySlot(snapshotInv, itemFactory.createConquerorScrollItem(), rng);
            }
        } catch (Throwable ex) {
            plugin.getLogger().log(Level.WARNING, "[BetterStructures] Lỗi khi chèn vật phẩm One Piece vào rương: " + ex.getMessage());
        }
    }

    private static void addToRandomEmptySlot(Inventory inv, ItemStack item, ThreadLocalRandom rng) {
        if (inv == null || item == null) return;
        List<Integer> emptySlots = new ArrayList<>();
        int size = inv.getSize();
        for (int i = 0; i < size; i++) {
            ItemStack cur = inv.getItem(i);
            if (cur == null || cur.getType().isAir()) {
                emptySlots.add(i);
            }
        }
        if (!emptySlots.isEmpty()) {
            int slot = emptySlots.get(rng.nextInt(emptySlots.size()));
            inv.setItem(slot, item);
        } else {
            inv.addItem(item);
        }
    }

    /**
     * Đánh dấu quái sinh ra từ lồng Spawner để giảm 90% điểm Thông Thạo Trái (chống máy farm AFK).
     */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SPAWNER) {
            event.getEntity().getPersistentDataContainer().set(keyFromSpawner, PersistentDataType.BYTE, (byte) 1);
        }
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityDeath(EntityDeathEvent event) {
        LivingEntity victim = event.getEntity();
        Player killer = victim.getKiller();
        if (killer == null || killer.equals(victim)) {
            return;
        }
        PlayerProfile profile = fruitManager.getCachedProfile(killer.getUniqueId());
        if (profile == null) return;

        PersistentDataContainer pdc = victim.getPersistentDataContainer();
        boolean fromSpawner = pdc.has(keyFromSpawner, PersistentDataType.BYTE);
        EntityType type = victim.getType();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        // 1. Tính Kinh Nghiệm Nhân Vật & Đếm quái hạ gục (Mở khóa Haki Vũ Trang)
        double charXp = computeCharacterXp(victim);
        progressionManager.addCharacterXp(killer, profile, charXp);
        if (!(victim instanceof Player)) {
            progressionManager.recordMobKill(killer, profile);
        }

        // 2. Cấp Thông Thạo Trái: CHỈ TĂNG khi kết liễu bằng chiêu thức của Trái Ác Quỷ (giảm 90% nếu từ Spawner)
        String lastCaster = pdc.get(keyLastSkillCaster, PersistentDataType.STRING);
        Long lastTime = pdc.get(keyLastSkillTime, PersistentDataType.LONG);
        if (lastCaster != null && lastTime != null
                && lastCaster.equals(killer.getUniqueId().toString())
                && (System.currentTimeMillis() - lastTime) <= 4_500L) {
            double masteryXp = computeMasteryXp(victim);
            progressionManager.addFruitMasteryXp(killer, profile, masteryXp, fromSpawner);
        }

        // 2a. Ghi nhận tiêu diệt quái / Boss / PvP cho Nhiệm Vụ Chủng Tộc & rơi Nguyên Liệu Tiến Hóa Tộc
        if (plugin.getRaceManager() != null) {
            plugin.getRaceManager().recordMobOrBossKill(killer, profile, victim);
            if (!fromSpawner && profile.hasRace()) {
                com.onepiece.fruits.race.RaceType activeRace = com.onepiece.fruits.race.RaceType.fromId(profile.getRaceId());
                if (activeRace != null) {
                    boolean majorBoss = type == EntityType.WITHER || type == EntityType.WARDEN || type == EntityType.ELDER_GUARDIAN;
                    if (majorBoss) {
                        event.getDrops().add(itemFactory.createRaceMaterialItem(activeRace.getMaterialId(), activeRace.getMaterialName(), rng.nextInt(2, 5)));
                    } else if (!(victim instanceof Player) && rng.nextDouble() < 0.18) {
                        event.getDrops().add(itemFactory.createRaceMaterialItem(activeRace.getMaterialId(), activeRace.getMaterialName(), 1));
                    }
                }
            }
        }

        // 2b. Xử lý NPC Cướp Biển & Hải Quân (Thưởng Bounty + Rơi Dao, Súng & Đạn CỰC HIẾM)
        String npcRole = pdc.get(keyNpcRole, PersistentDataType.STRING);
        if (npcRole != null) {
            event.getDrops().clear();
            handleOnePieceNpcDrops(event, killer, profile, npcRole, rng);
            if (profile.hasRace() && ("pirate_captain".equals(npcRole) || "marine_captain".equals(npcRole))) {
                com.onepiece.fruits.race.RaceType activeRace = com.onepiece.fruits.race.RaceType.fromId(profile.getRaceId());
                if (activeRace != null) {
                    event.getDrops().add(itemFactory.createRaceMaterialItem(activeRace.getMaterialId(), activeRace.getMaterialName(), rng.nextInt(2, 4)));
                }
            }
            return;
        }

        // 3. Rơi Trái Ác Quỷ, Cuộn Haki Bá Vương, Tinh Chất Đá Biển & Tiền Truy Nã từ Boss / Quái Biển / PvP
        if (type == EntityType.WITHER) {
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.wither-fruit-chance", 0.35)) {
                DevilFruit dropFruit = fruitManager.getWeightedRandomFruit();
                if (dropFruit != null) event.getDrops().add(itemFactory.createPhysicalFruitItem(dropFruit));
            }
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.wither-conqueror-chance", 0.25)) {
                event.getDrops().add(itemFactory.createConquerorScrollItem());
            }
            long reward = plugin.getConfig().getLong("bounty.wither-reward", 50_000_000L);
            progressionManager.awardBounty(killer, profile, reward, "Hạ gục Boss Wither");
        } else if (type == EntityType.WARDEN) {
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.warden-fruit-chance", 0.35)) {
                DevilFruit dropFruit = fruitManager.getWeightedRandomFruit();
                if (dropFruit != null) event.getDrops().add(itemFactory.createPhysicalFruitItem(dropFruit));
            }
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.warden-conqueror-chance", 0.30)) {
                event.getDrops().add(itemFactory.createConquerorScrollItem());
            }
            long reward = plugin.getConfig().getLong("bounty.warden-reward", 75_000_000L);
            progressionManager.awardBounty(killer, profile, reward, "Hạ gục Boss Warden");
        } else if (type == EntityType.ELDER_GUARDIAN) {
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.elder-guardian-fruit-chance", 0.25)) {
                DevilFruit dropFruit = fruitManager.getWeightedRandomFruit();
                if (dropFruit != null) event.getDrops().add(itemFactory.createPhysicalFruitItem(dropFruit));
            }
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.elder-guardian-conqueror-chance", 0.15)) {
                event.getDrops().add(itemFactory.createConquerorScrollItem());
            }
            if (rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.elder-guardian-seaprism-chance", 0.45)) {
                event.getDrops().add(itemFactory.createSeaPrismEssenceItem());
            }
            long reward = plugin.getConfig().getLong("bounty.elder-guardian-reward", 30_000_000L);
            progressionManager.awardBounty(killer, profile, reward, "Hạ gục Elder Guardian");
        } else if (type == EntityType.DROWNED) {
            if (!fromSpawner && rng.nextDouble() < plugin.getConfig().getDouble("world-loot.boss-drops.drowned-seaprism-chance", 0.03)) {
                event.getDrops().add(itemFactory.createSeaPrismEssenceItem());
            }
        } else if (victim instanceof Player defeatedPlayer) {
            long basePvp = plugin.getConfig().getLong("bounty.pvp-base-reward", 10_000_000L);
            PlayerProfile victimProfile = fruitManager.getCachedProfile(defeatedPlayer.getUniqueId());
            long bonus = victimProfile != null ? Math.min(50_000_000L, victimProfile.getBounty() / 10L) : 0L;
            progressionManager.awardBounty(killer, profile, basePvp + bonus, "Chiến thắng PvP trước " + defeatedPlayer.getName());
        }
    }

    private void handleOnePieceNpcDrops(EntityDeathEvent event, Player killer, PlayerProfile profile,
                                        String role, ThreadLocalRandom rng) {
        // Nguyên liệu & lương thực cơ bản từ chiến đấu
        if (rng.nextDouble() < 0.45) {
            event.getDrops().add(new ItemStack(rng.nextBoolean() ? Material.BREAD : Material.COOKED_COD, rng.nextInt(1, 3)));
        }
        if (rng.nextDouble() < 0.35) {
            event.getDrops().add(new ItemStack(rng.nextBoolean() ? Material.IRON_NUGGET : Material.GOLD_NUGGET, rng.nextInt(2, 6)));
        }

        double daggerChance = plugin.getConfig().getDouble("weapons.loot.npc-pirate-dagger-chance", 0.14);
        double bulletChance = plugin.getConfig().getDouble("weapons.loot.npc-bullet-chance", 0.08);
        double capBulletChance = plugin.getConfig().getDouble("weapons.loot.npc-captain-bullet-chance", 0.15);

        switch (role) {
            case "pirate_dagger" -> {
                progressionManager.awardBounty(killer, profile, 1_500_000L, "Hạ gục Cướp Biển");
                if (rng.nextDouble() < daggerChance) {
                    event.getDrops().add(itemFactory.createPirateDaggerItem());
                }
            }
            case "pirate_gunner" -> {
                progressionManager.awardBounty(killer, profile, 2_500_000L, "Hạ gục Xạ Thủ Cướp Biển");
                if (rng.nextDouble() < plugin.getConfig().getDouble("weapons.loot.npc-gunner-pistol-chance", 0.02)) {
                    event.getDrops().add(itemFactory.createFlintlockPistolItem());
                }
                if (rng.nextDouble() < bulletChance) {
                    event.getDrops().add(itemFactory.createLeadBulletItem(rng.nextInt(1, 3)));
                }
            }
            case "pirate_captain" -> {
                progressionManager.awardBounty(killer, profile, 18_000_000L, "Hạ gục Thuyền Trưởng Hải Tặc");
                event.getDrops().add(new ItemStack(Material.GOLD_INGOT, rng.nextInt(3, 8)));
                if (rng.nextDouble() < 0.30) {
                    event.getDrops().add(itemFactory.createPirateDaggerItem());
                }
                if (rng.nextDouble() < plugin.getConfig().getDouble("weapons.loot.npc-captain-pistol-chance", 0.055)) {
                    event.getDrops().add(itemFactory.createFlintlockPistolItem());
                }
                if (rng.nextDouble() < capBulletChance) {
                    event.getDrops().add(itemFactory.createLeadBulletItem(rng.nextInt(2, 5)));
                }
                if (rng.nextDouble() < 0.18) {
                    DevilFruit dropFruit = fruitManager.getWeightedRandomFruit();
                    if (dropFruit != null) event.getDrops().add(itemFactory.createPhysicalFruitItem(dropFruit));
                }
                if (rng.nextDouble() < 0.20) {
                    event.getDrops().add(itemFactory.createSeaPrismEssenceItem());
                }
            }
            case "marine_rifleman" -> {
                progressionManager.awardBounty(killer, profile, 2_500_000L, "Hạ gục Lính Hải Quân");
                if (rng.nextDouble() < plugin.getConfig().getDouble("weapons.loot.npc-marine-musket-chance", 0.02)) {
                    event.getDrops().add(itemFactory.createMarineMusketItem());
                }
                if (rng.nextDouble() < bulletChance) {
                    event.getDrops().add(itemFactory.createLeadBulletItem(rng.nextInt(1, 3)));
                }
            }
            case "marine_officer" -> {
                progressionManager.awardBounty(killer, profile, 6_000_000L, "Hạ gục Sĩ Quan Hải Quân");
                event.getDrops().add(new ItemStack(Material.IRON_INGOT, rng.nextInt(2, 5)));
                if (rng.nextDouble() < plugin.getConfig().getDouble("weapons.loot.npc-officer-musket-chance", 0.035)) {
                    event.getDrops().add(itemFactory.createMarineMusketItem());
                }
                if (rng.nextDouble() < bulletChance * 1.4) {
                    event.getDrops().add(itemFactory.createLeadBulletItem(rng.nextInt(1, 4)));
                }
                if (rng.nextDouble() < 0.12) {
                    event.getDrops().add(itemFactory.createSeaPrismEssenceItem());
                }
            }
            case "marine_captain" -> {
                progressionManager.awardBounty(killer, profile, 22_000_000L, "Hạ gục Đại Tá Hải Quân");
                event.getDrops().add(new ItemStack(Material.DIAMOND, rng.nextInt(1, 4)));
                if (rng.nextDouble() < plugin.getConfig().getDouble("weapons.loot.npc-marine-captain-musket-chance", 0.06)) {
                    event.getDrops().add(itemFactory.createMarineMusketItem());
                }
                if (rng.nextDouble() < capBulletChance) {
                    event.getDrops().add(itemFactory.createLeadBulletItem(rng.nextInt(2, 6)));
                }
                if (rng.nextDouble() < 0.32) {
                    event.getDrops().add(itemFactory.createSeaPrismEssenceItem());
                }
                if (rng.nextDouble() < 0.15) {
                    DevilFruit dropFruit = fruitManager.getWeightedRandomFruit();
                    if (dropFruit != null) event.getDrops().add(itemFactory.createPhysicalFruitItem(dropFruit));
                }
            }
            default -> {
            }
        }
    }

    /**
     * Rương tự nhiên độ khó cao: End City, Bastion, Ancient City, Trial Chambers (KHÔNG chèn vào rương làng).
     */
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onLootGenerate(LootGenerateEvent event) {
        String key = event.getLootTable().getKey().getKey().toLowerCase();
        if (key.contains("village")) {
            return;
        }
        boolean highTierChest = key.contains("end_city_treasure")
                || key.contains("bastion_")
                || key.contains("ancient_city")
                || key.contains("trial_chambers");
        if (!highTierChest) {
            return;
        }
        double chance = plugin.getConfig().getDouble("world-loot.structure-chest-fruit-chance", 0.08);
        if (ThreadLocalRandom.current().nextDouble() < chance) {
            DevilFruit fruit = fruitManager.getWeightedRandomFruit();
            if (fruit != null) {
                event.getLoot().add(itemFactory.createPhysicalFruitItem(fruit));
            }
        }
    }

    private double computeCharacterXp(LivingEntity victim) {
        return switch (victim.getType()) {
            case WITHER -> 450.0;
            case WARDEN -> 600.0;
            case ELDER_GUARDIAN -> 300.0;
            case ENDER_DRAGON -> 800.0;
            case PLAYER -> 120.0;
            default -> {
                AttributeInstance attr = victim.getAttribute(Attribute.MAX_HEALTH);
                double hp = attr != null ? attr.getValue() : 20.0;
                yield Math.max(12.0, Math.min(85.0, hp * 0.9));
            }
        };
    }

    private double computeMasteryXp(LivingEntity victim) {
        return switch (victim.getType()) {
            case WITHER -> 280.0;
            case WARDEN -> 360.0;
            case ELDER_GUARDIAN -> 200.0;
            case ENDER_DRAGON -> 420.0;
            case PLAYER -> 90.0;
            default -> {
                AttributeInstance attr = victim.getAttribute(Attribute.MAX_HEALTH);
                double hp = attr != null ? attr.getValue() : 20.0;
                yield Math.max(10.0, Math.min(65.0, hp * 0.75));
            }
        };
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/command/StatsCommand.java',
      language: 'java',
      category: 'java',
      description: 'Lệnh /stats (bí danh /skill) mở Bảng Kỹ Năng & Thuộc Tính 27 ô.',
      content: `package com.onepiece.fruits.command;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.gui.StatsGUI;
import com.onepiece.fruits.manager.FruitManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class StatsCommand implements CommandExecutor {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final StatsGUI statsGUI;

    public StatsCommand(OnePiecePlugin plugin, FruitManager fruitManager, StatsGUI statsGUI) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.statsGUI = statsGUI;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể mở Bảng Thuộc Tính (/stats).");
            return true;
        }
        statsGUI.open(player);
        return true;
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/command/ShopCommand.java',
      language: 'java',
      category: 'java',
      description: 'Lệnh /shop mở Cửa Hàng Sinh Tồn mua Tinh Chất Đá Biển.',
      content: `package com.onepiece.fruits.command;

import com.onepiece.fruits.gui.ShopGUI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class ShopCommand implements CommandExecutor {

    private final ShopGUI shopGUI;

    public ShopCommand(ShopGUI shopGUI) {
        this.shopGUI = shopGUI;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể mở Cửa Hàng (/shop).");
            return true;
        }
        shopGUI.open(player);
        return true;
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/command/BountyCommand.java',
      language: 'java',
      category: 'java',
      description: 'Lệnh /bounty và /bounty top xem Tiền Truy Nã cá nhân và Bảng Xếp Hạng Top 10 Hải Tặc từ SQLite.',
      content: `package com.onepiece.fruits.command;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.manager.FruitManager;
import com.onepiece.fruits.manager.ProgressionManager;
import com.onepiece.fruits.model.PlayerProfile;
import com.onepiece.fruits.storage.SQLiteStorage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public final class BountyCommand implements CommandExecutor, TabCompleter {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final SQLiteStorage storage;

    public BountyCommand(OnePiecePlugin plugin, FruitManager fruitManager, SQLiteStorage storage) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.storage = storage;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length >= 1 && args[0].equalsIgnoreCase("top")) {
            showTopBounties(sender);
            return true;
        }

        Player target;
        if (args.length >= 1) {
            target = Bukkit.getPlayerExact(args[0]);
            if (target == null) {
                sender.sendMessage(plugin.prefix().append(
                        Component.text("Không tìm thấy người chơi online: " + args[0], NamedTextColor.RED)
                ));
                return true;
            }
        } else if (sender instanceof Player p) {
            target = p;
        } else {
            showTopBounties(sender);
            return true;
        }

        PlayerProfile profile = fruitManager.getCachedProfile(target.getUniqueId());
        if (profile == null) {
            sender.sendMessage(plugin.prefix().append(Component.text("Đang tải dữ liệu truy nã...", NamedTextColor.YELLOW)));
            return true;
        }

        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());
        sender.sendMessage(Component.text("====== LỆNH TRUY NÃ (WANTED) ======", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("• Hải tặc: ", NamedTextColor.GRAY)
                .append(Component.text(target.getName(), NamedTextColor.WHITE))
                .append(Component.text(" (Lv." + profile.getCharacterLevel() + ")", NamedTextColor.GREEN)));
        sender.sendMessage(Component.text("• Trái Ác Quỷ: ", NamedTextColor.GRAY)
                .append(fruit != null
                        ? Component.text(fruit.getJapaneseName(), fruit.getType().getColor())
                        : Component.text("Không có", NamedTextColor.AQUA)));
        sender.sendMessage(Component.text("• Mức Truy Nã: ", NamedTextColor.GRAY)
                .append(Component.text(ProgressionManager.formatBounty(profile.getBounty()), NamedTextColor.GOLD)));
        sender.sendMessage(Component.text("Gõ /bounty top để xem Top 10 Hải Tặc toàn server!", NamedTextColor.DARK_GRAY));
        return true;
    }

    private void showTopBounties(CommandSender sender) {
        storage.loadTopBountiesAsync(10).thenAccept(entries ->
                Bukkit.getScheduler().runTask(plugin, () -> {
                    sender.sendMessage(Component.text("====== TOP 10 TIỀN TRUY NÃ ĐẠI HẢI TRÌNH ======", NamedTextColor.GOLD));
                    if (entries.isEmpty()) {
                        sender.sendMessage(Component.text("Chưa có hải tặc nào bị truy nã! Hãy săn Boss hoặc PvP để ghi danh.", NamedTextColor.GRAY));
                        return;
                    }
                    int rank = 1;
                    for (SQLiteStorage.BountyEntry entry : entries) {
                        DevilFruit fruit = fruitManager.getFruit(entry.fruitId());
                        String fruitLabel = fruit != null ? fruit.getJapaneseName() : "Không trái";
                        NamedTextColor rankColor = rank == 1 ? NamedTextColor.GOLD
                                : (rank == 2 ? NamedTextColor.AQUA : (rank == 3 ? NamedTextColor.GREEN : NamedTextColor.WHITE));
                        sender.sendMessage(Component.text("#" + rank + " ", rankColor)
                                .append(Component.text(entry.playerName(), NamedTextColor.WHITE))
                                .append(Component.text(" — " + ProgressionManager.formatBounty(entry.bounty()), NamedTextColor.YELLOW))
                                .append(Component.text(" (" + fruitLabel + " · Lv." + entry.characterLevel() + ")", NamedTextColor.GRAY)));
                        rank++;
                    }
                })
        );
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            String p = args[0].toLowerCase();
            List<String> out = new ArrayList<>();
            if ("top".startsWith(p)) out.add("top");
            for (Player pl : Bukkit.getOnlinePlayers()) {
                if (pl.getName().toLowerCase().startsWith(p)) {
                    out.add(pl.getName());
                }
            }
            return out;
        }
        return List.of();
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/manager/ResourcePackManager.java',
      language: 'java',
      category: 'java',
      description: 'Quản lý tự động nạp Resource Pack khi vào server cho PC (Adventure add/sendResourcePacks kèm URL cố định + SHA-1) và tự đồng bộ .mcpack + mapping sang Geyser cho PE.',
      content: `package com.onepiece.fruits.manager;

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
            plugin.getLogger().warning("[OnePiecePack] Lưu ý: Hãy đảm bảo 'enable-custom-content: true' trong " + geyserDir.getPath() + "/config.yml để PE hiển thị đầy đủ 892 hình ảnh!");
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
            for (String line : content.split("\\\\r?\\\\n")) {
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
                    Component.text("Đang kiểm tra máy chủ tải gói tài nguyên OnePieceFruits (892 hình ảnh 16x16)...", NamedTextColor.YELLOW)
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
                    "Tải gói tài nguyên OnePieceFruits (892 hình ảnh Trái Ác Quỷ, Chiêu, Chủng Tộc, Vũ Khí & Haki 16x16)?"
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
                        Component.text("✔ Đã tự động nạp gói tài nguyên OnePieceFruits (892 hình ảnh 16x16)!", NamedTextColor.GREEN)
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
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/command/PackCommand.java',
      language: 'java',
      category: 'java',
      description: 'Lệnh /pack cho phép người chơi PC kích hoạt tải lại gói tài nguyên ngay trong game hoặc kiểm tra trạng thái gói PE.',
      content: `package com.onepiece.fruits.command;

import com.onepiece.fruits.manager.ResourcePackManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class PackCommand implements CommandExecutor {

    private final ResourcePackManager resourcePackManager;

    public PackCommand(ResourcePackManager resourcePackManager) {
        this.resourcePackManager = resourcePackManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể dùng /pack. Admin hãy dùng /opadmin pack status.");
            return true;
        }
        resourcePackManager.sendPackToPlayer(player, true);
        return true;
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/manager/ScoreboardManager.java',
      language: 'java',
      category: 'java',
      description: 'Bảng chỉ số cạnh phải màn hình (Sidebar Scoreboard) chống nhấp nháy bằng Team prefix cho PC & PE, hiển thị đầy đủ chỉ số, Haki, Truy Nã và đếm ngược hồi chiêu trực tiếp.',
      content: `package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.model.PlayerProfile;
import io.papermc.paper.scoreboard.numbers.NumberFormat;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ScoreboardManager {

    private static final String OBJECTIVE_NAME = "op_sidebar";
    private static final String[] LINE_ENTRIES = {
            "§0§r", "§1§r", "§2§r", "§3§r", "§4§r",
            "§5§r", "§6§r", "§7§r", "§8§r", "§9§r",
            "§a§r", "§b§r", "§c§r", "§d§r", "§e§r"
    };

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final Map<UUID, Scoreboard> playerBoards = new ConcurrentHashMap<>();
    private final Set<UUID> hiddenPlayers = ConcurrentHashMap.newKeySet();
    private final Map<String, NamedTextColor> glowColors = new ConcurrentHashMap<>();
    private static final List<NamedTextColor> GLOW_PALETTE = List.of(
            NamedTextColor.WHITE, NamedTextColor.GOLD, NamedTextColor.YELLOW,
            NamedTextColor.AQUA, NamedTextColor.RED, NamedTextColor.DARK_RED,
            NamedTextColor.LIGHT_PURPLE, NamedTextColor.DARK_PURPLE,
            NamedTextColor.GREEN, NamedTextColor.GRAY
    );

    public ScoreboardManager(OnePiecePlugin plugin, FruitManager fruitManager) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
    }

    public boolean isEnabledGlobally() {
        return plugin.getConfig().getBoolean("sidebar.enabled", true);
    }

    public boolean isHidden(UUID uuid) {
        return hiddenPlayers.contains(uuid);
    }

    public boolean toggleBoard(Player player) {
        UUID id = player.getUniqueId();
        if (hiddenPlayers.contains(id)) {
            hiddenPlayers.remove(id);
            PlayerProfile profile = fruitManager.getCachedProfile(id);
            if (profile != null) {
                updatePlayer(player, profile);
            }
            return true;
        } else {
            hiddenPlayers.add(id);
            removePlayerBoardOnly(player);
            return false;
        }
    }

    public void updatePlayer(Player player, PlayerProfile profile) {
        if (player == null || !player.isOnline() || profile == null) {
            return;
        }
        if (!isEnabledGlobally() || hiddenPlayers.contains(player.getUniqueId())) {
            if (playerBoards.containsKey(player.getUniqueId())) {
                removePlayerBoardOnly(player);
            }
            return;
        }

        org.bukkit.scoreboard.ScoreboardManager bukkitMgr = Bukkit.getScoreboardManager();
        if (bukkitMgr == null) {
            return;
        }

        Scoreboard board = playerBoards.computeIfAbsent(player.getUniqueId(), uuid -> createBoard(bukkitMgr));
        Objective obj = board.getObjective(OBJECTIVE_NAME);
        if (obj == null) {
            board = createBoard(bukkitMgr);
            playerBoards.put(player.getUniqueId(), board);
            obj = board.getObjective(OBJECTIVE_NAME);
            if (obj == null) return;
        }

        if (player.getScoreboard() != board) {
            player.setScoreboard(board);
        }

        List<Component> lines = buildLines(profile);
        int maxLines = Math.min(lines.size(), LINE_ENTRIES.length);

        for (int i = 0; i < LINE_ENTRIES.length; i++) {
            String entry = LINE_ENTRIES[i];
            Team team = board.getTeam("op_ln_" + i);
            if (i < maxLines) {
                if (team == null) {
                    team = board.registerNewTeam("op_ln_" + i);
                    team.addEntry(entry);
                }
                team.prefix(lines.get(i));
                obj.getScore(entry).setScore(maxLines - i);
            } else {
                board.resetScores(entry);
            }
        }
    }

    /**
     * Đồng bộ màu phát sáng (Glowing Team Color) của người chơi đang biến hình lên TOÀN BỘ bảng Scoreboard cá nhân & Main Scoreboard
     * để cả bản thân lẫn mọi người chơi khác đều nhìn thấy viền hào quang đúng màu dạng biến hình!
     */
    public void syncPlayerGlowColor(Player target, NamedTextColor color) {
        if (target == null) return;
        String playerName = target.getName();
        if (color == null) {
            clearPlayerGlow(playerName);
            return;
        }
        NamedTextColor prev = glowColors.get(playerName);
        if (color.equals(prev)) {
            return;
        }
        glowColors.put(playerName, color);
        org.bukkit.scoreboard.ScoreboardManager bukkitMgr = Bukkit.getScoreboardManager();
        if (bukkitMgr != null) {
            applyGlowToBoard(bukkitMgr.getMainScoreboard(), playerName, color);
        }
        for (Scoreboard board : playerBoards.values()) {
            applyGlowToBoard(board, playerName, color);
        }
    }

    public void clearPlayerGlow(String playerName) {
        if (playerName == null || glowColors.remove(playerName) == null) {
            return;
        }
        org.bukkit.scoreboard.ScoreboardManager bukkitMgr = Bukkit.getScoreboardManager();
        if (bukkitMgr != null) {
            applyGlowToBoard(bukkitMgr.getMainScoreboard(), playerName, null);
        }
        for (Scoreboard board : playerBoards.values()) {
            applyGlowToBoard(board, playerName, null);
        }
    }

    private void applyGlowToBoard(Scoreboard board, String playerName, NamedTextColor color) {
        if (board == null || playerName == null) return;
        String targetTeamName = color != null ? glowTeamName(color) : null;
        for (NamedTextColor paletteColor : GLOW_PALETTE) {
            String tName = glowTeamName(paletteColor);
            Team existing = board.getTeam(tName);
            if (existing != null && !tName.equals(targetTeamName) && existing.hasEntry(playerName)) {
                existing.removeEntry(playerName);
            }
        }
        if (targetTeamName != null) {
            Team team = board.getTeam(targetTeamName);
            if (team == null) {
                team = board.registerNewTeam(targetTeamName);
                team.color(color);
            }
            if (!team.hasEntry(playerName)) {
                team.addEntry(playerName);
            }
        }
    }

    private String glowTeamName(NamedTextColor color) {
        if (NamedTextColor.WHITE.equals(color)) return "op_gl_w";
        if (NamedTextColor.GOLD.equals(color)) return "op_gl_g";
        if (NamedTextColor.YELLOW.equals(color)) return "op_gl_y";
        if (NamedTextColor.AQUA.equals(color)) return "op_gl_a";
        if (NamedTextColor.RED.equals(color)) return "op_gl_r";
        if (NamedTextColor.DARK_RED.equals(color)) return "op_gl_dr";
        if (NamedTextColor.LIGHT_PURPLE.equals(color)) return "op_gl_lp";
        if (NamedTextColor.DARK_PURPLE.equals(color)) return "op_gl_dp";
        if (NamedTextColor.GREEN.equals(color)) return "op_gl_gr";
        return "op_gl_gy";
    }

    private Scoreboard createBoard(org.bukkit.scoreboard.ScoreboardManager bukkitMgr) {
        Scoreboard board = bukkitMgr.getNewScoreboard();
        Component title = Component.text("☠ ONE PIECE RPG ☠", NamedTextColor.GOLD, TextDecoration.BOLD);
        Objective obj = board.registerNewObjective(OBJECTIVE_NAME, Criteria.DUMMY, title);
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);
        obj.numberFormat(NumberFormat.blank());
        for (int i = 0; i < LINE_ENTRIES.length; i++) {
            Team team = board.registerNewTeam("op_ln_" + i);
            team.addEntry(LINE_ENTRIES[i]);
        }
        for (Map.Entry<String, NamedTextColor> entry : glowColors.entrySet()) {
            applyGlowToBoard(board, entry.getKey(), entry.getValue());
        }
        return board;
    }

    private List<Component> buildLines(PlayerProfile profile) {
        List<Component> lines = new ArrayList<>(15);

        // 1. Cấp nhân vật + Điểm tiềm năng
        Component levelLine = Component.text("Cấp: ", NamedTextColor.GRAY)
                .append(Component.text("Lv." + profile.getCharacterLevel(), NamedTextColor.GREEN, TextDecoration.BOLD));
        if (profile.getStatPoints() > 0) {
            levelLine = levelLine.append(Component.text(" (+" + profile.getStatPoints() + "đ)", NamedTextColor.YELLOW));
        }
        lines.add(levelLine);

        // 1b. Chủng Tộc & Bậc Tiến Hóa
        if (profile.hasRace() && plugin.getRaceManager() != null) {
            com.onepiece.fruits.race.RaceType race = com.onepiece.fruits.race.RaceType.fromId(profile.getRaceId());
            if (race != null) {
                com.onepiece.fruits.race.RaceProgress rp = plugin.getRaceManager().getRaceProgress(profile.getUuid(), race.getId());
                String roman = switch (rp.getEvolutionTier()) {
                    case 1 -> "I";
                    case 2 -> "II";
                    case 3 -> "III";
                    default -> "IV";
                };
                lines.add(Component.text("Tộc: ", NamedTextColor.GRAY)
                        .append(Component.text(trimText(race.getViName(), 12) + " [" + roman + "]", race.getColor(), TextDecoration.BOLD)));
            }
        } else {
            lines.add(Component.text("Tộc: ", NamedTextColor.GRAY)
                    .append(Component.text("Chưa chọn (/race)", NamedTextColor.YELLOW)));
        }

        // 2. Trái Ác Quỷ & Thông Thạo
        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());
        if (fruit != null) {
            String fruitTitle = trimText(fruit.getJapaneseName(), 16);
            if ("gomu_gomu".equalsIgnoreCase(fruit.getId())) {
                int g = profile.getActiveGomuGear();
                String gTag = switch (g) {
                    case 2 -> " [G2]";
                    case 3 -> " [G3]";
                    case 4 -> profile.isGomuSnakeman() ? " [G4S]" : " [G4B]";
                    case 5 -> " [G5★]";
                    default -> " [G1]";
                };
                fruitTitle = "Gomu Gomu" + gTag;
            }
            lines.add(Component.text("Trái: ", NamedTextColor.GRAY)
                    .append(Component.text(fruitTitle, fruit.getType().getColor(), TextDecoration.BOLD)));
            int dmgPct = (int) Math.round((profile.getMasteryDamageMultiplier() - 1.0) * 100.0);
            int cdPct = (int) Math.round((1.0 - profile.getMasteryCooldownMultiplier()) * 100.0);
            lines.add(Component.text("TT: ", NamedTextColor.GRAY)
                    .append(Component.text("Lv." + profile.getFruitMastery(), NamedTextColor.GOLD))
                    .append(Component.text(" +" + dmgPct + "%", NamedTextColor.GREEN))
                    .append(Component.text(" -" + cdPct + "%CD", NamedTextColor.AQUA)));
        } else {
            lines.add(Component.text("Trái: ", NamedTextColor.GRAY)
                    .append(Component.text("Chưa có trái", NamedTextColor.WHITE)));
        }

        // 3. Thuộc tính Thể Lực
        lines.add(Component.text("Chỉ số: ", NamedTextColor.GRAY)
                .append(Component.text("V:" + profile.getVitality(), NamedTextColor.RED))
                .append(Component.text(" S:" + profile.getStaminaStat(), NamedTextColor.AQUA))
                .append(Component.text(" M:" + profile.getMeleeStat(), NamedTextColor.YELLOW)));

        // 4. Stamina
        double curSta = profile.getStamina();
        double maxSta = Math.max(1.0, profile.getMaxStamina());
        double ratio = curSta / maxSta;
        NamedTextColor staColor = ratio >= 0.5 ? NamedTextColor.AQUA : (ratio >= 0.25 ? NamedTextColor.YELLOW : NamedTextColor.RED);
        lines.add(Component.text("Stamina: ", NamedTextColor.GRAY)
                .append(Component.text((int) Math.round(curSta) + "/" + (int) Math.round(maxSta), staColor)));

        // 5. Trạng thái Haki gọn 1 dòng
        Component hakiLine = Component.text("Haki: ", NamedTextColor.GRAY)
                .append(hakiTag("VT", profile.isArmamentUnlocked(), profile.isArmamentActive(), NamedTextColor.RED))
                .append(Component.text(" "))
                .append(hakiTag("QS", profile.isObservationUnlocked(), profile.isObservationActive(), NamedTextColor.AQUA))
                .append(Component.text(" "))
                .append(hakiTag("BV", profile.isConquerorUnlocked(), false, NamedTextColor.GOLD));
        lines.add(hakiLine);

        // 6. Tiền Truy Nã
        lines.add(Component.text("Truy Nã: ", NamedTextColor.GRAY)
                .append(Component.text(formatCompactBounty(profile.getBounty()) + " Berry", NamedTextColor.GOLD)));

        // 7. Khu vực Đếm Ngược Hồi Chiêu
        if (profile.isSubmergedInDeepWater()) {
            lines.add(Component.text("⚠ DƯỚI NƯỚC: KHÓA CHIÊU!", NamedTextColor.RED, TextDecoration.BOLD));
        } else {
            lines.add(Component.text("▾ Hồi Chiêu:", NamedTextColor.YELLOW, TextDecoration.BOLD));
        }

        if (fruit != null) {
            List<Skill> activeSkills;
            boolean isGomu = "gomu_gomu".equalsIgnoreCase(fruit.getId());
            if (isGomu) {
                activeSkills = new ArrayList<>();
                for (String sid : com.onepiece.fruits.fruit.ParameciaFruits.getGomuSkillIdsForGear(profile.getActiveGomuGear(), profile.isGomuSnakeman())) {
                    Skill s = fruit.getSkillById(sid);
                    if (s != null) activeSkills.add(s);
                }
            } else {
                activeSkills = fruit.getSkills();
            }
            for (int i = 0; i < activeSkills.size() && lines.size() < LINE_ENTRIES.length; i++) {
                if (!(isGomu && profile.getActiveGomuGear() >= 2) && !profile.isSkillUnlocked(i)) {
                    continue;
                }
                Skill sk = activeSkills.get(i);
                double rem = profile.getRemainingCooldownSeconds(sk.getId());
                String shortName = trimText(shortSkillName(sk.getDisplayName()), 11);
                if (rem > 0.05) {
                    lines.add(Component.text("⏳ C" + (i + 1) + " " + shortName + ": ", NamedTextColor.RED)
                            .append(Component.text(String.format(Locale.US, "%.1fs", rem), NamedTextColor.YELLOW, TextDecoration.BOLD)));
                } else {
                    lines.add(Component.text("✔ C" + (i + 1) + " " + shortName + ": ", NamedTextColor.GREEN)
                            .append(Component.text("OK", NamedTextColor.GREEN, TextDecoration.BOLD)));
                }
            }
        } else {
            lines.add(Component.text("  Chưa có chiêu trái", NamedTextColor.DARK_GRAY));
        }

        // Đếm ngược Kỹ Năng Chủng Tộc đang hồi chiêu (nếu còn dòng trống)
        if (profile.hasRace() && lines.size() < LINE_ENTRIES.length) {
            com.onepiece.fruits.race.RaceType race = com.onepiece.fruits.race.RaceType.fromId(profile.getRaceId());
            if (race != null) {
                for (int slot = 1; slot <= 4 && lines.size() < LINE_ENTRIES.length; slot++) {
                    double rRem = profile.getRemainingCooldownSeconds("race_" + race.getId() + "_" + slot);
                    if (rRem > 0.05) {
                        lines.add(Component.text("⏳ T" + slot + " " + trimText(race.getSkillName(slot), 10) + ": ", race.getColor())
                                .append(Component.text(String.format(Locale.US, "%.1fs", rRem), NamedTextColor.YELLOW, TextDecoration.BOLD)));
                    }
                }
            }
        }

        // Đếm ngược Haki Bá Vương nếu đã mở và đang hồi chiêu
        if (profile.isConquerorUnlocked()) {
            double conqRem = profile.getRemainingCooldownSeconds("haki_conqueror");
            if (conqRem > 0.05 && lines.size() < LINE_ENTRIES.length) {
                lines.add(Component.text("⏳ Bá Vương: ", NamedTextColor.GOLD)
                        .append(Component.text(String.format(Locale.US, "%.1fs", conqRem), NamedTextColor.RED, TextDecoration.BOLD)));
            }
        }

        return lines;
    }

    private Component hakiTag(String label, boolean unlocked, boolean active, NamedTextColor activeColor) {
        if (!unlocked) {
            return Component.text("[" + label + "]", NamedTextColor.DARK_GRAY);
        }
        if (active) {
            return Component.text("[" + label + "★]", activeColor, TextDecoration.BOLD);
        }
        return Component.text("[" + label + "]", NamedTextColor.GREEN);
    }

    private String shortSkillName(String displayName) {
        if (displayName == null) return "";
        int paren = displayName.indexOf('(');
        String base = paren > 0 ? displayName.substring(0, paren).trim() : displayName.trim();
        return base.isEmpty() ? displayName.trim() : base;
    }

    private String trimText(String text, int maxLen) {
        if (text == null) return "";
        if (text.length() <= maxLen) return text;
        return text.substring(0, Math.max(1, maxLen - 1)) + "..";
    }

    private String formatCompactBounty(long bounty) {
        if (bounty >= 1_000_000_000L) {
            return String.format(Locale.US, "%.2fB", bounty / 1_000_000_000.0);
        }
        if (bounty >= 1_000_000L) {
            return String.format(Locale.US, "%.1fM", bounty / 1_000_000.0);
        }
        if (bounty >= 1_000L) {
            return String.format(Locale.US, "%.1fK", bounty / 1_000.0);
        }
        return String.valueOf(Math.max(0L, bounty));
    }

    private void removePlayerBoardOnly(Player player) {
        playerBoards.remove(player.getUniqueId());
        org.bukkit.scoreboard.ScoreboardManager bukkitMgr = Bukkit.getScoreboardManager();
        if (bukkitMgr != null && player.isOnline()) {
            player.setScoreboard(bukkitMgr.getMainScoreboard());
        }
    }

    public void removePlayer(Player player) {
        if (player == null) return;
        clearPlayerGlow(player.getName());
        hiddenPlayers.remove(player.getUniqueId());
        removePlayerBoardOnly(player);
    }

    public void cleanupAll() {
        org.bukkit.scoreboard.ScoreboardManager bukkitMgr = Bukkit.getScoreboardManager();
        if (bukkitMgr != null) {
            Scoreboard main = bukkitMgr.getMainScoreboard();
            for (String playerName : new ArrayList<>(glowColors.keySet())) {
                applyGlowToBoard(main, playerName, null);
            }
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (bukkitMgr != null && playerBoards.containsKey(player.getUniqueId())) {
                player.setScoreboard(bukkitMgr.getMainScoreboard());
            }
        }
        glowColors.clear();
        playerBoards.clear();
        hiddenPlayers.clear();
    }
}
`,
    },
    {
      path: 'src/main/java/com/onepiece/fruits/command/BoardCommand.java',
      language: 'java',
      category: 'java',
      description: 'Lệnh /board (/hud, /sidebar) giúp người chơi PC & PE bật hoặc tắt bảng chỉ số & đếm ngược hồi chiêu ở cạnh màn hình.',
      content: `package com.onepiece.fruits.command;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.manager.ScoreboardManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class BoardCommand implements CommandExecutor {

    private final OnePiecePlugin plugin;
    private final ScoreboardManager scoreboardManager;

    public BoardCommand(OnePiecePlugin plugin, ScoreboardManager scoreboardManager) {
        this.plugin = plugin;
        this.scoreboardManager = scoreboardManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể dùng lệnh /board.");
            return true;
        }
        if (!scoreboardManager.isEnabledGlobally()) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bảng chỉ số cạnh màn hình đang bị tắt trong cấu hình server.", NamedTextColor.YELLOW)
            ));
            return true;
        }
        boolean visible = scoreboardManager.toggleBoard(player);
        if (visible) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Đã BẬT bảng chỉ số & đếm ngược hồi chiêu ở cạnh màn hình!", NamedTextColor.GREEN)
            ));
        } else {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Đã TẮT bảng chỉ số cạnh màn hình. Gõ /board hoặc /hud để bật lại.", NamedTextColor.YELLOW)
            ));
        }
        return true;
    }
}
`,
    },
  ];
}


