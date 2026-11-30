package com.onepiece.fruits.fruit;

import com.onepiece.fruits.fruit.LogiaFruits.SimpleSkill;
import com.onepiece.fruits.model.FruitType;
import com.onepiece.fruits.model.PlayerProfile;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.List;
import java.util.function.Consumer;

/**
 * 37 Extra Paramecia Devil Fruits (Ato -> Kuku — 185 canon skills).
 */
public final class ExtraParameciaFruitsA {

    private ExtraParameciaFruitsA() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createAtoAto(),
                createAwaAwa(),
                createBaneBane(),
                createBaraBara(),
                createBataBata(),
                createBeriBeri(),
                createBetaBeta(),
                createBisuBisu(),
                createBukiBuki(),
                createBukuBuku(),
                createChiyuChiyu(),
                createChokiChoki(),
                createDekaDeka(),
                createDoaDoa(),
                createDoruDoru(),
                createFudeFude(),
                createFukuFuku(),
                createFuwaFuwa(),
                createGabuGabu(),
                createGiroGiro(),
                createGochaGocha(),
                createGuruGuru(),
                createHanaHana(),
                createHiraHira(),
                createHobiHobi(),
                createHoroHoro(),
                createHoruHoru(),
                createHoyaHoya(),
                createIshiIshi(),
                createJakeJake(),
                createJikiJiki(),
                createJukuJuku(),
                createKageKage(),
                createKibiKibi(),
                createKiloKilo(),
                createKobuKobu(),
                createKukuKuku()
        );
    }

    private static DevilFruit createAtoAto() {
        return new ExtraFruit("ato_ato", "Ato Ato no Mi", "Trái Nghệ Thuật", "Giolla", FruitType.PARAMECIA, Material.MAGENTA_DYE, "Biến đối thủ và vũ khí thành tác phẩm nghệ thuật trừu tượng làm mất sức chiến đấu, mù lòa và rối loạn.", null, null, List.of(
                new SimpleSkill("ato_broken_fuja", "Phá Vỡ Nghệ Thuật (Broken Fuja)", "Thổi đám mây tư duy nghệ thuật 16 block biến đối thủ thành tranh trừu tượng (Weakness II + Slowness II).", 6, 18, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.8, 8.5, 0.4, Particle.DUST, Color.fromRGB(244, 114, 182), Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 90, 1), new PotionEffect(PotionEffectType.SLOWNESS, 80, 1))),
                new SimpleSkill("ato_modern_art", "Tác Phẩm Đương Đại (Modern Art Barrage)", "Phóng 5 đám mây màu sắc kỳ dị liên hoàn khiến kẻ địch mù mắt và mất phương hướng.", 8, 22, Material.YELLOW_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 17.0, 3.4, Particle.FIREWORK, null, Sound.BLOCK_NOTE_BLOCK_CHIME, new PotionEffect(PotionEffectType.BLINDNESS, 50, 0), new PotionEffect(PotionEffectType.WEAKNESS, 60, 0))),
                new SimpleSkill("ato_abstract_canvas", "Khung Tranh Trừu Tượng (Canvas Guard)", "Dựng bức tranh nghệ thuật 4 giây phản bật đòn đánh và làm biến dạng vũ khí đối thủ.", 12, 26, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 80, 3.5, 6.5, Particle.DUST, Color.fromRGB(250, 204, 21), Sound.BLOCK_ENCHANTMENT_TABLE_USE, new PotionEffect(PotionEffectType.RESISTANCE, 90, 1))),
                new SimpleSkill("ato_dying_art", "Tuyệt Tác Tử Thần (Dying Art)", "Bùng phát sóng màu sắc trừu tượng bán kính 7.5 block hóa tượng nghệ thuật toàn bộ kẻ địch xung quanh.", 12, 30, Material.PURPLE_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 10.5, 1.0, Particle.WITCH, null, Sound.ENTITY_EVOKER_CAST_SPELL, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2), new PotionEffect(PotionEffectType.WEAKNESS, 90, 1))),
                new SimpleSkill("ato_heavens_doormat", "Kiệt Tác Bảo Tàng (Heaven’s Doormat)", "Triển khai không gian triển lãm 8.5 block trong 5 giây làm tê liệt và rút sức chiến đấu toàn bộ đối thủ!", 17, 38, Material.CYAN_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 3.9, 0.1, Particle.ENCHANT, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2), new PotionEffect(PotionEffectType.BLINDNESS, 60, 0), new PotionEffect(PotionEffectType.WEAKNESS, 100, 2)))
        ));
    }

    private static DevilFruit createAwaAwa() {
        return new ExtraFruit("awa_awa", "Awa Awa no Mi", "Trái Bong Bóng", "Kalifa", FruitType.PARAMECIA, Material.SNOWBALL, "Tạo bọt xà phòng rửa trôi sức mạnh đối thủ (Golden Hour) và bọc giáp bọt cừu giảm sát thương.", null, null, List.of(
                new SimpleSkill("awa_bubble_master", "Bọt Xà Phòng Tẩy Lực (Soap Master)", "Bắn luồng bọt xà phòng 17 block rửa trôi lực đánh gây Weakness II + Slowness II.", 6, 18, Material.SNOWBALL,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 17.0, 1.7, 8.5, 0.7, Particle.BUBBLE_POP, null, Sound.ENTITY_DOLPHIN_SPLASH, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 90, 1), new PotionEffect(PotionEffectType.SLOWNESS, 80, 1))),
                new SimpleSkill("awa_golden_hour", "Giờ Vàng Trơn Láng (Golden Hour)", "Lao lướt 12 block phủ lớp xà phòng siêu trơn khiến mục tiêu trượt ngã và mất hết sức lực!", 8, 22, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 10.0, Particle.BUBBLE_POP, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, new PotionEffect(PotionEffectType.WEAKNESS, 110, 2), new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("awa_sheep_cloud", "Cừu Bọt Hộ Thể (Bubble Sheep)", "Bọc cơ thể trong lớp bọt xà phòng dày 4.5 giây (Resistance III) hấp thụ đòn và bật ngược kẻ đánh gần.", 12, 26, Material.STRING,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.8, 6.5, Particle.CLOUD, null, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("awa_relax_foam", "Mưa Bọt Thư Giãn (Relax Hour)", "Phóng 6 đợt bọt xà phòng nổ liên tiếp rửa sạch sức mạnh và làm mù mắt đối thủ.", 10, 26, Material.LIGHT_BLUE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 18.0, 3.6, Particle.BUBBLE_POP, null, Sound.ENTITY_DOLPHIN_SPLASH, new PotionEffect(PotionEffectType.WEAKNESS, 80, 1), new PotionEffect(PotionEffectType.BLINDNESS, 50, 0))),
                new SimpleSkill("awa_tidal_foam", "Thủy Triều Bọt Cừu (Sheep Tsunami)", "Giải phóng cơn lốc bọt xà phòng khổng lồ cuốn phăng và tước bỏ toàn bộ lực chiến đấu của kẻ địch!", 16, 36, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 18.0, 4.0, 12.0, 0.75, Particle.BUBBLE_POP, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0, new PotionEffect(PotionEffectType.WEAKNESS, 120, 2), new PotionEffect(PotionEffectType.SLOWNESS, 100, 2)))
        ));
    }

    private static DevilFruit createBaneBane() {
        return new ExtraFruit("bane_bane", "Bane Bane no Mi", "Trái Lò Xo", "Bellamy", FruitType.PARAMECIA, Material.IRON_INGOT, "Chân lò xo bật nhảy siêu tốc & miễn nhiễm sát thương rơi: tích lực đàn hồi tung cú đấm Spring Hopper hủy diệt!", null, null, List.of(
                new SimpleSkill("bane_spring_snipe", "Lò Xo Đột Kích (Spring Snipe)", "Nén chân lò xo bật vút thẳng 14 block đấm xuyên ngực mục tiêu với tốc độ đạn bắn!", 6, 18, Material.IRON_INGOT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 80, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 10.0, Particle.CRIT, Sound.ENTITY_IRON_GOLEM_ATTACK); }),
                new SimpleSkill("bane_spring_deathknock", "Quyền Lò Xo (Spring Death Knock)", "Nén cánh tay thành lò xo rồi phóng cú đấm bọc Haki tầm 16 block đẩy bay đối thủ!", 7, 22, Material.RAW_IRON,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.7, 11.5, 1.5, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, false)),
                new SimpleSkill("bane_spring_rebound", "Liên Hoàn Nảy Lò Xo (Spring Barrage)", "Bật nảy qua lại liên tục xả 6 cú đấm lò xo áp đảo mục tiêu trước mặt.", 9, 24, Material.SLIME_BALL,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 16.0, 3.8, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("bane_spring_leap", "Bật Nhảy Siêu Đàn Hồi (Sky Spring)", "Kích hoạt lò xo bật nhảy bay lượn trên không 6 giây kèm tốc độ cực cao!", 13, 26, Material.RABBIT_FOOT,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 6000L, "Lò Xo Không Trung", Particle.CLOUD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 120, 2), new PotionEffect(PotionEffectType.JUMP_BOOST, 120, 3))),
                new SimpleSkill("bane_spring_hopper", "Lò Xo Bật Tường (Spring Hopper)", "Bật nảy siêu thanh tạo vòng chấn động 8.5 block hất tung toàn bộ kẻ địch & nhận Speed III + Strength II!", 16, 36, Material.GOLD_INGOT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 140, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 140, 1)); return SkillEffects.areaWave(plugin, p, prof, 8.5, 13.5, 1.6, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true); })
        ));
    }

    private static DevilFruit createBaraBara() {
        return new ExtraFruit("bara_bara", "Bara Bara no Mi", "Trái Phân Tách", "Buggy", FruitType.PARAMECIA, Material.RED_DYE, "NỘI TẠI ĐỘC QUYỀN: MIỄN NHIỄM HOÀN TOÀN VỚI MỌI ĐÒN CHÉM (Kiếm/Rìu) & sát thương rơi! Phân tách cơ thể bay lượn và ném bom Muggy Ball!", null, null, List.of(
                new SimpleSkill("bara_cannon", "Pháo Phân Tách (Bara Bara Ho)", "Tách nắm đấm cầm dao găm bay thẳng 18 block đâm xuyên và đẩy lùi đối thủ!", 5, 16, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.6, 9.5, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, false)),
                new SimpleSkill("bara_senbei", "Bánh Gạo Xoay Dao (Bara Bara Senbei)", "Tách thân dưới xoay tròn phóng lưỡi dao cắt rộng 110 độ chém toàn bộ kẻ địch phía trước.", 8, 22, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 15.0, 110.0, 10.5, 0.8, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("bara_car_flight", "Phân Tách Bay Lượn (Bara Bara Flight)", "Tách thân trên bay lơ lửng 7 giây né mọi đòn cận chiến cực linh hoạt!", 13, 24, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 7000L, "Phân Tách Bay Lượn", Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.SPEED, 140, 2))),
                new SimpleSkill("bara_festival", "Lễ Hội Phân Tách (Bara Bara Festival)", "Tách toàn cơ thể thành hàng chục mảnh bay xoáy tạo bão dao 8 block trong 5 giây cắt nát kẻ địch!", 15, 34, Material.RED_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 100, 1)); return SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 4.0, 0.08, Particle.CRIT, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST); }),
                new SimpleSkill("bara_muggy_ball", "Siêu Bom Hề Đế (Special Muggy Ball)", "Bắn 3 quả siêu bom Muggy Ball giáng nổ kinh thiên động địa vào vị trí mục tiêu!", 18, 42, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 3, 4.5, 13.5, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, false, 80))
        ));
    }

    private static DevilFruit createBataBata() {
        return new ExtraFruit("bata_bata", "Bata Bata no Mi", "Trái Bơ", "Charlotte Galette", FruitType.PARAMECIA, Material.YELLOW_DYE, "Tạo và điều khiển bơ đặc dẻo quánh để trói chặt bất động mục tiêu và tạo khiên bơ trượt đòn.", null, null, List.of(
                new SimpleSkill("bata_butter_bind", "Trói Bơ Đặc (Butter Bind)", "Phóng dòng bơ dẻo 17 block trói cứng tay chân mục tiêu (Slowness IV + Weakness I).", 6, 18, Material.YELLOW_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 17.0, 1.7, 8.5, 0.2, Particle.DUST, Color.fromRGB(253, 224, 71), Sound.ENTITY_SLIME_SQUISH, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 80, 0))),
                new SimpleSkill("bata_melted_barrage", "Mưa Bơ Nóng Chảy (Melted Butter)", "Bắn liên hoàn 5 đợt cầu bơ nóng chảy gây bỏng và làm chậm đối thủ.", 8, 22, Material.HONEYCOMB,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 18.0, 3.5, Particle.DUST, Color.fromRGB(250, 204, 21), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("bata_butter_wall", "Khiên Bơ Dẻo (Butter Shield)", "Bọc khối bơ dày quanh thân 4.5 giây (Resistance II) giữ chân kẻ địch đánh cận chiến.", 12, 26, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.8, 6.5, Particle.DUST, Color.fromRGB(253, 224, 71), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.RESISTANCE, 100, 1))),
                new SimpleSkill("bata_churn_vortex", "Xoáy Bơ Cuốn Trói (Butter Churn)", "Tạo cơn xoáy bơ quánh kéo tụ và hất tung kẻ địch lên không trung.", 12, 28, Material.ORANGE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 17.0, 3.8, 10.0, 0.65, Particle.DUST, Color.fromRGB(245, 158, 11), Sound.ENTITY_SLIME_SQUISH, 0, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("bata_butter_prison", "Ngục Bơ Khổng Lồ (Butter Domain)", "Phủ sàn bơ đặc 8.5 block trong 5 giây làm bất động hoàn toàn và ép sát thương toàn bộ kẻ địch!", 17, 38, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 3.8, 0.14, Particle.DUST, Color.fromRGB(253, 224, 71), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 90, 1)))
        ));
    }

    private static DevilFruit createBeriBeri() {
        return new ExtraFruit("beri_beri", "Beri Beri no Mi", "Trái Quả Mọng", "Very Good", FruitType.PARAMECIA, Material.SWEET_BERRIES, "Tách cơ thể thành hàng trăm quả cầu mọng né đòn đánh cùn và ném bão cầu đập liên hoàn từ mọi phía!", null, null, List.of(
                new SimpleSkill("beri_orb_barrage", "Bão Cầu Quả Mọng (Berry Barrage)", "Tách cơ thể thành 7 quả cầu mọng lao đập liên hoàn vào kẻ địch tầm 18 block!", 6, 20, Material.SWEET_BERRIES,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 3, 18.0, 3.4, Particle.DUST, Color.fromRGB(168, 85, 247), Sound.ENTITY_EXPERIENCE_ORB_PICKUP)),
                new SimpleSkill("beri_scatter_dodge", "Tán Cầu Né Đòn (Berry Scatter)", "Vỡ thành chùm quả mọng lướt né tức thì 13 block làm bất ngờ đối thủ!", 7, 18, Material.PURPLE_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 70, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, true, 8.0, Particle.PORTAL, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("beri_blunt_immunity", "Cầu Tách Miễn Đòn (Blunt Split)", "Giữ cơ thể ở dạng chùm cầu 4.5 giây (Resistance III) tách vỡ né đòn và phản đập ngược kẻ tấn công!", 12, 26, Material.SLIME_BALL,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.6, 7.0, Particle.DUST, Color.fromRGB(192, 132, 252), Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("beri_orb_storm", "Lốc Xoáy Chùm Mọng (Berry Cyclone)", "Quay hàng trăm mảnh cầu quanh trục tạo lốc xoáy va đập hất tung kẻ địch.", 12, 28, Material.GLOW_BERRIES,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 17.0, 3.8, 10.5, 0.7, Particle.DUST, Color.fromRGB(168, 85, 247), Sound.ENTITY_FIREWORK_ROCKET_BLAST, 0)),
                new SimpleSkill("beri_meteor_cluster", "Mưa Cầu Oanh Tạc (Berry Impact)", "Gọi 6 cụm cầu cơ thể từ trên cao lao xuống đập nát khu vực mục tiêu!", 16, 36, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.0, 9.5, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 0))
        ));
    }

    private static DevilFruit createBetaBeta() {
        return new ExtraFruit("beta_beta", "Beta Beta no Mi", "Trái Chất Nhờn", "Trebol", FruitType.PARAMECIA, Material.SLIME_BALL, "Tiết chất nhờn siêu dính trói cứng kẻ địch rồi châm diêm kích nổ thiêu rụi toàn bộ chiến trường!", null, null, List.of(
                new SimpleSkill("beta_beto_launcher", "Pháo Chất Nhờn (Beto Launcher)", "Bắn 5 phát đạn chất nhờn siêu dính làm chậm nặng (Slowness III) mục tiêu tầm xa.", 7, 20, Material.SLIME_BALL,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 19.0, 3.5, Particle.ITEM_SLIME, null, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("beta_chain", "Xích Nhờn Kéo Trói (Beta Beta Chain)", "Phóng sợi xích chất nhờn 18 block kéo giật và trói chặt kẻ địch tại chỗ.", 8, 22, Material.LEAD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.7, 9.5, -0.9, Particle.ITEM_SLIME, null, Sound.ENTITY_SLIME_SQUISH, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3))),
                new SimpleSkill("beta_sticky_coat", "Áo Choàng Nhờn Né Đòn (Sticky Coat)", "Phủ lớp áo nhờn khổng lồ đánh lừa vị trí cơ thể trong 4.5 giây (Resistance III + phản dính).", 13, 26, Material.LIME_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 6.5, Particle.ITEM_SLIME, null, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("beta_hana_sniper", "Chất Nhờn Bắt Lửa (Match Ignition)", "Phủ chất nhờn dễ cháy rồi bật diêm kích nổ luồng lửa 18 block thiêu rụi kẻ địch!", 10, 28, Material.FLINT_AND_STEEL,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.0, 12.0, 1.1, Particle.FLAME, null, Sound.ITEM_FIRECHARGE_USE, 100, false, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("beta_sticky_meteor", "Đại Nổ Chất Nhờn (Beta Beto Meteor)", "Dính chặt đối thủ trong 8.5 block rồi kích nổ biển lửa chất nhờn gây sát thương cháy nổ cực đại!", 17, 40, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 14.0, 1.5, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 120, true, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2)))
        ));
    }

    private static DevilFruit createBisuBisu() {
        return new ExtraFruit("bisu_bisu", "Bisu Bisu no Mi", "Trái Bánh Quy", "Charlotte Cracker", FruitType.PARAMECIA, Material.COOKIE, "Tạo vô hạn chiến binh Bánh Quy cứng như sắt bọc Haki: phòng thủ kiên cố bậc nhất với áo giáp Biscuit Soldier!", null, null, List.of(
                new SimpleSkill("bisu_roll_pretzel", "Trường Kiếm Xoáy (Roll Pretzel)", "Đâm xoay thanh đại kiếm Pretzel bọc Haki xuyên thủng 18 block gây sát thương cực cao!", 6, 20, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.7, 11.5, 1.1, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("bisu_honey_pretzel", "Mật Ong Xuyên Phá (Honey Pretzel)", "Lao vút 13 block xuyên qua đội hình bằng mũi kiếm Pretzel đâm chí mạng!", 8, 24, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 12.0, Particle.SWEEP_ATTACK, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("bisu_biscuit_wall", "Khiên Bánh Quy Bọc Haki (Hard Biscuit)", "Vỗ tay dựng 4 tấm khiên bánh quy siêu cứng trong 5 giây (Resistance III + Absorption II) chặn mọi đòn!", 13, 28, Material.COOKIE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.2, 8.0, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.ABSORPTION, 110, 1))),
                new SimpleSkill("bisu_soldier_army", "Quân Đoàn Bánh Quy (Biscuit Legion)", "Vỗ tay triệu hồi loạt 6 chiến binh bánh quy đồng loạt chém áp đảo mục tiêu phía trước!", 12, 30, Material.BREAD,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 4.3, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("bisu_soldier_armor", "Giáp Chiến Binh Bánh Quy (Biscuit Armor)", "Chui vào bộ giáp Chiến Binh Bánh Quy 16 giây (scale 1.50x + giáp 3D + Resistance III + Strength III + Absorption III)!", 22, 46, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "bisu_soldier_armor", 16000L, "Giáp Chiến Binh Bánh Quy", Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_REPAIR, 8.0, 14.0, new PotionEffect(PotionEffectType.RESISTANCE, 320, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 320, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 320, 2, true, false)))
        ));
    }

    private static DevilFruit createBukiBuki() {
        return new ExtraFruit("buki_buki", "Buki Buki no Mi", "Trái Vũ Khí", "Baby 5", FruitType.PARAMECIA, Material.GUNPOWDER, "Biến bất kỳ bộ phận cơ thể thành kho vũ khí tối tân: súng máy, kiếm lưỡi hái, pháo phản lực và tên lửa tự sát!", null, null, List.of(
                new SimpleSkill("buki_revolver_girl", "Liên Thanh Súng Máy (Revolver Girl)", "Biến tay thành súng máy 6 nòng xả 7 loạt đạn tốc độ cao xuyên tầm 22 block!", 6, 20, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 3, 22.0, 3.5, Particle.CRIT, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST)),
                new SimpleSkill("buki_sickle_girl", "Lưỡi Hái Khổng Lồ (Sickle Girl)", "Hóa toàn thân thành đại lưỡi hái thép vung chém rộng 110 độ xé toạc kẻ địch.", 8, 22, Material.IRON_HOE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 110.0, 11.5, 1.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("buki_espada_girl", "Đại Kiếm Xuyên Giáp (Espada Girl)", "Hóa đại kiếm lao vọt 14 block đâm xuyên mọi kẻ địch trên đường bay!", 9, 24, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 11.5, Particle.SWEEP_ATTACK, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("buki_flamethrower", "Súng Phun Lửa (Flame Girl)", "Biến tay thành đại bác phun lửa thiêu đốt đường thẳng 18 block!", 10, 26, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.9, 11.0, 0.7, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 90, false)),
                new SimpleSkill("buki_missile_girl", "Tên Lửa Đạn Đạo (Missile Girl)", "Hóa thân thành tên lửa hành trình oanh tạc 5 vụ nổ liên hoàn hủy diệt khu vực ngắm!", 16, 38, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 6.0, 11.5, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, false, 80))
        ));
    }

    private static DevilFruit createBukuBuku() {
        return new ExtraFruit("buku_buku", "Buku Buku no Mi", "Trái Sách", "Charlotte Mont-d'Or", FruitType.PARAMECIA, Material.BOOK, "Điều khiển sách ma thuật để bay lượn, tạo ảo giác thế giới sách và giam cầm kẻ địch giữa các trang sách!", null, null, List.of(
                new SimpleSkill("buku_paper_barrage", "Bão Trang Sách Sắc (Page Barrage)", "Phóng 6 đợt trang sách sắc như dao cắt xuyên mục tiêu tầm 20 block.", 6, 18, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 3.5, Particle.ENCHANT, null, Sound.ITEM_BOOK_PAGE_TURN)),
                new SimpleSkill("buku_book_flight", "Cưỡi Sách Bay Lượn (Book Flight)", "Triệu hồi sách khổng lồ làm bệ đỡ bay tự do trên bầu trời trong 7 giây!", 13, 24, Material.BOOK,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 7000L, "Sách Bay Ma Thuật", Particle.ENCHANT, null, Sound.ITEM_BOOK_PAGE_TURN, new PotionEffect(PotionEffectType.SPEED, 140, 1))),
                new SimpleSkill("buku_illusion_beam", "Ảo Ảnh Trang Sách (Story Illusion)", "Bắn chùm chữ ma thuật 18 block kéo tâm trí địch vào truyện gây Darkness + Slowness III.", 9, 24, Material.INK_SAC,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 9.5, 0.4, Particle.ENCHANT, null, Sound.BLOCK_ENCHANTMENT_TABLE_USE, 0, false, new PotionEffect(PotionEffectType.DARKNESS, 80, 0), new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("buku_bookmark_swap", "Kẹp Trang Chuyển Chương (Chapter Shift)", "Đảo ngược trang sách hoán đổi vị trí tức thời với kẻ địch trong 20 block!", 10, 22, Material.FEATHER,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 70, 1)); return SkillEffects.shamblesSwap(plugin, p, prof, 20.0); }),
                new SimpleSkill("buku_book_world", "Thế Giới Ngục Sách (Book World)", "Giam toàn bộ kẻ địch trong bán kính 9 block vào thế giới sách 5.5 giây làm mù, trói cứng và rút máu!", 18, 40, Material.BOOK,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 110, 4.1, 0.14, Particle.ENCHANT, null, Sound.BLOCK_ENCHANTMENT_TABLE_USE, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.BLINDNESS, 70, 0), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)))
        ));
    }

    private static DevilFruit createChiyuChiyu() {
        return new ExtraFruit("chiyu_chiyu", "Chiyu Chiyu no Mi", "Trái Chữa Lành", "Mansherry", FruitType.PARAMECIA, Material.GHAST_TEAR, "Trái hồi phục tối thượng của One Piece: nước mắt thần kỳ chữa lành vết thương, tạo giáp hồi sinh & Bồ Công Anh Chữa Lành!", null, null, List.of(
                new SimpleSkill("chiyu_healing_tear", "Giọt Lệ Chữa Lành (Healing Tears)", "Rơi giọt lệ chữa lành hồi ngay 11 máu, xóa hiệu ứng xấu & đẩy lùi kẻ địch áp sát!", 11, 24, Material.GHAST_TEAR,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 100, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 11.0, 7.5); }),
                new SimpleSkill("chiyu_chiyupopo", "Hoa Bồ Công Anh (Chiyupopo)", "Giải phóng cánh hoa vàng 9 block hồi phục sinh lực liên tục và làm yếu kẻ thù xung quanh.", 14, 28, Material.YELLOW_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 140, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 140, 1)); return SkillEffects.areaWave(plugin, p, prof, 9.0, 8.5, 1.0, Particle.HEART, null, Sound.ENTITY_PLAYER_LEVELUP, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 90, 1)); }),
                new SimpleSkill("chiyu_restoration_ray", "Tia Quang Phục Hồi (Restoration Ray)", "Bắn chùm sáng thần kỳ 18 block làm chói mắt đối thủ đồng thời chuyển hóa năng lượng hồi phục!", 7, 20, Material.GLOWSTONE_DUST,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 60, 1)); return SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.7, 9.0, 0.6, Particle.END_ROD, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.GLOWING, 100, 0), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1)); }),
                new SimpleSkill("chiyu_sanctuary_shield", "Kết Giới Dịu Dàng (Gentle Ward)", "Bọc kết giới hoa hồng 5 giây (Resistance III + Regen II) phản đẩy mọi kẻ thù xâm phạm.", 14, 28, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.2, 6.5, Particle.HEART, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.REGENERATION, 110, 1))),
                new SimpleSkill("chiyu_miracle_restore", "Kỳ Tích Tái Sinh (Miracle Restoration)", "Kích hoạt kỳ tích chữa lành tối thượng 14 giây: Regen III + Absorption III + Resistance II + Speed II & sóng hoa 9 block!", 22, 42, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "chiyu_miracle", 14000L, "Kỳ Tích Chữa Lành", Particle.TOTEM_OF_UNDYING, null, Sound.UI_TOAST_CHALLENGE_COMPLETE, 9.0, 11.0, new PotionEffect(PotionEffectType.REGENERATION, 260, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 280, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 260, 1, true, false), new PotionEffect(PotionEffectType.SPEED, 260, 1, true, false)))
        ));
    }

    private static DevilFruit createChokiChoki() {
        return new ExtraFruit("choki_choki", "Choki Choki no Mi", "Trái Kéo", "Inazuma", FruitType.PARAMECIA, Material.SHEARS, "Biến tay thành kéo khổng lồ cắt đá thép như cắt giấy, uốn lượn mặt đất như dải băng để tấn công và phòng thủ.", null, null, List.of(
                new SimpleSkill("choki_giant_snip", "Nhát Cắt Khổng Lồ (Okanamari Snip)", "Vung cặp kéo khổng lồ cắt đôi không khí 16 block gây sát thương xuyên giáp sắc bén.", 6, 18, Material.SHEARS,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 85.0, 10.5, 0.7, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("choki_paper_stone", "Cắt Đá Như Giấy (Paper Stone)", "Cắt mặt đất thành dải băng đá phóng thẳng 18 block hất tung và làm chậm kẻ địch!", 8, 22, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 10.5, 1.0, Particle.CRIT, null, Sound.BLOCK_STONE_HIT, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 70, 1))),
                new SimpleSkill("choki_scissor_dash", "Xung Kích Lưỡi Kéo (Scissor Dash)", "Lao vút 13 block kẹp chéo hai lưỡi kéo khổng lồ cắt xuyên hàng ngũ đối thủ.", 9, 24, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 11.0, Particle.SWEEP_ATTACK, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("choki_folded_wall", "Tường Đá Gấp Giấy (Origami Wall)", "Cắt rồi gấp nền đá thành bức tường 4.5 giây (Resistance III) chặn đòn và phản cắt kẻ tấn công.", 13, 26, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 7.0, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("choki_earth_ribbon", "Xé Toạc Mặt Đất (Earth Ribbon)", "Cắt bung mặt đất bán kính 9 block nhấc bổng đối thủ lên không trung rồi đập xuống tan tác!", 16, 36, Material.ORANGE_DYE,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 9.0, 13.5, 2.0))
        ));
    }

    private static DevilFruit createDekaDeka() {
        return new ExtraFruit("deka_deka", "Deka Deka no Mi", "Trái Khổng Lồ", "Sanjuan Wolf", FruitType.PARAMECIA, Material.BRICK, "Chiến Hạm Khổng Lồ: Phóng đại kích thước cơ thể vượt xa cả tộc Người Khổng Lồ để nghiền nát cả một hòn đảo!", null, null, List.of(
                new SimpleSkill("deka_titan_stomp", "Bước Chân Chiến Hạm (Titan Stomp)", "Dậm chân khổng lồ tạo sóng địa chấn 8 block hất tung toàn bộ sinh vật xung quanh.", 8, 24, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 11.5, 1.5, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("deka_giant_punch", "Thiết Quyền Khổng Lồ (Colossus Punch)", "Vung nắm đấm lớn bằng tòa nhà đẩy sóng xung kích 18 block đánh văng đối thủ cực xa!", 9, 26, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.4, 12.5, 1.8, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, false)),
                new SimpleSkill("deka_sweeping_arm", "Quét Sạch Chiến Trường (Titan Sweep)", "Quơ cánh tay khổng lồ quét góc 130 độ càn sạch mọi mục tiêu trong 16 block.", 11, 28, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 130.0, 12.0, 1.6, Particle.CLOUD, null, Sound.ENTITY_RAVAGER_ROAR, 0)),
                new SimpleSkill("deka_sea_splash", "Sóng Lớn Chiến Hạm (Battleship Splash)", "Tạo 5 đợt sóng va đập khổng lồ giáng xuống toàn bộ vùng ngắm!", 15, 34, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 6.5, 10.5, Particle.SPLASH, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 70, 1))),
                new SimpleSkill("deka_colossus", "Hóa Chiến Hạm Khổng Lồ (Colossal Battleship)", "Phóng đại tối đa cơ thể 16 giây (scale 1.95x + hào quang khổng lồ 3D + Strength III + Resistance III + Absorption III)!", 24, 48, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "deka_colossus", 16000L, "Chiến Hạm Khổng Lồ", Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_ROAR, 10.0, 15.5, new PotionEffect(PotionEffectType.STRENGTH, 320, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 320, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 320, 2, true, false)))
        ));
    }

    private static DevilFruit createDoaDoa() {
        return new ExtraFruit("doa_doa", "Doa Doa no Mi", "Trái Cánh Cửa", "Blueno", FruitType.PARAMECIA, Material.STICK, "Mở cánh cửa trên không khí (Air Door) để tàng hình né đòn, dịch chuyển tức thời và xoay đầu đối thủ với Kaiten Door!", null, null, List.of(
                new SimpleSkill("doa_air_door", "Cửa Không Gian (Air Door)", "Mở cánh cửa giữa không trung dịch chuyển tức thời 18 block và tàng hình 3 giây!", 7, 20, Material.STICK,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 60, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 18.0, true, 7.0, Particle.PORTAL, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("doa_kaiten_door", "Cửa Xoay Mặt (Kaiten Door)", "Mở cửa xoay ngay trên mặt đối thủ 14 block khiến chúng choáng váng, mù mắt & mất phương hướng!", 8, 22, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 14.0, 1.7, 10.0, 0.7, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false, new PotionEffect(PotionEffectType.BLINDNESS, 70, 0), new PotionEffect(PotionEffectType.SLOWNESS, 80, 2))),
                new SimpleSkill("doa_tekkai_rin", "Thiết Khối Luân (Tekkai Rin)", "Chui vào không gian sau cánh cửa 4.5 giây (Invisibility + Resistance III) né trọn combo đối thủ!", 13, 26, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.6, 7.0, Particle.PORTAL, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.INVISIBILITY, 90, 0), new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("doa_door_swap", "Cổng Đảo Chiều (Portal Door)", "Mở hai cánh cửa không gian hoán đổi tức thì vị trí với kẻ địch trong 20 block!", 10, 22, Material.ENDER_PEARL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 70, 1)); return SkillEffects.shamblesSwap(plugin, p, prof, 20.0); }),
                new SimpleSkill("doa_dimension_ambush", "Hành Lang Thứ Nguyên (Air Dimension)", "Triển khai hành lang cánh cửa 8.5 block trong 5 giây làm mù tối và tập kích liên tục mọi kẻ địch!", 17, 38, Material.ENDER_EYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 100, 0)); return SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 4.0, 0.1, Particle.REVERSE_PORTAL, null, Sound.ENTITY_ENDERMAN_TELEPORT, new PotionEffect(PotionEffectType.DARKNESS, 80, 0), new PotionEffect(PotionEffectType.SLOWNESS, 80, 2)); })
        ));
    }

    private static DevilFruit createDoruDoru() {
        return new ExtraFruit("doru_doru", "Doru Doru no Mi", "Trái Sáp Nến", "Galdino (Mr. 3)", FruitType.PARAMECIA, Material.HONEYCOMB, "Tạo sáp nến cứng ngang thép: trói tượng sáp Candle Lock, dựng tường sáp chặn độc và mặc Giáp Chiến Sĩ Sáp Candle Champion!", null, null, List.of(
                new SimpleSkill("doru_candle_lock", "Khóa Sáp Nến (Candle Lock)", "Bắn luồng sáp lỏng 17 block đông cứng thành thép giam chặt chân kẻ địch (Slowness IV).", 6, 18, Material.HONEYCOMB,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 17.0, 1.7, 9.0, 0.3, Particle.DUST, Color.fromRGB(254, 249, 195), Sound.BLOCK_STONE_HIT, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3))),
                new SimpleSkill("doru_candle_wall", "Bức Tường Sáp Thép (Candle Wall)", "Dựng tường sáp cứng như thép trong 5 giây (Resistance III + Absorption II) chặn đòn đánh và độc tố!", 12, 26, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.0, 7.5, Particle.DUST, Color.fromRGB(255, 250, 220), Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.ABSORPTION, 110, 1))),
                new SimpleSkill("doru_wax_harpoon", "Lao Sáp Xuyên Thấu (Candle Harpoon)", "Phóng 5 mũi lao sáp cứng như sắt xuyên thẳng mục tiêu tầm 19 block.", 8, 22, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 19.0, 3.7, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("doru_candle_service", "Tiệc Sáp Nến Khổng Lồ (Candle Service)", "Triển khai tháp nến sáp 8 block trong 5 giây phủ sáp đông cứng mọi kẻ địch bên trong!", 15, 34, Material.YELLOW_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.8, 0.1, Particle.FLAME, null, Sound.ITEM_FIRECHARGE_USE, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("doru_champion", "Chiến Sĩ Sáp Nến (Candle Champion)", "Mặc bộ giáp Robot Sáp Khổng Lồ 15 giây (scale 1.48x + giáp sáp 3D + Resistance III + Strength III) & đấm sáp 8.5 block!", 21, 44, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "doru_champion", 15000L, "Chiến Sĩ Sáp Nến", Particle.DUST, Color.fromRGB(254, 249, 195), Sound.ENTITY_IRON_GOLEM_REPAIR, 8.5, 13.5, new PotionEffect(PotionEffectType.RESISTANCE, 300, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 240, 2, true, false)))
        ));
    }

    private static DevilFruit createFudeFude() {
        return new ExtraFruit("fude_fude", "Fude Fude no Mi", "Trái Bút Lông", "Kurozumi Kanjuro", FruitType.PARAMECIA, Material.INK_SAC, "Họa hình thành thật: vẽ mây mực bay lượn, mưa tên mực, đại xà mực và linh hồn lửa Kazenbo thiêu rụi mọi thứ!", null, null, List.of(
                new SimpleSkill("fude_ukiyo_arrows", "Mưa Tên Mực (Ukiyo Evening Shower)", "Vẽ đám mây mực phóng 6 loạt mưa tên mực đen trút xuống mục tiêu tầm 20 block!", 7, 22, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 3.8, Particle.SQUID_INK, null, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.BLINDNESS, 45, 0))),
                new SimpleSkill("fude_ink_crane", "Hạc Mực Phi Hành (Ink Crane)", "Vẽ chim hạc mực khổng lồ cưỡi bay tự do trên bầu trời trong 7 giây!", 13, 24, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 7000L, "Hạc Mực Phi Hành", Particle.SQUID_INK, null, Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 140, 1))),
                new SimpleSkill("fude_ink_serpent", "Bạch Xà Mực Đen (Ink Serpent)", "Vẽ mãng xà mực khổng lồ lao xoáy tới trước 18 block cắn xé và làm mù kẻ địch!", 10, 26, Material.INK_SAC,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 18.0, 3.6, 11.5, 0.65, Particle.SQUID_INK, null, Sound.ENTITY_WITHER_SHOOT, 0, new PotionEffect(PotionEffectType.BLINDNESS, 70, 0), new PotionEffect(PotionEffectType.WITHER, 70, 0))),
                new SimpleSkill("fude_ink_clone", "Họa Thân Thế Mạng (Ink Clone)", "Vẽ phân thân mực thế mạng 4.5 giây (Resistance II + Invisibility) đánh lạc hướng và phản công!", 13, 26, Material.BLACK_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.8, 7.0, Particle.SQUID_INK, null, Sound.ENTITY_ENDERMAN_TELEPORT, new PotionEffect(PotionEffectType.RESISTANCE, 100, 1), new PotionEffect(PotionEffectType.INVISIBILITY, 60, 0))),
                new SimpleSkill("fude_kazenbo", "Oán Hỏa Tiền Phương (Kazenbo)", "Tuyệt kỹ vẽ đại yêu quái lửa Kazenbo giáng 5 vụ nổ hỏa ngục thiêu rụi toàn bộ khu vực ngắm!", 18, 42, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 6.5, 12.0, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, false, 120, new PotionEffect(PotionEffectType.WITHER, 80, 1)))
        ));
    }

    private static DevilFruit createFukuFuku() {
        return new ExtraFruit("fuku_fuku", "Fuku Fuku no Mi", "Trái Trang Phục", "Kin'emon", FruitType.PARAMECIA, Material.LEATHER, "Hóa trang giáp trụ tức thời kết hợp Hồ Hỏa Lưu (Kitsunebi-ryu): triệu hồi chiến giáp Wano và chém lửa siêu sắc!", null, null, List.of(
                new SimpleSkill("fuku_foxfire_slash", "Hồ Hỏa Lưu: Hỏa Diễm Trảm (Homurasaki)", "Vung song kiếm Hồ Hỏa chém vòng cung lửa 16 block thiêu cháy và cắt đứt đòn lửa đối thủ!", 6, 20, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 95.0, 11.0, 0.9, Particle.FLAME, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 80)),
                new SimpleSkill("fuku_samurai_armor", "Hóa Giáp Võ Sĩ Đạo (Samurai Garb)", "Đặt lá trên đầu biến hóa bộ giáp Võ Sĩ Đạo 5 giây (Resistance III + Fire Resistance + Absorption II)!", 12, 24, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 3.8, 7.0, Particle.TOTEM_OF_UNDYING, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 120, 2), new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 160, 0), new PotionEffect(PotionEffectType.ABSORPTION, 120, 1))),
                new SimpleSkill("fuku_ninja_disguise", "Cải Trang Nhẫn Giả (Stealth Garb)", "Biến trang phục tàng hình lao lướt 13 block đánh úp chí mạng phía sau kẻ địch!", 8, 22, Material.LEATHER,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 60, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 10.0, Particle.CLOUD, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("fuku_karyu_issen", "Hỏa Long Nhất Thiểm (Karyu Issen)", "Đâm tia kiếm lửa xuyên thẳng 19 block thiêu đốt mạnh mục tiêu!", 10, 26, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 19.0, 1.7, 12.0, 0.9, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 100, false)),
                new SimpleSkill("fuku_akazaya_oath", "Cửu Hồng Bao: Phấn Hỏa Chiến Giáp", "Khoác Đại Giáp Xích Sao 14 giây (Strength III + Resistance II + Fire Resistance) & chém sóng lửa 8.5 block!", 19, 40, Material.RED_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "fuku_samurai", 14000L, "Đại Giáp Cửu Hồng Bao", Particle.FLAME, null, Sound.UI_TOAST_CHALLENGE_COMPLETE, 8.5, 13.5, new PotionEffect(PotionEffectType.STRENGTH, 280, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 1, true, false), new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 280, 0, true, false)))
        ));
    }

    private static DevilFruit createFuwaFuwa() {
        return new ExtraFruit("fuwa_fuwa", "Fuwa Fuwa no Mi", "Trái Trôi Nổi", "Shiki", FruitType.PARAMECIA, Material.FEATHER, "Huyền thoại Sư Tử Vàng: Miễn nhiễm sát thương rơi, bay lượn tự do không trọng lực và điều khiển địa hình thành Sư Tử Đá khổng lồ!", null, null, List.of(
                new SimpleSkill("fuwa_zamba", "Trảm Ba Kiếm (Zamba)", "Đá song kiếm Oto & Kogarashi phóng sóng trảm khí vàng chém xuyên 22 block!", 6, 20, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 22.0, 90.0, 11.5, 1.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("fuwa_sky_float", "Phi Hành Trôi Nổi (Zero Gravity Flight)", "Tự làm bản thân bay lượn tự do trên bầu trời suốt 10 giây kèm tốc độ cực cao!", 12, 22, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 10000L, "Sư Tử Vàng Phi Hành", Particle.END_ROD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 200, 2))),
                new SimpleSkill("fuwa_shishi_odoshi", "Sư Tử Uy Hiếp (Shishi Odoshi)", "Nhấc bổng mặt đất và mọi kẻ địch trong 10 block lên không trung rồi đập nát xuống sàn!", 12, 30, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 10.0, 13.0, 2.0)),
                new SimpleSkill("fuwa_shishi_senjindani", "Sư Tử Thiên Tiến Cốc (Senjindani)", "Phóng 7 lưỡi kiếm khí sắc lẹm liên hoàn từ không trung xé nát đối thủ tầm 24 block!", 10, 28, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 3, 24.0, 4.3, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("fuwa_earth_lions", "Bầy Sư Tử Địa Chấn (Shishi Odoshi: Chima)", "Nâng hàng loạt tảng đá khổng lồ giáng 6 vụ oanh tạc sư tử đá hủy diệt chiến trường!", 19, 44, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 7.0, 13.0, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_ROAR, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 80, 2)))
        ));
    }

    private static DevilFruit createGabuGabu() {
        return new ExtraFruit("gabu_gabu", "Gabu Gabu no Mi", "Trái Rượu", "Vasco Shot", FruitType.PARAMECIA, Material.GLASS_BOTTLE, "Tạo rượu mạnh gây say choáng (Darkness + Slowness) rồi phun lửa cồn thiêu rụi toàn bộ khu vực!", null, null, List.of(
                new SimpleSkill("gabu_heavy_flame", "Hơi Thở Rượu Cháy (Heavy Flame)", "Phun luồng rượu bốc lửa dài 19 block thiêu đốt dữ dội và làm đối thủ choáng váng!", 6, 20, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 19.0, 1.9, 10.5, 0.8, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 100, false, new PotionEffect(PotionEffectType.DARKNESS, 50, 0))),
                new SimpleSkill("gabu_molotov_barrage", "Bom Rượu Liên Hoàn (Liquor Barrage)", "Ném 6 vò rượu cháy nổ liên tiếp oanh tạc mục tiêu tầm 19 block.", 9, 24, Material.GLASS_BOTTLE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 19.0, 3.7, Particle.FLAME, null, Sound.ITEM_FIRECHARGE_USE, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("gabu_drunken_sip", "Nốc Rượu Cuồng Bạo (Heavy Drink)", "Uống ực rượu mạnh hồi ngay 8 máu, nhận Strength II + Resistance I & phun sóng cồn đẩy địch!", 13, 26, Material.GLASS_BOTTLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 140, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 120, 0)); return SkillEffects.castPainBubble(plugin, p, prof, 8.0, 8.5); }),
                new SimpleSkill("gabu_alcohol_vortex", "Lốc Xoáy Rượu Lửa (Spirits Vortex)", "Quay lốc xoáy hơi cồn rực lửa cuốn bay và đốt cháy mọi mục tiêu dọc đường.", 13, 32, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 18.0, 4.0, 11.5, 0.7, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 100, new PotionEffect(PotionEffectType.DARKNESS, 60, 0))),
                new SimpleSkill("gabu_inferno_tavern", "Tửu Quán Địa Ngục (Drunken Inferno)", "Trải biển rượu bốc cháy 8.5 block trong 5 giây gây say choáng và thiêu rụi toàn bộ kẻ địch!", 17, 40, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 4.3, 0.06, Particle.FLAME, null, Sound.ENTITY_GENERIC_EXPLODE, new PotionEffect(PotionEffectType.DARKNESS, 80, 0), new PotionEffect(PotionEffectType.SLOWNESS, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1)))
        ));
    }

    private static DevilFruit createGiroGiro() {
        return new ExtraFruit("giro_giro", "Giro Giro no Mi", "Trái Thấu Thị", "Viola", FruitType.PARAMECIA, Material.ENDER_EYE, "Thấu thị 4.000 km: làm phát sáng (Glowing) mọi kẻ địch xung quanh, đọc vị điểm yếu và hóa nước mắt thành Cá Voi Sắt!", null, null, List.of(
                new SimpleSkill("giro_clairvoyance", "Thấu Thị 4.000 Km (Clairvoyance)", "Quét sóng thấu thị 12 block khiến mọi kẻ địch phát sáng (Glowing), yếu ớt và lộ rõ điểm yếu!", 8, 20, Material.ENDER_EYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 1)); return SkillEffects.areaWave(plugin, p, prof, 12.0, 7.5, 0.6, Particle.END_ROD, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.GLOWING, 200, 0), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)); }),
                new SimpleSkill("giro_peeping_mind", "Đọc Thấu Tâm Trí (Peeping Mind)", "Nhìn xuyên thấu tinh thần đối thủ tầm 20 block gây choáng tối mắt và làm chậm nặng!", 7, 20, Material.SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.7, 9.0, 0.5, Particle.ENCHANT, null, Sound.BLOCK_ENCHANTMENT_TABLE_USE, 0, false, new PotionEffect(PotionEffectType.GLOWING, 160, 0), new PotionEffect(PotionEffectType.DARKNESS, 60, 0), new PotionEffect(PotionEffectType.SLOWNESS, 80, 1))),
                new SimpleSkill("giro_mekujira", "Nhãn Kình Thiết Lệ (Hierro Lagrima: Mekujira)", "Hóa nước mắt thành hai con cá voi thép khổng lồ phóng thẳng 20 block nghiền nát đối thủ!", 9, 26, Material.GHAST_TEAR,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.1, 11.5, 1.2, Particle.SPLASH, null, Sound.ENTITY_ELDER_GUARDIAN_AMBIENT, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 70, 1))),
                new SimpleSkill("giro_tear_barrage", "Mưa Lệ Sắt (Iron Tear Volley)", "Bắn liên hoàn 6 giọt lệ thép nặng trĩu tầm 22 block gây sát thương xuyên giáp.", 10, 26, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 22.0, 3.8, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("giro_all_seeing_domain", "Thiên Nhãn Toàn Tri (All-Seeing Domain)", "Mở trường thấu thị 10 block trong 5 giây làm lộ diện toàn bộ kẻ thù, giảm phòng thủ & gây sát thương sóng tâm linh!", 17, 38, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 10.0, 100, 3.9, 0.05, Particle.END_ROD, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.GLOWING, 200, 0), new PotionEffect(PotionEffectType.WEAKNESS, 100, 2), new PotionEffect(PotionEffectType.SLOWNESS, 90, 1)))
        ));
    }

    private static DevilFruit createGochaGocha() {
        return new ExtraFruit("gocha_gocha", "Gocha Gocha no Mi", "Trái Hợp Thể", "Charlotte Newshi", FruitType.PARAMECIA, Material.SLIME_BALL, "Hợp nhất thập bào thai thành chiến binh khổng lồ mang mười lần sức mạnh và trường kiếm lưỡi hái khổng lồ!", null, null, List.of(
                new SimpleSkill("gocha_scythe_arc", "Trảm Lưỡi Hái Hợp Thể (Fusion Scythe)", "Vung lưỡi hái thập nhân chém rộng 110 độ cắt xuyên mọi mục tiêu trong 16 block.", 6, 20, Material.IRON_HOE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 110.0, 10.5, 1.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("gocha_tenfold_barrage", "Thập Nhân Liên Kích (Decuplet Rush)", "Phối hợp nhịp nhàng 7 đòn chém đâm liên hoàn áp đảo kẻ địch phía trước.", 8, 24, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 3, 16.0, 3.6, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("gocha_split_dash", "Tách Thân Tập Kích (Split Ambush)", "Tách rồi tái hợp tức thì 13 block phía trước đánh úp gây sát thương lớn!", 8, 22, Material.CHORUS_FRUIT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, true, 10.0, Particle.PORTAL, Sound.ENTITY_ENDERMAN_TELEPORT)),
                new SimpleSkill("gocha_united_wall", "Liên Kết Hộ Thể (United Guard)", "Kết nối sinh lực tập thể 4.5 giây nhận Resistance III + Absorption II & phản đánh kẻ áp sát.", 13, 28, Material.RED_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 7.5, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.ABSORPTION, 100, 1))),
                new SimpleSkill("gocha_decuplet_colossus", "Thập Nhân Hợp Thể Khổng Lồ (Decuplet Fusion)", "Hợp nhất toàn lực 15 giây (scale 1.60x + hào quang hợp thể 3D + Strength III + Resistance II) & sóng trảm 9 block!", 21, 44, Material.NETHERITE_HOE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "gocha_colossus", 15000L, "Thập Nhân Hợp Thể", Particle.EXPLOSION, null, Sound.ENTITY_RAVAGER_ROAR, 9.0, 14.5, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 2, true, false)))
        ));
    }

    private static DevilFruit createGuruGuru() {
        return new ExtraFruit("guru_guru", "Guru Guru no Mi", "Trái Chóng Chóng", "Buffalo", FruitType.PARAMECIA, Material.WIND_CHARGE, "Biến cơ thể thành cánh quạt phản lực: miễn nhiễm sát thương rơi, bay lượn tự do và tạo cuồng phong thổi bay địch!", null, null, List.of(
                new SimpleSkill("guru_toppu_matasaburo", "Đột Phong Matasaburo (Toppu Matasaburo)", "Quay cánh quạt tốc độ cao phóng luồng gió cực mạnh 20 block thổi văng mọi đối thủ và quét tan khói độc!", 6, 18, Material.WIND_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.2, 9.5, 1.8, Particle.CLOUD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, 0, false)),
                new SimpleSkill("guru_propeller_flight", "Cánh Quạt Phi Hành (Rotor Flight)", "Quay cánh quạt bay lượn tự do trên bầu trời trong 8 giây với tốc độ cao!", 12, 22, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 8000L, "Chóng Chóng Phi Hành", Particle.CLOUD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 160, 2))),
                new SimpleSkill("guru_rotor_charge", "Xung Kích Cánh Quạt (Rotor Charge)", "Xoay người như mũi khoan gió lao vọt 14 block húc bay toàn bộ kẻ địch trên đường bay.", 8, 22, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 10.5, Particle.CLOUD, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("guru_typhoon_spiral", "Siêu Lốc Chóng Chóng (Rotor Tornado)", "Tạo cơn lốc xoáy gió khổng lồ cuốn phăng và hất tung kẻ địch lên không trung.", 12, 30, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 19.0, 4.2, 11.5, 0.95, Particle.CLOUD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, 0)),
                new SimpleSkill("guru_hurricane_burst", "Cuồng Phong Bão Tố (Hurricane Burst)", "Quay cực đại tạo áp suất bão 9 block thổi bay toàn bộ kẻ địch xung quanh & nhận Resistance II!", 16, 36, Material.LIGHT_BLUE_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 100, 1)); return SkillEffects.areaWave(plugin, p, prof, 9.0, 12.5, 2.0, Particle.EXPLOSION, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true); })
        ));
    }

    private static DevilFruit createHanaHana() {
        return new ExtraFruit("hana_hana", "Hana Hana no Mi", "Trái Hoa", "Nico Robin", FruitType.PARAMECIA, Material.PINK_DYE, "Mọc vô số cánh tay hoa khống chế đối thủ từ mọi khoảng cách, mọc cánh hoa bay lượn & hóa Ác Quỷ Hoa Demonio Fleur!", null, null, List.of(
                new SimpleSkill("hana_clutch", "Bẻ Khớp Hoa Nở (Seis Fleur: Clutch)", "Mọc 6 cánh tay ngay trên người đối thủ tầm 18 block khóa chặt và bẻ gãy (Slowness IV + Weakness II)!", 6, 20, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 10.5, 0.2, Particle.HEART, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 90, 1))),
                new SimpleSkill("hana_cien_fleur_wing", "Bách Hoa Chi Dực (Cien Fleur: Wing)", "Mọc 100 cánh tay kết thành đôi cánh hoa hồng bay lượn tự do trong 6 giây!", 13, 24, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 6000L, "Bách Hoa Chi Dực", Particle.HEART, null, Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 120, 1))),
                new SimpleSkill("hana_mil_fleur_stomp", "Thiên Hoa Cự Túc (Mil Fleur: Gigantesco Mano)", "Mọc cặp tay chân khổng lồ giáng 5 đòn đạp nghiền nát xuống khu vực ngắm!", 12, 30, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 6.0, 10.5, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("hana_fishman_karate", "Thiên Hoa Không Thủ Đạo (Giganteum Palm)", "Kết hợp Không Thủ Đạo Người Cá tung sóng chưởng hoa khổng lồ 9 block hất tung mọi kẻ địch!", 13, 32, Material.QUARTZ,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.0, 12.5, 1.5, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true)),
                new SimpleSkill("hana_demonio_fleur", "Ác Quỷ Hoa Nở (Demonio Fleur)", "Hóa thân Ác Quỷ Đỏ Khổng Lồ 15 giây (scale 1.65x + cánh sừng quỷ 3D + Strength III + Resistance II) & đại khóa 10 block!", 22, 48, Material.RED_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "hana_demonio", 15000L, "Ác Quỷ Demonio Fleur", Particle.DUST, Color.fromRGB(220, 38, 38), Sound.ENTITY_WITHER_SPAWN, 10.0, 15.5, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 2, true, false)))
        ));
    }

    private static DevilFruit createHiraHira() {
        return new ExtraFruit("hira_hira", "Hira Hira no Mi", "Trái Cờ Bay", "Diamante", FruitType.PARAMECIA, Material.PAPER, "Biến thép và địa hình mềm dẻo bay phấp phới như lá cờ: áo choàng thép cản đòn & mưa ngôi sao gai Death Enjambre!", null, null, List.of(
                new SimpleSkill("hira_corrida_glaive", "Kiếm Cờ Phấp Phới (Locking Blade)", "Uốn lượn thanh kiếm mềm như dải lụa rồi hóa cứng chém xuyên 18 block cực khó đoán!", 6, 18, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 95.0, 10.5, 0.8, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("hira_steel_cape", "Áo Choàng Thép Cờ (Flag Cape Guard)", "Phất áo choàng thép mềm 4.5 giây (Resistance III) hấp thụ lực đòn và quất bật ngược kẻ địch!", 12, 26, Material.RED_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 7.5, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("hira_half_moon", "Bán Nguyệt Kiếm Cờ (Han-Getsu Glaive)", "Vung lưỡi đao hình trăng khuyết cắt nứt mặt đất phía trước 20 block gây sát thương cực mạnh!", 9, 26, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.8, 12.0, 1.1, Particle.SWEEP_ATTACK, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("hira_army_bandera", "Mặt Đất Gợn Sóng (Army Bandera)", "Biến mặt đất trong 9 block thành lá cờ nhấp nhô làm mất thăng bằng (Slowness III) và hất tung kẻ địch!", 13, 30, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.0, 10.5, 1.3, Particle.CLOUD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("hira_death_enjambre", "Mưa Ngôi Sao Tử Thần (Death Enjambre)", "Bắn pháo hoa thả mưa 6 đợt sao gai sắt khổng lồ giáng xuống đâm nát toàn bộ chiến trường!", 18, 42, Material.GLOWSTONE_DUST,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 7.0, 11.5, Particle.FIREWORK, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, false, 0, new PotionEffect(PotionEffectType.WITHER, 70, 0)))
        ));
    }

    private static DevilFruit createHobiHobi() {
        return new ExtraFruit("hobi_hobi", "Hobi Hobi no Mi", "Trái Đồ Chơi", "Sugar", FruitType.PARAMECIA, Material.SWEET_BERRIES, "Chỉ cần một chạm biến đối thủ thành đồ chơi mất hết sức chiến đấu (Slowness V + Weakness III) và triệu hồi Nutcracker!", null, null, List.of(
                new SimpleSkill("hobi_toy_touch", "Một Chạm Hóa Đồ Chơi (Little Black Bears)", "Lao chớp nhoáng 11 block chạm nhẹ hóa đối thủ thành đồ chơi tê liệt (Slowness IV + Weakness III)!", 8, 22, Material.SWEET_BERRIES,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 10.0, Particle.ENCHANT, Sound.BLOCK_NOTE_BLOCK_PLING, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 120, 2))),
                new SimpleSkill("hobi_contract_curse", "Khế Ước Nô Lệ (Toy Contract)", "Phóng lời nguyền khế ước 16 block tước đoạt khả năng phản kháng & làm mù mục tiêu!", 8, 22, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.7, 9.0, 0.3, Particle.WITCH, null, Sound.ENTITY_EVOKER_CAST_SPELL, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 120, 2), new PotionEffect(PotionEffectType.BLINDNESS, 60, 0))),
                new SimpleSkill("hobi_headcracker", "Kẹp Hạt Dẻ Khổng Lồ (Headcracker Doll)", "Triệu hồi 5 đợt đồ chơi khổng lồ Headcracker lao tới cắn nghiền đối thủ phía trước!", 10, 26, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 18.0, 3.9, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK)),
                new SimpleSkill("hobi_memory_erase", "Xóa Sạch Ký Ức (Forgotten Name)", "Phát sóng xóa ký ức 8 block làm kẻ địch chìm vào bóng tối, yếu ớt & chậm chạp!", 13, 30, Material.PURPLE_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 10.5, 0.9, Particle.PORTAL, null, Sound.ENTITY_ELDER_GUARDIAN_CURSE, 0, false, new PotionEffect(PotionEffectType.DARKNESS, 90, 0), new PotionEffect(PotionEffectType.WEAKNESS, 110, 2))),
                new SimpleSkill("hobi_toy_factory", "Nhà Máy Đồ Chơi (Toy Box Domain)", "Triển khai hộp đồ chơi khổng lồ 8.5 block trong 5 giây khóa cứng và nguyền rủa toàn bộ kẻ địch!", 18, 40, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 4.0, 0.12, Particle.WITCH, null, Sound.BLOCK_NOTE_BLOCK_CHIME, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 120, 2)))
        ));
    }

    private static DevilFruit createHoroHoro() {
        return new ExtraFruit("horo_horo", "Horo Horo no Mi", "Trái Hồn Ma", "Perona", FruitType.PARAMECIA, Material.GHAST_TEAR, "Công Chúa Ma: Phóng Hồn Ma Tiêu Cực rút sạch ý chí đối thủ (Weakness III + Slowness III), xuất hồn bay lượn & kích nổ Mini Hollow!", null, null, List.of(
                new SimpleSkill("horo_negative_hollow", "Hồn Ma Tiêu Cực (Negative Hollow)", "Phóng hồn ma trắng xuyên qua kẻ địch tầm 20 block khiến chúng tuyệt vọng quỳ gối (Weakness III + Slowness IV)!", 6, 18, Material.GHAST_TEAR,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.9, 9.0, 0.4, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_ELDER_GUARDIAN_CURSE, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 120, 2), new PotionEffect(PotionEffectType.SLOWNESS, 110, 3))),
                new SimpleSkill("horo_mini_hollow", "Ma Con Bộc Phá (Mini Hollow: Ghost Rap)", "Thả 6 hồn ma mini búng tay phát nổ liên hoàn oanh tạc đối thủ tầm 20 block!", 8, 24, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 3.8, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("horo_astral_flight", "Xuất Hồn Bay Lượn (Astral Projection)", "Xuất linh hồn bay lượn tự do 8 giây kèm trạng thái tàng hình nhẹ & kháng sát thương!", 13, 24, Material.PHANTOM_MEMBRANE,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 8000L, "Xuất Hồn Horo Horo", Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.INVISIBILITY, 100, 0), new PotionEffect(PotionEffectType.SPEED, 160, 2))),
                new SimpleSkill("horo_ghost_shield", "Vòng Ma Bảo Vệ (Phantom Ward)", "Triệu hồi hồn ma xoay quanh hộ thể 4.5 giây (Resistance II) xuyên qua gây tuyệt vọng cho kẻ đánh gần.", 13, 26, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 7.0, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_EVOKER_CAST_SPELL, new PotionEffect(PotionEffectType.RESISTANCE, 100, 1))),
                new SimpleSkill("horo_toku_hollow", "Đại Ma Khổng Lồ (Toku Hollow: Kamikaze Rap)", "Triệu hồi Đại Hồn Ma Khổng Lồ nổ tung bán kính 9.5 block thổi bay và làm suy sụp ý chí toàn bộ kẻ địch!", 18, 42, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.5, 14.5, 1.6, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true, new PotionEffect(PotionEffectType.WEAKNESS, 120, 2), new PotionEffect(PotionEffectType.SLOWNESS, 100, 2), new PotionEffect(PotionEffectType.DARKNESS, 70, 0)))
        ));
    }

    private static DevilFruit createHoruHoru() {
        return new ExtraFruit("horu_horu", "Horu Horu no Mi", "Trái Hormone", "Emporio Ivankov", FruitType.PARAMECIA, Material.MAGENTA_DYE, "Bậc thầy Hormone & Tân Nhân Yêu Quyền: Tiêm Hormone Hồi Sinh chữa trị, Hormone Hồi Sức bùng nổ lực & Death Wink!", null, null, List.of(
                new SimpleSkill("horu_death_wink", "Nháy Mắt Tử Thần (Death Wink)", "Nháy mắt phóng sóng áp lực không khí 18 block thổi bay kẻ địch với tốc độ siêu thanh!", 6, 18, Material.ENDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.0, 10.5, 1.5, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false)),
                new SimpleSkill("horu_healing_hormone", "Hormone Chữa Lành (Chiyu Hormone)", "Tiêm Hormone kích hoạt hệ miễn dịch hồi ngay 10 máu + xóa hiệu ứng xấu & đẩy lùi kẻ địch!", 13, 26, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 120, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 10.0, 8.5); }),
                new SimpleSkill("horu_tension_hormone", "Hormone Hưng Phấn (Tension Hormone)", "Tiêm Adrenaline cực mạnh 13 giây nhận Strength III + Speed III + Haste II + Resistance I & sóng bùng nổ!", 18, 34, Material.REDSTONE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "horu_tension", 13000L, "Tension Hormone", Particle.HEART, null, Sound.ENTITY_PLAYER_LEVELUP, 6.5, 10.0, new PotionEffect(PotionEffectType.STRENGTH, 260, 2, true, false), new PotionEffect(PotionEffectType.SPEED, 260, 2, true, false), new PotionEffect(PotionEffectType.HASTE, 260, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 200, 0, true, false))),
                new SimpleSkill("horu_rolling_esthe", "Liên Hoàn Nháy Mắt (Ganmen Spectrum)", "Tạo dư ảnh phóng 6 đợt sóng Death Wink liên hoàn oanh tạc mục tiêu tầm 20 block!", 10, 28, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 4.0, Particle.SONIC_BOOM, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST)),
                new SimpleSkill("horu_hell_wink", "Địa Ngục Nháy Mắt (Hell Wink)", "Phóng đại khuôn mặt tung sóng xung kích khổng lồ 9.5 block thổi tung toàn bộ chiến trường!", 17, 40, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.5, 14.5, 2.0, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true, new PotionEffect(PotionEffectType.BLINDNESS, 60, 0), new PotionEffect(PotionEffectType.SLOWNESS, 80, 2)))
        ));
    }

    private static DevilFruit createHoyaHoya() {
        return new ExtraFruit("hoya_hoya", "Hoya Hoya no Mi", "Trái Đèn Thần", "Charlotte Daifuku", FruitType.PARAMECIA, Material.GOLD_INGOT, "Chà xát cơ thể triệu hồi Thần Đèn Khổng Lồ (Majin) cầm trường đao chém nát tàu chiến!", null, null, List.of(
                new SimpleSkill("hoya_genie_slash", "Trường Đao Thần Đèn (Majin Glaive)", "Thần Đèn vung đại đao chém cánh cung xanh lam 18 block cực mạnh!", 6, 20, Material.DIAMOND_AXE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 100.0, 11.5, 1.1, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("hoya_majin_thrust", "Thần Đèn Đột Kích (Majin Thrust)", "Thần Đèn lao vọt 14 block đâm xuyên hàng ngũ đối thủ hất tung lên không!", 8, 24, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 11.5, Particle.CLOUD, Sound.ENTITY_IRON_GOLEM_ATTACK)),
                new SimpleSkill("hoya_majin_barrage", "Liên Trảm Thần Đèn (Majin Flurry)", "Thần Đèn xả 6 nhát chém đại đao liên hoàn càn quét phía trước 19 block.", 10, 26, Material.CYAN_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 19.0, 4.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("hoya_smoke_guard", "Khói Thần Đèn Hộ Giá (Genie Ward)", "Thần Đèn đứng chắn trước mặt 4.5 giây (Resistance III) và chém phản mọi kẻ địch áp sát!", 13, 28, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.2, 8.0, Particle.CLOUD, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("hoya_majin_colossus", "Đại Thần Đèn Giáng Thế (Majin Colossus)", "Triệu hồi Đại Thần Đèn hợp thể 15 giây (scale 1.68x + hào quang thần đèn 3D + Strength III + Resistance II) & sóng đao 9.5 block!", 22, 46, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "hoya_majin", 15000L, "Đại Thần Đèn Majin", Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_RAVAGER_ROAR, 9.5, 15.0, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 2, true, false)))
        ));
    }

    private static DevilFruit createIshiIshi() {
        return new ExtraFruit("ishi_ishi", "Ishi Ishi no Mi", "Trái Đá", "Pica", FruitType.PARAMECIA, Material.FLINT, "Đồng hóa vào đá điều khiển địa hình: gọi Gai Đá khổng lồ, Bàn Tay Đá và biến thân Người Đá Khổng Lồ Pica Golem!", null, null, List.of(
                new SimpleSkill("ishi_charlestone", "Thương Đá Trồi Lên (Charlestone)", "Dựng hàng loạt mũi thương đá sắc nhọn xuyên thẳng 19 block hất tung đối thủ!", 6, 20, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 19.0, 1.9, 11.0, 1.1, Particle.CRIT, null, Sound.BLOCK_STONE_HIT, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("ishi_stone_merge", "Đồng Hóa Xuyên Đá (Stone Assimilation)", "Hòa mình vào nền đá dịch chuyển tức thời 16 block trồi lên đánh úp kẻ địch!", 8, 22, Material.COAL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 70, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 16.0, true, 9.5, Particle.EXPLOSION, Sound.BLOCK_STONE_HIT); }),
                new SimpleSkill("ishi_bitestone", "Hàm Đá Nghiền Nát (Bitestone)", "Tạo hàm đá khổng lồ nhấc bổng kẻ địch trong 9 block rồi kẹp nghiền xuống đất!", 12, 30, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 9.0, 12.5, 2.0)),
                new SimpleSkill("ishi_pulpostone", "Xúc Tu Đá Oanh Tạc (Pulpostone)", "Gọi 6 cột đá khổng lồ giáng xuống đập nát toàn bộ khu vực mục tiêu!", 15, 36, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.5, 11.0, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("ishi_golem_colossus", "Người Đá Khổng Lồ Pica (Stone Colossus)", "Hóa thân Người Đá Khổng Lồ 16 giây (scale 1.88x + giáp đá 3D + Resistance III + Strength III + Absorption III) & đập đất 10 block!", 23, 48, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "ishi_golem", 16000L, "Người Đá Khổng Lồ Pica", Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_ROAR, 10.0, 15.5, new PotionEffect(PotionEffectType.RESISTANCE, 320, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 320, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 320, 2, true, false)))
        ));
    }

    private static DevilFruit createJakeJake() {
        return new ExtraFruit("jake_jake", "Jake Jake no Mi", "Trái Áo Khoác", "Kelly Funk", FruitType.PARAMECIA, Material.LEATHER, "Hợp nhất khoác lên thân xác võ sĩ thép Bobby Funk: tăng giáp cứng như kim cương và xả liên hoàn quyền sát thủ!", null, null, List.of(
                new SimpleSkill("jake_boxer_barrage", "Liên Quyền Sát Thủ (Funk Barrage)", "Xả 7 cú đấm quyền anh bọc sắt tốc độ cao nghiền nát đối thủ tầm gần.", 6, 20, Material.LEATHER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 3, 13.0, 3.6, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK)),
                new SimpleSkill("jake_iron_body", "Thân Xác Thép Bobby (Iron Host)", "Khoác lên cơ thể thép miễn nhiễm lưỡi kiếm trong 5 giây (Resistance III + phản sát thương cực mạnh)!", 12, 26, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 3.8, 8.0, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.ABSORPTION, 110, 1))),
                new SimpleSkill("jake_zip_rush", "Kéo Khóa Xung Kích (Zipper Rush)", "Lao vọt 12 block tung cú móc hàm hạng nặng đánh văng đối thủ lên trời.", 8, 22, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 10.5, Particle.CRIT, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("jake_knockout_hook", "Cú Móc Hạ Gục (Colosseum Hook)", "Vung cánh cung đấm sấm sét quét rộng 13 block làm choáng và suy yếu mục tiêu.", 9, 24, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 13.0, 95.0, 11.5, 1.4, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("jake_bobby_fusion", "Hợp Thể Anh Em Funk (Jacket Fusion)", "Hợp nhất hoàn toàn với Bobby Funk 15 giây (scale 1.45x + Strength III + Resistance III) & tung địa chấn quyền 8 block!", 20, 42, Material.BROWN_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "jake_fusion", 15000L, "Hợp Thể Anh Em Funk", Particle.CRIT, null, Sound.ENTITY_RAVAGER_ROAR, 8.0, 14.0, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 1, true, false)))
        ));
    }

    private static DevilFruit createJikiJiki() {
        return new ExtraFruit("jiki_jiki", "Jiki Jiki no Mi", "Trái Từ Tính", "Eustass Kid", FruitType.PARAMECIA, Material.IRON_INGOT, "Thao túng từ trường & Đã Thức Tỉnh (Assign): Hút đẩy kim loại tạo Punk Gibson, Punk Corna Dio và Đại Pháo Điện Từ Damned Punk!", null, null, List.of(
                new SimpleSkill("jiki_punk_gibson", "Cánh Tay Từ Tính (Punk Gibson)", "Hút kim loại kết thành cánh tay sắt khổng lồ giáng cú đấm 18 block đập văng kẻ địch!", 6, 22, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.0, 12.0, 1.5, Particle.ELECTRIC_SPARK, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("jiki_repel_vortex", "Lực Hút & Đẩy Từ Trường (Repel)", "Tạo từ trường xoáy hút gom kim loại rồi bắn ngược đẩy văng toàn bộ đối thủ lên không trung!", 10, 26, Material.REDSTONE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 19.0, 4.0, 11.5, 0.9, Particle.ELECTRIC_SPARK, null, Sound.ENTITY_LIGHTNING_BOLT_IMPACT, 0)),
                new SimpleSkill("jiki_corna_dio", "Bò Tót Sắt Khổng Lồ (Punk Corna Dio)", "Lắp ráp đại bò tót thép lao húc xuyên 15 block nghiền nát mọi mục tiêu trên đường đi!", 11, 30, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 15.0, false, 14.0, Particle.EXPLOSION_EMITTER, Sound.ENTITY_RAVAGER_ROAR, new PotionEffect(PotionEffectType.SLOWNESS, 80, 2))),
                new SimpleSkill("jiki_assign", "Thức Tỉnh: Gắn Từ Cực (Assign: Punk Clash)", "Gắn cực từ N/S vào mục tiêu hút cả tấn sắt thép giáng 6 đợt nghiền ép liên tiếp từ không trung!", 16, 40, Material.RAW_IRON,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.5, 12.5, Particle.ELECTRIC_SPARK, null, Sound.ENTITY_GENERIC_EXPLODE, true, 0, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3))),
                new SimpleSkill("jiki_damned_punk", "Thức Tỉnh: Đại Pháo Điện Từ (Damned Punk)", "Khai hỏa Đại Pháo Railgun điện từ xuyên thẳng 28 block với uy lực đủ hạ gục Tứ Hoàng!", 21, 50, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 28.0, 2.5, 17.5, 2.2, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true, new PotionEffect(PotionEffectType.WEAKNESS, 100, 2), new PotionEffect(PotionEffectType.SLOWNESS, 100, 2)))
        ));
    }

    private static DevilFruit createJukuJuku() {
        return new ExtraFruit("juku_juku", "Juku Juku no Mi", "Trái Chín Muồi", "Shinobu", FruitType.PARAMECIA, Material.FERMENTED_SPIDER_EYE, "Nữ Nhẫn Giả Wano: Làm mục nát nền đất, làm già yếu kẻ địch (Wither + Weakness) và kích trưởng thành tức thì!", null, null, List.of(
                new SimpleSkill("juku_mature_decay", "Chín Muồi Mục Nát (Mature Decay)", "Chạm sóng thời gian 16 block làm mục nát giáp trụ gây Wither II + Weakness II!", 6, 18, Material.FERMENTED_SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.7, 9.0, 0.4, Particle.DUST, Color.fromRGB(180, 83, 9), Sound.BLOCK_STONE_HIT, 0, false, new PotionEffect(PotionEffectType.WITHER, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 90, 1))),
                new SimpleSkill("juku_kunoichi_kunai", "Nhẫn Pháp Phi Tiêu (Kunoichi Barrage)", "Phóng 6 đợt phi tiêu kunai tẩm lực mục nát tầm 19 block.", 8, 22, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 19.0, 3.6, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.WITHER, 50, 0))),
                new SimpleSkill("juku_smoke_vanish", "Nhẫn Thuật Độn Thổ (Decay Vanish)", "Làm mục mặt đất ẩn thân lao vút 13 block né đòn và tấn công bất ngờ!", 8, 20, Material.GRAY_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, true, 8.5, Particle.LARGE_SMOKE, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("juku_ground_collapse", "Sụp Đổ Địa Hình (Ground Rot)", "Làm mục nát mặt đất bán kính 8 block khiến toàn bộ kẻ địch lún sâu (Slowness III) và tổn thương nặng.", 12, 28, Material.BROWN_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 11.0, 1.0, Particle.EXPLOSION, null, Sound.BLOCK_STONE_HIT, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2), new PotionEffect(PotionEffectType.WITHER, 80, 0))),
                new SimpleSkill("juku_prime_bloom", "Trưởng Thành Đỉnh Cao (Prime Maturity)", "Thúc đẩy cơ thể lên trạng thái sung mãn nhất 13 giây (Strength II + Speed II + Regen II) & phát sóng mục nát 8.5 block!", 18, 38, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "juku_prime", 13000L, "Chín Muồi Đỉnh Cao", Particle.TOTEM_OF_UNDYING, null, Sound.ENTITY_PLAYER_LEVELUP, 8.5, 12.0, new PotionEffect(PotionEffectType.STRENGTH, 260, 1, true, false), new PotionEffect(PotionEffectType.SPEED, 260, 1, true, false), new PotionEffect(PotionEffectType.REGENERATION, 200, 1, true, false)))
        ));
    }

    private static DevilFruit createKageKage() {
        return new ExtraFruit("kage_kage", "Kage Kage no Mi", "Trái Bóng Ma", "Gecko Moria", FruitType.PARAMECIA, Material.BLACK_DYE, "Chúa Tể Bóng Đêm Thriller Bark: Đổi chỗ với Bóng Doppelman, phóng Dơi Bóng Brick Bat & hấp thụ 1.000 cái bóng Shadow’s Asgard!", null, null, List.of(
                new SimpleSkill("kage_brick_bat", "Đàn Dơi Bóng Tối (Brick Bat)", "Biến cái bóng thành đàn dơi đen xả 6 đợt cắn xé và làm mù mục tiêu tầm 20 block!", 6, 20, Material.BLACK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 3.7, Particle.SQUID_INK, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.BLINDNESS, 50, 0))),
                new SimpleSkill("kage_doppelman_swap", "Hoán Đổi Phân Thân Bóng (Doppelman)", "Tức thời đổi vị trí với mục tiêu trong 22 block thông qua phân thân bóng tối!", 8, 20, Material.ENDER_PEARL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 1)); return SkillEffects.shamblesSwap(plugin, p, prof, 22.0); }),
                new SimpleSkill("kage_tsuno_tokage", "Thằn Lằn Bóng Xuyên Tim (Tsuno-Tokage)", "Phóng mũi giáo bóng tối hình thằn lằn xuyên thẳng 22 block đâm thủng kẻ địch!", 9, 26, Material.NETHERITE_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 1.8, 12.5, 1.1, Particle.SQUID_INK, null, Sound.ENTITY_WITHER_SHOOT, 0, false, new PotionEffect(PotionEffectType.WITHER, 80, 1))),
                new SimpleSkill("kage_black_box", "Hộp Đen Giam Cầm (Black Box)", "Nhốt đối thủ trong lồng bóng tối 8.5 block trong 5 giây làm mù tối và nghiền ép liên tục!", 15, 34, Material.COAL,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 4.0, 0.14, Particle.SQUID_INK, null, Sound.ENTITY_WITHER_AMBIENT, new PotionEffect(PotionEffectType.DARKNESS, 90, 0), new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("kage_shadows_asgard", "Thiên Đường 1.000 Bóng (Shadow’s Asgard)", "Hấp thụ 1.000 cái bóng hóa khổng lồ 16 giây (scale 1.78x + hào quang bóng 3D + Strength III + Resistance II) & đập nát đảo 10 block!", 23, 48, Material.PURPLE_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "kage_asgard", 16000L, "Shadow’s Asgard (1.000 Bóng)", Particle.SQUID_INK, null, Sound.ENTITY_WITHER_SPAWN, 10.0, 16.0, new PotionEffect(PotionEffectType.STRENGTH, 320, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 320, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 280, 2, true, false)))
        ));
    }

    private static DevilFruit createKibiKibi() {
        return new ExtraFruit("kibi_kibi", "Kibi Kibi no Mi", "Trái Bánh Kê", "Kurozumi Tama", FruitType.PARAMECIA, Material.COOKIE, "Nặn bánh Kibi Dango thu phục dã thú & Gifters: hồi phục sinh lực bằng bánh kê và triệu hồi Komachiyo cùng Speed đột kích!", null, null, List.of(
                new SimpleSkill("kibi_dango_toss", "Ném Bánh Kê Thu Phục (Kibi Dango)", "Ném bánh kê ma thuật tầm 18 block làm thuần hóa & tước ý chí chiến đấu của đối thủ (Weakness III + Slowness II)!", 6, 18, Material.COOKIE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 8.5, 0.4, Particle.HEART, null, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 110, 2), new PotionEffect(PotionEffectType.SLOWNESS, 90, 1))),
                new SimpleSkill("kibi_dango_heal", "Bánh Kê Hồi Sức (Sweet Dango)", "Nặn bánh kê ấm nóng hồi ngay 9 máu cho bản thân và đẩy lùi kẻ địch xung quanh!", 12, 24, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 80, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 9.0, 7.5); }),
                new SimpleSkill("kibi_komachiyo_rush", "Hộ Vệ Komachiyo Xung Phong", "Cưỡi Sư Tử Khuyển Komachiyo lao vọt 14 block húc văng mọi kẻ địch trên đường!", 8, 22, Material.BONE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 10.5, Particle.CLOUD, Sound.ENTITY_WOLF_GROWL); }),
                new SimpleSkill("kibi_gifters_volley", "Đội Quân Gifters Tập Kích", "Ra lệnh quân đoàn thú đã thu phục xả 6 đợt tấn công dồn dập về phía trước!", 10, 26, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 19.0, 3.8, Particle.CRIT, null, Sound.ENTITY_RAVAGER_ROAR)),
                new SimpleSkill("kibi_onigashima_command", "Hiệu Lệnh Đảo Quỷ (Kibi Command)", "Phát hiệu lệnh tổng lực 9 block làm suy yếu toàn bộ kẻ địch & cường hóa bản thân (Strength II + Resistance II + Speed II)!", 17, 36, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 180, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 180, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 180, 1)); return SkillEffects.areaWave(plugin, p, prof, 9.0, 12.0, 1.2, Particle.HEART, null, Sound.UI_TOAST_CHALLENGE_COMPLETE, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 120, 2), new PotionEffect(PotionEffectType.SLOWNESS, 100, 2)); })
        ));
    }

    private static DevilFruit createKiloKilo() {
        return new ExtraFruit("kilo_kilo", "Kilo Kilo no Mi", "Trái Kilogram", "Mikita (Miss Valentine)", FruitType.PARAMECIA, Material.FEATHER, "Thay đổi trọng lượng từ 1 kg đến 10.000 kg: miễn nhiễm sát thương rơi, bay lơ lửng bằng dù rồi rơi nặng 10.000 kg!", null, null, List.of(
                new SimpleSkill("kilo_1kg_float", "1 Kilogram Phi Hành (1-Kilo Float)", "Hạ trọng lượng xuống 1 kg bay lượn nhẹ nhàng trên không trung 7 giây với tốc độ cao!", 11, 20, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 7000L, "1 Kilogram Phi Hành", Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.SPEED, 140, 2), new PotionEffect(PotionEffectType.SLOW_FALLING, 180, 0))),
                new SimpleSkill("kilo_1000kg_press", "1.000 Kg Đè Bẹp (1,000-Kilo Press)", "Lao vọt 11 block tăng vọt 1.000 kg húc nát đối thủ tại điểm va chạm!", 7, 20, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 10.0, Particle.EXPLOSION, Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("kilo_5000kg_drop", "5.000 Kg Oanh Tạc (5,000-Kilo Drop)", "Tạo 4 cú giáng trọng lực 5.000 kg liên tiếp xuống khu vực mục tiêu!", 12, 30, Material.YELLOW_DYE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 4, 5.5, 10.0, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("kilo_heavy_anchor", "Mỏ Neo Trọng Lượng (Anchor Guard)", "Tăng nặng cố định vị trí 4.5 giây (Resistance III) không thể bị đẩy lùi và phản chấn kẻ tấn công.", 13, 26, Material.RAW_IRON,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.6, 7.0, Particle.CLOUD, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("kilo_10000kg_guillotine", "Máy Chém 10.000 Kg (10,000-Kilo Guillotine)", "Đột ngột tăng lên 10.000 kg giáng đòn hủy diệt bán kính 8.5 block nghiền nát mọi kẻ địch!", 17, 40, Material.LIME_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 14.5, 1.7, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1)))
        ));
    }

    private static DevilFruit createKobuKobu() {
        return new ExtraFruit("kobu_kobu", "Kobu Kobu no Mi", "Trái Cổ Vũ", "Belo Betty", FruitType.PARAMECIA, Material.RED_DYE, "Phất cờ Cách Mạng đánh thức tiềm năng chiến đấu cực đại: cường hóa Strength/Speed/Resistance/Regen và dẫn đầu xung phong!", null, null, List.of(
                new SimpleSkill("kobu_flag_rally", "Phất Cờ Cách Mạng (Revolutionary Rally)", "Vung cờ hiệu phát sóng cổ vũ 9 block gây choáng kẻ thù & nhận ngay Strength II + Speed II + Regen I!", 10, 22, Material.RED_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 160, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 160, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 0)); return SkillEffects.areaWave(plugin, p, prof, 9.0, 9.0, 1.1, Particle.FIREWORK, null, Sound.UI_TOAST_CHALLENGE_COMPLETE, 0, false); }),
                new SimpleSkill("kobu_flag_spear", "Cán Cờ Đột Kích (Flagstaff Thrust)", "Lao vọt 13 block với khí thế hừng hực đâm xuyên đội hình đối thủ!", 7, 20, Material.BLAZE_ROD,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 10.5, Particle.FLAME, Sound.ENTITY_PLAYER_ATTACK_SWEEP); }),
                new SimpleSkill("kobu_battle_cry", "Tiếng Hô Phá Vỡ Xiềng Xích (Liberty Cry)", "Phóng sóng âm thanh khích lệ 20 block làm suy sụp tinh thần địch (Weakness II) và đẩy lùi mạnh!", 8, 22, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.0, 10.5, 1.3, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 100, 1))),
                new SimpleSkill("kobu_iron_morale", "Ý Chí Bất Khuất (Unbreakable Will)", "Khơi dậy ý chí sinh tồn hồi ngay 9 máu + Absorption II & đẩy văng kẻ địch xung quanh!", 14, 28, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 140, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 120, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 9.0, 8.5); }),
                new SimpleSkill("kobu_awaken_spirit", "Đánh Thức Khí Phách (Pump Pump Awakening)", "Khơi dậy toàn bộ sức mạnh tiềm ẩn trong 15 giây (Strength III + Speed III + Resistance II + Absorption II) & sóng cờ 9.5 block!", 21, 42, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "kobu_awakened", 15000L, "Khí Phách Cách Mạng", Particle.FIREWORK, null, Sound.UI_TOAST_CHALLENGE_COMPLETE, 9.5, 13.5, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.SPEED, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 1, true, false)))
        ));
    }

    private static DevilFruit createKukuKuku() {
        return new ExtraFruit("kuku_kuku", "Kuku Kuku no Mi", "Trái Nấu Ăn", "Streusen", FruitType.PARAMECIA, Material.BREAD, "Đầu Bếp Trưởng Totto Land: Biến đá và lâu đài thành bánh bông lan mềm mại để cứu nguy, hồi phục & chém đao đầu bếp siêu sắc!", null, null, List.of(
                new SimpleSkill("kuku_chef_cleaver", "Đao Đầu Bếp Biến Hóa (Change Gourmet)", "Vung đại đao đầu bếp chém rộng 16 block hóa mềm giáp địch và gây sát thương sắc bén!", 6, 18, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 95.0, 10.5, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("kuku_gourmet_feast", "Tiệc Bánh Hồi Phục (Gourmet Feast)", "Biến vật xung quanh thành bánh ngọt hồi ngay 9 máu & nhận Saturation/Regen II!", 12, 24, Material.BREAD,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 90, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 100, 0)); return SkillEffects.castPainBubble(plugin, p, prof, 9.0, 7.5); }),
                new SimpleSkill("kuku_sponge_cushion", "Đệm Bánh Bông Lan (Sponge Cake Guard)", "Biến nền đất thành bánh bông lan mềm trong 4.5 giây (Resistance III + Slow Falling) hấp thụ mọi va đập!", 12, 24, Material.SUGAR,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 6.0, Particle.CLOUD, null, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.SLOW_FALLING, 140, 0))),
                new SimpleSkill("kuku_meat_cleave", "Liên Trảm Thái Thịt (Gourmet Flurry)", "Xả 6 nhát đao bếp cực nhanh biến hóa đạn pháo đối thủ thành nguyên liệu vô hại!", 9, 24, Material.COOKED_BEEF,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 17.0, 3.7, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("kuku_whole_cake_slice", "Chém Hóa Bánh Cả Lâu Đài (Castle Cake)", "Biến toàn bộ khu vực 9 block thành bánh kem lún sâu trong 5 giây khóa chân & đè bẹp mọi kẻ địch!", 17, 38, Material.COOKIE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 100, 4.0, 0.1, Particle.DUST, Color.fromRGB(253, 230, 138), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1)))
        ));
    }

    private static final class ExtraFruit extends DevilFruit {
        private final Particle logiaParticle;
        private final Consumer<Player> hybridTicker;

        ExtraFruit(String id, String jp, String vi, String owner, FruitType type, Material icon,
                   String passive, Particle logiaParticle, Consumer<Player> hybridTicker, List<Skill> skills) {
            super(id, jp, vi, owner, type, icon, passive, skills);
            this.logiaParticle = logiaParticle;
            this.hybridTicker = hybridTicker;
        }

        @Override
        public Particle getLogiaParticle() {
            return logiaParticle != null ? logiaParticle : super.getLogiaParticle();
        }

        @Override
        public void onZoanHybridTick(Player player, PlayerProfile profile) {
            if (profile.isZoanHybridActive() && hybridTicker != null) {
                hybridTicker.accept(player);
            }
        }
    }
}
