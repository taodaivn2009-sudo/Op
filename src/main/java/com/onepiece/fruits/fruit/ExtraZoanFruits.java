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
 * 26 Extra Zoan Devil Fruits (15 Normal + 7 Ancient + 4 Mythical — 130 canon skills).
 */
public final class ExtraZoanFruits {

    private ExtraZoanFruits() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createUshiBison(),
                createHitoHito(),
                createMoguMogu(),
                createInuDachshund(),
                createInuJackal(),
                createUmaUma(),
                createZouZou(),
                createHebiCobra(),
                createHebiAnaconda(),
                createSaraAxolotl(),
                createMushiKabuto(),
                createMushiSuzumebachi(),
                createKameKame(),
                createInuTanuki(),
                createTamaTama(),
                createRyuAllosaurus(),
                createRyuSpinosaurus(),
                createRyuBrachiosaurus(),
                createRyuPachy(),
                createNekoSabertiger(),
                createKumoRosamygale(),
                createRyuTriceratops(),
                createInuKyubi(),
                createHebiOrochi(),
                createHitoOnyudo(),
                createUmaPegasus()
        );
    }

    private static DevilFruit createUshiBison() {
        return new ExtraFruit("ushi_bison", "Ushi Ushi no Mi, Model: Bison", "Trái Bò – Mẫu: Bò Rừng", "Dalton", FruitType.ZOAN_NORMAL, Material.BROWN_DYE, "Hệ Zoan Bò Rừng: Dạng Bán Bò tăng mạnh tốc độ lao tới, sức húc và khả năng chống chịu.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("bison_hybrid", "Dạng Bán Bò Rừng (Bison Hybrid)", "Bật/tắt dạng Bán Bò Rừng tăng tốc độ, sức mạnh và giáp da dày.", 2, 10, Material.LEATHER,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Bán Bò Rừng", Sound.ENTITY_RAVAGER_ROAR, Particle.CLOUD)),
                new SimpleSkill("bison_fiddle", "Cú Húc Sừng Bò (Fiddle Banff)", "Lao thẳng 11 block với tốc độ khủng khiếp húc văng mọi kẻ địch trên đường đi.", 6, 20, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 10.5, Particle.CRIT, Sound.ENTITY_RAVAGER_ROAR, new PotionEffect(PotionEffectType.SLOWNESS, 45, 1))),
                new SimpleSkill("bison_cleave", "Trảm Xẻng Bò Rừng (Bison Cleave)", "Vung lưỡi xẻng chiến quét vòng cung 14 block với sức mạnh bò rừng.", 8, 24, Material.IRON_SHOVEL,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 14.0, 70.0, 10.0, 1.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("bison_stomp", "Giậm Chân Chấn Động (Hoof Quake)", "Giậm mạnh móng guốc xuống đất tạo sóng xung kích 6.5 block hất tung kẻ địch.", 11, 28, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 6.5, 11.0, 1.15, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true)),
                new SimpleSkill("bison_stampede", "Cuồng Phong Bò Rừng (Drum Stampede)", "Hóa Bò Rừng cuồng nộ 12 giây tăng mạnh giáp, tốc độ và tung sóng húc 7.5 block.", 17, 38, Material.BROWN_DYE,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_ushi_bison", 12000L, "BÒ RỪNG CUỒNG NỘ", Particle.CRIT, Color.fromRGB(138, 86, 52), Sound.ENTITY_RAVAGER_ROAR, 7.5, 12.5, new PotionEffect(PotionEffectType.SPEED, 240, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 240, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 240, 1, true, false)); })
        ));
    }

    private static DevilFruit createHitoHito() {
        return new ExtraFruit("hito_hito", "Hito Hito no Mi", "Trái Người", "Tony Tony Chopper", FruitType.ZOAN_NORMAL, Material.RED_DYE, "Hệ Zoan Chopper (Rumble Ball): Đa dạng biến hình chiến đấu (Kung Fu, Guard, Horn, Monster Point) kết hợp y thuật chữa lành.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.HEART, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("hito_kungfu", "Dạng Kung Fu Point", "Bật/tắt dạng Kung Fu Point linh hoạt tăng tốc độ, nhảy cao và hồi máu nhẹ.", 2, 10, Material.RABBIT_FOOT,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Kung Fu Point", Sound.ENTITY_PLAYER_LEVELUP, Particle.CRIT)),
                new SimpleSkill("hito_kokutei", "Khắc Đề Hoa Anh Đào (Kokutei Roseo)", "Tung liên hoàn 6 cú đấm móng guốc in dấu hoa anh đào đẩy lùi kẻ địch.", 6, 20, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 2, 12.0, 3.3, Particle.DUST, Color.fromRGB(255, 165, 200), Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("hito_guard", "Phòng Thủ Lông Xù (Guard Point)", "Phồng lớp lông dày cực đại trong 5 giây giảm sát thương và bật ngược kẻ địch.", 11, 26, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.0, 5.0, Particle.CLOUD, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.REGENERATION, 80, 1))),
                new SimpleSkill("hito_horn", "Sừng Pháo Càn Quét (Horn Point)", "Lao vút 11 block húc xuyên hàng ngũ đối thủ bằng cặp sừng khổng lồ.", 9, 24, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 10.5, Particle.CRIT, Sound.ENTITY_RAVAGER_ROAR)),
                new SimpleSkill("hito_monster", "Rumble Ball: Quái Vật Khổng Lồ (Monster Point)", "Hóa Monster Point khổng lồ 14 giây (scale 1.65x + Strength III + Resistance II) giáng cú vả hủy diệt 8.5 block!", 20, 44, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "hito_monster_point", 14000L, "MONSTER POINT", Particle.EXPLOSION, Color.fromRGB(148, 86, 48), Sound.ENTITY_WARDEN_ROAR, 8.5, 14.5, new PotionEffect(PotionEffectType.STRENGTH, 280, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 1, true, false), new PotionEffect(PotionEffectType.REGENERATION, 120, 1, true, false)); })
        ));
    }

    private static DevilFruit createMoguMogu() {
        return new ExtraFruit("mogu_mogu", "Mogu Mogu no Mi", "Trái Chuột Chũi", "Drophy (Miss Merry Christmas)", FruitType.ZOAN_NORMAL, Material.FLINT, "Hệ Zoan Chuột Chũi: Dạng Bán Thú tăng tốc độ đào đất (Haste III) và đột kích bất ngờ từ lòng đất.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 30, 2, true, false));
            p.getWorld().spawnParticle(Particle.SMOKE, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("mogu_hybrid", "Dạng Chuột Chũi (Mole Hybrid)", "Bật/tắt dạng Bán Chuột Chũi với móng vuốt đào đất cực nhanh.", 2, 10, Material.IRON_SHOVEL,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Chuột Chũi", Sound.BLOCK_STONE_HIT, Particle.CLOUD)),
                new SimpleSkill("mogu_claw", "Móng Vuốt Chuột Chũi (Mogura Claw)", "Vung móng vuốt sắc bén chém xé mặt đất hình cánh cung 14 block.", 6, 20, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 14.0, 65.0, 9.5, 0.7, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("mogu_highway", "Đường Hầm Cao Tốc (Mole Highway)", "Độn thổ lao vút 13 block xuyên địa hình hất văng kẻ địch trên đường trồi lên.", 8, 22, Material.BROWN_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 9.5, Particle.SMOKE, Sound.BLOCK_STONE_HIT); }),
                new SimpleSkill("mogu_trap", "Hố Sập Lòng Đất (Mole Pitfall)", "Làm sụt lún mặt đất trong 7 block kéo kẻ địch vào giữa và gây choáng chậm.", 12, 28, Material.CLAY_BALL,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 7.0, 80, 3.0, 0.45, Particle.DUST, Color.fromRGB(122, 92, 64), Sound.BLOCK_STONE_HIT, new PotionEffect(PotionEffectType.SLOWNESS, 60, 3))),
                new SimpleSkill("mogu_banana", "Liên Hoàn Độn Thổ (Mogura Banana)", "Gây chuỗi 5 cột đất nổ trồi lên liên tiếp từ dưới chân mục tiêu.", 15, 36, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 5.0, 7.5, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 50, 2)))
        ));
    }

    private static DevilFruit createInuDachshund() {
        return new ExtraFruit("inu_dachshund", "Inu Inu no Mi, Model: Dachshund", "Trái Chó – Mẫu: Chó Xúc Xích", "Lassoo (khẩu súng)", FruitType.ZOAN_NORMAL, Material.GUNPOWDER, "Vũ khí ăn Trái Ác Quỷ: Kháng nổ nhẹ, kết hợp độ cơ động của chó săn với hỏa lực đạn bom liên hoàn.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.SMOKE, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("dachshund_hybrid", "Dạng Chó Đại Bác (Lassoo Form)", "Bật/tắt dạng Chó Xúc Xích kết hợp nòng pháo tăng tốc độ và kháng đòn.", 2, 10, Material.GUNPOWDER,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Chó Đại Bác", Sound.ENTITY_WOLF_GROWL, Particle.SMOKE)),
                new SimpleSkill("dachshund_sneeze", "Hắt Hơi Đạn Bom (Sneeze Bomb)", "Hắt hơi phóng quả bóng chày thuốc nổ lao thẳng 20 block phát nổ dữ dội.", 6, 20, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.0, 10.5, 1.0, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 40, false)),
                new SimpleSkill("dachshund_barrage", "Liên Hoàn Đạn Bóng Chày (Bomb Barrage)", "Hắt hơi liên tiếp 6 quả bom hẹn giờ nổ rền vang trong tầm 20 block.", 9, 26, Material.SNOWBALL,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 20.0, 3.6, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("dachshund_dash", "Phóng Lùi Phản Lực (Recoil Dash)", "Bắn nổ đẩy lướt nhanh 11 block húc ngã mục tiêu trên đường đi.", 9, 22, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 8.5, Particle.SMOKE, Sound.ITEM_FIRECHARGE_USE)),
                new SimpleSkill("dachshund_salvo", "Mưa Pháo Hẹn Giờ (Artillery Salvo)", "Bắn 5 quả đạn pháo câu vồng rơi xuống oanh tạc toàn bộ mục tiêu khu vực ngắm.", 16, 38, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 5.5, 8.0, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 40))
        ));
    }

    private static DevilFruit createInuJackal() {
        return new ExtraFruit("inu_jackal", "Inu Inu no Mi, Model: Jackal", "Trái Chó – Mẫu: Chó Rừng", "Chaka", FruitType.ZOAN_NORMAL, Material.GOLD_NUGGET, "Thần Hộ Vệ Alabasta: Dạng Chó Rừng Jackal tăng tốc độ phản xạ và sức chém cận chiến sắc bén.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("jackal_hybrid", "Dạng Thần Chó Rừng (Jackal Hybrid)", "Bật/tắt dạng Bán Chó Rừng tăng tốc độ và sức mạnh cận chiến.", 2, 10, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Chó Rừng Jackal", Sound.ENTITY_WOLF_GROWL, Particle.CRIT)),
                new SimpleSkill("jackal_fang", "Nanh Trảm Alabasta (Jackal Fang)", "Vung kiếm kết hợp móng vuốt tạo nhát chém bán nguyệt xuyên 16 block.", 6, 20, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 70.0, 10.0, 0.75, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("jackal_lunge", "Hộ Vệ Đột Kích (Guardian Lunge)", "Lao vọt 11 block cực nhanh áp sát và cào xé kẻ địch.", 8, 22, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 10.0, Particle.CRIT, Sound.ENTITY_WOLF_GROWL, new PotionEffect(PotionEffectType.WEAKNESS, 45, 0))),
                new SimpleSkill("jackal_roar", "Tiếng Hú Sa Mạc (Desert Howl)", "Gầm vang sóng âm 7 block làm choáng kẻ địch và tăng sức chiến đấu bản thân.", 12, 28, Material.YELLOW_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 100, 1)); return SkillEffects.areaWave(plugin, p, prof, 7.0, 9.5, 0.85, Particle.SONIC_BOOM, null, Sound.ENTITY_WOLF_GROWL, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 60, 2)); }),
                new SimpleSkill("jackal_execution", "Liên Trảm Hộ Quốc (Royal Execution)", "Tung 6 đợt trảm kiếm tốc độ cao dứt điểm mọi mục tiêu trong tầm 18 block.", 15, 36, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 2, 18.0, 3.8, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP))
        ));
    }

    private static DevilFruit createUmaUma() {
        return new ExtraFruit("uma_uma", "Uma Uma no Mi", "Trái Ngựa", "Pierre", FruitType.ZOAN_NORMAL, Material.SADDLE, "Hệ Zoan Ngựa Chiến: Dạng Bán Ngựa tăng tốc độ phi nước đại (Speed III), nhảy cực cao và lướt trên không.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("uma_hybrid", "Dạng Chiến Mã (Equine Form)", "Bật/tắt dạng Chiến Mã tăng tốc độ phi và bật nhảy vượt trội.", 2, 10, Material.SADDLE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Chiến Mã", Sound.ENTITY_PHANTOM_FLAP, Particle.CLOUD)),
                new SimpleSkill("uma_gallop", "Phi Nước Đại (Sky Gallop)", "Lao vút 13 block húc tung mọi kẻ địch trên đường phi nước đại.", 6, 20, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 9.5, Particle.CLOUD, Sound.ENTITY_PHANTOM_FLAP)),
                new SimpleSkill("uma_kick", "Vó Ngựa Tung Đá (Hoof Impact)", "Tung cú đá hậu chấn động mạnh hất văng mục tiêu cực xa.", 8, 22, Material.RABBIT_FOOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 12.0, 2.0, 10.5, 1.5, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("uma_soar", "Ngựa Có Cánh Bay Lượn (Winged Steed)", "Giương cánh dạng lai Pierre bay lượn tự do trên không trong 9 giây.", 13, 28, Material.PHANTOM_MEMBRANE,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 9000L, "CHIẾN MÃ CÓ CÁNH", Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.SPEED, 180, 2))),
                new SimpleSkill("uma_charge", "Kỵ Sĩ Bầu Trời (Sky Knight Charge)", "Tạo lốc xoáy gió cuốn tung kẻ địch theo đường lao 18 block.", 14, 34, Material.WIND_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 18.0, 3.0, 12.0, 0.9, Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, 0))
        ));
    }

    private static DevilFruit createZouZou() {
        return new ExtraFruit("zou_zou", "Zou Zou no Mi", "Trái Voi", "Funkfreed (thanh kiếm)", FruitType.ZOAN_NORMAL, Material.IRON_SWORD, "Kiếm Voi Funkfreed: Tăng sức chống chịu, mở rộng tầm chém bằng vòi voi hóa kiếm sắc bén.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("zou_hybrid", "Dạng Voi Kiếm (Funkfreed Hybrid)", "Bật/tắt dạng Voi Chiến tăng giáp và sức đánh vật lý.", 2, 10, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Voi Kiếm", Sound.ENTITY_RAVAGER_ROAR, Particle.CLOUD)),
                new SimpleSkill("zou_ivory_dart", "Ngà Voi Phóng Kiếm (Ivory Dart)", "Vươn vòi voi hóa kiếm dài 18 block đâm xuyên mọi kẻ địch phía trước.", 6, 20, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 10.5, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, false)),
                new SimpleSkill("zou_trunk_sweep", "Vòi Voi Quét Ngang (Trunk Sweep)", "Quật ngang lưỡi kiếm vòi voi tạo vòng cung rộng 16 block hất bay đối thủ.", 8, 24, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 85.0, 11.0, 1.1, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("zou_stomp", "Voi Giậm Địa Chấn (Elephant Stomp)", "Giậm mạnh bốn chân tạo địa chấn 7 block hất tung kẻ địch xung quanh.", 11, 30, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.0, 11.5, 1.15, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true)),
                new SimpleSkill("zou_charge", "Thiết Tượng Càn Quét (War Elephant Rush)", "Biến hình Voi Chiến khổng lồ 12 giây (scale 1.48x + Resistance II) càn lướt hất tung 8 block!", 17, 40, Material.GRAY_DYE,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_zou_elephant", 12000L, "VOI CHIẾN KHỔNG LỒ", Particle.CLOUD, Color.fromRGB(152, 162, 176), Sound.ENTITY_RAVAGER_ROAR, 8.0, 13.0, new PotionEffect(PotionEffectType.STRENGTH, 240, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 240, 2, true, false)); })
        ));
    }

    private static DevilFruit createHebiCobra() {
        return new ExtraFruit("hebi_cobra", "Hebi Hebi no Mi, Model: King Cobra", "Trái Rắn – Mẫu: Hổ Mang Chúa", "Boa Marigold", FruitType.ZOAN_NORMAL, Material.SPIDER_EYE, "Hệ Zoan Hổ Mang Chúa: Miễn nhiễm độc tố, phun nọc độc ăn mòn và kết hợp ngọn lửa Salamander.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.WITCH, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("cobra_hybrid", "Dạng Hổ Mang Chúa (King Cobra)", "Bật/tắt dạng Bán Hổ Mang Chúa tăng tốc độ và độ dẻo dai.", 2, 10, Material.LIME_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Hổ Mang Chúa", Sound.ENTITY_CAT_HISS, Particle.WITCH)),
                new SimpleSkill("cobra_venom_spit", "Phun Nọc Độc Ăn Mòn (Venom Spit)", "Phun 6 tia nọc độc hổ mang tầm 20 block gây trúng độc và làm yếu.", 6, 20, Material.SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 20.0, 3.3, Particle.WITCH, null, Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.POISON, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 60, 0))),
                new SimpleSkill("cobra_salamander", "Hỏa Xà Salamander (Hebitsuki: Salamander)", "Bốc cháy thân rắn phóng luồng hỏa xà dài 18 block thiêu đốt và đầu độc.", 10, 28, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 11.5, 0.8, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 100, false, new PotionEffect(PotionEffectType.POISON, 70, 1))),
                new SimpleSkill("cobra_coil", "Độc Xà Lướt Đánh (Viper Lunge)", "Lao vút ngoằn ngoèo 11 block cắn độc mục tiêu trên đường đi.", 8, 22, Material.FERMENTED_SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 9.5, Particle.WITCH, Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.POISON, 80, 1))),
                new SimpleSkill("cobra_domain", "Hố Độc Hổ Mang (Cobra Pit)", "Giải phóng làn khói nọc độc 8 block trong 5 giây ăn mòn sinh lực mọi kẻ địch.", 16, 38, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.6, 0.15, Particle.WITCH, null, Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.POISON, 90, 1), new PotionEffect(PotionEffectType.SLOWNESS, 60, 2)))
        ));
    }

    private static DevilFruit createHebiAnaconda() {
        return new ExtraFruit("hebi_anaconda", "Hebi Hebi no Mi, Model: Anaconda", "Trái Rắn – Mẫu: Trăn Khổng Lồ", "Boa Sandersonia", FruitType.ZOAN_NORMAL, Material.GREEN_DYE, "Hệ Zoan Trăn Khổng Lồ: Dạng Bán Trăn sở hữu sức siết nghiền nát xương và độ bền vượt trội.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("anaconda_hybrid", "Dạng Trăn Khổng Lồ (Anaconda Form)", "Bật/tắt dạng Bán Trăn Khổng Lồ tăng mạnh lực siết và độ bền.", 2, 10, Material.LEAD,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Trăn Khổng Lồ", Sound.ENTITY_CAT_HISS, Particle.CRIT)),
                new SimpleSkill("anaconda_crush", "Mãng Xà Siết Chặt (Hebi Crush)", "Kéo hút và siết chặt kẻ địch trong bán kính 7 block gây chậm nặng và suy yếu.", 7, 22, Material.STRING,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 7.0, 70, 3.2, 0.55, Particle.DUST, Color.fromRGB(62, 142, 74), Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.SLOWNESS, 70, 4), new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("anaconda_slam", "Mãng Xà Quật Đất (Hebi Slam)", "Quật đuôi trăn khổng lồ tạo sóng đập 7 block hất tung mục tiêu.", 9, 26, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.0, 11.5, 1.15, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true)),
                new SimpleSkill("anaconda_yamata", "Bát Xà Tóc Rắn (Hebitsuki: Yamata)", "Biến mái tóc thành 8 đầu rắn cắn liên hoàn tầm 16 block.", 11, 28, Material.FERMENTED_SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 16.0, 3.0, Particle.CRIT, null, Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.SLOWNESS, 50, 2))),
                new SimpleSkill("anaconda_colossus", "Cự Trăn Nghiền Nát (Colossal Coil)", "Hóa Cự Trăn Khổng Lồ 12 giây (scale 1.45x + Strength II + Resistance II) tung đòn quật 8.5 block!", 17, 40, Material.SLIME_BALL,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_hebi_anaconda", 12000L, "CỰ TRĂN KHỔNG LỒ", Particle.CRIT, Color.fromRGB(56, 152, 76), Sound.ENTITY_RAVAGER_ROAR, 8.5, 13.5, new PotionEffect(PotionEffectType.STRENGTH, 240, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 240, 2, true, false)); })
        ));
    }

    private static DevilFruit createSaraAxolotl() {
        return new ExtraFruit("sara_axolotl", "Sara Sara no Mi, Model: Axolotl", "Trái Kỳ Nhông – Mẫu: Axolotl", "Smiley (đã chết)", FruitType.ZOAN_NORMAL, Material.PINK_DYE, "Kỳ Nhông Độc Smiley: Miễn nhiễm độc tố, tái sinh cực nhanh ở dạng Axolotl và phát tán chất độc Shinokuni.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.ITEM_SLIME, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("axolotl_hybrid", "Dạng Kỳ Nhông Axolotl", "Bật/tắt dạng Kỳ Nhông tái sinh sinh lực liên tục.", 2, 10, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Kỳ Nhông Axolotl", Sound.ENTITY_SLIME_SQUISH, Particle.ITEM_SLIME)),
                new SimpleSkill("axolotl_slime", "Phóng Khối Nhầy Độc (Slime Shot)", "Bắn 6 khối chất nhầy độc Smiley nổ khi chạm mục tiêu.", 6, 20, Material.SLIME_BALL,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 18.0, 3.3, Particle.ITEM_SLIME, null, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.POISON, 80, 1))),
                new SimpleSkill("axolotl_regen", "Tái Sinh Kỳ Nhông (Axolotl Regen)", "Kích hoạt khả năng tái tạo kỳ nhông hồi phục tức thì máu và giải độc bản thân.", 12, 26, Material.GHAST_TEAR,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 120, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 10.0, 6.0); }),
                new SimpleSkill("axolotl_ignite", "Nhầy Độc Bùng Nổ (Toxic Ignition)", "Kích nổ khối nhầy khí độc xung quanh gây sát thương lửa và độc trong 7.5 block.", 13, 32, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 12.5, 0.9, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 80, false, new PotionEffect(PotionEffectType.POISON, 80, 1))),
                new SimpleSkill("axolotl_shinokuni", "Làn Khói Tử Thần (Shinokuni Cloud)", "Tạo lãnh địa khói độc hóa thạch 8.5 block trong 5 giây làm tê liệt mọi sinh vật.", 17, 42, Material.PURPLE_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 3.8, 0.1, Particle.WITCH, null, Sound.ENTITY_WITHER_AMBIENT, new PotionEffect(PotionEffectType.POISON, 100, 1), new PotionEffect(PotionEffectType.SLOWNESS, 80, 4)))
        ));
    }

    private static DevilFruit createMushiKabuto() {
        return new ExtraFruit("mushi_kabuto", "Mushi Mushi no Mi, Model: Kabutomushi", "Trái Côn Trùng – Mẫu: Bọ Cánh Cứng", "Kabu", FruitType.ZOAN_NORMAL, Material.EMERALD, "Hệ Zoan Bọ Cánh Cứng: Miễn nhiễm sát thương rơi, lớp vỏ kitin siêu cứng và khả năng bay + húc sừng.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("kabuto_hybrid", "Dạng Bọ Cánh Cứng (Kabuto Form)", "Bật/tắt lớp giáp kitin Bọ Cánh Cứng tăng phòng thủ và sức mạnh.", 2, 10, Material.EMERALD,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Bọ Cánh Cứng", Sound.ITEM_SHIELD_BLOCK, Particle.CRIT)),
                new SimpleSkill("kabuto_uppercut", "Sừng Bọ Hất Tung (Beetle Uppercut)", "Lao thẳng 10 block dùng sừng chữ Y hất văng kẻ địch lên trời.", 6, 20, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 10.0, false, 10.5, Particle.CRIT, Sound.ENTITY_IRON_GOLEM_ATTACK)),
                new SimpleSkill("kabuto_shell", "Vỏ Giáp Bọ Cánh Cứng (Chitin Guard)", "Đóng cánh vỏ giáp kitin 5 giây chống chịu cực cao và phản sát thương va chạm.", 12, 28, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.0, 5.5, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("kabuto_flight", "Cánh Bọ Bay Lượn (Beetle Wings)", "Dang cánh bọ cánh cứng bay tự do trên không trong 9 giây.", 12, 26, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 9000L, "CÁNH BỌ CÁNH CỨNG", Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.RESISTANCE, 180, 1))),
                new SimpleSkill("kabuto_cannon", "Đại Pháo Sừng Vàng (Beetle Slam)", "Lao từ trên cao đập sừng tạo sóng xung kích 7.5 block nghiền nát mục tiêu.", 15, 36, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 13.0, 1.25, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true))
        ));
    }

    private static DevilFruit createMushiSuzumebachi() {
        return new ExtraFruit("mushi_suzumebachi", "Mushi Mushi no Mi, Model: Suzumebachi", "Trái Côn Trùng – Mẫu: Ong Bắp Cày", "Bian", FruitType.ZOAN_NORMAL, Material.HONEYCOMB, "Hệ Zoan Ong Bắp Cày: Miễn nhiễm sát thương rơi, bay tốc độ cao và chích ngòi độc chí mạng.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("hornet_hybrid", "Dạng Ong Bắp Cày (Hornet Form)", "Bật/tắt dạng Ong Bắp Cày tăng tốc độ di chuyển và phản xạ trên không.", 2, 10, Material.HONEYCOMB,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Ong Bắp Cày", Sound.ENTITY_PHANTOM_FLAP, Particle.CRIT)),
                new SimpleSkill("hornet_sting", "Ngòi Độc Xuyên Tim (Hornet Sting)", "Lao vút 12 block chích ngòi độc siêu tốc gây trúng độc mạnh.", 6, 20, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 10.0, Particle.CRIT, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.POISON, 80, 1))),
                new SimpleSkill("hornet_needles", "Mưa Kim Ong Độc (Stinger Barrage)", "Bắn liên hoàn 8 mũi kim độc tầm 20 block từ trên không.", 8, 24, Material.SPECTRAL_ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 20.0, 3.1, Particle.DUST, Color.fromRGB(242, 198, 48), Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.POISON, 65, 1))),
                new SimpleSkill("hornet_flight", "Vũ Điệu Ong Chiến (Hornet Flight)", "Vỗ cánh siêu tốc bay lượn tự do trên không trong 10 giây kèm Speed III.", 12, 26, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 10000L, "ONG BẮP CÀY BAY LƯỢN", Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.SPEED, 200, 2))),
                new SimpleSkill("hornet_swarm", "Bão Đàn Ong Bắp Cày (Pink Bee Squad)", "Triệu hồi xoáy đàn ong bắp cày vây đánh 8 block trong 5 giây gây độc và suy yếu.", 16, 38, Material.YELLOW_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.5, 0.2, Particle.DUST, Color.fromRGB(245, 192, 42), Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.POISON, 80, 1), new PotionEffect(PotionEffectType.WEAKNESS, 60, 1)))
        ));
    }

    private static DevilFruit createKameKame() {
        return new ExtraFruit("kame_kame", "Kame Kame no Mi", "Trái Rùa", "Pekoms", FruitType.ZOAN_NORMAL, Material.EMERALD, "Hệ Zoan Rùa Kim Cương: Chiếc mai cứng ngang kim cương mang lại phòng thủ siêu cấp (Resistance III) và phản đòn.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 2, true, false));
            p.getWorld().spawnParticle(Particle.ENCHANTED_HIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("kame_hybrid", "Dạng Mai Rùa Kim Cương", "Bật/tắt dạng Rùa kích hoạt mai cứng ngang kim cương (Resistance III).", 2, 10, Material.EMERALD,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Mai Rùa Kim Cương", Sound.ITEM_SHIELD_BLOCK, Particle.ENCHANTED_HIT)),
                new SimpleSkill("kame_fortress", "Thu Mình Mai Kim Cương (Diamond Shell)", "Thu toàn thân vào mai rùa 5.5 giây bất khả xâm phạm và phản sát thương cực mạnh.", 11, 26, Material.DIAMOND,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.5, 6.5, Particle.ENCHANTED_HIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 110, 3), new PotionEffect(PotionEffectType.ABSORPTION, 110, 1))),
                new SimpleSkill("kame_spin", "Mai Rùa Xoay Đập (Shell Spin)", "Thu mình xoay tròn lao vút 12 block húc văng mọi kẻ địch cản đường.", 7, 22, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 10.5, Particle.SWEEP_ATTACK, Sound.ENTITY_IRON_GOLEM_ATTACK)),
                new SimpleSkill("kame_punch", "Thiết Quyền Sư Tử (Pekoms Punch)", "Đấm bộc phát kết hợp sức nặng mai rùa tạo sóng xung kích 14 block.", 8, 24, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 14.0, 2.0, 11.5, 1.35, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("kame_quake", "Giáng Mai Trấn Địa (Turtle Slam)", "Nhảy lên đập mai rùa kim cương xuống đất tạo sóng chấn động 8 block.", 15, 36, Material.EMERALD,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 100, 2)); return SkillEffects.areaWave(plugin, p, prof, 8.0, 13.0, 1.25, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true); })
        ));
    }

    private static DevilFruit createInuTanuki() {
        return new ExtraFruit("inu_tanuki", "Inu Inu no Mi, Model: Tanuki", "Trái Chó – Mẫu: Lửng Chó", "Bunbuku (ấm trà)", FruitType.ZOAN_NORMAL, Material.BRICK, "Ấm Trà Lửng Chó Bunbuku: Kết hợp tốc độ linh hoạt, hơi nước sôi bỏng từ ấm trà và ảo thuật đánh lạc hướng.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("tanuki_hybrid", "Dạng Lửng Chó Ấm Trà (Bunbuku)", "Bật/tắt dạng Lửng Chó tăng tốc độ né tránh và hồi phục nhẹ.", 2, 10, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Lửng Chó", Sound.ENTITY_WOLF_GROWL, Particle.CLOUD)),
                new SimpleSkill("tanuki_steam", "Phun Hơi Nước Sôi (Kettle Steam)", "Phun luồng hơi nước sôi từ vòi ấm trà dài 16 block gây bỏng và mù mắt.", 6, 20, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 16.0, 1.8, 9.5, 0.7, Particle.CLOUD, null, Sound.ENTITY_BLAZE_SHOOT, 50, false, new PotionEffect(PotionEffectType.BLINDNESS, 45, 0))),
                new SimpleSkill("tanuki_leaf_trick", "Ảo Thuật Lá Phong (Tanuki Illusion)", "Tạo màn khói đánh lạc hướng tàng hình 4 giây và dịch chuyển 11 block.", 10, 24, Material.LIME_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 80, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 80, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 11.0, true, 7.5, Particle.CLOUD, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("tanuki_belly_drum", "Trống Bụng Lửng Chó (Belly Drum)", "Vỗ bụng tạo sóng chấn âm 7 block hất văng kẻ địch và hồi máu cho bản thân.", 12, 28, Material.MUSIC_DISC_13,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 80, 1)); return SkillEffects.areaWave(plugin, p, prof, 7.0, 10.0, 1.0, Particle.CLOUD, null, Sound.BLOCK_NOTE_BLOCK_BASEDRUM, 0, false); }),
                new SimpleSkill("tanuki_boil", "Ấm Trà Sôi Sục (Boiling Teapot)", "Phun trào làn hơi nước sôi bao phủ 8 block trong 4.5 giây thiêu đốt và làm chậm.", 16, 36, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 90, 3.4, 0.1, Particle.CLOUD, null, Sound.ENTITY_BLAZE_SHOOT, new PotionEffect(PotionEffectType.SLOWNESS, 60, 2), new PotionEffect(PotionEffectType.WEAKNESS, 60, 1)))
        ));
    }

    private static DevilFruit createTamaTama() {
        return new ExtraFruit("tama_tama", "Tama Tama no Mi (Đặc biệt)", "Trái Trứng", "Baron Tamago", FruitType.ZOAN_NORMAL, Material.EGG, "Vòng Lặp Tiến Hóa Đặc Biệt: Trứng (Tamago) → Gà Con (Hiyoko) → Gà Trống (Niwatori) hồi phục máu và bùng nổ sức mạnh!", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.FIREWORK, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("tama_hybrid", "Dạng Nam Tước Trứng (Tamago)", "Bật/tắt dạng Chiến Đấu Nam Tước Trứng tăng tốc độ và độ dẻo dai.", 2, 10, Material.EGG,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Dạng Nam Tước Trứng", Sound.ENTITY_PLAYER_LEVELUP, Particle.FIREWORK)),
                new SimpleSkill("tama_leg_bene", "Cước Pháp Leg Bénédict (Leg Bénédict)", "Tung cú đá xoay kiếm pháp quý tộc tạo đường trảm dài 16 block.", 6, 20, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 16.0, 70.0, 10.5, 0.85, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("tama_hiyoko", "Tiến Hóa: Tử Tước Gà Con (Viscount Hiyoko)", "Vỡ vỏ trứng tiến hóa thành Tử Tước Gà Con: hồi máu tức thì, tăng Speed III và tung 6 nhát song kiếm!", 12, 28, Material.YELLOW_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 140, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 80, 1)); return SkillEffects.fireBarrage(plugin, p, prof, 6, 2, 16.0, 3.6, Particle.FIREWORK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP); }),
                new SimpleSkill("tama_yolk_shield", "Vỏ Trứng Bảo Hộ (Eggshell Guard)", "Bao bọc trong lớp vỏ trứng đàn hồi 4.5 giây giảm sát thương và bật ngược kẻ địch.", 12, 26, Material.QUARTZ,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 5.0, Particle.CLOUD, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 90, 2), new PotionEffect(PotionEffectType.ABSORPTION, 90, 1))),
                new SimpleSkill("tama_niwatori", "Tiến Hóa Tối Thượng: Bá Tước Gà Trống (Count Niwatori)", "Lột xác thành Bá Tước Gà Trống 14 giây (scale 1.32x + Speed IV + Strength II + Regeneration II) và tung sóng nổ 8 block!", 19, 42, Material.GOLD_INGOT,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "tama_niwatori", 14000L, "BÁ TƯỚC GÀ TRỐNG NIWATORI", Particle.FIREWORK, Color.fromRGB(248, 202, 54), Sound.UI_TOAST_CHALLENGE_COMPLETE, 8.0, 14.0, new PotionEffect(PotionEffectType.SPEED, 280, 3, true, false), new PotionEffect(PotionEffectType.STRENGTH, 280, 1, true, false), new PotionEffect(PotionEffectType.REGENERATION, 120, 1, true, false)); })
        ));
    }

    private static DevilFruit createRyuAllosaurus() {
        return new ExtraFruit("ryu_allosaurus", "Ryu Ryu no Mi, Model: Allosaurus", "Trái Khủng Long – Mẫu: Allosaurus", "X Drake", FruitType.ZOAN_ANCIENT, Material.BONE, "Zoan Cổ Đại Allosaurus: Sức bền khủng long tiền sử (Resistance II), lực cắn xé giáp và sức mạnh vượt trội.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("allo_hybrid", "Dạng Khủng Long Allosaurus", "Bật/tắt dạng Allosaurus tăng mạnh giáp cổ đại và sức cắn.", 2, 12, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Khủng Long Allosaurus", Sound.ENTITY_RAVAGER_ROAR, Particle.CRIT)),
                new SimpleSkill("allo_bite", "Cú Ngoạm Tê Giáp (Allosaurus Bite)", "Lao vọt 11 block tung cú cắn hàm khủng long gây sát thương cực lớn và làm yếu.", 6, 22, Material.IRON_AXE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 11.0, false, 11.5, Particle.CRIT, Sound.ENTITY_RAVAGER_ROAR, new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                new SimpleSkill("allo_xcaliber", "X-Caliber Chém Xuyên", "Vung chùy và rìu chữ X tạo lưỡi trảm năng lượng sắc bén dài 18 block.", 9, 26, Material.NETHERITE_AXE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 75.0, 12.0, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("allo_tail", "Đuôi Khủng Long Quét Sạch (Tail Smash)", "Quật đuôi khủng long tạo sóng xung kích 7.5 block hất tung toàn bộ kẻ địch.", 12, 30, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 12.0, 1.25, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true)),
                new SimpleSkill("allo_predator", "Bạo Chúa Tiền Sử (Ancient Predator)", "Hóa Allosaurus toàn dạng 14 giây (scale 1.52x + Strength II + Resistance II) gầm vang chấn động 8.5 block!", 19, 42, Material.ORANGE_DYE,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_ryu_allosaurus", 14000L, "KHỦNG LONG ALLOSAURUS", Particle.CRIT, Color.fromRGB(96, 148, 76), Sound.ENTITY_ENDER_DRAGON_GROWL, 8.5, 14.5, new PotionEffect(PotionEffectType.STRENGTH, 280, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 2, true, false), new PotionEffect(PotionEffectType.SPEED, 280, 1, true, false)); })
        ));
    }

    private static DevilFruit createRyuSpinosaurus() {
        return new ExtraFruit("ryu_spinosaurus", "Ryu Ryu no Mi, Model: Spinosaurus", "Trái Khủng Long – Mẫu: Spinosaurus", "Page One", FruitType.ZOAN_ANCIENT, Material.PRISMARINE_SHARD, "Zoan Cổ Đại Spinosaurus: Tốc độ săn mồi nhanh, vây lưng sắc và lực quất đuôi phá hủy công trình.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("spino_hybrid", "Dạng Spinosaurus Cổ Đại", "Bật/tắt dạng Spinosaurus tăng tốc độ, sức mạnh và giáp cổ đại.", 2, 12, Material.PRISMARINE_SHARD,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Khủng Long Spinosaurus", Sound.ENTITY_RAVAGER_ROAR, Particle.CRIT)),
                new SimpleSkill("spino_claw", "Móng Vuốt Xé Gió (Spino Rend)", "Vung cặp móng vuốt cổ đại tạo trảm gió 17 block xé toạc phòng tuyến.", 6, 20, Material.IRON_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 17.0, 70.0, 11.0, 0.85, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("spino_pounce", "Đột Kích Săn Mồi (Spino Rush)", "Lao vút 12 block vồ cắn cực nhanh khiến mục tiêu choáng chậm.", 8, 24, Material.CYAN_DYE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 11.0, Particle.CRIT, Sound.ENTITY_RAVAGER_ROAR, new PotionEffect(PotionEffectType.SLOWNESS, 55, 2))),
                new SimpleSkill("spino_tail", "Quật Đuôi Đổ Tòa Nhà (Spino Tail Whip)", "Quất mạnh chiếc đuôi dài khổng lồ tạo sóng chấn động 8 block hất văng kẻ địch.", 12, 30, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 12.5, 1.35, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true)),
                new SimpleSkill("spino_frenzy", "Cuồng Nộ Spinosaurus (Spino Rampage)", "Hóa Spinosaurus toàn dạng 14 giây (scale 1.50x + Speed II + Strength II + Resistance II)!", 18, 42, Material.PRISMARINE_CRYSTALS,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_ryu_spinosaurus", 14000L, "SPINOSAURUS CỔ ĐẠI", Particle.CRIT, Color.fromRGB(56, 168, 152), Sound.ENTITY_ENDER_DRAGON_GROWL, 8.5, 14.0, new PotionEffect(PotionEffectType.SPEED, 280, 1, true, false), new PotionEffect(PotionEffectType.STRENGTH, 280, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 2, true, false)); })
        ));
    }

    private static DevilFruit createRyuBrachiosaurus() {
        return new ExtraFruit("ryu_brachiosaurus", "Ryu Ryu no Mi, Model: Brachiosaurus", "Trái Khủng Long – Mẫu: Khủng Long Cổ Dài", "Queen", FruitType.ZOAN_ANCIENT, Material.GOLD_INGOT, "Zoan Cổ Đại Brachiosaurus (Queen): Cơ thể khổng lồ siêu bền, bắn tia laser và phóng cổ rắn Brachiojaurus!", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.SMOKE, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("brachio_hybrid", "Dạng Brachiosaurus Cổ Đại", "Bật/tắt dạng Khủng Long Cổ Dài tăng cực đại giáp và sức chịu đòn.", 2, 12, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Brachiosaurus Cổ Đại", Sound.ENTITY_RAVAGER_ROAR, Particle.SMOKE)),
                new SimpleSkill("brachio_laser", "Đại Bác Tia Laser (Black Coffee Laser)", "Bắn chùm tia laser siêu nhiệt xuyên thẳng 24 block phát nổ rực lửa.", 7, 24, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24.0, 1.7, 11.5, 0.9, Particle.END_ROD, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 80, false)),
                new SimpleSkill("brachio_bomber", "Thả Bom Khổng Lồ (Brachio Bomber)", "Nhảy vọt giáng thân hình hàng chục tấn xuống đất tạo địa chấn hủy diệt 8.5 block.", 12, 32, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 13.5, 1.4, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 60, 3))),
                new SimpleSkill("brachio_snake", "Phóng Cổ Rắn Siết Chặt (Brachiojaurus)", "Phóng tách phần cổ và đuôi như mãng xà hút siết toàn bộ kẻ địch trong 8 block!", 14, 34, Material.LEAD,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 90, 3.6, 0.55, Particle.DUST, Color.fromRGB(212, 162, 62), Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.SLOWNESS, 75, 4), new PotionEffect(PotionEffectType.WEAKNESS, 75, 1))),
                new SimpleSkill("brachio_barrage", "Loạt Tên Lửa Mầm Bệnh (Brachio Launcher)", "Bắn liên hoàn 6 tên lửa kết hợp khí độc oanh tạc mục tiêu trong tầm 22 block.", 16, 40, Material.GUNPOWDER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 22.0, 3.9, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, new PotionEffect(PotionEffectType.POISON, 70, 1)))
        ));
    }

    private static DevilFruit createRyuPachy() {
        return new ExtraFruit("ryu_pachy", "Ryu Ryu no Mi, Model: Pachycephalosaurus", "Trái Khủng Long – Mẫu: Đầu Dày", "Ulti", FruitType.ZOAN_ANCIENT, Material.MAGENTA_DYE, "Zoan Cổ Đại Đầu Dày (Ulti): Hộp sọ cứng ngang thép, chuyên tung những cú Thiết Đầu Công uy lực bậc nhất.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("pachy_hybrid", "Dạng Khủng Long Đầu Dày", "Bật/tắt dạng Pachycephalosaurus tăng giáp đầu cứng và tốc độ húc.", 2, 12, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Khủng Long Đầu Dày", Sound.ENTITY_RAVAGER_ROAR, Particle.CRIT)),
                new SimpleSkill("pachy_ulti_mortar", "Thiết Đầu Công Hủy Diệt (Ulti-Mortar)", "Lao vút 12 block tung cú thiết đầu công mạnh như đại bác gây choáng nặng.", 7, 24, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 12.5, Particle.EXPLOSION, Sound.ENTITY_WARDEN_SONIC_BOOM, new PotionEffect(PotionEffectType.SLOWNESS, 60, 3), new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                new SimpleSkill("pachy_meteor", "Thiên Thạch Đầu Dày (Ulti-Meteor)", "Bật cao giáng cú húc đầu từ trên không tạo hố nổ chấn động 7.5 block.", 11, 30, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 13.0, 1.35, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true)),
                new SimpleSkill("pachy_skull_guard", "Sọ Thép Bất Hoại (Dome Skull Guard)", "Dùng hộp sọ cổ đại đỡ đòn trong 4.5 giây và phản xung kích đánh bật đối thủ.", 12, 26, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 5.5, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 90, 2))),
                new SimpleSkill("pachy_gun", "Súng Đầu Cổ Đại (Ulti-Gun)", "Giải phóng sóng xung kích thiết đầu công xuyên thẳng 20 block đập nát phòng tuyến.", 15, 36, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.2, 14.0, 1.5, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false))
        ));
    }

    private static DevilFruit createNekoSabertiger() {
        return new ExtraFruit("neko_sabertiger", "Neko Neko no Mi, Model: Saber Tiger", "Trái Mèo – Mẫu: Hổ Răng Kiếm", "Who's-Who", FruitType.ZOAN_ANCIENT, Material.ORANGE_DYE, "Zoan Cổ Đại Hổ Răng Kiếm: Kết hợp tốc độ sát thủ, sức bền cổ đại và Lục Thức Nanh Súng.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CRIT, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("saber_hybrid", "Dạng Hổ Răng Kiếm (Saber Tiger)", "Bật/tắt dạng Bán Hổ Răng Kiếm tăng cực mạnh tốc độ và sát thương cận chiến.", 2, 12, Material.ORANGE_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Hổ Răng Kiếm", Sound.ENTITY_CAT_HISS, Particle.CRIT)),
                new SimpleSkill("saber_gagan", "Nanh Súng Xuyên Thấu (Gagan)", "Cắn chập hàm phóng sóng xung kích nanh hổ xuyên thẳng 18 block.", 6, 22, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.9, 11.5, 1.0, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false)),
                new SimpleSkill("saber_shigan", "Chỉ Súng Liên Hoàn (Shigan Madara)", "Bắn liên hoàn 8 luồng Chỉ Súng tốc độ siêu thanh xuyên 18 block.", 9, 26, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 18.0, 3.4, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("saber_rankyaku", "Lam Cước Hổ Trảm (Haja Rankyaku)", "Vung lưỡi đao gió sắc lẹm quét vòng cung 18 block chém xuyên kẻ địch.", 9, 26, Material.DIAMOND_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 75.0, 12.0, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("saber_hunt", "Sát Thủ Cổ Đại (Ancient Hunt)", "Hóa Hổ Răng Kiếm toàn lực 14 giây (scale 1.38x + Speed IV + Strength II) lao vồ cào 8 block!", 18, 42, Material.NETHERITE_SWORD,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_neko_sabertiger", 14000L, "HỔ RĂNG KIẾM CỔ ĐẠI", Particle.CRIT, Color.fromRGB(232, 138, 46), Sound.ENTITY_RAVAGER_ROAR, 8.0, 14.0, new PotionEffect(PotionEffectType.SPEED, 280, 3, true, false), new PotionEffect(PotionEffectType.STRENGTH, 280, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 1, true, false)); })
        ));
    }

    private static DevilFruit createKumoRosamygale() {
        return new ExtraFruit("kumo_rosamygale", "Kumo Kumo no Mi, Model: Rosamygale Grauvogeli", "Trái Nhện – Mẫu: Nhện Cổ Đại", "Black Maria", FruitType.ZOAN_ANCIENT, Material.STRING, "Zoan Cổ Đại Nhện Rosamygale: Miễn nhiễm độc tố, giăng tơ nhện bẫy cháy và tung nọc độc tê liệt.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.WITCH, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("kumo_hybrid", "Dạng Nhện Cổ Đại (Rosamygale)", "Bật/tắt dạng Nhện Cổ Đại khổng lồ tăng giáp và sức chiến đấu.", 2, 12, Material.SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Nhện Cổ Đại Rosamygale", Sound.ENTITY_CAT_HISS, Particle.WITCH)),
                new SimpleSkill("kumo_web_trap", "Mạng Nhện Tơ Dính (Maria Net)", "Giăng lãnh địa mạng nhện 8 block trong 5 giây trói chặt và đầu độc mọi kẻ địch.", 11, 28, Material.STRING,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.2, 0.45, Particle.DUST, Color.fromRGB(228, 224, 238), Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.SLOWNESS, 80, 4), new PotionEffect(PotionEffectType.POISON, 70, 1))),
                new SimpleSkill("kumo_ocho", "Độc Châm Hỏa Nhện (Oshizumaria)", "Phóng luồng nọc độc kết hợp hỏa tơ xuyên 18 block thiêu đốt và trúng độc.", 7, 22, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.8, 11.0, 0.7, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 80, false, new PotionEffect(PotionEffectType.POISON, 80, 1))),
                new SimpleSkill("kumo_knuckle", "Liên Đấm Hỏa Quyền (Oiran Knuckle)", "Tung 6 cú đấm vũ khí rực lửa liên hoàn vào kẻ địch bị trói.", 9, 26, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 2, 14.0, 3.7, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT)),
                new SimpleSkill("kumo_wanyudo", "Hỏa Xa Mạng Nhện (Wanyudo Inferno)", "Đốt cháy toàn bộ mạng nhện tạo vòng lửa bùng nổ 8.5 block thiêu rụi kẻ địch!", 16, 40, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 14.0, 1.0, Particle.FLAME, null, Sound.ENTITY_GENERIC_EXPLODE, 120, true, new PotionEffect(PotionEffectType.POISON, 90, 1)))
        ));
    }

    private static DevilFruit createRyuTriceratops() {
        return new ExtraFruit("ryu_triceratops", "Ryu Ryu no Mi, Model: Triceratops", "Trái Khủng Long – Mẫu: Ba Sừng", "Sasaki", FruitType.ZOAN_ANCIENT, Material.LIME_DYE, "Zoan Cổ Đại Ba Sừng (Sasaki): Giáp diềm cổ siêu dày, xoay diềm như cánh quạt Heliceratops để bay và húc xuyên!", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("tricera_hybrid", "Dạng Khủng Long Ba Sừng", "Bật/tắt dạng Triceratops kích hoạt giáp phòng thủ cổ đại siêu cứng.", 2, 12, Material.LIME_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Khủng Long Ba Sừng", Sound.ENTITY_RAVAGER_ROAR, Particle.CLOUD)),
                new SimpleSkill("tricera_heli", "Cánh Quạt Cổ Đại (Heliceratops)", "Xoay tròn diềm cổ như cánh quạt trực thăng bay tự do trên không trong 9 giây!", 12, 26, Material.WIND_CHARGE,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 9000L, "HELICERATOPS BAY LƯỢN", Particle.CLOUD, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.RESISTANCE, 180, 1))),
                new SimpleSkill("tricera_tamakera", "Đạn Ba Sừng Xuyên Phá (Tamakeratops)", "Lao vút 13 block với tốc độ cánh quạt húc xuyên mọi vật cản bằng 3 chiếc sừng.", 7, 24, Material.BONE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 12.5, Particle.EXPLOSION, Sound.ENTITY_RAVAGER_ROAR, new PotionEffect(PotionEffectType.SLOWNESS, 55, 2))),
                new SimpleSkill("tricera_shield", "Khiên Diềm Cổ Bất Khả Xâm Phạm (Frill Guard)", "Dựng khiên diềm cổ cứng như sắt trong 5 giây phản sát thương mọi đòn cận chiến.", 12, 28, Material.EMERALD,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 6.0, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 3))),
                new SimpleSkill("tricera_magnum", "Magnum Ba Sừng (Magnumceratops)", "Phóng luồng xung kích xoắn ốc từ cú húc tối thượng xuyên thẳng 20 block!", 16, 40, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 20.0, 3.2, 14.5, 0.8, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 0))
        ));
    }

    private static DevilFruit createInuKyubi() {
        return new ExtraFruit("inu_kyubi", "Inu Inu no Mi, Model: Kyubi no Kitsune", "Trái Chó – Mẫu: Cửu Vĩ Hồ", "Catarina Devon", FruitType.ZOAN_MYTHICAL, Material.AMETHYST_SHARD, "Zoan Thần Thoại Cửu Vĩ Hồ: Biến hình cáo chín đuôi ảo ảnh, tàng hình cải trang và tung hồ hỏa ma mị.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.SOUL_FIRE_FLAME, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("kyubi_hybrid", "Dạng Cửu Vĩ Hồ (Kyubi Form)", "Bật/tắt dạng Cửu Vĩ Hồ Thần Thoại tăng tốc độ, sức mạnh và ảo ảnh.", 2, 12, Material.ORANGE_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Cửu Vĩ Hồ Thần Thoại", Sound.ENTITY_WOLF_GROWL, Particle.SOUL_FIRE_FLAME)),
                new SimpleSkill("kyubi_fox_fire", "Hồ Hỏa Cửu Vĩ (Foxfire Barrage)", "Phóng 9 quả cầu lửa ma xanh tím từ 9 chiếc đuôi thiêu đốt mục tiêu tầm 22 block.", 7, 24, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 9, 2, 22.0, 3.2, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_BLAZE_SHOOT, new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                new SimpleSkill("kyubi_mimic", "Ảo Ảnh Cải Trang (Nine-Tails Mirage)", "Hóa sương ảo ảnh tàng hình 6 giây (Invisibility + Speed III) dịch chuyển ám sát 14 block!", 11, 26, Material.ENDER_PEARL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 120, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, true, 10.5, Particle.PORTAL, Sound.ENTITY_ENDERMAN_TELEPORT, new PotionEffect(PotionEffectType.BLINDNESS, 60, 0)); }),
                new SimpleSkill("kyubi_tail_slash", "Cửu Vĩ Đoạt Mệnh (Crescent Hunter)", "Vung lưỡi đao ảo ảnh hình trăng khuyết chém xuyên 20 block gây mù và suy yếu.", 10, 28, Material.NETHERITE_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 20.0, 80.0, 12.5, 0.9, Particle.SOUL_FIRE_FLAME, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.DARKNESS, 60, 0))),
                new SimpleSkill("kyubi_domain", "Huyễn Cảnh Cửu Vĩ (Kitsune Phantasm)", "Biến hình Cửu Vĩ Hồ 9 Đuôi 14 giây (vòng đuôi 3D + tàng hình chớp nhoáng + bùng nổ hồ hỏa 9 block)!", 20, 46, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_inu_kyubi", 14000L, "CỬU VĨ HỒ THẦN THOẠI", Particle.SOUL_FIRE_FLAME, Color.fromRGB(242, 132, 54), Sound.ENTITY_EVOKER_CAST_SPELL, 9.0, 15.0, new PotionEffect(PotionEffectType.SPEED, 280, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 280, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 1, true, false)); })
        ));
    }

    private static DevilFruit createHebiOrochi() {
        return new ExtraFruit("hebi_orochi", "Hebi Hebi no Mi, Model: Yamata no Orochi", "Trái Rắn – Mẫu: Bát Kỳ Đại Xà", "Kurozumi Orochi (đã chết)", FruitType.ZOAN_MYTHICAL, Material.EMERALD, "Zoan Thần Thoại Bát Kỳ Đại Xà: Tám cái đầu mang lại sinh mệnh ngoan cường, hồi phục liên tục và 8 đợt cắn xé.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 30, 1, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.DRAGON_BREATH, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("orochi_hybrid", "Dạng Bát Kỳ Đại Xà (Yamata Form)", "Bật/tắt dạng Bát Kỳ Đại Xà tăng mạnh giáp, sức mạnh và tái sinh.", 2, 12, Material.EMERALD,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Bát Kỳ Đại Xà", Sound.ENTITY_ENDER_DRAGON_GROWL, Particle.DRAGON_BREATH)),
                new SimpleSkill("orochi_eight_fangs", "Bát Đầu Liên Cắn (Eight-Head Strike)", "Tám đầu rắn cùng lúc lao tới cắn xé liên hoàn 8 đợt trong tầm 20 block.", 7, 24, Material.SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 20.0, 3.5, Particle.DRAGON_BREATH, null, Sound.ENTITY_CAT_HISS, new PotionEffect(PotionEffectType.POISON, 70, 1))),
                new SimpleSkill("orochi_breath", "Hơi Thở Tám Đầu (Orochi Breath)", "Phun luồng hơi thở hỏa độc rồng rắn xuyên 22 block thiêu cháy mọi thứ.", 9, 28, Material.DRAGON_BREATH,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 2.0, 12.5, 0.9, Particle.FLAME, null, Sound.ENTITY_ENDER_DRAGON_GROWL, 100, false, new PotionEffect(PotionEffectType.WITHER, 60, 0))),
                new SimpleSkill("orochi_rebirth", "Bát Mạng Bất Tử (Eight-Lives Regeneration)", "Kích hoạt sinh mệnh 8 đầu: hồi ngay lượng máu lớn, tạo giáp Absorption và đẩy lùi kẻ địch.", 15, 34, Material.TOTEM_OF_UNDYING,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 160, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 120, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 12.0, 8.0); }),
                new SimpleSkill("orochi_cataclysm", "Bát Kỳ Cuồng Nộ (Yamata Cataclysm)", "Hóa Bát Kỳ Đại Xà khổng lồ 14 giây (scale 1.60x + 8 đầu rắn 3D + sóng hủy diệt 9 block)!", 21, 48, Material.GREEN_DYE,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_hebi_orochi", 14000L, "BÁT KỲ ĐẠI XÀ YAMATA", Particle.DRAGON_BREATH, Color.fromRGB(62, 168, 102), Sound.ENTITY_ENDER_DRAGON_GROWL, 9.0, 15.0, new PotionEffect(PotionEffectType.STRENGTH, 280, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 2, true, false), new PotionEffect(PotionEffectType.REGENERATION, 140, 1, true, false)); })
        ));
    }

    private static DevilFruit createHitoOnyudo() {
        return new ExtraFruit("hito_onyudo", "Hito Hito no Mi, Model: Onyudo", "Trái Người – Mẫu: Yêu Tăng", "Onimaru", FruitType.ZOAN_MYTHICAL, Material.NETHERITE_AXE, "Zoan Thần Thoại Yêu Tăng Onyudo: Hóa thân đại tăng khổng lồ bảo vệ Ringo với sức mạnh trường đao siêu phàm.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 30, 1, true, false));
            p.getWorld().spawnParticle(Particle.SOUL_FIRE_FLAME, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("onyudo_hybrid", "Dạng Đại Yêu Tăng (Onyudo)", "Bật/tắt dạng Đại Yêu Tăng khổng lồ tăng Strength III và giáp chiến đấu.", 2, 12, Material.RED_DYE,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Đại Yêu Tăng Onyudo", Sound.ENTITY_WARDEN_ROAR, Particle.SOUL_FIRE_FLAME)),
                new SimpleSkill("onyudo_naginata", "Trường Đao Hộ Cầu (Oihagi Naginata)", "Vung trường đao khổng lồ quét vòng cung 18 block chém bay kẻ xâm nhập.", 6, 22, Material.NETHERITE_AXE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 85.0, 12.0, 1.1, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("onyudo_ward", "Phật Châu Hộ Thân (Prayer Bead Guard)", "Xoay chuỗi tràng hạt khổng lồ tạo kết giới phản đòn trong 5 giây.", 12, 28, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 6.5, Particle.SOUL_FIRE_FLAME, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2))),
                new SimpleSkill("onyudo_stomp", "Yêu Tăng Trấn Địa (Monk Quake)", "Giáng chùy trường đao xuống cầu băng tạo sóng chấn động 8 block hất tung mục tiêu.", 13, 34, Material.IRON_SHOVEL,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 13.5, 1.3, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, true)),
                new SimpleSkill("onyudo_colossus", "Thần Hộ Mộ Ringo (Giant Onyudo)", "Phóng đại thành Đại Yêu Tăng 14 giây (scale 1.62x + hào quang đỏ vàng 3D + Strength III)!", 20, 46, Material.GOLD_INGOT,
                        (plugin, p, prof) -> { prof.setZoanHybridActive(true); return SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "zoan_hito_onyudo", 14000L, "ĐẠI YÊU TĂNG ONYUDO", Particle.SOUL_FIRE_FLAME, Color.fromRGB(224, 68, 52), Sound.ENTITY_WARDEN_ROAR, 9.0, 15.0, new PotionEffect(PotionEffectType.STRENGTH, 280, 2, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 2, true, false)); })
        ));
    }

    private static DevilFruit createUmaPegasus() {
        return new ExtraFruit("uma_pegasus", "Uma Uma no Mi, Model: Pegasus", "Trái Ngựa – Mẫu: Thiên Mã", "Stronger", FruitType.ZOAN_MYTHICAL, Material.FEATHER, "Zoan Thần Thoại Thiên Mã Pegasus: Miễn nhiễm sát thương rơi, đôi cánh thiên thần bay lượn thần tốc và sóng quang thánh.", null, p -> {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 30, 2, true, false));
            p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 30, 0, true, false));
            p.getWorld().spawnParticle(Particle.END_ROD, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
                new SimpleSkill("pegasus_hybrid", "Dạng Thiên Mã Pegasus", "Bật/tắt dạng Thiên Mã tăng tốc độ thần tốc và bật nhảy cực cao.", 2, 12, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "Thiên Mã Pegasus", Sound.ENTITY_PHANTOM_FLAP, Particle.END_ROD)),
                new SimpleSkill("pegasus_flight", "Cánh Thiên Mã Bay Lượn (Heavenly Wings)", "Dang đôi cánh trắng thần thoại bay tự do trên bầu trời trong 12 giây!", 11, 26, Material.PHANTOM_MEMBRANE,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 12000L, "CÁNH THIÊN MÃ PEGASUS", Particle.END_ROD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, new PotionEffect(PotionEffectType.SPEED, 240, 2))),
                new SimpleSkill("pegasus_dive", "Thiên Mã Không Kích (Starlight Dive)", "Lao vút 14 block với tốc độ thiên mã húc văng và làm choáng kẻ địch.", 7, 22, Material.SPECTRAL_ARROW,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 12.0, Particle.END_ROD, Sound.ENTITY_PHANTOM_FLAP)),
                new SimpleSkill("pegasus_gale", "Cánh Gió Thần Thoại (Pegasus Tempest)", "Vỗ cánh tạo lốc xoáy ánh sáng cuốn bay kẻ địch dọc 20 block.", 10, 28, Material.WIND_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireSpiralVortex(plugin, p, prof, 20.0, 3.2, 12.5, 1.0, Particle.END_ROD, null, Sound.ENTITY_ENDER_DRAGON_FLAP, 0)),
                new SimpleSkill("pegasus_meteor", "Mưa Sao Băng Thiên Mã (Pegasus Comet)", "Triệu hồi 6 cột ánh sáng giáng xuống oanh tạc toàn bộ khu vực ngắm!", 17, 42, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 5.5, 8.5, Particle.END_ROD, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, true, 0))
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
