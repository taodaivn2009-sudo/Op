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
 * 18 Extra Paramecia Devil Fruits (Sabi -> Woshu — 90 canon skills).
 */
public final class ExtraParameciaFruitsC {

    private ExtraParameciaFruitsC() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createSabiSabi(),
                createShariShari(),
                createShiboShibo(),
                createShikuShiku(),
                createShimaShima(),
                createShiroShiro(),
                createSoruSoru(),
                createSubeSube(),
                createSuiSui(),
                createSukeSuke(),
                createSupaSupa(),
                createTogeToge(),
                createTokiToki(),
                createTonTon(),
                createToshiToshi(),
                createWapuWapu(),
                createWaraWara(),
                createWoshuWoshu()
        );
    }

    private static DevilFruit createSabiSabi() {
        return new ExtraFruit("sabi_sabi", "Sabi Sabi no Mi", "Trái Gỉ Sét", "Shu", FruitType.PARAMECIA, Material.COPPER_INGOT, "Ăn mòn kim loại & giáp sắt tức thì: làm mục nát vũ khí, giảm sát thương và rút máu kẻ địch bằng bụi gỉ sét.", null, null, List.of(
                new SimpleSkill("sabi_rust_touch", "Chạm Gỉ Sét (Rust Touch)", "Phóng luồng bụi oxy hóa 15 block ăn mòn giáp trụ đối thủ gây Weakness II và Wither.", 6, 18, Material.COPPER_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 15.0, 1.5, 8.5, 0.4, Particle.DUST, Color.fromRGB(176, 82, 38), Sound.BLOCK_STONE_HIT, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 90, 1), new PotionEffect(PotionEffectType.WITHER, 70, 0))),
                new SimpleSkill("sabi_blade_crumble", "Phá Kiếm Mục Nát (Yubashiri Decay)", "Vung cánh cung gỉ sét 14 block nghiền vụn vũ khí và làm mục nát giáp địch.", 8, 22, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 14.0, 80.0, 10.0, 0.7, Particle.DUST, Color.fromRGB(152, 70, 32), Sound.ENTITY_IRON_GOLEM_ATTACK, 0, new PotionEffect(PotionEffectType.WEAKNESS, 100, 1), new PotionEffect(PotionEffectType.SLOWNESS, 70, 1))),
                new SimpleSkill("sabi_corrosion_cloud", "Bão Bụi Gỉ Sét (Corrosion Gale)", "Giải phóng cơn lốc bụi sắt gỉ cuốn phăng, làm mù mắt và ăn mòn kẻ địch dọc đường.", 11, 26, Material.BROWN_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 17.0, 3.5, 9.5, 0.5, Particle.DUST, Color.fromRGB(140, 62, 26), Sound.ENTITY_WITHER_AMBIENT, 0, new PotionEffect(PotionEffectType.BLINDNESS, 60, 0), new PotionEffect(PotionEffectType.WITHER, 80, 0))),
                new SimpleSkill("sabi_iron_decay", "Tường Gỉ Chặn Đòn (Oxide Guard)", "Dựng lớp màng oxy hóa 4 giây ăn mòn vũ khí kẻ tấn công cận chiến và phản sát thương gỉ sét.", 13, 28, Material.RAW_IRON,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 80, 3.5, 6.5, Particle.DUST, Color.fromRGB(168, 82, 42), Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 90, 1))),
                new SimpleSkill("sabi_scrap_domain", "Nghĩa Địa Sắt Vụn (Rust Domain)", "Triển khai trường oxy hóa 8 block trong 5 giây làm mục nát toàn bộ kẻ địch bên trong.", 16, 36, Material.ORANGE_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.8, 0.08, Particle.DUST, Color.fromRGB(160, 74, 34), Sound.ENTITY_WITHER_SPAWN, new PotionEffect(PotionEffectType.WITHER, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)))
        ));
    }

    private static DevilFruit createShariShari() {
        return new ExtraFruit("shari_shari", "Shari Shari no Mi", "Trái Bánh Xe", "Sharinguru", FruitType.PARAMECIA, Material.IRON_INGOT, "Biến tay chân thành bánh xe xoay siêu tốc giúp tăng tốc cơ động, nghiền nát địch khi lao húc.", null, null, List.of(
                new SimpleSkill("shari_wheel_dash", "Bánh Xe Xung Kích (Wheel Rush)", "Biến chân thành bánh xe phóng vọt 12 block húc văng và nghiền nát đối thủ trên đường lăn.", 6, 18, Material.IRON_INGOT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 9.0, Particle.CLOUD, Sound.ENTITY_PLAYER_ATTACK_SWEEP, new PotionEffect(PotionEffectType.SLOWNESS, 50, 1)); }),
                new SimpleSkill("shari_spin_punch", "Liên Quyền Bánh Xe (Spinning Knuckle)", "Xoay cánh tay như bánh đà xả 5 đợt đấm ma sát rực lửa tốc độ cao.", 8, 22, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 14.0, 3.4, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.WEAKNESS, 50, 0))),
                new SimpleSkill("shari_drift_cyclone", "Lốc Xoáy Trượt Bánh (Drift Cyclone)", "Xoay toàn thân như bánh xe khổng lồ cuốn lốc gió bụi hất tung kẻ địch lên không.", 10, 26, Material.WIND_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 16.0, 3.5, 10.0, 0.7, Particle.CLOUD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, 0, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("shari_tire_grind", "Vòng Nghiền Siêu Tốc (Grind Saw)", "Vung vòng cưa bánh xe thép chém rộng 120 độ xé toạc đội hình phía trước.", 12, 28, Material.IRON_AXE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 14.0, 120.0, 11.0, 1.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("shari_turbo_overdrive", "Quá Tải Động Cơ (Turbo Overdrive)", "Tăng tốc quay toàn thân 12 giây nhận Speed III, Haste II & phát sóng va chạm đẩy văng địch!", 16, 34, Material.REDSTONE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "shari_turbo", 12000L, "Bánh Xe Siêu Tốc", Particle.CRIT, null, Sound.ENTITY_RAVAGER_ROAR, 6.5, 10.5, new PotionEffect(PotionEffectType.SPEED, 240, 2, true, false), new PotionEffect(PotionEffectType.HASTE, 240, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 160, 0, true, false)))
        ));
    }

    private static DevilFruit createShiboShibo() {
        return new ExtraFruit("shibo_shibo", "Shibo Shibo no Mi", "Trái Vắt Kiệt", "Charlotte Smoothie", FruitType.PARAMECIA, Material.PINK_DYE, "Vắt cạn nước & giải độc tố tức thì, hấp thụ chất lỏng phóng đại cơ thể để tung kiếm khí thủy áp khổng lồ.", null, null, List.of(
                new SimpleSkill("shibo_wring_drain", "Vắt Kiệt Sinh Lực (Wring Drain)", "Vắt rút độ ẩm đối thủ tầm 16 block gây Weakness II + Wither và hồi phục bản thân.", 7, 22, Material.GLASS_BOTTLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 60, 1)); return SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.6, 9.5, 0.4, Particle.SPLASH, null, Sound.ENTITY_DOLPHIN_SPLASH, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 80, 1), new PotionEffect(PotionEffectType.WITHER, 70, 0)); }),
                new SimpleSkill("shibo_juice_slash", "Kiếm Khí Thủy Áp (Juice Slash)", "Vung trường kiếm phóng lưỡi sóng nước ép khổng lồ chém xuyên 20 block.", 8, 24, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 20.0, 90.0, 11.5, 1.0, Particle.SPLASH, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0, new PotionEffect(PotionEffectType.SLOWNESS, 70, 1))),
                new SimpleSkill("shibo_detox_wring", "Vắt Giải Độc (Purify Wring)", "Tự vắt sạch độc tố hồi ngay 9 máu và phóng luồng chất lỏng ăn mòn kẻ địch xung quanh!", 13, 28, Material.GLASS_BOTTLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 80, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 80, 0)); return SkillEffects.castPainBubble(plugin, p, prof, 9.0, 9.5); }),
                new SimpleSkill("shibo_hydro_torrent", "Lốc Xoáy Thủy Triều (Hydro Vortex)", "Xả dòng nước ép tích trữ tạo lốc xoáy thủy áp hất tung và nhấn chìm kẻ địch.", 13, 32, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 19.0, 4.0, 12.0, 0.8, Particle.SPLASH, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0, new PotionEffect(PotionEffectType.SLOWNESS, 80, 2), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("shibo_giant_absorb", "Hấp Thụ Hóa Khổng Lồ (Giant Smoothie)", "Hấp thụ chất lỏng phóng đại cơ thể 15 giây (scale 1.55x + Strength III + Resistance II) & tung sóng chém khổng lồ!", 20, 44, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "shibo_giant", 15000L, "Smoothie Khổng Lồ", Particle.SPLASH, null, Sound.ENTITY_ELDER_GUARDIAN_CURSE, 8.5, 14.0, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 240, 1, true, false)))
        ));
    }

    private static DevilFruit createShikuShiku() {
        return new ExtraFruit("shiku_shiku", "Shiku Shiku no Mi", "Trái Bệnh Tật", "Doc Q", FruitType.PARAMECIA, Material.SPIDER_EYE, "Tử Thần gieo rắc dịch bệnh: mọi chiêu thức gây đa dạng debuff suy yếu, mù lòa và lây lan diện rộng.", null, null, List.of(
                new SimpleSkill("shiku_feminization", "Bệnh Biến Đổi (Weird Disease)", "Phóng luồng virus kỳ dị tầm 18 block làm đối thủ rối loạn (Weakness II + Slowness II + Darkness).", 7, 20, Material.PURPLE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 8.5, 0.3, Particle.WITCH, null, Sound.ENTITY_EVOKER_CAST_SPELL, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 100, 1), new PotionEffect(PotionEffectType.SLOWNESS, 100, 1), new PotionEffect(PotionEffectType.DARKNESS, 60, 0))),
                new SimpleSkill("shiku_sick_apples", "Táo Nổ Dịch Bệnh (Explosive Apples)", "Ném liên hoàn 5 trái táo bẫy phát nổ khí độc gây Poison II và Wither.", 9, 24, Material.APPLE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 5, 18.0, 3.6, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, new PotionEffect(PotionEffectType.POISON, 80, 1), new PotionEffect(PotionEffectType.WITHER, 60, 0))),
                new SimpleSkill("shiku_reaper_scythe", "Lưỡi Hái Tử Thần (Grim Scythe)", "Vung lưỡi hái kép quét rộng 14 block tiêm bệnh suy nhược nặng vào mọi kẻ địch.", 10, 26, Material.NETHERITE_HOE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 14.0, 100.0, 11.0, 0.6, Particle.WITCH, null, Sound.ENTITY_WITHER_SHOOT, 0, new PotionEffect(PotionEffectType.WITHER, 90, 1), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1))),
                new SimpleSkill("shiku_plague_wind", "Gió Dịch Tả (Plague Gust)", "Phóng luồng gió dịch bệnh lan truyền làm mù, đầu độc và hút kiệt sức lực kẻ địch.", 13, 30, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 18.0, 4.0, 10.0, 0.35, Particle.WITCH, null, Sound.ENTITY_WITHER_AMBIENT, 0, new PotionEffect(PotionEffectType.POISON, 100, 1), new PotionEffect(PotionEffectType.BLINDNESS, 70, 0))),
                new SimpleSkill("shiku_pandemic_dome", "Đại Dịch Tử Thần (Pandemic)", "Triển khai vùng đại dịch 9 block trong 5.5 giây lây nhiễm liên tục Poison II + Wither + Weakness!", 18, 42, Material.FERMENTED_SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 110, 4.2, 0.05, Particle.WITCH, null, Sound.ENTITY_WITHER_SPAWN, new PotionEffect(PotionEffectType.POISON, 100, 1), new PotionEffect(PotionEffectType.WITHER, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)))
        ));
    }

    private static DevilFruit createShimaShima() {
        return new ExtraFruit("shima_shima", "Shima Shima no Mi", "Trái Hòn Đảo", "Avalo Pizarro", FruitType.PARAMECIA, Material.FLINT, "Hòa nhập thân xác vào địa hình đảo: khống chế đất đá quy mô lớn, độ bền khổng lồ như cả một hòn đảo.", null, null, List.of(
                new SimpleSkill("shima_island_hand", "Bàn Tay Hòn Đảo (Island Hand)", "Vung cánh tay đất đá khổng lồ nghiền nát mọi mục tiêu phía trước 18 block.", 8, 24, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.2, 11.5, 1.3, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 70, 1))),
                new SimpleSkill("shima_rock_barrage", "Mưa Đá Hòn Đảo (Island Bombard)", "Gọi 5 khối đá đảo khổng lồ giáng xuống oanh tạc toàn bộ khu vực ngắm.", 12, 30, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 6.5, 9.5, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("shima_tectonic_lift", "Nâng Địa Hình Đảo (Island Lift)", "Trồi mặt đất nhấc bổng kẻ địch trong 9 block lên trời rồi đập mạnh xuống nền đá!", 13, 32, Material.COAL,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 9.0, 11.5, 3.0)),
                new SimpleSkill("shima_island_quake", "Cơn Thịnh Nộ Đảo Khô (Island Quake)", "Gây rung chấn toàn vùng 9 block hất tung và làm choáng mọi sinh vật xung quanh.", 15, 36, Material.CHARCOAL,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.0, 13.0, 1.5, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_ROAR, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 80, 2), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("shima_island_giant", "Hợp Thể Ác Vương Đảo (Island Colossus)", "Hợp nhất với hòn đảo 15 giây (scale 1.85x + hào quang đảo 3D + Resistance III + Strength III) & giáng địa chấn 10 block!", 22, 48, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "shima_island_giant", 15000L, "Ác Vương Hòn Đảo", Particle.EXPLOSION, null, Sound.ENTITY_ENDER_DRAGON_GROWL, 10.0, 15.0, new PotionEffect(PotionEffectType.RESISTANCE, 300, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 2, true, false)))
        ));
    }

    private static DevilFruit createShiroShiro() {
        return new ExtraFruit("shiro_shiro", "Shiro Shiro no Mi", "Trái Lâu Đài", "Capone Bege", FruitType.PARAMECIA, Material.BRICK, "Pháo đài di động siêu kiên cố: gọi hỏa lực đại bác từ trong người và biến thân Thành Trì Big Father bất khả xâm phạm!", null, null, List.of(
                new SimpleSkill("shiro_castle_cannon", "Pháo Đài Loạt Đạn (Castle Volley)", "Mở cửa sổ thành trên cơ thể xả 6 loạt đạn pháo oanh tạc mục tiêu tầm 20 block.", 7, 22, Material.GUNPOWDER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 20.0, 3.8, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("shiro_castle_tank", "Xe Tăng Pháo Đài (Castle Tank)", "Biến chân thành xích xe tăng càn lướt 12 block húc văng toàn bộ kẻ địch phía trước.", 8, 22, Material.IRON_INGOT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 80, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 10.0, Particle.LARGE_SMOKE, Sound.ENTITY_RAVAGER_ROAR); }),
                new SimpleSkill("shiro_fortress_wall", "Tường Thành Thiết Giáp (Rook Guard)", "Đóng kín cửa thành bọc Resistance III trong 4.5 giây và phản đạn pháo vào kẻ cận chiến.", 13, 28, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 7.5, Particle.SMOKE, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.ABSORPTION, 100, 1))),
                new SimpleSkill("shiro_artillery_rain", "Hỏa Lực Pháo Binh (Rook Artillery)", "Khai hỏa 6 phát đại bác hạng nặng giáng nổ liên hoàn vào khu vực ngắm.", 15, 36, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.5, 10.0, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 60)),
                new SimpleSkill("shiro_big_father", "Đại Pháo Đài (Big Father)", "Biến thân Pháo Đài Khổng Lồ Big Father 16 giây (scale 1.90x + tường thành 3D + Resistance IV + Strength II) chịu đòn cực khủng!", 24, 48, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "shiro_big_father", 16000L, "Đại Pháo Đài Big Father", Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_IRON_GOLEM_REPAIR, 9.0, 13.5, new PotionEffect(PotionEffectType.RESISTANCE, 320, 3, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 320, 3, true, false), new PotionEffect(PotionEffectType.STRENGTH, 320, 1, true, false)))
        ));
    }

    private static DevilFruit createSoruSoru() {
        return new ExtraFruit("soru_soru", "Soru Soru no Mi", "Trái Linh Hồn", "Carmel → Charlotte Linlin (Big Mom)", FruitType.PARAMECIA, Material.NETHER_STAR, "Năng lực Tứ Hoàng: Rút tuổi thọ (Soul Pocus) và triệu hồi 3 Homies thượng đẳng Zeus (Sét), Prometheus (Lửa), Napoleon (Kiếm)!", null, null, List.of(
                new SimpleSkill("soru_soul_pocus", "Linh Hồn hay Sự Sống (Soul Pocus)", "Gầm uy áp Tứ Hoàng rút tuổi thọ đối thủ 18 block (Wither II + Weakness II) và hồi phục bản thân!", 8, 24, Material.GHAST_TEAR,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 70, 1)); return SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.0, 10.5, 0.4, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_WITHER_SPAWN, 0, false, new PotionEffect(PotionEffectType.WITHER, 90, 1), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)); }),
                new SimpleSkill("soru_ikoku", "Uy Quốc (Ikoku Sovereignty)", "Vung kiếm Napoleon phóng sóng xung kích khổng lồ xuyên thủng 24 block càn quét mọi mục tiêu!", 11, 30, Material.NETHERITE_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 24.0, 85.0, 14.0, 1.5, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("soru_heavenly_fire", "Thiên Hỏa Prometheus (Heavenly Bonbons)", "Triệu hồi Mặt Trời Prometheus xả 6 đợt cầu lửa thiêu rụi chiến trường phía trước!", 11, 30, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 22.0, 4.5, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, new PotionEffect(PotionEffectType.SLOWNESS, 50, 0))),
                new SimpleSkill("soru_fulgora", "Thiên Lôi Hera / Zeus (Fulgora)", "Gọi 6 cột sét khổng lồ từ mây sấm Zeus/Hera giáng xuống oanh tạc toàn khu vực!", 16, 40, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 7.0, 11.5, Particle.ELECTRIC_SPARK, null, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, true, 0, new PotionEffect(PotionEffectType.SLOWNESS, 80, 2))),
                new SimpleSkill("soru_misery_homies", "Tam Đại Homies: Maser Cannon & Misery", "Kích hoạt trạng thái Tứ Hoàng Big Mom 16 giây (scale 1.65x + vòng lửa sét Homies 3D + Strength III + Resistance II) & phóng sóng hợp kích!", 24, 52, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "soru_homies", 16000L, "Tứ Hoàng Tam Đại Homies", Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_ENDER_DRAGON_GROWL, 10.0, 16.5, new PotionEffect(PotionEffectType.STRENGTH, 320, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 320, 1, true, false), new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 320, 0, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 260, 2, true, false)))
        ));
    }

    private static DevilFruit createSubeSube() {
        return new ExtraFruit("sube_sube", "Sube Sube no Mi", "Trái Trơn Trượt", "Alvida", FruitType.PARAMECIA, Material.PINK_DYE, "Làn da siêu trơn mượt làm trượt văng mọi đòn vật lý, tăng cơ động trượt lướt trên mọi địa hình.", null, null, List.of(
                new SimpleSkill("sube_spur", "Trượt Siêu Tốc (Sube Sube Spur)", "Trượt lướt siêu mượt 14 block với ma sát bằng 0, đánh bật mọi đối thủ trên đường trượt.", 6, 16, Material.FEATHER,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 8.0, Particle.HEART, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED); }),
                new SimpleSkill("sube_deflect_skin", "Làn Da Trượt Đòn (Frictionless Guard)", "Kích hoạt lớp da siêu trơn 5 giây (Resistance III) làm trượt bật đòn đánh và phản sát thương!", 12, 24, Material.QUARTZ,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 3.8, 7.0, Particle.END_ROD, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.SPEED, 110, 1))),
                new SimpleSkill("sube_mace_swing", "Chùy Sắt Trơn Lướt (Iron Mace)", "Vung chùy sắt gai kết hợp lực trượt xoay vòng quét rộng 13 block hất văng đối thủ.", 8, 22, Material.IRON_SHOVEL,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 13.0, 105.0, 10.5, 1.3, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0)),
                new SimpleSkill("sube_slip_field", "Sàn Trơn Trượt (Slip Zone)", "Phủ sóng trơn trượt 7.5 block khiến kẻ địch mất thăng bằng, văng xa và giảm mạnh sát thương.", 12, 26, Material.SNOWBALL,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 9.0, 1.6, Particle.END_ROD, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("sube_charm_whirl", "Vũ Điệu Trượt Hoàn Mỹ (Sube Cyclone)", "Xoay vòng tốc độ cao tạo cơn lốc hồng hất tung kẻ địch và nhận Speed III + Absorption II.", 15, 32, Material.PINK_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 120, 1)); return SkillEffects.fireSpiralVortex(plugin, p, prof, 16.0, 3.8, 11.5, 0.85, Particle.HEART, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0); })
        ));
    }

    private static DevilFruit createSuiSui() {
        return new ExtraFruit("sui_sui", "Sui Sui no Mi", "Trái Bơi Lội", "Senor Pink (S-Shark)", FruitType.PARAMECIA, Material.LIGHT_BLUE_DYE, "Bơi tự do xuyên đất đá và tường cứng như đang dưới nước, trồi lên bất ngờ tung cú vật Neko Nyan Suplex!", null, null, List.of(
                new SimpleSkill("sui_ground_swim", "Bơi Xuyên Mặt Đất (Ground Swim)", "Lặn xuyên nền đất đá lao vút 13 block bất ngờ trồi lên đánh úp mục tiêu!", 6, 18, Material.LIGHT_BLUE_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.DOLPHINS_GRACE, 100, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 9.0, Particle.SPLASH, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED); }),
                new SimpleSkill("sui_diaper_bomb", "Cú Đập Bơi Ngửa (Backstroke Wave)", "Bơi vỗ tạo sóng đất đá dạng chất lỏng bán kính 7 block hất tung mọi kẻ địch xung quanh.", 9, 24, Material.PRISMARINE_SHARD,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.0, 10.0, 1.2, Particle.SPLASH, null, Sound.ENTITY_DOLPHIN_SPLASH, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("sui_shark_torpedo", "Ngư Lôi Xuyên Đất (S-Shark Dive)", "Bắn luồng thủy áp xuyên đất tầm xa 18 block kéo theo bọt sóng gây sát thương cao.", 8, 22, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.7, 10.0, 0.9, Particle.BUBBLE_POP, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1))),
                new SimpleSkill("sui_wall_dive", "Lặn Xuyên Tường (Phantom Dive)", "Lặn chìm vào kết cấu mặt đất 4.5 giây trở nên tàng hình và kháng sát thương cực mạnh!", 13, 26, Material.CYAN_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.5, 6.0, Particle.BUBBLE_POP, null, Sound.ENTITY_DOLPHIN_SPLASH, new PotionEffect(PotionEffectType.INVISIBILITY, 90, 0), new PotionEffect(PotionEffectType.RESISTANCE, 90, 2), new PotionEffect(PotionEffectType.SPEED, 90, 1))),
                new SimpleSkill("sui_nyan_suplex", "Neko Nyan Suplex (Hard-Boiled Slam)", "Tóm nhấc kẻ địch trong 8 block bay vút lên tầng không rồi đập đầu thẳng xuống đất đầy khí phách đàn ông!", 16, 36, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 8.0, 14.0, 2.0))
        ));
    }

    private static DevilFruit createSukeSuke() {
        return new ExtraFruit("suke_suke", "Suke Suke no Mi", "Trái Tàng Hình", "Absalom → Shiryu", FruitType.PARAMECIA, Material.GHAST_TEAR, "Tàng hình tuyệt đối cho bản thân và vũ khí: ám sát chớp nhoáng với sát thương chí mạng từ trong hư không!", null, null, List.of(
                new SimpleSkill("suke_vanish", "Tàng Hình Tuyệt Đối (Clear Cloak)", "Biến hoàn toàn vô hình 12 giây (Invisibility + Speed III + Strength II) kèm sóng gió xóa dấu vết!", 12, 22, Material.GHAST_TEAR,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "suke_stealth", 12000L, "Tàng Hình Suke Suke", Particle.CLOUD, null, Sound.ENTITY_ENDERMAN_TELEPORT, 4.0, 4.0, new PotionEffect(PotionEffectType.INVISIBILITY, 240, 0, true, false), new PotionEffect(PotionEffectType.SPEED, 240, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 240, 1, true, false))),
                new SimpleSkill("suke_phantom_stab", "Ám Sát Vô Hình (Shiryu Raiu Stab)", "Dịch chuyển tàng hình 14 block đâm xuyên tim đối thủ bằng thanh yêu đao Raiu gây sát thương chí mạng!", 9, 26, Material.NETHERITE_SWORD,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 60, 0)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, true, 13.0, Particle.SWEEP_ATTACK, Sound.ENTITY_PLAYER_ATTACK_SWEEP, new PotionEffect(PotionEffectType.WITHER, 70, 1), new PotionEffect(PotionEffectType.BLINDNESS, 40, 0)); }),
                new SimpleSkill("suke_hidden_bazooka", "Pháo Vô Hình (Skatting Bazooka)", "Khai hỏa 5 phát đại bác tàng hình ẩn trên tay oanh tạc mục tiêu tầm 20 block.", 9, 24, Material.GUNPOWDER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 5, 4, 20.0, 3.7, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("suke_invisible_slash", "Hư Không Kiếm Trảm (Unseen Arc)", "Vung nhát kiếm hoàn toàn vô hình chém xuyên 19 block khiến đối thủ không kịp phòng thủ.", 9, 24, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 19.0, 85.0, 12.0, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("suke_ghost_mist", "Màn Sương Vô Ảnh (Phantom Ambush)", "Tạo lãnh địa tàng hình 8 block trong 5 giây làm mù mọi kẻ địch trong khi bản thân vô hình chém liên tiếp!", 17, 38, Material.PHANTOM_MEMBRANE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 120, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 2)); return SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 4.0, 0.0, Particle.WHITE_ASH, null, Sound.ENTITY_ENDERMAN_TELEPORT, new PotionEffect(PotionEffectType.BLINDNESS, 80, 0), new PotionEffect(PotionEffectType.DARKNESS, 80, 0)); })
        ));
    }

    private static DevilFruit createSupaSupa() {
        return new ExtraFruit("supa_supa", "Supa Supa no Mi", "Trái Lưỡi Dao", "Daz Bonez (Mr. 1)", FruitType.PARAMECIA, Material.IRON_SWORD, "Cơ thể thép siêu cứng hóa lưỡi dao sắc bén: tăng giáp thép và chém nát mọi kẻ địch bằng kỹ thuật sát thủ.", null, null, List.of(
                new SimpleSkill("supa_sparkling_daisy", "Cúc Thép Nở Hoa (Sparkling Daisy)", "Chắp hai lưỡi dao chém thẳng luồng kiếm khí thép 18 block xẻ đôi đối thủ.", 6, 20, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.5, 10.5, 0.7, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, false)),
                new SimpleSkill("supa_spider_guard", "Thiết Thân Nhện Thép (Spider)", "Đứng bất động hóa toàn thân thành thép cứng 4.5 giây (Resistance III) và chém phản mọi đòn cận chiến!", 12, 26, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.5, 7.5, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("supa_spiral_hollow", "Mũi Khoan Lưỡi Dao (Spiral Hollow)", "Biến cẳng tay thành máy khoan lưỡi dao xả 6 đợt chém xoay nghiền nát giáp địch.", 9, 26, Material.SHEARS,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 15.0, 3.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, new PotionEffect(PotionEffectType.WITHER, 50, 0))),
                new SimpleSkill("supa_atomic_spurt", "Lướt Dao Nguyên Tử (Atomic Spurt)", "Mọc lưỡi dao dưới bàn chân trượt lướt chớp nhoáng 13 block chém xuyên đội hình đối thủ!", 9, 24, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 11.5, Particle.SWEEP_ATTACK, Sound.ENTITY_PLAYER_ATTACK_SWEEP, new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                new SimpleSkill("supa_atomic_spar", "Trảm Nguyên Tử (Atomic Spar)", "Vung chéo hai cánh tay lưỡi dao tạo lưới chém thép 120 độ cắt vụn mọi mục tiêu trong 18 block!", 15, 36, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 120.0, 14.0, 1.2, Particle.SWEEP_ATTACK, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, new PotionEffect(PotionEffectType.WITHER, 70, 1)))
        ));
    }

    private static DevilFruit createTogeToge() {
        return new ExtraFruit("toge_toge", "Toge Toge no Mi", "Trái Gai Nhọn", "Zala (Miss Doublefinger)", FruitType.PARAMECIA, Material.FLINT, "Mọc gai sắc nhọn khắp cơ thể: tự châm huyệt Toge Doping tăng bạo lực cơ bắp và phản gai kẻ đánh gần.", null, null, List.of(
                new SimpleSkill("toge_stinger_finger", "Ngón Tay Gai Nhọn (Stinger Finger)", "Phóng mũi gai sắc lẹm từ đầu ngón tay xuyên thủng mục tiêu tầm 16 block.", 6, 18, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.4, 9.5, 0.5, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, 0, false, new PotionEffect(PotionEffectType.WITHER, 50, 0))),
                new SimpleSkill("toge_hedgehog", "Cầu Nhím Gai (Stinger Hedgehog)", "Cuộn tròn mọc đầy gai nhọn 4.5 giây chống chịu cao và đâm ngược mọi kẻ địch chạm vào!", 12, 26, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.8, 8.0, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("toge_sea_urchin", "Cầu Gai Bão Táp (Sea Urchin Stinger)", "Phóng mưa gai nhọn 6 đợt liên hoàn ghim chặt và làm chảy máu kẻ địch.", 9, 24, Material.PRISMARINE_SHARD,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 17.0, 3.6, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.SLOWNESS, 50, 1))),
                new SimpleSkill("toge_flail", "Chùy Gai Quét Ngang (Stinger Flail)", "Vung cánh tay phủ đầy gai nhọn chém cánh cung 100 độ hất tung kẻ địch.", 10, 26, Material.IRON_AXE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 14.0, 100.0, 11.0, 1.1, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WITHER, 60, 0))),
                new SimpleSkill("toge_doping", "Châm Huyệt Bộc Phát (Toge Doping)", "Tự đâm gai kích hoạt huyệt đạo 13 giây nhận Strength III, Speed II, Resistance I & phóng sóng gai 7 block!", 18, 36, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "toge_doping", 13000L, "Toge Doping Bộc Phát", Particle.CRIT, null, Sound.ENTITY_RAVAGER_ROAR, 7.0, 12.0, new PotionEffect(PotionEffectType.STRENGTH, 260, 2, true, false), new PotionEffect(PotionEffectType.SPEED, 260, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 200, 0, true, false)))
        ));
    }

    private static DevilFruit createTokiToki() {
        return new ExtraFruit("toki_toki", "Toki Toki no Mi", "Trái Thời Gian", "Kozuki Toki (đã chết)", FruitType.PARAMECIA, Material.GOLD_NUGGET, "Du hành vượt thời gian về tương lai: nhảy cóc thời gian né đòn, tăng tốc dòng thời gian bản thân và giam kẻ địch trong vòng xoáy thời gian.", null, null, List.of(
                new SimpleSkill("toki_time_leap", "Bước Nhảy Tương Lai (Time Leap)", "Nhảy vượt thời gian dịch chuyển tức thời 18 block để lại dư ảnh ánh sáng và tăng tốc!", 7, 20, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 90, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 60, 0)); return SkillEffects.dashOrBlink(plugin, p, prof, 18.0, true, 6.5, Particle.PORTAL, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("toki_chrono_swap", "Dịch Chuyển Dòng Thời Gian (Time Shift)", "Tráo đổi vị trí tức thời với đối thủ trong 20 block nhờ khe nứt thời gian!", 9, 22, Material.ENDER_PEARL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 70, 1)); return SkillEffects.shamblesSwap(plugin, p, prof, 20.0); }),
                new SimpleSkill("toki_future_ray", "Tia Ánh Sáng Thời Gian (Chrono Ray)", "Phóng luồng ánh sáng thời gian 22 block đẩy văng và làm đơ cứng mục tiêu.", 8, 24, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 1.8, 10.5, 0.8, Particle.END_ROD, null, Sound.BLOCK_BEACON_ACTIVATE, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 90, 3), new PotionEffect(PotionEffectType.GLOWING, 120, 0))),
                new SimpleSkill("toki_time_stasis", "Bình Minh 20 Năm (Prophecy Shield)", "Đẩy bản thân lướt khỏi dòng thời gian 4.5 giây (Resistance IV + Regen II) miễn nhiễm sát thương dồn!", 15, 30, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 6.0, Particle.ENCHANT, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.RESISTANCE, 100, 3), new PotionEffect(PotionEffectType.REGENERATION, 100, 1))),
                new SimpleSkill("toki_chrono_vortex", "Lãnh Địa Vượt Thời Gian (20-Year Leap)", "Mở cổng thời gian 9 block trong 5.5 giây ngưng đọng kẻ địch (Slowness IV) và gây sát thương liên tục!", 19, 42, Material.NETHER_STAR,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 2)); return SkillEffects.castDomainDome(plugin, p, prof, 9.0, 110, 4.2, 0.12, Particle.PORTAL, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)); })
        ));
    }

    private static DevilFruit createTonTon() {
        return new ExtraFruit("ton_ton", "Ton Ton no Mi", "Trái Tấn", "Machvise", FruitType.PARAMECIA, Material.IRON_INGOT, "Phiên bản siêu cấp của Kilo Kilo: tăng trọng lượng lên hàng chục nghìn tấn để giáng cú đè nát mặt đất!", null, null, List.of(
                new SimpleSkill("ton_10_ton_vise", "10 Tấn Đè Bẹp (10-Ton Vise)", "Lao thẳng về phía trước 10 block với trọng lượng 10 tấn húc văng đối thủ.", 6, 20, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 10.0, false, 10.0, Particle.EXPLOSION, Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.SLOWNESS, 70, 2))),
                new SimpleSkill("ton_100_ton_press", "100 Tấn Bụng Sắt (100-Ton Drop)", "Giáng áp lực 100 tấn xuống bán kính 7 block nghiền ép và làm chậm nặng kẻ địch.", 10, 26, Material.RAW_IRON,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.0, 12.0, 1.4, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 90, 2))),
                new SimpleSkill("ton_shield_weight", "Khiên Siêu Trọng Lượng (Heavy Guard)", "Tăng trọng lượng cố định thân thể 4.5 giây (Resistance III + Absorption II) bật ngược kẻ tấn công.", 13, 28, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 3.8, 7.0, Particle.CLOUD, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.ABSORPTION, 100, 1))),
                new SimpleSkill("ton_1000_ton_meteor", "1.000 Tấn Thiên Thạch (1,000-Ton Vise)", "Giáng 4 đợt siêu áp lực ngàn tấn liên tiếp từ không trung xuống khu vực ngắm!", 15, 36, Material.COAL,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 4, 5.5, 11.0, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 80, 2))),
                new SimpleSkill("ton_10000_ton_vise", "Địa Ngục 10.000 Tấn (Jigoku no Manton Vise)", "Tuyệt kỹ tối thượng tăng lên 10.000 TẤN giáng chấn động hủy diệt 9.5 block làm nát mặt đất!", 20, 46, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 80, 2)); return SkillEffects.areaWave(plugin, p, prof, 9.5, 16.0, 2.0, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 100, 3), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1)); })
        ));
    }

    private static DevilFruit createToshiToshi() {
        return new ExtraFruit("toshi_toshi", "Toshi Toshi no Mi", "Trái Tuổi Tác", "Jewelry Bonney", FruitType.PARAMECIA, Material.MAGENTA_DYE, "Thao túng tuổi tác & Tương Lai Méo Mó (Distorted Future): hóa già/hóa trẻ đối thủ và biến hình Tương Lai Tự Do như Nika!", null, null, List.of(
                new SimpleSkill("toshi_age_ray", "Biến Đổi Tuổi Tác (Age Shift)", "Chạm sóng thời gian 16 block biến đối thủ thành cụ già yếu ớt (Weakness III + Slowness III).", 7, 20, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.7, 9.0, 0.4, Particle.ENCHANT, null, Sound.BLOCK_ENCHANTMENT_TABLE_USE, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 110, 2), new PotionEffect(PotionEffectType.SLOWNESS, 110, 2))),
                new SimpleSkill("toshi_nde", "Trải Nghiệm Cận Tử (NDE)", "Bắn luồng ảo giác cận tử tầm 20 block gây choáng tối mắt (Darkness + Wither) khiến địch tê liệt!", 10, 26, Material.GHAST_TEAR,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.8, 11.5, 0.5, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_ELDER_GUARDIAN_CURSE, 0, false, new PotionEffect(PotionEffectType.DARKNESS, 90, 0), new PotionEffect(PotionEffectType.WITHER, 80, 1))),
                new SimpleSkill("toshi_youth_heal", "Hồi Xuân Tức Thời (Youth Reset)", "Đưa cơ thể về thời kỳ sung mãn nhất: hồi ngay 9 máu, xóa mệt mỏi & tăng tốc độ!", 13, 28, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 80, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 9.0, 8.5); }),
                new SimpleSkill("toshi_distorted_giant", "Tương Lai Méo Mó: Quyền Khổng Lồ", "Tưởng tượng tương lai hóa người khổng lồ phóng cú đấm siêu lực 18 block thổi bay đối thủ!", 11, 28, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 95.0, 12.5, 1.5, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("toshi_nika_future", "Tương Lai Tự Do Nhất (Nika-ish Future)", "Hiện thực hóa tương lai Thần Mặt Trời trong 15 giây (hào quang trắng + bay 6s + Strength III + Speed III) & giáng sóng tự do 9 block!", 22, 46, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "toshi_nika_future", 15000L, "Tương Lai Tự Do (Bonney)", Particle.FIREWORK, null, Sound.UI_TOAST_CHALLENGE_COMPLETE, 9.0, 15.0, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.SPEED, 300, 2, true, false), new PotionEffect(PotionEffectType.JUMP_BOOST, 300, 2, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 240, 2, true, false)))
        ));
    }

    private static DevilFruit createWapuWapu() {
        return new ExtraFruit("wapu_wapu", "Wapu Wapu no Mi", "Trái Dịch Chuyển", "Van Augur", FruitType.PARAMECIA, Material.ENDER_PEARL, "Dịch chuyển không gian tức thời kết hợp xạ thủ siêu đẳng: bắn tỉa từ mọi góc khuất và đảo vị trí đối thủ!", null, null, List.of(
                new SimpleSkill("wapu_blink", "Dịch Chuyển Tức Thời (Warp Blink)", "Dịch chuyển không gian tức thì 22 block theo hướng nhìn kèm sóng không gian gây sát thương!", 5, 16, Material.ENDER_PEARL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 22.0, true, 6.5, Particle.PORTAL, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("wapu_senriku_snipe", "Phát Bắn Siêu Thanh (Senriku Snipe)", "Bắn viên đạn xuyên giáp tầm siêu xa 30 block tốc độ tức thì gây sát thương chí mạng!", 7, 22, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 30.0, 1.3, 12.5, 0.9, Particle.CRIT, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 0, false, new PotionEffect(PotionEffectType.GLOWING, 120, 0))),
                new SimpleSkill("wapu_warp_swap", "Hoán Đổi Không Gian (Warp Swap)", "Dịch chuyển tráo đổi vị trí với mục tiêu cách xa tới 26 block khiến đối thủ rơi vào ổ phục kích!", 9, 22, Material.CHORUS_FRUIT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 1)); return SkillEffects.shamblesSwap(plugin, p, prof, 26.0); }),
                new SimpleSkill("wapu_warp_barrage", "Xạ Kích Đa Điểm (Warp Volley)", "Dịch chuyển liên tục quanh đối thủ xả 6 phát đạn bắn tỉa chính xác tuyệt đối!", 11, 28, Material.SPECTRAL_ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 28.0, 4.1, Particle.PORTAL, null, Sound.ENTITY_ENDERMAN_TELEPORT, new PotionEffect(PotionEffectType.GLOWING, 80, 0))),
                new SimpleSkill("wapu_void_ambush", "Không Gian Phục Kích (Warp Ambush)", "Mở 6 cổng dịch chuyển nã đạn xuyên không từ bầu trời oanh tạc mục tiêu!", 16, 36, Material.ENDER_EYE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.5, 10.5, Particle.REVERSE_PORTAL, null, Sound.ENTITY_ENDERMAN_TELEPORT, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 60, 1)))
        ));
    }

    private static DevilFruit createWaraWara() {
        return new ExtraFruit("wara_wara", "Wara Wara no Mi", "Trái Rơm", "Basil Hawkins", FruitType.PARAMECIA, Material.WHEAT, "Búp bê thế mạng rơm & bài Tarot: chuyển hóa sát thương, triệu hồi Quái Vật Rơm Straw Man khổng lồ!", null, null, List.of(
                new SimpleSkill("wara_straw_doll", "Búp Bê Thế Mạng (VooDoo Doll)", "Kích hoạt búp bê rơm thế mạng 5 giây (Resistance III + Absorption II) chuyển ngược sát thương sang kẻ địch!", 13, 26, Material.WHEAT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 8.5, Particle.WITCH, null, Sound.ENTITY_EVOKER_CAST_SPELL, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.ABSORPTION, 110, 1))),
                new SimpleSkill("wara_straw_sword", "Kiếm Rơm Đinh Sắt (Warabide Sword)", "Vung thanh kiếm rơm kéo dài 16 block đâm xuyên và bắn đinh rơm vào kẻ địch.", 7, 20, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 85.0, 10.5, 0.7, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WITHER, 60, 0))),
                new SimpleSkill("wara_nail_barrage", "Mưa Đinh Nguyền Rủa (Goma no So)", "Phóng 6 đợt đinh sắt tẩm bùa từ miệng rơm xuyên thấu mục tiêu tầm 18 block.", 9, 24, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 4, 18.0, 3.7, Particle.WITCH, null, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.WEAKNESS, 60, 0))),
                new SimpleSkill("wara_tarot_curse", "Lá Bài Tử Thần (Death Card)", "Rút lá bài Tarot nguyền rủa triển khai pháp trận 8 block trong 5 giây hút máu và suy yếu kẻ địch!", 15, 34, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.9, 0.08, Particle.WITCH, null, Sound.ENTITY_EVOKER_CAST_SPELL, new PotionEffect(PotionEffectType.WITHER, 80, 1), new PotionEffect(PotionEffectType.DARKNESS, 60, 0))),
                new SimpleSkill("wara_straw_man", "Ác Quỷ Bù Nhìn Rơm (Straw Man Card)", "Hóa thân Bù Nhìn Rơm Khổng Lồ 15 giây (scale 1.58x + hào quang rơm 3D + Strength III + Resistance II) & chém lưỡi hái 9 block!", 21, 44, Material.YELLOW_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "wara_straw_man", 15000L, "Bù Nhìn Rơm Straw Man", Particle.WITCH, null, Sound.ENTITY_WITHER_SPAWN, 9.0, 14.5, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.ABSORPTION, 240, 1, true, false)))
        ));
    }

    private static DevilFruit createWoshuWoshu() {
        return new ExtraFruit("woshu_woshu", "Woshu Woshu no Mi", "Trái Giặt Giũ", "Tsuru", FruitType.PARAMECIA, Material.WHITE_DYE, "Giặt sạch cả sức mạnh lẫn tâm địa xấu xa của hải tặc: áp đặt Weakness cực mạnh, giải hiệu ứng xấu & hồi máu đồng minh.", null, null, List.of(
                new SimpleSkill("woshu_wash_wave", "Giặt Sạch Hải Tặc (Pirate Wash)", "Phóng luồng nước xà phòng thanh tẩy 17 block rửa trôi sát khí khiến đối thủ Weakness III + Slowness II!", 7, 20, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 17.0, 1.8, 9.0, 0.7, Particle.BUBBLE_POP, null, Sound.ENTITY_DOLPHIN_SPLASH, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 110, 2), new PotionEffect(PotionEffectType.SLOWNESS, 90, 1))),
                new SimpleSkill("woshu_hang_dry", "Phơi Khô Trên Dây (Hang Dry)", "Vắt và treo đối thủ lơ lửng trong 8.5 block lên không trung rồi đập xuống bất động!", 12, 28, Material.STRING,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 8.5, 11.0, 4.0)),
                new SimpleSkill("woshu_pure_cleanse", "Thanh Tẩy Tâm Hồn (Heart Cleanse)", "Giặt sạch thương tích và độc tố cho bản thân: hồi ngay 10 máu + Resistance II & đẩy lùi kẻ địch!", 14, 28, Material.GLASS_BOTTLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 90, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 100, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 10.0, 8.0); }),
                new SimpleSkill("woshu_spin_cycle", "Vòng Xoay Máy Giặt (Spin Cycle)", "Cuốn đối thủ vào lốc xoáy nước xà phòng hất tung và tước toàn bộ sức chiến đấu.", 12, 30, Material.LIGHT_BLUE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 18.0, 4.0, 10.5, 0.8, Particle.BUBBLE_POP, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0, new PotionEffect(PotionEffectType.WEAKNESS, 110, 2), new PotionEffect(PotionEffectType.BLINDNESS, 60, 0))),
                new SimpleSkill("woshu_justice_laundry", "Đại Thanh Tẩy Chính Nghĩa (Great Wash)", "Triển khai trường nước thanh tẩy 9 block trong 5.5 giây rửa sạch mọi kẻ xấu (Weakness III + Slowness III)!", 18, 40, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1)); return SkillEffects.castDomainDome(plugin, p, prof, 9.0, 110, 3.8, 0.08, Particle.SPLASH, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.WEAKNESS, 120, 2), new PotionEffect(PotionEffectType.SLOWNESS, 100, 2)); })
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
