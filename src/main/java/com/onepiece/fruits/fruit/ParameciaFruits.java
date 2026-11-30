package com.onepiece.fruits.fruit;

import com.onepiece.fruits.fruit.LogiaFruits.SimpleSkill;
import com.onepiece.fruits.model.FruitType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.List;

public final class ParameciaFruits {

    private ParameciaFruits() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createGomuGomu(),
                createOpeOpe(),
                createGuraGura(),
                createItoIto(),
                createZushiZushi(),
                createMochiMochi(),
                createNikyuNikyu(),
                createBariBari(),
                createDokuDoku(),
                createBomuBomu(),
                createMeroMero(),
                createYomiYomi()
        );
    }

    public static final int GOMU_GEAR2_MASTERY = 1;
    public static final int GOMU_GEAR3_MASTERY = 2;
    public static final int GOMU_GEAR4_MASTERY = 3;
    public static final int GOMU_GEAR5_MASTERY = 4;

    public static int getRequiredMasteryForGomuGear(int gear) {
        return switch (gear) {
            case 2 -> GOMU_GEAR2_MASTERY;
            case 3 -> GOMU_GEAR3_MASTERY;
            case 4 -> GOMU_GEAR4_MASTERY;
            case 5 -> GOMU_GEAR5_MASTERY;
            default -> 0;
        };
    }

    public static int getMaxUnlockedGomuGear(org.bukkit.entity.Player player, com.onepiece.fruits.model.PlayerProfile profile) {
        if (player != null && (player.getGameMode() == org.bukkit.GameMode.CREATIVE || player.hasPermission("onepiece.admin"))) {
            return 5;
        }
        int mastery = profile != null ? profile.getFruitMastery() : 0;
        if (mastery >= GOMU_GEAR5_MASTERY) return 5;
        if (mastery >= GOMU_GEAR4_MASTERY) return 4;
        if (mastery >= GOMU_GEAR3_MASTERY) return 3;
        if (mastery >= GOMU_GEAR2_MASTERY) return 2;
        return 1;
    }

    public static List<String> getGomuSkillIdsForGear(int gear, boolean snakeman) {
        return switch (gear) {
            case 2 -> List.of("gomu_jet_pistol", "gomu_jet_gatling", "gomu_redhawk", "gomu_jet_bazooka");
            case 3 -> List.of("gomu_gigant_pistol", "gomu_elephant_gun", "gomu_elephant_gatling", "gomu_grizzly_magnum");
            case 4 -> snakeman
                    ? List.of("gomu_jet_culverin", "gomu_python", "gomu_black_mamba", "gomu_king_cobra")
                    : List.of("gomu_kong_gun", "gomu_rhino_schneider", "gomu_kong_organ", "gomu_king_kong_gun");
            case 5 -> List.of("gomu_dawn_pistol", "gomu_kaminari", "gomu_gigant", "gomu_bajrang");
            default -> List.of("gomu_pistol", "gomu_gatling", "gomu_bazooka", "gomu_whip");
        };
    }

    public static int getRequiredGearForGomuSkill(String skillId) {
        if (skillId == null) return 1;
        return switch (skillId) {
            case "gomu_jet_pistol", "gomu_jet_gatling", "gomu_redhawk", "gomu_jet_bazooka" -> 2;
            case "gomu_gigant_pistol", "gomu_elephant_gun", "gomu_elephant_gatling", "gomu_grizzly_magnum" -> 3;
            case "gomu_kong_gun", "gomu_rhino_schneider", "gomu_kong_organ", "gomu_king_kong_gun",
                 "gomu_jet_culverin", "gomu_python", "gomu_black_mamba", "gomu_king_cobra" -> 4;
            case "gomu_dawn_pistol", "gomu_kaminari", "gomu_gigant", "gomu_bajrang" -> 5;
            default -> 1;
        };
    }

    public static int getGomuSkillSlotIndex(String skillId) {
        if (skillId == null) return 0;
        return switch (skillId) {
            case "gomu_pistol", "gomu_jet_pistol", "gomu_gigant_pistol", "gomu_kong_gun", "gomu_jet_culverin", "gomu_dawn_pistol" -> 0;
            case "gomu_gatling", "gomu_jet_gatling", "gomu_elephant_gun", "gomu_rhino_schneider", "gomu_python", "gomu_kaminari" -> 1;
            case "gomu_bazooka", "gomu_redhawk", "gomu_elephant_gatling", "gomu_kong_organ", "gomu_black_mamba", "gomu_gigant" -> 2;
            default -> 3;
        };
    }

    private static DevilFruit createGomuGomu() {
        return new SimpleParamecia("gomu_gomu", "Hito Hito no Mi, Model: Nika (Gomu Gomu)", "Trái Cao Su (Thần Mặt Trời Nika)", "Monkey D. Luffy",
                Material.SLIME_BALL,
                "Bật/Tắt vĩnh viễn Gear 2 → 3 → 4 (Boundman/Snakeman) → 5 (Nika) không hao Stamina chỉ với 1 nút chuyển Gear (tối đa đúng 5 ô đồ: 4 chiêu độc quyền theo Gear + 1 nút Gear)! Miễn sét & giảm 75% sát thương rơi.",
                List.of(
                        // === GEAR 1 (4 chiêu cơ bản) ===
                        new SimpleSkill("gomu_pistol", "Gomu Gomu no Pistol", "[Gear 1] Vươn tay cao su đấm thẳng 16 block gây sát thương nhanh và đẩy lùi mục tiêu.", 4.0, 14, Material.SLIME_BALL,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16, 1.5, 8.5, 1.05,
                                        Particle.CLOUD, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, false)),
                        new SimpleSkill("gomu_gatling", "Gomu Gomu no Gatling", "[Gear 1] Tung liên hoàn 7 cú đấm cao su liên tiếp về phía trước.", 7.0, 22, Material.MAGMA_CREAM,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 12, 3.0,
                                        Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                        new SimpleSkill("gomu_bazooka", "Gomu Gomu no Bazooka", "[Gear 1] Giật lùi hai tay rồi tung song chưởng cao su hất văng kẻ địch cực xa.", 8.0, 24, Material.WIND_CHARGE,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 15, 2.0, 10.0, 1.65,
                                        Particle.CLOUD, null, Sound.ENTITY_GENERIC_EXPLODE, 0, false)),
                        new SimpleSkill("gomu_whip", "Gomu Gomu no Whip", "[Gear 1] Vươn chân cao su quét vòng cung rộng 130° hất tung hàng loạt mục tiêu.", 9.0, 24, Material.LEAD,
                                (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 12, 130, 9.5, 1.15,
                                        Particle.CLOUD, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),

                        // === GEAR 2 (4 chiêu hơi nước siêu tốc) ===
                        new SimpleSkill("gomu_jet_pistol", "Gear 2: Jet Pistol", "[Gear 2] Cú đấm hơi nước siêu thanh xuyên 20 block cực nhanh (giảm thêm 20% hồi chiêu Gear 2).", 4.5, 16, Material.REDSTONE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 2: GOMU GOMU NO JET PISTOL!", NamedTextColor.RED));
                                    return SkillEffects.fireBeam(plugin, p, prof, 20, 1.75, 10.5, 1.25,
                                            Particle.DUST, Color.fromRGB(255, 110, 130), Sound.ENTITY_BLAZE_SHOOT, 0, false);
                                }),
                        new SimpleSkill("gomu_jet_gatling", "Gear 2: Jet Gatling", "[Gear 2] Xả 10 cú đấm hơi nước siêu tốc dồn sát thương liên hoàn.", 7.5, 24, Material.RED_DYE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 2: GOMU GOMU NO JET GATLING!", NamedTextColor.RED));
                                    return SkillEffects.fireBarrage(plugin, p, prof, 10, 2, 17, 3.5,
                                            Particle.DUST, Color.fromRGB(255, 120, 140), Sound.ENTITY_BLAZE_SHOOT);
                                }),
                        new SimpleSkill("gomu_redhawk", "Gear 2: Red Hawk", "[Gear 2] Lao vọt 13 block tung cú đấm Hỏa Ưng bốc cháy phát nổ dữ dội.", 9.5, 28, Material.RED_DYE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 2: GOMU GOMU NO RED HAWK!", NamedTextColor.RED));
                                    return SkillEffects.dashOrBlink(plugin, p, prof, 13, false, 13.0,
                                            Particle.FLAME, Sound.ENTITY_GENERIC_EXPLODE);
                                }),
                        new SimpleSkill("gomu_jet_bazooka", "Gear 2: Jet Bazooka", "[Gear 2] Song chưởng siêu thanh bùng nổ hơi nước đẩy bay mọi kẻ địch phía trước.", 9.0, 26, Material.FIRE_CHARGE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 2: GOMU GOMU NO JET BAZOOKA!", NamedTextColor.RED));
                                    return SkillEffects.fireBeam(plugin, p, prof, 18, 2.2, 12.0, 1.85,
                                            Particle.DUST, Color.fromRGB(255, 90, 110), Sound.ENTITY_GENERIC_EXPLODE, 40, false);
                                }),

                        // === GEAR 3 (4 chiêu khổng lồ phá địa hình) ===
                        new SimpleSkill("gomu_gigant_pistol", "Gear 3: Gigant Pistol", "[Gear 3] Phồng nắm đấm khổng lồ đấm xuyên 20 block và đập vỡ địa hình (không rơi vật phẩm).", 6.5, 24, Material.IRON_INGOT,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 3: GOMU GOMU NO GIGANT PISTOL!", NamedTextColor.GOLD));
                                    return SkillEffects.fireBeam(plugin, p, prof, 20, 2.5, 13.5, 1.6,
                                            Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, false,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 55, 2));
                                }),
                        new SimpleSkill("gomu_elephant_gun", "Gear 3: Elephant Gun", "[Gear 3] Nắm đấm Haki Vũ Trang khổng lồ giáng xuống đập nát vùng 7.5 block (phá block không rơi đồ).", 11.0, 32, Material.CHARCOAL,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 3: GOMU GOMU NO ELEPHANT GUN!", NamedTextColor.GOLD));
                                    return SkillEffects.areaWave(plugin, p, prof, 7.5, 14.5, 1.55,
                                            Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 65, 2));
                                }),
                        new SimpleSkill("gomu_elephant_gatling", "Gear 3: Elephant Gatling", "[Gear 3] Mưa 8 nắm đấm Haki khổng lồ oanh tạc liên tiếp gây choáng.", 11.0, 34, Material.GUNPOWDER,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 3: GOMU GOMU NO ELEPHANT GATLING!", NamedTextColor.GOLD));
                                    return SkillEffects.fireBarrage(plugin, p, prof, 8, 3, 18, 4.5,
                                            Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 45, 1));
                                }),
                        new SimpleSkill("gomu_grizzly_magnum", "Gear 3: Grizzly Magnum", "[Gear 3] Song chưởng Haki khổng lồ đẩy bay & phá nát địa hình trong phạm vi lớn (0 drop).", 13.0, 36, Material.FLINT,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 3: GOMU GOMU NO GRIZZLY MAGNUM!", NamedTextColor.GOLD));
                                    return SkillEffects.fireBeam(plugin, p, prof, 21, 2.8, 15.5, 2.0,
                                            Particle.EXPLOSION, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 70, 2));
                                }),

                        // === GEAR 4: BOUNDMAN (4 chiêu sức mạnh & bay tự do) ===
                        new SimpleSkill("gomu_kong_gun", "Gear 4: Kong Gun", "[Gear 4 Boundman] Nén nắm đấm vào cánh tay rồi bắn nổ 22 block phá vỡ địa hình (không rơi đồ).", 6.0, 26, Material.NETHERITE_INGOT,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 BOUNDMAN: GOMU GOMU NO KONG GUN!", NamedTextColor.DARK_RED));
                                    return SkillEffects.fireBeam(plugin, p, prof, 22, 2.6, 14.5, 1.8,
                                            Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 60, 2));
                                }),
                        new SimpleSkill("gomu_rhino_schneider", "Gear 4: Rhino Schneider", "[Gear 4 Boundman] Lao vọt 14 block tung song cước nén khí thổi bay kẻ địch.", 9.0, 28, Material.FEATHER,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 BOUNDMAN: RHINO SCHNEIDER!", NamedTextColor.DARK_RED));
                                    return SkillEffects.dashOrBlink(plugin, p, prof, 14, false, 13.5,
                                            Particle.EXPLOSION, Sound.ENTITY_WARDEN_SONIC_BOOM,
                                            new PotionEffect(PotionEffectType.WEAKNESS, 55, 1));
                                }),
                        new SimpleSkill("gomu_kong_organ", "Gear 4: Kong Organ", "[Gear 4 Boundman] Xả 10 cú đấm áp suất Kong Gun liên hoàn cực mạnh.", 10.0, 34, Material.NETHERITE_SCRAP,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 BOUNDMAN: KONG ORGAN!", NamedTextColor.DARK_RED));
                                    return SkillEffects.fireBarrage(plugin, p, prof, 10, 2, 20, 4.8,
                                            Particle.CRIT, null, Sound.ENTITY_WARDEN_SONIC_BOOM,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 45, 2));
                                }),
                        new SimpleSkill("gomu_king_kong_gun", "Gear 4: King Kong Gun", "[Gear 4 Boundman] Đại chiêu nắm đấm tối thượng giáng sập mặt đất phá hủy địa hình 8.5 block (0 drop)!", 16.0, 44, Material.FIRE_CHARGE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 BOUNDMAN: KING KONG GUN!", NamedTextColor.DARK_RED));
                                    return SkillEffects.summonMeteor(plugin, p, prof, 1, 18.5, 8.5, Particle.EXPLOSION);
                                }),

                        // === GEAR 4: SNAKEMAN (4 chiêu tốc độ cực đại) ===
                        new SimpleSkill("gomu_jet_culverin", "Gear 4 Snakeman: Jet Culverin", "[Gear 4 Snakeman] Tung cú đấm rắn bẻ góc tốc độ siêu thanh tầm xa 25 block.", 5.0, 22, Material.AMETHYST_SHARD,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 SNAKEMAN: JET CULVERIN!", NamedTextColor.LIGHT_PURPLE));
                                    return SkillEffects.fireBeam(plugin, p, prof, 25, 1.85, 13.0, 1.25,
                                            Particle.DUST, Color.fromRGB(220, 25, 75), Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false,
                                            new PotionEffect(PotionEffectType.WEAKNESS, 50, 1));
                                }),
                        new SimpleSkill("gomu_python", "Gear 4 Snakeman: Python", "[Gear 4 Snakeman] Chuỗi 8 đòn rắn truy đuổi tốc độ cao kèm sát thương xuyên giáp.", 8.0, 28, Material.MAGENTA_DYE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 SNAKEMAN: GOMU GOMU NO PYTHON!", NamedTextColor.LIGHT_PURPLE));
                                    return SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 23, 4.4,
                                            Particle.DUST, Color.fromRGB(220, 30, 95), Sound.ENTITY_WARDEN_SONIC_BOOM,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 45, 2));
                                }),
                        new SimpleSkill("gomu_black_mamba", "Gear 4 Snakeman: Black Mamba", "[Gear 4 Snakeman] Liên kích 12 cú đấm tốc độ cực đại bao phủ toàn bộ phía trước.", 9.5, 32, Material.PURPLE_DYE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 SNAKEMAN: BLACK MAMBA!", NamedTextColor.LIGHT_PURPLE));
                                    return SkillEffects.fireBarrage(plugin, p, prof, 12, 1, 21, 4.0,
                                            Particle.DUST, Color.fromRGB(165, 25, 195), Sound.ENTITY_PLAYER_ATTACK_SWEEP);
                                }),
                        new SimpleSkill("gomu_king_cobra", "Gear 4 Snakeman: King Cobra", "[Gear 4 Snakeman] Đòn kết liễu đầu rắn khổng lồ xuyên phá 26 block và công phá địa hình (0 drop)!", 14.0, 40, Material.ECHO_SHARD,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("★ GEAR 4 SNAKEMAN: KING COBRA!", NamedTextColor.LIGHT_PURPLE));
                                    return SkillEffects.fireBeam(plugin, p, prof, 26, 2.7, 17.5, 1.85,
                                            Particle.SONIC_BOOM, Color.fromRGB(215, 25, 85), Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 70, 2),
                                            new PotionEffect(PotionEffectType.WEAKNESS, 70, 1));
                                }),

                        // === GEAR 5: THẦN MẶT TRỜI NIKA (4 chiêu độc quyền Gear 5) ===
                        new SimpleSkill("gomu_dawn_pistol", "Gear 5: Dawn Pistol", "[Gear 5 Nika] Tung cú đấm trắng Thần Mặt Trời kèm tia sét xuyên 25 block phá vỡ địa hình (0 drop)!", 5.5, 24, Material.WHITE_DYE,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("☀ GEAR 5 NIKA: GOMU GOMU NO DAWN PISTOL! ☀", NamedTextColor.WHITE));
                                    return SkillEffects.fireBeam(plugin, p, prof, 25, 2.6, 16.0, 1.7,
                                            Particle.END_ROD, null, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0, true,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 60, 2));
                                }),
                        new SimpleSkill("gomu_kaminari", "Gear 5: Gomu Kaminari", "[Gear 5 Nika] Nắm lấy tia sét từ bầu trời ném thẳng 28 block giáng thiên lôi & phá block (0 drop)!", 10.0, 34, Material.GLOWSTONE_DUST,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("☀ GEAR 5 NIKA: GOMU GOMU NO KAMINARI (BẮT SÉT)! ☀", NamedTextColor.YELLOW));
                                    p.getWorld().strikeLightningEffect(p.getLocation().add(p.getLocation().getDirection().normalize().multiply(8.0)));
                                    return SkillEffects.fireBeam(plugin, p, prof, 28, 2.8, 18.0, 1.65,
                                            Particle.ELECTRIC_SPARK, null, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0, true,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 70, 2),
                                            new PotionEffect(PotionEffectType.GLOWING, 100, 0));
                                }),
                        new SimpleSkill("gomu_gigant", "Gear 5: Gomu Gigant", "[Gear 5 Nika] Hóa thân khổng lồ giậm chấn động 9.5 block nghiền nát địa hình không rơi vật phẩm!", 13.0, 38, Material.SUGAR,
                                (plugin, p, prof) -> {
                                    p.sendActionBar(Component.text("☀ GEAR 5 NIKA: GOMU GOMU NO GIGANT! ☀", NamedTextColor.WHITE));
                                    p.getWorld().strikeLightningEffect(p.getLocation());
                                    SkillEffects.spawnRing(p.getWorld(), p.getLocation(), 5.5, 32, Particle.CLOUD, null);
                                    return SkillEffects.areaWave(plugin, p, prof, 9.5, 19.0, 1.9,
                                            Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 80, 3));
                                }),
                        new SimpleSkill("gomu_bajrang", "Gear 5: Bajrang Gun (Nika)", "[Gear 5 Nika] Tuyệt kỹ tối thượng giáng nắm đấm khổng lồ Thần Mặt Trời từ không trung đập nát 9.5 block (0 drop)!", 19.0, 48, Material.YELLOW_DYE,
                                (plugin, p, prof) -> {
                                    p.getWorld().playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASEDRUM, 1.3f, 0.7f);
                                    p.sendActionBar(Component.text("☀ GEAR 5 NIKA: GOMU GOMU NO BAJRANG GUN! ☀", NamedTextColor.GOLD));
                                    return SkillEffects.summonMeteor(plugin, p, prof, 1, 23.0, 9.5, Particle.CLOUD);
                                })
                ));
    }

    private static DevilFruit createOpeOpe() {
        return new SimpleParamecia("ope_ope", "Ope Ope no Mi", "Trái Phẫu Thuật", "Trafalgar D. Water Law",
                Material.HEART_OF_THE_SEA,
                "Bậc thầy không gian phẫu thuật ROOM: Khi ROOM đang kích hoạt tăng +20% sát thương & giảm 15% hồi chiêu Ope!",
                List.of(
                        new SimpleSkill("ope_shambles", "Hoán Đổi (Shambles)", "Hoán đổi tức thời vị trí với mục tiêu trong tầm nhìn.", 8, 22, Material.CHORUS_FRUIT,
                                (plugin, p, prof) -> SkillEffects.shamblesSwap(plugin, p, prof, 18.0)),
                        new SimpleSkill("ope_injection", "Mũi Tiêm Chấn Động (Injection Shot)", "Phóng lưỡi kiếm phẫu thuật xuyên thẳng 18 block kèm xung điện.", 9, 26, Material.BLAZE_ROD,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18, 1.5, 11.0, 0.9,
                                        Particle.DUST, Color.fromRGB(80, 235, 210), Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false,
                                        new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                        new SimpleSkill("ope_room", "Không Gian ROOM", "Triển khai mái vòm cầu xanh lam 12 block trong 6 giây gây sát thương cắt & cường hóa toàn bộ chiêu Ope!", 12, 26, Material.ENDER_PEARL,
                                (plugin, p, prof) -> {
                                    prof.activateOpeRoom(6_000L);
                                    p.sendActionBar(Component.text("✦ ROOM! (+20% Sát thương & -15% Hồi chiêu Ope trong 6s)", NamedTextColor.AQUA));
                                    return SkillEffects.castDomainDome(plugin, p, prof, 12.0, 120, 3.2, 0.0,
                                            Particle.DUST, Color.fromRGB(60, 195, 255), Sound.BLOCK_AMETHYST_BLOCK_CHIME,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 50, 1));
                                }),
                        new SimpleSkill("ope_takt", "Phẫu Thuật Nâng Vật (Takt & Scan)", "Nhấc bổng mọi kẻ địch trong 10 block lên không trung rồi đập mạnh xuống đất + tự hồi 6 máu phẫu thuật!", 13, 32, Material.HEART_OF_THE_SEA,
                                (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 10.0, 11.5, 6.0)),
                        new SimpleSkill("ope_gamma", "Dao Xung Điện (Gamma Knife)", "Lao tới đâm nhát năng lượng xanh sát thương cực lớn.", 16, 40, Material.DIAMOND_SWORD,
                                (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 10, false, 13.5,
                                        Particle.ELECTRIC_SPARK, Sound.ENTITY_WARDEN_SONIC_BOOM,
                                        new PotionEffect(PotionEffectType.WITHER, 80, 1))),
                        new SimpleSkill("ope_puncture", "Thức Tỉnh: Puncture Wille", "Giáng cột sóng không gian xuyên đất trời oanh tạc diện rộng.", 20, 48, Material.NETHER_STAR,
                                (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 1, 0.5, 15.5,
                                        Particle.DUST, Color.fromRGB(70, 200, 255), Sound.ENTITY_WARDEN_SONIC_BOOM, true, 0,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 2),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 70, 1)))
                ));
    }

    private static DevilFruit createGuraGura() {
        return new SimpleParamecia("gura_gura", "Gura Gura no Mi", "Trái Chấn Động", "Edward Newgate (Râu Trắng)",
                Material.NETHER_STAR,
                "Trái Paramecia công phá mạnh nhất: 25% đòn đánh thường tạo sóng chấn động nhỏ lan 3 block quanh mục tiêu!",
                List.of(
                        new SimpleSkill("gura_punch", "Đấm Nứt Không Gian", "Đấm vỡ không khí tạo sóng chấn động tầm 14 block.", 8, 28, Material.QUARTZ,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 14, 2.5, 11.5, 1.35,
                                        Particle.SONIC_BOOM, null, Sound.BLOCK_GLASS_BREAK, 0, false,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 50, 2))),
                        new SimpleSkill("gura_helm", "Chấn Động Bọc Quyền (Kabutowari)", "Tạo vùng chấn động liên hoàn 7 block rung chuyển mặt đất.", 13, 34, Material.FLINT,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 7.0, 80, 3.8, 0.0,
                                        Particle.CLOUD, null, Sound.BLOCK_GLASS_BREAK,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 3))),
                        new SimpleSkill("gura_tsunami", "Sóng Thần Chấn Hải (Tsunami)", "Phóng cơn sóng chấn động khổng lồ cuốn phăng 20 block phía trước.", 16, 42, Material.PRISMARINE_CRYSTALS,
                                (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 20, 95, 13.5, 1.4,
                                        Particle.DUST, Color.fromRGB(140, 225, 255), Sound.ENTITY_GENERIC_EXPLODE, 0,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 60, 2))),
                        new SimpleSkill("gura_seaquake", "Đại Chấn Động (Seaquake)", "Gây địa chấn 10 block hất tung toàn bộ kẻ địch.", 18, 48, Material.ECHO_SHARD,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 10.0, 14.5, 1.25,
                                        Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 80, 3),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                        new SimpleSkill("gura_aircrack", "Nứt Vỡ Bầu Trời (Heaven & Earth)", "Chấn nghiêng cả không gian 12 block hất văng toàn bộ mục tiêu lên không trung kèm mù & choáng nặng!", 22, 52, Material.NETHER_STAR,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 12.0, 15.5, 1.55,
                                        Particle.SONIC_BOOM, null, Sound.BLOCK_GLASS_BREAK, 0, true,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 90, 4),
                                        new PotionEffect(PotionEffectType.BLINDNESS, 60, 0),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 80, 1)))
                ));
    }

    private static DevilFruit createItoIto() {
        return new SimpleParamecia("ito_ito", "Ito Ito no Mi", "Trái Tơ", "Donquixote Doflamingo",
                Material.STRING,
                "Điều khiển tơ siêu sắc: Miễn nhiễm sát thương rơi khi đu tơ trên không & tự khâu nội tạng chữa thương bằng Thức Tỉnh!",
                List.of(
                        new SimpleSkill("ito_fivecolor", "Tơ Ngũ Sắc (Goshikito)", "Quất cánh cung 5 sợi tơ siêu sắc chém xuyên 18 block.", 6, 22, Material.STRING,
                                (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18, 65, 10.0, 0.65,
                                        Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                        new SimpleSkill("ito_skywalk", "Đu Tơ Trên Mây", "Bắn tơ móc lên không trung phóng bản thân về trước.", 7, 18, Material.STRING,
                                (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12, false, 0,
                                        Particle.CLOUD, Sound.ENTITY_PHANTOM_FLAP)),
                        new SimpleSkill("ito_overheat", "Roi Tơ Quá Nhiệt (Overheat)", "Quất roi tơ rực cháy tầm xa 24 block thiêu đốt kẻ địch.", 10, 30, Material.LEAD,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24, 1.5, 12.0, 0.9,
                                        Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 100, false)),
                        new SimpleSkill("ito_birdcage", "Lồng Chim (Torikago)", "Triển khai mái vòm lưới tơ 8 block trói chặt và cắt liên tục.", 16, 38, Material.WHITE_DYE,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.8, 0.18,
                                        Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 4))),
                        new SimpleSkill("ito_awakening", "Thức Tỉnh: Thập Lục Thần Tơ (God Thread)", "Triệu hồi 6 mũi tơ khổng lồ oanh tạc khu vực ngắm đồng thời tự khâu nội tạng hồi ngay 5 máu!", 19, 44, Material.BLAZE_ROD,
                                (plugin, p, prof) -> {
                                    AttributeInstance maxHp = p.getAttribute(Attribute.MAX_HEALTH);
                                    double cap = maxHp != null ? maxHp.getValue() : 20.0;
                                    p.setHealth(Math.min(cap, p.getHealth() + 5.0));
                                    p.getWorld().spawnParticle(Particle.HEART, p.getLocation().add(0, 1.7, 0), 6, 0.4, 0.3, 0.4, 0.02);
                                    return SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 5.0, 10.5,
                                            Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, false, 0,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 60, 2));
                                })
                ));
    }

    private static DevilFruit createZushiZushi() {
        return new SimpleParamecia("zushi_zushi", "Zushi Zushi no Mi", "Trái Trọng Lực", "Issho (Fujitora)",
                Material.AMETHYST_SHARD,
                "Thao túng trường trọng lực: Giảm 50% sát thương rơi, bay lượn bằng trọng lực và kéo thiên thạch từ vũ trụ.",
                List.of(
                        new SimpleSkill("zushi_press", "Đè Trọng Lực (Gravity Press)", "Ép trọng lực cực đại ghim kẻ địch xuống đất.", 9, 26, Material.AMETHYST_SHARD,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 9.5, 0.05,
                                        Particle.PORTAL, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 90, 4),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 90, 1))),
                        new SimpleSkill("zushi_ragingtiger", "Mãnh Hổ Trọng Lực (Moko)", "Vung làn sóng trọng lực tím ngang đẩy văng đối thủ trong 20 block.", 10, 28, Material.AMETHYST_SHARD,
                                (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 20, 80, 11.5, 1.45,
                                        Particle.DUST, Color.fromRGB(160, 75, 255), Sound.ENTITY_WARDEN_SONIC_BOOM, 0,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 50, 2))),
                        new SimpleSkill("zushi_float", "Phi Hành Trọng Lực (Gravity Flight)", "Tạo trường trọng lực nâng bản thân bay tự do 7 giây đồng thời hất tung kẻ địch xung quanh!", 15, 30, Material.CHORUS_FRUIT,
                                (plugin, p, prof) -> {
                                    SkillEffects.areaWave(plugin, p, prof, 6.5, 8.0, 0.7,
                                            Particle.PORTAL, Color.fromRGB(165, 85, 255), Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true,
                                            new PotionEffect(PotionEffectType.LEVITATION, 40, 1));
                                    return SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 7_000L, "PHI HÀNH TRỌNG LỰC",
                                            Particle.DUST, Color.fromRGB(165, 85, 255), Sound.BLOCK_BEACON_ACTIVATE);
                                }),
                        new SimpleSkill("zushi_gravwell", "Vực Sâu Trọng Lực (Gravity Well)", "Triển khai trường trọng lực 9 block trong 5 giây đè bẹp kẻ địch.", 16, 38, Material.PURPLE_DYE,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 100, 3.6, 0.25,
                                        Particle.PORTAL, null, Sound.ENTITY_WARDEN_SONIC_BOOM,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 80, 4),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                        new SimpleSkill("zushi_meteor", "Gọi Thiên Thạch (Meteor)", "Kéo thiên thạch rực lửa giáng thẳng xuống điểm ngắm.", 20, 48, Material.MAGMA_CREAM,
                                (plugin, p, prof) -> SkillEffects.summonMeteor(plugin, p, prof, 1, 15.0, 7.0, Particle.FLAME))
                ));
    }

    private static DevilFruit createMochiMochi() {
        return new SimpleParamecia("mochi_mochi", "Mochi Mochi no Mi (Đặc biệt)", "Trái Bánh Dày", "Charlotte Katakuri",
                Material.SUGAR,
                "Paramecia Đặc biệt: Khi bật Haki Quan Sát có thêm 18% xác suất tự tách cơ thể Mochi né đòn vật lý miễn phí!",
                List.of(
                        new SimpleSkill("mochi_dodge", "Lách Mochi Tức Thời", "Biến dạng cơ thể lướt né nhanh 8 block.", 6, 16, Material.FEATHER,
                                (plugin, p, prof) -> {
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 50, 1));
                                    return SkillEffects.dashOrBlink(plugin, p, prof, 8, true, 0,
                                            Particle.CLOUD, Sound.ENTITY_SLIME_SQUISH);
                                }),
                        new SimpleSkill("mochi_barrage", "Liên Hoàn Quyền Mochi", "Xả 6 cú đấm mochi tầm xa liên tiếp.", 7, 24, Material.SUGAR,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 14, 3.3,
                                        Particle.CLOUD, null, Sound.ENTITY_SLIME_SQUISH)),
                        new SimpleSkill("mochi_trap", "Trói Mochi Dẻo Dính", "Phủ mochi dính làm bất động kẻ địch trong 7 block.", 11, 28, Material.WHITE_DYE,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.0, 7.5, 0.1,
                                        Particle.ITEM_SLIME, null, Sound.ENTITY_SLIME_SQUISH, 0, false,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 5))),
                        new SimpleSkill("mochi_buzzcut", "Cắt Mochi Bọc Haki (Buzz Cut)", "Xoáy tròn bánh xe mochi bọc Haki lao tới nghiền nát mục tiêu.", 13, 34, Material.SLIME_BALL,
                                (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 16, 2.2, 13.0, 0.65,
                                        Particle.DUST, Color.fromRGB(235, 225, 240), Sound.ENTITY_SLIME_SQUISH, 0,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 60, 3))),
                        new SimpleSkill("mochi_awakening", "Thức Tỉnh: Vô Song Bánh Dày (Peerless Donuts)", "Triệu hồi vòng bánh mochi nổi không trung xả liên hoàn 8 nắm đấm bọc Haki cực uy lực!", 17, 42, Material.NETHERITE_INGOT,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 20, 4.4,
                                        Particle.DUST, Color.fromRGB(235, 220, 245), Sound.ENTITY_WARDEN_SONIC_BOOM,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 50, 2)))
                ));
    }

    private static DevilFruit createNikyuNikyu() {
        return new SimpleParamecia("nikyu_nikyu", "Nikyu Nikyu no Mi", "Trái Đệm Chân Gấu", "Bartholomew Kuma",
                Material.PINK_DYE,
                "Đệm chân gấu: Phản 20% sát thương cận chiến & đẩy nhẹ kẻ đánh mình + Bong Bóng Đau Đớn tự chữa lành!",
                List.of(
                        new SimpleSkill("nikyu_padcannon", "Đạn Áp Suất (Pad Cannon)", "Bắn sóng áp suất tầm xa 20 block hất văng mạnh.", 5, 20, Material.PINK_DYE,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20, 1.6, 9.0, 1.35,
                                        Particle.CLOUD, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false)),
                        new SimpleSkill("nikyu_repel", "Đẩy Lùi Ánh Sáng", "Dịch chuyển chớp nhoáng 14 block kèm đẩy văng kẻ địch.", 9, 22, Material.WIND_CHARGE,
                                (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 14, true, 6.5,
                                        Particle.CLOUD, Sound.ENTITY_ENDERMAN_TELEPORT)),
                        new SimpleSkill("nikyu_tsuppari", "Liên Pháo Đệm Thịt (Tsuppari)", "Xả liên hoàn 7 đợt sóng áp suất chân gấu áp đảo đối thủ.", 10, 28, Material.QUARTZ,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 18, 3.4,
                                        Particle.CLOUD, null, Sound.ENTITY_WARDEN_SONIC_BOOM)),
                        new SimpleSkill("nikyu_painbubble", "Bong Bóng Đau Đớn (Pain Repel)", "Đẩy thương tích ra ngoài hồi ngay 10 máu + xóa hiệu ứng xấu rồi phóng bong bóng đau đớn nổ vào địch!", 16, 36, Material.HEART_OF_THE_SEA,
                                (plugin, p, prof) -> SkillEffects.castPainBubble(plugin, p, prof, 10.0, 11.5)),
                        new SimpleSkill("nikyu_ursus", "Bom Khí (Ursus Shock)", "Kích nổ sóng áp suất bán kính 10 block cực uy lực.", 19, 46, Material.GHAST_TEAR,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 10.0, 14.5, 1.45,
                                        Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true))
                ));
    }

    private static DevilFruit createBariBari() {
        return new SimpleParamecia("bari_bari", "Bari Bari no Mi", "Trái Kết Giới", "Bartolomeo",
                Material.LIGHT_BLUE_DYE,
                "Chuyên gia phòng thủ: Màng kết giới mỏng giảm 12% mọi sát thương vật lý nhận vào!",
                List.of(
                        new SimpleSkill("bari_pistol", "Kết Giới Quyền (Barrier Pistol)", "Bọc nắm đấm kết giới ngọc bích vung cú đấm xung kích cực mạnh.", 7, 22, Material.LIME_DYE,
                                (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 13, 60, 11.5, 1.35,
                                        Particle.DUST, Color.fromRGB(95, 240, 180), Sound.ITEM_SHIELD_BLOCK, 0)),
                        new SimpleSkill("bari_crash", "Đập Kết Giới (Barrier Crash)", "Phóng tường kết giới đẩy ủi và nghiền nát kẻ địch.", 8, 24, Material.LIGHT_BLUE_DYE,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16, 2.2, 10.5, 1.25,
                                        Particle.DUST, Color.fromRGB(110, 235, 220), Sound.ITEM_SHIELD_BLOCK, 0, false)),
                        new SimpleSkill("bari_stairs", "Bậc Thang Kết Giới (Barrier Vault)", "Tạo bệ kết giới phóng bản thân lao vọt 12 block lên không trung & nhận Absorption II trong 6 giây!", 10, 22, Material.LIGHT_BLUE_DYE,
                                (plugin, p, prof) -> {
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 120, 1));
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 100, 0));
                                    return SkillEffects.dashOrBlink(plugin, p, prof, 12, false, 6.0,
                                            Particle.END_ROD, Sound.ITEM_SHIELD_BLOCK);
                                }),
                        new SimpleSkill("bari_shield", "Khiên Kết Giới", "Bọc quả cầu kết giới (Resistance IV) 4.5 giây và phản đẩy kẻ địch gần.", 14, 28, Material.LIME_DYE,
                                (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.5, 4.0,
                                        Particle.DUST, Color.fromRGB(115, 245, 205), Sound.ITEM_SHIELD_BLOCK,
                                        new PotionEffect(PotionEffectType.RESISTANCE, 90, 3))),
                        new SimpleSkill("bari_dome", "Lồng Kết Giới Nghiền Ép (Barrier Dome)", "Nhốt kẻ địch trong lồng kết giới ngọc bích 7.5 block ép sát gây sát thương nghiền nát liên tục!", 17, 38, Material.NETHER_STAR,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 7.5, 100, 3.8, 0.35,
                                        Particle.DUST, Color.fromRGB(90, 245, 200), Sound.ITEM_SHIELD_BLOCK,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 4)))
                ));
    }

    private static DevilFruit createDokuDoku() {
        return new SimpleParamecia("doku_doku", "Doku Doku no Mi", "Trái Độc Dược", "Magellan",
                Material.FERMENTED_SPIDER_EYE,
                "Miễn nhiễm hoàn toàn Độc (Poison) & Wither + Biến thân Ác Quỷ Độc Dược Venom Demon ăn mòn mọi thứ!",
                List.of(
                        new SimpleSkill("doku_hydra", "Tam Đầu Xà Độc (Hydra)", "Phóng luồng độc tím xoắn ốc gây Poison II và Wither.", 7, 24, Material.FERMENTED_SPIDER_EYE,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18, 1.7, 9.0, 0.55,
                                        Particle.WITCH, null, Sound.ENTITY_WITHER_SHOOT, 0, false,
                                        new PotionEffect(PotionEffectType.POISON, 100, 1),
                                        new PotionEffect(PotionEffectType.WITHER, 60, 0))),
                        new SimpleSkill("doku_chloroball", "Cầu Độc Cay Mắt (Chloro Ball)", "Xả 5 quả cầu khí độc liên hoàn làm mù và nhiễm độc.", 8, 22, Material.FERMENTED_SPIDER_EYE,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 3, 18, 3.4,
                                        Particle.WITCH, null, Sound.ENTITY_SLIME_SQUISH,
                                        new PotionEffect(PotionEffectType.POISON, 80, 1),
                                        new PotionEffect(PotionEffectType.BLINDNESS, 40, 0))),
                        new SimpleSkill("doku_venom", "Địa Ngục Độc (Venom Road)", "Phun sóng độc bán kính 8 block rút máu liên tục.", 13, 34, Material.SPIDER_EYE,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 9.5, 0.3,
                                        Particle.WITCH, null, Sound.ENTITY_SLIME_SQUISH, 0, false,
                                        new PotionEffect(PotionEffectType.POISON, 120, 1),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 100, 1))),
                        new SimpleSkill("doku_swamp", "Đầm Lầy Độc Tố (Venom Swamp)", "Triển khai mái vòm đầm lầy độc 8 block ăn mòn liên tục kẻ địch.", 16, 38, Material.SLIME_BALL,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.5, 0.0,
                                        Particle.WITCH, null, Sound.ENTITY_SLIME_SQUISH,
                                        new PotionEffect(PotionEffectType.POISON, 90, 1),
                                        new PotionEffect(PotionEffectType.SLOWNESS, 60, 2))),
                        new SimpleSkill("doku_demonform", "Ác Quỷ Độc Dược (Venom Demon)", "Hóa thân Khổng Lồ Độc Đỏ 14 giây (scale 1.42x + hào quang độc 3D + Resistance II + Strength II + hào quang ăn mòn Poison II & Wither)!", 21, 46, Material.FERMENTED_SPIDER_EYE,
                                (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof,
                                        "doku_demon", 14_000L, "ÁC QUỶ ĐỘC DƯỢC (VENOM DEMON)",
                                        Particle.WITCH, Color.fromRGB(185, 25, 65), Sound.ENTITY_WITHER_SPAWN,
                                        7.5, 12.0,
                                        new PotionEffect(PotionEffectType.RESISTANCE, 280, 1, false, false),
                                        new PotionEffect(PotionEffectType.STRENGTH, 280, 1, false, false),
                                        new PotionEffect(PotionEffectType.SPEED, 280, 0, false, false)))
                ));
    }

    private static DevilFruit createBomuBomu() {
        return new SimpleParamecia("bomu_bomu", "Bomu Bomu no Mi", "Trái Bom", "Gem (Mr. 5)",
                Material.GUNPOWDER,
                "Miễn nhiễm hoàn toàn với mọi vụ nổ (TNT, Creeper, chiêu nổ) + 25% đòn đánh thường phát nổ nhỏ (+3 sát thương)!",
                List.of(
                        new SimpleSkill("bomu_breath", "Đạn Bom Hơi Thở", "Bắn tia kích nổ (không phá block) tầm 18 block.", 6, 22, Material.GUNPOWDER,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18, 2.0, 10.0, 1.0,
                                        Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 40, false)),
                        new SimpleSkill("bomu_nosecannon", "Liên Pháo Đạn Nổ (Nose Cannon)", "Xả liên hoàn 6 viên đạn kích nổ tầm xa 20 block oanh tạc mục tiêu!", 8, 24, Material.FIRE_CHARGE,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 20, 3.8,
                                        Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                        new SimpleSkill("bomu_jetblast", "Bộc Phá Phản Lực (Blast Jump)", "Kích nổ dưới chân phóng bản thân vọt lên 14 block đồng thời hất tung kẻ địch xung quanh!", 10, 24, Material.BLAZE_POWDER,
                                (plugin, p, prof) -> {
                                    SkillEffects.areaWave(plugin, p, prof, 5.5, 9.0, 1.15,
                                            Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 40, true);
                                    Vector launch = p.getEyeLocation().getDirection().normalize().multiply(1.55);
                                    launch.setY(Math.max(0.95, launch.getY() + 0.55));
                                    p.setVelocity(launch);
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 70, 0));
                                    return true;
                                }),
                        new SimpleSkill("bomu_kick", "Bộc Phá Toàn Thân", "Kích nổ sóng xung kích quanh người bán kính 7 block.", 13, 34, Material.GUNPOWDER,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.0, 12.5, 1.3,
                                        Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 60, true)),
                        new SimpleSkill("bomu_breeze", "Liên Hoàn Bom Không Khí", "Oanh tạc 5 vụ nổ không khí giáng liên tiếp quanh khu vực ngắm.", 15, 36, Material.GUNPOWDER,
                                (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 5.0, 8.5,
                                        Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 40))
                ));
    }

    private static DevilFruit createMeroMero() {
        return new SimpleParamecia("mero_mero", "Mero Mero no Mi", "Trái Mê Hoặc", "Boa Hancock",
                Material.MAGENTA_DYE,
                "Khống chế hóa đá cực mạnh trong giao tranh PvP và PvE với hàng loạt chiêu hóa đá đơn & diện rộng.",
                List.of(
                        new SimpleSkill("mero_arrow", "Mũi Tên Nô Lệ (Slave Arrow)", "Xả loạt 6 mũi tên hồng xuyên thấu tầm xa.", 7, 22, Material.ARROW,
                                (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 20, 3.4,
                                        Particle.DUST, Color.fromRGB(255, 105, 180), Sound.ENTITY_PLAYER_ATTACK_SWEEP,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 40, 1))),
                        new SimpleSkill("mero_perfume", "Hương Phấn Đá Hóa (Perfume Femur)", "Lao vút tung cú đá xoay 11 block hóa đá làm tê liệt đối thủ.", 9, 26, Material.PINK_DYE,
                                (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11, false, 11.0,
                                        Particle.HEART, Sound.BLOCK_AMETHYST_BLOCK_CHIME,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 4),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                        new SimpleSkill("mero_pistol_kiss", "Nụ Hôn Đạn Trái Tim (Pistol Kiss)", "Bắn tia nụ hôn hồng siêu tốc 22 block gây sát thương chí mạng & hóa đá mục tiêu!", 10, 26, Material.PINK_DYE,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22, 1.7, 11.5, 0.4,
                                        Particle.HEART, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 4),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                        new SimpleSkill("mero_mellow", "Tia Hóa Đá (Mero Mellow)", "Bắn chùm tia trái tim hóa đá làm bất động 3.5 giây.", 11, 28, Material.RED_DYE,
                                (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18, 2.0, 8.0, 0.1,
                                        Particle.HEART, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 5),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 70, 2))),
                        new SimpleSkill("mero_domain", "Lãnh Địa Mê Hoặc (Empress Charm)", "Giải phóng trường hào quang Nữ Hoàng 8.5 block hóa đá toàn bộ kẻ địch xung quanh trong 4.5 giây!", 17, 40, Material.MAGENTA_DYE,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 90, 4.0, 0.1,
                                        Particle.HEART, Color.fromRGB(255, 115, 185), Sound.BLOCK_AMETHYST_BLOCK_CHIME,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 80, 5),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 80, 2)))
                ));
    }

    private static DevilFruit createYomiYomi() {
        return new SimpleParamecia("yomi_yomi", "Yomi Yomi no Mi", "Trái Hồi Sinh", "Brook",
                Material.GHAST_TEAR,
                "Hồi Sinh Linh Hồn (tự cứu sống 1 lần khi nhận đòn chí tử, hồi 50% máu, hồi 180s) + Chạy Nhanh Trên Mặt Nước (Water Sprint)!",
                List.of(
                        new SimpleSkill("yomi_soulsolid", "Nhát Chém Cõi Âm (Soul Solid)", "Lao lướt 10 block chém băng cõi âm làm chậm nặng.", 7, 24, Material.IRON_SWORD,
                                (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 10, false, 10.5,
                                        Particle.SOUL_FIRE_FLAME, Sound.ENTITY_PLAYER_ATTACK_SWEEP,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 3))),
                        new SimpleSkill("yomi_hanauta", "Ca Khúc Tam Bộ Trảm (Hanauta)", "Vung lưỡi kiếm linh hồn hình cánh cung chém xuyên 18 block.", 9, 26, Material.BLUE_DYE,
                                (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18, 70, 11.5, 0.75,
                                        Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 3))),
                        new SimpleSkill("yomi_astral", "Xuất Hồn Xuyên Thấu (Soul Projection)", "Hóa linh hồn tàng hình 5 giây (Invisibility + Speed IV + Slow Falling) lướt qua kẻ địch đóng băng chúng!", 13, 28, Material.PHANTOM_MEMBRANE,
                                (plugin, p, prof) -> {
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 100, 0, false, false));
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 3, false, false));
                                    p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 100, 0, false, false));
                                    return SkillEffects.dashOrBlink(plugin, p, prof, 13, false, 9.0,
                                            Particle.SOUL_FIRE_FLAME, Sound.BLOCK_AMETHYST_BLOCK_CHIME,
                                            new PotionEffect(PotionEffectType.SLOWNESS, 80, 3));
                                }),
                        new SimpleSkill("yomi_lullaby", "Khúc Hồn Ca Cõi Âm", "Giải phóng sóng linh hồn ru ngủ kẻ địch trong 8 block.", 14, 32, Material.MUSIC_DISC_13,
                                (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 8.5, 0.25,
                                        Particle.SOUL_FIRE_FLAME, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false,
                                        new PotionEffect(PotionEffectType.BLINDNESS, 70, 0),
                                        new PotionEffect(PotionEffectType.SLOWNESS, 80, 3),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                        new SimpleSkill("yomi_soulking", "Hồn Vương Xuất Khiếu (Soul King)", "Triển khai lãnh địa linh hồn 8 block trong 5 giây làm tê cóng kẻ địch.", 16, 38, Material.CYAN_DYE,
                                (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.5, 0.0,
                                        Particle.SOUL_FIRE_FLAME, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME,
                                        new PotionEffect(PotionEffectType.SLOWNESS, 70, 3),
                                        new PotionEffect(PotionEffectType.WEAKNESS, 70, 1)))
                ));
    }

    private static final class SimpleParamecia extends DevilFruit {
        SimpleParamecia(String id, String jp, String vi, String owner, Material icon,
                        String passive, List<Skill> skills) {
            super(id, jp, vi, owner, FruitType.PARAMECIA, icon, passive, skills);
        }
    }
}
