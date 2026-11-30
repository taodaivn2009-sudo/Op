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
 * 6 Artificial & Movie Devil Fruits (Vegapunk Seiryu, SMILE, Uta, Goru, Gasha, Moa — 30 canon skills).
 */
public final class SpecialMovieFruits {

    private SpecialMovieFruits() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createVegapunkSeiryu(),
                createSmileFruit(),
                createUtaUta(),
                createGoruGoru(),
                createGashaGasha(),
                createMoaMoa()
        );
    }

    private static DevilFruit createVegapunkSeiryu() {
        return new ExtraFruit("vegapunk_seiryu", "Trái Nhân Tạo của Vegapunk (Seiryu Hồng)", "Trái Rồng Nhân Tạo", "Kozuki Momonosuke", FruitType.ARTIFICIAL, Material.PINK_DYE, "Trái Nhân Tạo hoàn hảo của Vegapunk: Biến thành Rồng Hồng khổng lồ, tạo mây lửa Homuragumo bay lượn & phun Bolo Breath!", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.FLAME, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("pink_seiryu_form", "Biến Hình Rồng Hồng (Pink Seiryu)", "Hóa thân thành Rồng Hồng khổng lồ 15 giây (scale 1.60x + sừng & mây lửa hồng 3D + Strength III)!", 18, 40, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_pink_seiryu", 15000L, "RỒNG HỒNG KOZUKI", Particle.FLAME, Color.fromRGB(248, 124, 186), Sound.ENTITY_ENDER_DRAGON_GROWL, 8.0, 12.0, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 1, true, false), new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 300, 0, true, false))),
                new SimpleSkill("pink_seiryu_bolo", "Nhiệt Tức Hồng Long (Bolo Breath)", "Phun tia lửa nhiệt tức rồng hồng hủy diệt xuyên thẳng 24 block phát nổ rực cháy!", 8, 28, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24.0, 2.2, 13.5, 1.1, Particle.FLAME, null, Sound.ENTITY_ENDER_DRAGON_GROWL, 120, false)),
                new SimpleSkill("pink_seiryu_clouds", "Hỏa Vân Đạp Không (Homuragumo)", "Tạo mây lửa hồng dưới chân bay lượn tự do trên không trung trong 12 giây.", 12, 26, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 12000L, "MÂY LỬA RỒNG HỒNG", Particle.FLAME, Color.fromRGB(255, 138, 194), Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 240, 1))),
                new SimpleSkill("pink_seiryu_bite", "Long Nha Cắn Xé (Dragon Fang Rush)", "Lao vút 13 block dùng hàm răng rồng hồng ngoạm mạnh vào đối thủ.", 8, 24, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 12.0, Particle.CRIT, Sound.ENTITY_ENDER_DRAGON_GROWL)),
                new SimpleSkill("pink_seiryu_wind", "Phong Bạo Tướng Quân (Shogun Tatsumaki)", "Cuộn thân tạo cơn lốc rồng hồng cuốn bay và thiêu đốt kẻ địch dọc 20 block.", 15, 38, Material.WIND_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 20.0, 3.4, 14.0, 1.0, Particle.FLAME, null, Sound.ENTITY_ENDER_DRAGON_FLAP, 80))
        ));
    }

    private static DevilFruit createSmileFruit() {
        return new ExtraFruit("smile_fruit", "Trái SMILE (Nhân tạo)", "Trái Ác Quỷ SMILE", "Băng Bách Thú (Gifters & Pleasures)", FruitType.ARTIFICIAL, Material.APPLE, "Trái SMILE Nhân Tạo của Băng Bách Thú: Biến dị từng phần cơ thể thành thú Gifters (Sư Tử, Dơi, Linh Dương) kèm tiếng cười cuồng loạn!", null, null, List.of(
                new SimpleSkill("smile_lion_roar", "Sư Tử Bụng Gầm (Holdem Lion Fire)", "Đầu sư tử mọc từ bụng phun cầu lửa thiêu đốt xuyên 18 block.", 6, 20, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.7, 10.0, 0.75, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 80, false)),
                new SimpleSkill("smile_gazelle", "Chân Linh Dương Siêu Tốc (Gazelle Dash)", "Chạy nước rút tốc độ 200 km/h lao vút 14 block húc ngã mục tiêu.", 8, 22, Material.RABBIT_FOOT,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 9.5, Particle.CLOUD, Sound.ENTITY_PLAYER_ATTACK_SWEEP); }),
                new SimpleSkill("smile_batman", "Mưa Tên Dơi (Batman Arrow Barrage)", "Dang cánh dơi bắn liên hoàn 7 mũi tên áp đảo kẻ địch tầm 20 block.", 9, 24, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 20.0, 3.1, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("smile_laugh", "Tiếng Cười Cuồng Loạn (Pleasures Laugh)", "Bùng phát tiếng cười điên cuồng 7.5 block khiến kẻ địch rối loạn, suy yếu và mất thăng bằng.", 12, 28, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 9.0, 0.7, Particle.WITCH, null, Sound.ENTITY_EVOKER_CAST_SPELL, 0, false, new PotionEffect(PotionEffectType.WEAKNESS, 80, 1), new PotionEffect(PotionEffectType.SLOWNESS, 70, 2), new PotionEffect(PotionEffectType.BLINDNESS, 45, 0))),
                new SimpleSkill("smile_chimera", "Hợp Thể Gifter Bách Thú (Chimera Rampage)", "Kích hoạt toàn bộ bộ phận thú biến dị trong 12 giây (Strength II + Speed II + Resistance I) và bùng nổ 8 block!", 17, 40, Material.APPLE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "smile_chimera", 12000L, "GIFTER BÁCH THÚ SMILE", Particle.CRIT, Color.fromRGB(236, 72, 82), Sound.ENTITY_RAVAGER_ROAR, 8.0, 13.0, new PotionEffect(PotionEffectType.STRENGTH, 240, 1, true, false), new PotionEffect(PotionEffectType.SPEED, 240, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 240, 0, true, false)))
        ));
    }

    private static DevilFruit createUtaUta() {
        return new ExtraFruit("uta_uta", "Uta Uta no Mi", "Trái Ca Hát", "Uta (Film: Red)", FruitType.MOVIE, Material.MUSIC_DISC_13, "Trái Ca Hát Huyền Thoại (Film: Red): Thao túng sóng âm nhạc ru ngủ, tạo khiên giáp hiệp sĩ âm thanh & mở lãnh địa Uta World!", null, null, List.of(
                new SimpleSkill("uta_aria", "Khúc Ca Tấn Công (New Genesis Note)", "Bắn liên hoàn 7 nốt nhạc năng lượng đỏ trắng nổ tung trên mục tiêu tầm 22 block.", 6, 22, Material.MUSIC_DISC_13,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 22.0, 3.5, Particle.DUST, Color.fromRGB(255, 76, 138), Sound.BLOCK_NOTE_BLOCK_PLING, new PotionEffect(PotionEffectType.WEAKNESS, 50, 0))),
                new SimpleSkill("uta_knight", "Giáp Hiệp Sĩ Âm Nhạc (Uta Armor)", "Triệu hồi giáp hiệp sĩ âm nhạc bảo vệ 5.5 giây giảm sát thương và phản âm thanh.", 12, 28, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.5, 6.0, Particle.ENCHANT, null, Sound.BLOCK_NOTE_BLOCK_CHIME, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.SPEED, 110, 1))),
                new SimpleSkill("uta_lullaby", "Khúc Hát Ru Ngủ (Uta Lullaby)", "Cất giọng hát mê hoặc 8.5 block khiến mọi kẻ địch rơi vào trạng thái mù lòa và bất động.", 13, 32, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 10.5, 0.2, Particle.HEART, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 90, 5), new PotionEffect(PotionEffectType.BLINDNESS, 75, 0), new PotionEffect(PotionEffectType.WEAKNESS, 90, 1))),
                new SimpleSkill("uta_tot_musica", "Triệu Hồi Quỷ Vương (Tot Musica)", "Gọi 6 cột sóng âm hắc ám từ Tot Musica giáng xuống hủy diệt chiến trường!", 17, 42, Material.ECHO_SHARD,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.0, 8.8, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, false, 0, new PotionEffect(PotionEffectType.DARKNESS, 70, 0))),
                new SimpleSkill("uta_world", "Thế Giới Ảo Uta World (Sing-Sing World)", "Mở lãnh địa Uta World 10 block trong 5.5 giây: toàn quyền khống chế, sát thương âm nhạc liên tục và cường hóa bản thân!", 21, 48, Material.NETHER_STAR,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1)); return SkillEffects.castDomainDome(plugin, p, prof, 10.0, 110, 4.2, 0.25, Particle.FIREWORK, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.SLOWNESS, 80, 3), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1)); })
        ));
    }

    private static DevilFruit createGoruGoru() {
        return new ExtraFruit("goru_goru", "Goru Goru no Mi", "Trái Vàng", "Gild Tesoro (Film: Gold)", FruitType.MOVIE, Material.GOLD_INGOT, "Trái Vàng Thức Tỉnh (Film: Gold): Điều khiển dòng chảy vàng ròng hóa tượng đối thủ, phóng tia năng lượng & hóa Khổng Lồ Vàng!", null, null, List.of(
                new SimpleSkill("goru_splash", "Sóng Vàng Hóa Tượng (Gold Splash)", "Phóng luồng vàng lỏng dài 20 block phủ kín và hóa tượng làm bất động mục tiêu.", 6, 22, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.9, 11.0, 0.7, Particle.DUST, Color.fromRGB(250, 206, 48), Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 75, 4))),
                new SimpleSkill("goru_rain", "Mưa Tiền Vàng (Golden Shower)", "Triệu hồi 6 cột vàng nóng chảy rơi từ trên cao oanh tạc khu vực ngắm.", 11, 30, Material.RAW_GOLD,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 5.5, 8.2, Particle.DUST, Color.fromRGB(255, 214, 56), Sound.ENTITY_GENERIC_EXPLODE, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 60, 2))),
                new SimpleSkill("goru_shield", "Tường Thành Hoàng Kim (Golden Wall)", "Dựng kết giới vàng nguyên khối trong 5 giây miễn giảm sát thương và phản đòn.", 12, 28, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 6.0, Particle.DUST, Color.fromRGB(255, 224, 72), Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.ABSORPTION, 100, 1))),
                new SimpleSkill("goru_inferno", "Hỏa Ngục Hoàng Kim (Gon L’Inferno)", "Phóng chùm tia năng lượng từ mắt Khổng Lồ Vàng xuyên thẳng 24 block phát nổ rực lửa!", 14, 36, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24.0, 2.2, 14.5, 1.2, Particle.FLAME, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 100, true)),
                new SimpleSkill("goru_tesoro", "Thức Tỉnh: Khổng Lồ Hoàng Kim (Gold Tesoro)", "Hóa Khổng Lồ Vàng trong 15 giây (scale 1.68x + hào quang vàng 3D + Strength III + Resistance II) đập tan 9 block!", 21, 48, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "goru_tesoro_giant", 15000L, "KHỔNG LỒ HOÀNG KIM", Particle.DUST, Color.fromRGB(255, 214, 48), Sound.ENTITY_IRON_GOLEM_REPAIR, 9.0, 15.5, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 2, true, false)))
        ));
    }

    private static DevilFruit createGashaGasha() {
        return new ExtraFruit("gasha_gasha", "Gasha Gasha no Mi", "Trái Lắp Ráp", "Douglas Bullet (Stampede)", FruitType.MOVIE, Material.NETHERITE_INGOT, "Trái Lắp Ráp Thức Tỉnh (Stampede): Hút sắt thép chế tạo siêu giáp chiến đấu, đại bác liên hoàn và Robot Khổng Lồ Bullet!", null, null, List.of(
                new SimpleSkill("gasha_punch", "Quyền Giáp Sắt (Union Armament)", "Lắp ghép cánh tay thép khổng lồ đấm xuyên 18 block phá nát phòng tuyến.", 6, 22, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.1, 12.0, 1.35, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("gasha_cannons", "Loạt Đại Bác Chiến Hạm (Battleship Salvo)", "Lắp ghép 8 khẩu đại bác trên vai xả đạn liên hoàn tầm 22 block.", 9, 28, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 22.0, 3.6, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("gasha_magnet", "Lắp Ráp Hút Sắt Thép (Scrap Assembly)", "Hút gom kim loại xung quanh trong 8.5 block kéo kẻ địch vào tâm và nghiền nát.", 13, 34, Material.RAW_IRON,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 90, 3.8, 0.5, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_REPAIR, new PotionEffect(PotionEffectType.SLOWNESS, 60, 3))),
                new SimpleSkill("gasha_meteor", "Đại Đạn Phá Đảo (Ultimate Impact)", "Ném khối thiết giáp khổng lồ rơi từ trên trời xuống gây vụ nổ kinh thiên động địa!", 17, 42, Material.NETHERITE_SCRAP,
                        (plugin, p, prof) -> SkillEffects.summonMeteor(plugin, p, prof, 2, 15.0, 6.5, Particle.EXPLOSION)),
                new SimpleSkill("gasha_colossus", "Thức Tỉnh: Chiến Thần Robot (Ultimate Bullet)", "Hợp thể chiến hạm thành Robot Khổng Lồ 15 giây (scale 1.75x + giáp thép 3D + Strength III + Resistance III)!", 22, 50, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "gasha_colossus", 15000L, "CHIẾN THẦN ROBOT BULLET", Particle.EXPLOSION, Color.fromRGB(132, 144, 162), Sound.ENTITY_WARDEN_ROAR, 9.5, 16.0, new PotionEffect(PotionEffectType.STRENGTH, 300, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 300, 2, true, false)))
        ));
    }

    private static DevilFruit createMoaMoa() {
        return new ExtraFruit("moa_moa", "Moa Moa no Mi", "Trái Nhân Bội", "Byrnndi World (3D2Y)", FruitType.MOVIE, Material.REDSTONE, "Trái Nhân Bội 100x (3D2Y): Khuếch đại kích thước, tốc độ (100x Speed) và sức công phá của mọi đòn đánh lên cực đại!", null, null, List.of(
                new SimpleSkill("moa_speed100", "Nhân Bội 100x Tốc Độ (Moa Moa 100x Speed)", "Tăng tốc bản thân lên 100 lần lao xuyên 16 block gây sát thương xung kích cực mạnh!", 7, 22, Material.REDSTONE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 3)); return SkillEffects.dashOrBlink(plugin, p, prof, 16.0, false, 12.0, Particle.SONIC_BOOM, Sound.ENTITY_WARDEN_SONIC_BOOM); }),
                new SimpleSkill("moa_rock100", "Nhân Bội 100x Viên Đá (100x Boulder)", "Ném viên sỏi phóng đại gấp 100 lần thành thiên thạch khổng lồ nghiền nát mục tiêu!", 12, 34, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.summonMeteor(plugin, p, prof, 2, 14.5, 6.5, Particle.EXPLOSION)),
                new SimpleSkill("moa_cannon100", "Pháo Khẩu Nhân Bội (100x Cannon)", "Bắn chùm 6 viên đạn được nhân 100x kích thước & tốc độ nổ vang tầm 24 block.", 9, 28, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 24.0, 3.9, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("moa_punch100", "Thiết Quyền 100x (Moa Moa 100x Punch)", "Tung cú đấm nhân 100x uy lực tạo sóng xung kích xuyên 20 block hất bay đối thủ.", 10, 28, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.2, 13.5, 1.6, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false)),
                new SimpleSkill("moa_overdrive", "Cực Đại 100x Toàn Thân (100x Overdrive)", "Nhân bội toàn diện tốc độ & sức mạnh trong 14 giây (Speed IV + Strength III + Haste III) kèm sóng nổ 9 block!", 20, 46, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "moa_100x", 14000L, "NHÂN BỘI 100X OVERDRIVE", Particle.FLAME, Color.fromRGB(248, 72, 54), Sound.ENTITY_GENERIC_EXPLODE, 9.0, 15.0, new PotionEffect(PotionEffectType.SPEED, 280, 3, true, false), new PotionEffect(PotionEffectType.STRENGTH, 280, 2, true, false), new PotionEffect(PotionEffectType.HASTE, 280, 2, true, false)))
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
