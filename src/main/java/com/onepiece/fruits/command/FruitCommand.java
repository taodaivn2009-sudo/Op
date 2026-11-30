package com.onepiece.fruits.command;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.book.EncyclopediaGUI;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.fruit.SkillEffects;
import com.onepiece.fruits.manager.FruitManager;
import com.onepiece.fruits.manager.HakiManager;
import com.onepiece.fruits.model.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public final class FruitCommand implements CommandExecutor, TabCompleter {

    private final OnePiecePlugin plugin;
    private final FruitManager fruitManager;
    private final HakiManager hakiManager;
    private final EncyclopediaGUI encyclopediaGUI;

    public FruitCommand(OnePiecePlugin plugin, FruitManager fruitManager,
                        HakiManager hakiManager, EncyclopediaGUI encyclopediaGUI) {
        this.plugin = plugin;
        this.fruitManager = fruitManager;
        this.hakiManager = hakiManager;
        this.encyclopediaGUI = encyclopediaGUI;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "info" -> handleInfo(sender);
            case "book" -> handleBook(sender);
            case "list" -> handleList(sender);
            case "gear" -> handleGear(sender, args);
            case "give" -> handleGive(sender, args);
            case "random" -> handleRandom(sender, args);
            case "clear" -> handleClear(sender, args);
            case "remover" -> handleRemover(sender);
            case "reload" -> handleReload(sender);
            default -> sendHelp(sender);
        }
        return true;
    }

    private void handleInfo(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể dùng /fruit info.");
            return;
        }
        PlayerProfile profile = fruitManager.getCachedProfile(player.getUniqueId());
        if (profile == null) {
            player.sendMessage(plugin.prefix().append(Component.text("Đang nạp dữ liệu của bạn...", NamedTextColor.YELLOW)));
            return;
        }
        DevilFruit fruit = fruitManager.getFruit(profile.getFruitId());
        player.sendMessage(Component.text("========== HỒ SƠ HẢI TẶC ==========", NamedTextColor.GOLD));
        if (fruit != null) {
            player.sendMessage(Component.text("Trái Ác Quỷ: ", NamedTextColor.GRAY)
                    .append(Component.text(fruit.getJapaneseName() + " (" + fruit.getVietnameseName() + ")", fruit.getType().getColor())));
            player.sendMessage(Component.text("Hệ: ", NamedTextColor.GRAY)
                    .append(Component.text(fruit.getType().getDisplayName(), fruit.getType().getColor())));
            player.sendMessage(Component.text("Nội tại: ", NamedTextColor.GRAY)
                    .append(Component.text(fruit.getPassiveSummary(), NamedTextColor.WHITE)));
            StringBuilder skills = new StringBuilder();
            for (Skill s : fruit.getSkills()) {
                if (!skills.isEmpty()) skills.append(", ");
                skills.append(s.getDisplayName());
            }
            player.sendMessage(Component.text("Chiêu thức: ", NamedTextColor.GRAY)
                    .append(Component.text(skills.toString(), NamedTextColor.YELLOW)));
        } else {
            player.sendMessage(Component.text("Trái Ác Quỷ: ", NamedTextColor.GRAY)
                    .append(Component.text("Không có (Bơi tự do, không bị yếu dưới nước)", NamedTextColor.AQUA)));
        }
        player.sendMessage(Component.text(
                String.format("Stamina: %.0f/%.0f | Haki Vũ Trang Lv.%d | Quan Sát Lv.%d | Bá Vương Lv.%d",
                        profile.getStamina(), profile.getMaxStamina(),
                        profile.getArmamentLevel(), profile.getObservationLevel(), profile.getConquerorLevel()),
                NamedTextColor.AQUA
        ));
    }

    private void handleBook(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể mở Bách Khoa Trái Ác Quỷ.");
            return;
        }
        encyclopediaGUI.openCatalog(player, null, true, 0);
    }

    private void handleList(CommandSender sender) {
        String joined = String.join(", ", fruitManager.getAllFruitIds());
        sender.sendMessage(plugin.prefix().append(
                Component.text("32 Trái Ác Quỷ đang kích hoạt (" + fruitManager.getRegisteredFruitCount() + "): ", NamedTextColor.GOLD)
        ).append(Component.text(joined, NamedTextColor.WHITE)));
    }

    private void handleGear(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể dùng /fruit gear.");
            return;
        }
        PlayerProfile profile = fruitManager.getCachedProfile(player.getUniqueId());
        if (profile == null || !"gomu_gomu".equalsIgnoreCase(profile.getFruitId())) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bạn cần sở hữu trái Gomu Gomu (Hito Hito no Mi, Model: Nika) để chuyển Gear!", NamedTextColor.RED)
            ));
            return;
        }
        if (profile.isSubmergedInDeepWater() || profile.isFruitNullified()) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Không thể biến hình Gear khi đang dưới nước sâu hoặc bị khóa năng lực!", NamedTextColor.RED)
            ));
            return;
        }
        if (args.length < 2) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Cách dùng: /fruit gear <1|2|3|4|5|off> (Hiện tại: Gear " + profile.getActiveGomuGear() + ")", NamedTextColor.YELLOW)
            ));
            return;
        }
        String arg = args[1].toLowerCase();
        if (arg.equals("off") || arg.equals("1")) {
            profile.activateGomuGear(1, 0L);
            profile.setFruitFlightGranted(false);
            if (player.getGameMode() != GameMode.CREATIVE && player.getGameMode() != GameMode.SPECTATOR && !profile.isFlameFlightActive()) {
                player.setFlying(false);
                player.setAllowFlight(false);
            }
            if (plugin.getVisualAuraManager() != null) {
                plugin.getVisualAuraManager().forceRefresh(player, profile);
            }
            player.sendMessage(plugin.prefix().append(Component.text("Đã tắt Gear — trở về dạng Gomu bình thường.", NamedTextColor.GRAY)));
            return;
        }

        int targetGear;
        try {
            targetGear = Integer.parseInt(arg);
        } catch (NumberFormatException ex) {
            player.sendMessage(plugin.prefix().append(Component.text("Chọn Gear hợp lệ: 1, 2, 3, 4, 5 hoặc off!", NamedTextColor.RED)));
            return;
        }
        if (targetGear < 2 || targetGear > 5) {
            player.sendMessage(plugin.prefix().append(Component.text("Chọn Gear hợp lệ: 1, 2, 3, 4, 5 hoặc off!", NamedTextColor.RED)));
            return;
        }

        boolean bypassUnlock = player.getGameMode() == GameMode.CREATIVE || player.hasPermission("onepiece.admin");
        int requiredSlot = switch (targetGear) {
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 5;
            case 5 -> 6;
            default -> 0;
        };
        if (!bypassUnlock && !profile.isSkillUnlocked(requiredSlot)) {
            int reqLv = Math.max(1, requiredSlot - 1);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Bạn cần Thông Thạo Gomu Lv." + reqLv + " để mở khóa Gear " + targetGear + "!", NamedTextColor.RED)
            ));
            return;
        }

        switch (targetGear) {
            case 2 -> {
                profile.activateGomuGear(2, 20_000L);
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 400, 2, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 400, 1, false, false));
                player.getWorld().playSound(player.getLocation(), Sound.ENTITY_BLAZE_SHOOT, 1.0f, 1.35f);
                if (plugin.getVisualAuraManager() != null) {
                    plugin.getVisualAuraManager().forceRefresh(player, profile);
                    plugin.getVisualAuraManager().announceTransformation(player, "★ GEAR 2: HƠI NƯỚC ★", "Tốc độ siêu thanh (20s)", NamedTextColor.RED);
                }
            }
            case 3 -> {
                profile.activateGomuGear(3, 18_000L);
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 360, 2, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 360, 1, false, false));
                player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.9f, 0.9f);
                if (plugin.getVisualAuraManager() != null) {
                    plugin.getVisualAuraManager().forceRefresh(player, profile);
                    plugin.getVisualAuraManager().announceTransformation(player, "★ GEAR 3: BÓNG XƯƠNG ★", "Nắm đấm Haki khổng lồ 3D (18s)", NamedTextColor.GOLD);
                }
            }
            case 4 -> {
                boolean snake = profile.isGomuSnakeman();
                profile.activateGomuGear(4, 25_000L);
                SkillEffects.grantTemporaryFruitFlight(plugin, player, profile, 8_000L,
                        snake ? "GEAR 4: SNAKEMAN" : "GEAR 4: BOUNDMAN",
                        Particle.CLOUD, null, Sound.ENTITY_WARDEN_SONIC_BOOM);
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 500, 2, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 500, 1, false, false));
                if (plugin.getVisualAuraManager() != null) {
                    plugin.getVisualAuraManager().forceRefresh(player, profile);
                    plugin.getVisualAuraManager().announceTransformation(
                            player,
                            snake ? "★ GEAR 4: SNAKEMAN ★" : "★ GEAR 4: BOUNDMAN ★",
                            "Cơ bắp Haki 3D & Khăn Hơi Nước (25s)",
                            snake ? NamedTextColor.LIGHT_PURPLE : NamedTextColor.RED
                    );
                }
            }
            case 5 -> {
                profile.activateGomuGear(5, 45_000L);
                AttributeInstance maxHp = player.getAttribute(Attribute.MAX_HEALTH);
                double cap = maxHp != null ? maxHp.getValue() : 20.0;
                player.setHealth(Math.min(cap, player.getHealth() + 8.0));
                profile.addStamina(35.0);
                SkillEffects.grantTemporaryFruitFlight(plugin, player, profile, 45_000L, "GEAR 5: THẦN MẶT TRỜI NIKA",
                        Particle.CLOUD, null, Sound.UI_TOAST_CHALLENGE_COMPLETE);
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 900, 3, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 900, 3, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 900, 2, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 900, 3, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 900, 1, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 900, 2, false, false));
                player.getWorld().strikeLightningEffect(player.getLocation());
                player.getWorld().playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASEDRUM, 1.4f, 0.85f);
                if (plugin.getVisualAuraManager() != null) {
                    plugin.getVisualAuraManager().forceRefresh(player, profile);
                    plugin.getVisualAuraManager().announceTransformation(
                            player,
                            "☀ GEAR 5: THẦN MẶT TRỜI NIKA ☀",
                            "Nhịp Trống Giải Phóng • Tóc Trắng & Dải Mây Hagoromo 3D (45s)!",
                            NamedTextColor.WHITE
                    );
                }
            }
            default -> {
            }
        }
    }

    private void handleGive(CommandSender sender, String[] args) {
        if (!sender.hasPermission("onepiece.admin")) {
            sender.sendMessage(plugin.prefix().append(Component.text("Bạn không có quyền onepiece.admin!", NamedTextColor.RED)));
            return;
        }
        if (args.length < 3) {
            sender.sendMessage(plugin.prefix().append(Component.text("Cách dùng: /fruit give <player> <fruit_id>", NamedTextColor.YELLOW)));
            return;
        }
        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage(plugin.prefix().append(Component.text("Không tìm thấy người chơi: " + args[1], NamedTextColor.RED)));
            return;
        }
        DevilFruit fruit = fruitManager.getFruit(args[2]);
        if (fruit == null) {
            sender.sendMessage(plugin.prefix().append(Component.text("Không tìm thấy fruit_id: " + args[2] + " (dùng /fruit list để xem)", NamedTextColor.RED)));
            return;
        }
        fruitManager.assignFruit(target, fruit, false);
        sender.sendMessage(plugin.prefix().append(
                Component.text("Đã cấp trái " + fruit.getJapaneseName() + " cho " + target.getName() + ".", NamedTextColor.GREEN)
        ));
    }

    private void handleRandom(CommandSender sender, String[] args) {
        if (!sender.hasPermission("onepiece.admin")) {
            sender.sendMessage(plugin.prefix().append(Component.text("Bạn không có quyền onepiece.admin!", NamedTextColor.RED)));
            return;
        }
        if (args.length < 2) {
            sender.sendMessage(plugin.prefix().append(Component.text("Cách dùng: /fruit random <player>", NamedTextColor.YELLOW)));
            return;
        }
        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage(plugin.prefix().append(Component.text("Không tìm thấy người chơi: " + args[1], NamedTextColor.RED)));
            return;
        }
        DevilFruit picked = fruitManager.getRandomFruit();
        fruitManager.assignFruit(target, picked, false);
        sender.sendMessage(plugin.prefix().append(
                Component.text("Đã random trái " + picked.getJapaneseName() + " cho " + target.getName() + ".", NamedTextColor.GREEN)
        ));
    }

    private void handleClear(CommandSender sender, String[] args) {
        if (args.length >= 2) {
            if (!sender.hasPermission("onepiece.admin")) {
                sender.sendMessage(plugin.prefix().append(Component.text("Bạn không có quyền onepiece.admin!", NamedTextColor.RED)));
                return;
            }
            Player target = Bukkit.getPlayerExact(args[1]);
            if (target == null) {
                sender.sendMessage(plugin.prefix().append(Component.text("Không tìm thấy người chơi: " + args[1], NamedTextColor.RED)));
                return;
            }
            fruitManager.clearFruit(target, true);
            sender.sendMessage(plugin.prefix().append(
                    Component.text("Đã xóa Trái Ác Quỷ của " + target.getName() + ".", NamedTextColor.GREEN)
            ));
            return;
        }
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Cách dùng từ console: /fruit clear <player>");
            return;
        }
        if (player.getGameMode() != GameMode.CREATIVE && !player.hasPermission("onepiece.admin")) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Lệnh /fruit clear chỉ dùng được trong chế độ Sáng tạo (Creative) hoặc quyền onepiece.admin!", NamedTextColor.RED)
            ));
            return;
        }
        fruitManager.clearFruit(player, true);
    }

    private void handleRemover(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Chỉ người chơi mới có thể nhận Đá Hải Lâu Tẩy Trái.");
            return;
        }
        if (player.getGameMode() != GameMode.CREATIVE && !player.hasPermission("onepiece.admin")) {
            player.sendMessage(plugin.prefix().append(
                    Component.text("Chỉ nhận được Đá Hải Lâu Tẩy Trái khi đang ở chế độ Sáng tạo (Creative) hoặc có quyền onepiece.admin!", NamedTextColor.RED)
            ));
            return;
        }
        fruitManager.giveFruitRemoverItem(player);
        player.sendMessage(plugin.prefix().append(
                Component.text("Đã cấp vật phẩm Đá Hải Lâu Tẩy Trái (Sáng Tạo) vào túi đồ!", NamedTextColor.AQUA)
        ));
    }

    private void handleReload(CommandSender sender) {
        if (!sender.hasPermission("onepiece.admin")) {
            sender.sendMessage(plugin.prefix().append(Component.text("Bạn không có quyền onepiece.admin!", NamedTextColor.RED)));
            return;
        }
        plugin.reloadConfig();
        sender.sendMessage(plugin.prefix().append(Component.text("Đã nạp lại config.yml thành công!", NamedTextColor.GREEN)));
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(plugin.prefix().append(Component.text("Lệnh Trái Ác Quỷ:", NamedTextColor.GOLD)));
        sender.sendMessage(Component.text("  /fruit info - Xem trái hiện tại & thông số Haki", NamedTextColor.GRAY));
        sender.sendMessage(Component.text("  /fruit book - Mở Sách Bách Khoa 126 Trái Ác Quỷ", NamedTextColor.GRAY));
        sender.sendMessage(Component.text("  /fruit list - Xem danh sách 32 fruit_id", NamedTextColor.GRAY));
        sender.sendMessage(Component.text("  /fruit gear <1|2|3|4|5|off> - Bật/tắt nhanh Gear 2-5 Nika (Trái Gomu)", NamedTextColor.WHITE));
        boolean canCreative = sender.hasPermission("onepiece.admin")
                || (sender instanceof Player p && p.getGameMode() == GameMode.CREATIVE);
        if (canCreative) {
            sender.sendMessage(Component.text("  /fruit remover - Nhận Đá Hải Lâu Tẩy Trái (Chế độ Sáng tạo)", NamedTextColor.AQUA));
            sender.sendMessage(Component.text("  /fruit clear [player] - Xóa Trái Ác Quỷ hiện tại", NamedTextColor.AQUA));
        }
        if (sender.hasPermission("onepiece.admin")) {
            sender.sendMessage(Component.text("  /fruit give <player> <fruit_id> - Cấp trái", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("  /fruit random <player> - Random lại trái mới", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("  /fruit reload - Tải lại cấu hình", NamedTextColor.YELLOW));
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> subs = new ArrayList<>(List.of("info", "book", "list", "gear"));
            boolean canCreative = sender.hasPermission("onepiece.admin")
                    || (sender instanceof Player p && p.getGameMode() == GameMode.CREATIVE);
            if (canCreative) {
                subs.addAll(List.of("remover", "clear"));
            }
            if (sender.hasPermission("onepiece.admin")) {
                subs.addAll(List.of("give", "random", "reload"));
            }
            return subs.stream().filter(s -> s.startsWith(args[0].toLowerCase())).toList();
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("gear")) {
            return List.of("1", "2", "3", "4", "5", "off").stream()
                    .filter(g -> g.startsWith(args[1].toLowerCase()))
                    .toList();
        }
        if (args.length == 2 && (args[0].equalsIgnoreCase("give")
                || args[0].equalsIgnoreCase("random")
                || args[0].equalsIgnoreCase("clear"))) {
            return Bukkit.getOnlinePlayers().stream()
                    .map(Player::getName)
                    .filter(name -> name.toLowerCase().startsWith(args[1].toLowerCase()))
                    .toList();
        }
        if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
            return fruitManager.getAllFruitIds().stream()
                    .filter(id -> id.startsWith(args[2].toLowerCase()))
                    .toList();
        }
        return List.of();
    }
}
