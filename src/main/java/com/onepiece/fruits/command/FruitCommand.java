package com.onepiece.fruits.command;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.book.EncyclopediaGUI;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.ParameciaFruits;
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
            if ("gomu_gomu".equalsIgnoreCase(fruit.getId())) {
                int gear = profile.getActiveGomuGear();
                String gearLabel = switch (gear) {
                    case 2 -> "Gear 2 (Hơi Nước)";
                    case 3 -> "Gear 3 (Bóng Xương)";
                    case 4 -> profile.isGomuSnakeman() ? "Gear 4 (Snakeman)" : "Gear 4 (Boundman)";
                    case 5 -> "Gear 5 (Thần Mặt Trời Nika)";
                    default -> "Gear 1 (Cơ Bản)";
                };
                player.sendMessage(Component.text("Trạng thái Gear: ", NamedTextColor.GRAY)
                        .append(Component.text(gearLabel + " • Bấm vật phẩm Công Tắc Gear (Ô #5) để bật/tắt hoặc Shift+Chuột phải đổi Gear", NamedTextColor.GOLD)));
                for (String sid : ParameciaFruits.getGomuSkillIdsForGear(gear, profile.isGomuSnakeman())) {
                    Skill s = fruit.getSkillById(sid);
                    if (s != null) {
                        if (!skills.isEmpty()) skills.append(", ");
                        skills.append(s.getDisplayName());
                    }
                }
            } else {
                for (Skill s : fruit.getSkills()) {
                    if (!skills.isEmpty()) skills.append(", ");
                    skills.append(s.getDisplayName());
                }
            }
            player.sendMessage(Component.text("Chiêu thức đang trang bị: ", NamedTextColor.GRAY)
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
        String ownedTag = fruitManager.isUniqueFruitsEnabled()
                ? " · Đã có chủ: " + fruitManager.getOwnedFruitCount() + "/" + fruitManager.getRegisteredFruitCount()
                : "";
        sender.sendMessage(plugin.prefix().append(
                Component.text("Trái Ác Quỷ đang kích hoạt (" + fruitManager.getRegisteredFruitCount() + " trái" + ownedTag + "): ", NamedTextColor.GOLD)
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
        if (args.length < 2) {
            int cur = profile.getActiveGomuGear();
            String label = cur == 4 ? (profile.isGomuSnakeman() ? "Gear 4 Snakeman" : "Gear 4 Boundman") : (cur == 5 ? "GEAR 5: THẦN MẶT TRỜI NIKA" : "Gear " + cur);
            player.sendMessage(plugin.prefix().append(
                    Component.text("Cách dùng: /fruit gear <1|2|3|4|4s|5|off> (Hiện tại: " + label + " • Hoặc bấm vật phẩm Công Tắc Gear ở ô #5)", NamedTextColor.YELLOW)
            ));
            return;
        }
        String arg = args[1].toLowerCase();
        if (arg.equals("off") || arg.equals("1")) {
            fruitManager.setGomuGear(player, profile, 1, false, true);
            return;
        }
        if (arg.equals("4s") || arg.equals("snakeman")) {
            fruitManager.setGomuGear(player, profile, 4, true, true);
            return;
        }
        if (arg.equals("4b") || arg.equals("boundman")) {
            fruitManager.setGomuGear(player, profile, 4, false, true);
            return;
        }

        int targetGear;
        try {
            targetGear = Integer.parseInt(arg);
        } catch (NumberFormatException ex) {
            player.sendMessage(plugin.prefix().append(Component.text("Chọn Gear hợp lệ: 1, 2, 3, 4, 4s, 5 hoặc off!", NamedTextColor.RED)));
            return;
        }
        if (targetGear < 2 || targetGear > 5) {
            player.sendMessage(plugin.prefix().append(Component.text("Chọn Gear hợp lệ: 1, 2, 3, 4, 4s, 5 hoặc off!", NamedTextColor.RED)));
            return;
        }
        boolean snakeman = (targetGear == 4) && profile.isPreferredGomuSnakeman();
        fruitManager.setGomuGear(player, profile, targetGear, snakeman, true);
    }

    private void handleGive(CommandSender sender, String[] args) {
        if (!sender.hasPermission("onepiece.admin")) {
            sender.sendMessage(plugin.prefix().append(Component.text("Bạn không có quyền onepiece.admin!", NamedTextColor.RED)));
            return;
        }
        if (args.length < 3) {
            sender.sendMessage(plugin.prefix().append(Component.text("Cách dùng: /fruit give <player> <fruit_id> [force]", NamedTextColor.YELLOW)));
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
        boolean force = args.length >= 4 && args[3].equalsIgnoreCase("force");
        if (!force && fruitManager.isFruitOwnedByOther(fruit.getId(), target.getUniqueId())) {
            FruitManager.FruitOwner owner = fruitManager.getFruitOwner(fruit.getId());
            String ownerName = owner != null ? owner.playerName() : "người chơi khác";
            sender.sendMessage(plugin.prefix().append(
                    Component.text("Trái " + fruit.getJapaneseName() + " hiện đã thuộc về " + ownerName
                            + "! Thêm 'force' ở cuối (/fruit give " + target.getName() + " " + fruit.getId() + " force) để thu hồi và chuyển quyền sở hữu.", NamedTextColor.RED)
            ));
            return;
        }
        boolean ok = fruitManager.assignFruit(target, fruit, false, force);
        if (ok) {
            sender.sendMessage(plugin.prefix().append(
                    Component.text("Đã cấp trái " + fruit.getJapaneseName() + " cho " + target.getName() + (force ? " (đã chuyển quyền duy nhất)." : "."), NamedTextColor.GREEN)
            ));
        }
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
        if (picked == null) {
            sender.sendMessage(plugin.prefix().append(
                    Component.text("Tất cả " + fruitManager.getRegisteredFruitCount() + " Trái Ác Quỷ trên server đều đã có người sở hữu!", NamedTextColor.RED)
            ));
            return;
        }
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
        sender.sendMessage(Component.text("  /fruit book - Mở Sách Bách Khoa 141 Trái Ác Quỷ", NamedTextColor.GRAY));
        sender.sendMessage(Component.text("  /fruit list - Xem danh sách 141 fruit_id", NamedTextColor.GRAY));
        sender.sendMessage(Component.text("  /fruit gear <1|2|3|4|4s|5|off> - Bật/tắt & chuyển Gear 2-5 Nika vĩnh viễn (Trái Gomu)", NamedTextColor.WHITE));
        boolean canCreative = sender.hasPermission("onepiece.admin")
                || (sender instanceof Player p && p.getGameMode() == GameMode.CREATIVE);
        if (canCreative) {
            sender.sendMessage(Component.text("  /fruit remover - Nhận Đá Hải Lâu Tẩy Trái (Chế độ Sáng tạo)", NamedTextColor.AQUA));
            sender.sendMessage(Component.text("  /fruit clear [player] - Xóa Trái Ác Quỷ hiện tại", NamedTextColor.AQUA));
        }
        if (sender.hasPermission("onepiece.admin")) {
            sender.sendMessage(Component.text("  /fruit give <player> <fruit_id> [force] - Cấp trái (thêm force để thu hồi từ chủ cũ)", NamedTextColor.YELLOW));
            sender.sendMessage(Component.text("  /fruit random <player> - Random lại trái mới chưa có chủ", NamedTextColor.YELLOW));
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
            return List.of("1", "2", "3", "4", "4s", "5", "off").stream()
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
        if (args.length == 4 && args[0].equalsIgnoreCase("give")) {
            return List.of("force").stream().filter(f -> f.startsWith(args[3].toLowerCase())).toList();
        }
        return List.of();
    }
}
