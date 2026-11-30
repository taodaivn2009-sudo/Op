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
 * 19 Extra Paramecia Devil Fruits (Kuri -> Riki — 95 canon skills).
 */
public final class ExtraParameciaFruitsB {

    private ExtraParameciaFruitsB() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createKuriKuri(),
                createMakiMaki(),
                createManeMane(),
                createMatoMato(),
                createMemoMemo(),
                createMiraMira(),
                createMuchiMuchi(),
                createNagiNagi(),
                createNetsuNetsu(),
                createNomiNomi(),
                createNoriNori(),
                createNoroNoro(),
                createNuiNui(),
                createOriOri(),
                createOshiOshi(),
                createPamuPamu(),
                createPeroPero(),
                createPokePoke(),
                createRikiRiki()
        );
    }

    private static DevilFruit createKuriKuri() {
        return new ExtraFruit("kuri_kuri", "Kuri Kuri no Mi", "Trái Kem Tươi", "Charlotte Opera", FruitType.PARAMECIA, Material.SUGAR, "Hệ Paramecia Kem Tươi Ngọt Rát (Charlotte Opera): Phóng sóng kem tươi vừa dính chặt vừa gây bỏng rát da!", null, null, List.of(
                new SimpleSkill("kuri_monster", "Quái Vật Kem Tươi (Cream Monster)", "Phóng luồng kem tươi nóng rát dài 18 block làm bỏng da và làm chậm mục tiêu.", 6, 20, Material.SUGAR,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 1.9, 10.5, 0.65, Particle.DUST, Color.fromRGB(255, 244, 214), Sound.ENTITY_SLIME_SQUISH, 60, false, new PotionEffect(PotionEffectType.SLOWNESS, 65, 2))),
                new SimpleSkill("kuri_whip", "Liên Hoàn Kem Nóng (Sweet Burn Barrage)", "Bắn 6 đợt cầu kem ngọt cháy rát tầm 20 block gây bỏng và suy yếu.", 8, 24, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 20.0, 3.4, Particle.DUST, Color.fromRGB(255, 238, 198), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 50, 2), new PotionEffect(PotionEffectType.WEAKNESS, 50, 0))),
                new SimpleSkill("kuri_coat", "Áo Giáp Kem Tươi (Cream Barrier)", "Phủ lớp kem dày 4.5 giây chống chịu đòn đánh và làm bỏng kẻ tấn công cận chiến.", 12, 26, Material.SNOWBALL,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 5.5, Particle.CLOUD, null, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.RESISTANCE, 90, 2))),
                new SimpleSkill("kuri_surge", "Sóng Kem Ngọt Lịm (Cream Surge)", "Giải phóng làn sóng kem tươi 8 block cuốn văng và thiêu rát kẻ địch xung quanh.", 13, 32, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 12.0, 1.0, Particle.DUST, Color.fromRGB(255, 242, 206), Sound.ENTITY_SLIME_SQUISH, 80, false, new PotionEffect(PotionEffectType.SLOWNESS, 70, 3))),
                new SimpleSkill("kuri_swamp", "Đầm Kem Bỏng Rát (Boiling Cream Trap)", "Trải biển kem tươi 8.5 block trong 5 giây nhấn chìm và đốt rát mọi kẻ địch!", 16, 38, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 3.6, 0.3, Particle.DUST, Color.fromRGB(255, 236, 192), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 80, 4), new PotionEffect(PotionEffectType.WITHER, 60, 0)))
        ));
    }

    private static DevilFruit createMakiMaki() {
        return new ExtraFruit("maki_maki", "Maki Maki no Mi", "Trái Cuộn Giấy", "Raizo", FruitType.PARAMECIA, Material.PAPER, "Hệ Paramecia Cuộn Giấy Nhẫn Thuật (Raizo): Cuộn hấp thụ mọi đòn nguyên tố (lửa/nước/sấm) rồi phóng ngược trả đũa!", null, null, List.of(
                new SimpleSkill("maki_absorb", "Quyển Trục Hấp Thụ (Ninpo: Maki Maki no Jutsu)", "Trải cuộn giấy nhẫn thuật 5 giây hấp thụ sát thương và phản ngược năng lượng cực mạnh!", 11, 26, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 7.0, Particle.ENCHANT, null, Sound.ITEM_BOOK_PAGE_TURN, new PotionEffect(PotionEffectType.RESISTANCE, 100, 3), new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 140, 0))),
                new SimpleSkill("maki_bolo_return", "Hoàn Trả Nhiệt Tức (Scroll Counter: Bolo Breath)", "Phóng ngược luồng lửa nhiệt tức đã thu vào cuộn giấy xuyên thẳng 22 block thiêu rụi kẻ địch!", 9, 28, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 2.0, 12.5, 1.0, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 100, false)),
                new SimpleSkill("maki_shuriken", "Hoa Sen Phi Tiêu (Hana Shuriken)", "Triệu hồi 8 loạt phi tiêu từ cuộn giấy phóng liên hoàn tầm 20 block!", 7, 22, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 20.0, 3.1, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("maki_bunshin", "Ảnh Phân Thân Nhẫn Giả (Bunshin Dash)", "Để lại ảnh phân thân rồi lao chớp nhoáng 13 block xuyên đội hình địch.", 8, 22, Material.BOOK,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 90, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, true, 10.0, Particle.CLOUD, Sound.ENTITY_ENDERMAN_TELEPORT); }),
                new SimpleSkill("maki_zou_flood", "Cuộn Giấy Đại Hồng Thủy (Zou Flood Release)", "Mở cuộn giấy phóng ra biển nước khổng lồ tích trữ từ đảo Zou quét sạch 9 block!", 17, 42, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.0, 14.5, 1.4, Particle.SPLASH, null, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 75, 3)))
        ));
    }

    private static DevilFruit createManeMane() {
        return new ExtraFruit("mane_mane", "Mane Mane no Mi", "Trái Bắt Chước", "Kurozumi Higurashi → Bentham (Mr. 2)", FruitType.PARAMECIA, Material.NAME_TAG, "Hệ Paramecia Bắt Chước (Bon Clay): Sao chép cải trang đánh lừa đối thủ & tung tuyệt kỹ Okama Kenpo trứ danh!", null, null, List.of(
                new SimpleSkill("mane_swan_kick", "Thiên Nga Xoay Cước (Swan Arabesque)", "Tung cú đá xoay Okama Kenpo tạo sóng cước dài 17 block đẩy văng đối thủ!", 6, 20, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 17.0, 75.0, 10.5, 1.0, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0)),
                new SimpleSkill("mane_montage", "Ảo Ảnh Gương Mặt (Mane Mane Montage)", "Đổi diện mạo liên tục đánh lạc hướng: tàng hình 4 giây và dịch chuyển vòng sau lưng 13 block!", 9, 22, Material.NAME_TAG,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 80, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 90, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 13.0, true, 9.5, Particle.CLOUD, Sound.ENTITY_ENDERMAN_TELEPORT, new PotionEffect(PotionEffectType.BLINDNESS, 45, 0)); }),
                new SimpleSkill("mane_barrage", "Liên Hoàn Cước Pháp (Okama Flurry)", "Tung 7 cú đá liên hoàn tốc độ siêu thanh tầm 16 block!", 8, 24, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 16.0, 3.3, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("mane_copy_swap", "Đánh Tráo Thân Phận (Identity Switch)", "Hoán đổi tức thì vị trí với mục tiêu trong 20 block gây rối loạn hoàn toàn!", 11, 24, Material.ENDER_PEARL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 80, 1)); return SkillEffects.shamblesSwap(plugin, p, prof, 20.0); }),
                new SimpleSkill("mane_bombardier", "Đại Thiên Nga Cước (Bombardier Arabesque)", "Dồn toàn lực tung tuyệt kỹ Okama Kenpo tối thượng tạo sóng xung kích 8.5 block!", 16, 38, Material.WHITE_DYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 14.0, 1.4, Particle.FIREWORK, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, true))
        ));
    }

    private static DevilFruit createMatoMato() {
        return new ExtraFruit("mato_mato", "Mato Mato no Mi", "Trái Mục Tiêu", "Vander Decken IX", FruitType.PARAMECIA, Material.ENDER_EYE, "Hệ Paramecia Khóa Mục Tiêu: Đánh dấu mục tiêu (Glowing), phóng hàng loạt rìu & chiến hạm Noah truy đuổi không bao giờ trượt!", null, null, List.of(
                new SimpleSkill("mato_mark", "Dấu Ấn Truy Đuổi (Target Lock)", "Phóng tia đánh dấu mục tiêu tầm 24 block làm lộ diện (Glowing) và giảm phòng ngự!", 6, 18, Material.ENDER_EYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24.0, 2.0, 9.5, 0.5, Particle.CRIT, null, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0, false, new PotionEffect(PotionEffectType.GLOWING, 240, 0), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("mato_axes", "Mưa Rìu Truy Đuổi (Homing Axes)", "Ném 8 chiếc rìu tự động bám đuổi mục tiêu tầm xa 24 block!", 8, 24, Material.IRON_AXE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 24.0, 3.3, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("mato_daggers", "Loạt Dao Găm Truy Mệnh (Dagger Volley)", "Phóng 6 đợt phi tiêu truy đuổi từ trên cao giáng thẳng xuống mục tiêu đã khóa!", 11, 28, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 4.5, 7.8, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, false, 0)),
                new SimpleSkill("mato_coral", "Ném Tảng San Hô (Coral Launch)", "Ném tảng đá san hô khổng lồ lao thẳng 24 block đập tan đối thủ!", 10, 26, Material.PRISMARINE_SHARD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24.0, 2.1, 12.0, 1.35, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("mato_noah", "Ném Chiến Hạm Khổng Lồ (Noah Drop)", "Khóa mục tiêu rồi thả 2 khối tàu cổ Noah khổng lồ rơi từ trên trời nghiền nát chiến trường!", 18, 44, Material.NETHERITE_AXE,
                        (plugin, p, prof) -> SkillEffects.summonMeteor(plugin, p, prof, 2, 15.0, 7.0, Particle.EXPLOSION))
        ));
    }

    private static DevilFruit createMemoMemo() {
        return new ExtraFruit("memo_memo", "Memo Memo no Mi", "Trái Ký Ức", "Charlotte Pudding", FruitType.PARAMECIA, Material.PAPER, "Hệ Paramecia Ký Ức (Pudding): Kéo thước phim ký ức cắt bỏ trí nhớ gây mù lòa, choáng váng và viết lại ký ức!", null, null, List.of(
                new SimpleSkill("memo_flashback", "Ánh Chớp Ký Ức (Flashback)", "Bùng sáng thước phim ký ức 7.5 block khiến mọi kẻ địch mù lòa, đứng hình và suy yếu!", 8, 22, Material.GLOWSTONE_DUST,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 7.5, 9.5, 0.4, Particle.FIREWORK, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.BLINDNESS, 80, 0), new PotionEffect(PotionEffectType.SLOWNESS, 75, 4))),
                new SimpleSkill("memo_snip", "Cắt Cuộn Phim Ký Ức (Memory Cut)", "Dùng kéo cắt cuộn phim ký ức đối thủ dọc 18 block gây sát thương tinh thần nặng!", 6, 20, Material.SHEARS,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 70.0, 10.5, 0.6, Particle.ENCHANT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WEAKNESS, 75, 2))),
                new SimpleSkill("memo_edit", "Chỉnh Sửa Ký Ức (Memory Rewrite)", "Phóng luồng thước phim xuyên 20 block xóa ký ức chiến đấu khiến kẻ địch hỗn loạn.", 9, 26, Material.PAPER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.9, 11.0, 0.4, Particle.ENCHANT, null, Sound.ENTITY_EVOKER_CAST_SPELL, 0, false, new PotionEffect(PotionEffectType.DARKNESS, 70, 0), new PotionEffect(PotionEffectType.WEAKNESS, 80, 2), new PotionEffect(PotionEffectType.SLOWNESS, 70, 3))),
                new SimpleSkill("memo_film_shield", "Màn Phim Bảo Vệ (Film Veil)", "Quấn cuộn phim ký ức xung quanh 4.5 giây làm kẻ địch quên mất đòn tấn công và phản sát thương.", 12, 26, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 90, 4.0, 5.5, Particle.ENCHANT, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, new PotionEffect(PotionEffectType.RESISTANCE, 90, 2))),
                new SimpleSkill("memo_erase", "Xóa Trắng Toàn Bộ Ký Ức (Total Amnesia)", "Mở trường thước phim 8.5 block trong 5 giây làm tê liệt và đánh sập tinh thần toàn bộ kẻ địch!", 17, 40, Material.ENDER_EYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 3.6, 0.2, Particle.ENCHANT, null, Sound.ENTITY_ELDER_GUARDIAN_CURSE, new PotionEffect(PotionEffectType.BLINDNESS, 80, 0), new PotionEffect(PotionEffectType.SLOWNESS, 85, 4), new PotionEffect(PotionEffectType.WEAKNESS, 85, 2)))
        ));
    }

    private static DevilFruit createMiraMira() {
        return new ExtraFruit("mira_mira", "Mira Mira no Mi", "Trái Gương", "Charlotte Brûlée", FruitType.PARAMECIA, Material.PRISMARINE_CRYSTALS, "Hệ Paramecia Thế Giới Gương: Phản chiếu đòn đánh bằng gương, dịch chuyển xuyên gương & kéo kẻ địch vào Mirro-World!", null, null, List.of(
                new SimpleSkill("mira_reflection", "Gương Phản Chiếu (Mirror Reflection)", "Dựng tấm gương ma thuật 5.5 giây phản ngược sát thương cực mạnh về phía kẻ địch!", 11, 26, Material.PRISMARINE_CRYSTALS,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.5, 7.5, Particle.END_ROD, null, Sound.BLOCK_GLASS_BREAK, new PotionEffect(PotionEffectType.RESISTANCE, 110, 3))),
                new SimpleSkill("mira_beam", "Tia Phản Xạ Gương (Mirror Ray)", "Phóng tia sáng phản chiếu sắc bén xuyên thẳng 22 block gây sát thương mạnh.", 6, 20, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 1.8, 11.0, 0.8, Particle.END_ROD, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false)),
                new SimpleSkill("mira_warp", "Dịch Chuyển Xuyên Gương (Mirror Blink)", "Chui xuyên tấm gương không gian dịch chuyển tức thời 15 block gây bất ngờ!", 8, 22, Material.ENDER_PEARL,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 15.0, true, 9.5, Particle.END_ROD, Sound.ENTITY_ENDERMAN_TELEPORT)),
                new SimpleSkill("mira_shards", "Mưa Mảnh Gương Vỡ (Shattered Mirror)", "Đập vỡ hàng chục gương tạo 7 loạt mảnh gương sắc lao đi tầm 20 block.", 9, 24, Material.PRISMARINE_SHARD,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 20.0, 3.3, Particle.CRIT, null, Sound.BLOCK_GLASS_BREAK)),
                new SimpleSkill("mira_world", "Thế Giới Gương (Mirro-World)", "Kéo kẻ địch vào lãnh địa Thế Giới Gương 9 block trong 5 giây phản sát thương liên tục!", 17, 42, Material.HEART_OF_THE_SEA,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 100, 3.8, 0.35, Particle.END_ROD, null, Sound.BLOCK_GLASS_BREAK, new PotionEffect(PotionEffectType.SLOWNESS, 75, 3), new PotionEffect(PotionEffectType.BLINDNESS, 45, 0)))
        ));
    }

    private static DevilFruit createMuchiMuchi() {
        return new ExtraFruit("muchi_muchi", "Muchi Muchi no Mi", "Trái Roi", "Kujaku", FruitType.PARAMECIA, Material.LEAD, "Hệ Paramecia Roi Thuần Hóa (SWORD Kujaku): Quất roi điều khiển nhà cửa & mặt đất nghiền ép và trói gục đối thủ!", null, null, List.of(
                new SimpleSkill("muchi_crack", "Quất Roi Thuần Hóa (Taming Crack)", "Vung roi quất làn sóng năng lượng hình cánh cung 18 block làm yếu và khuất phục kẻ địch.", 6, 20, Material.LEAD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 75.0, 10.5, 0.9, Particle.SWEEP_ATTACK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1))),
                new SimpleSkill("muchi_lash_barrage", "Liên Hoàn Quất Roi (Whip Flurry)", "Quất liên tiếp 7 ngọn roi siêu tốc áp đảo mục tiêu tầm 20 block!", 8, 24, Material.STRING,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 20.0, 3.3, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("muchi_command_earth", "Hiệu Lệnh Mặt Đất (Obedient Ground)", "Quất roi xuống đất ra lệnh mặt đất hất tung kẻ địch trong 8.5 block rồi đập mạnh xuống!", 12, 30, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 8.5, 12.5, 0.0)),
                new SimpleSkill("muchi_bind", "Roi Trói Kỷ Luật (Discipline Bind)", "Quất roi kéo giật và khóa chặt mục tiêu dài 19 block gây bất động nặng.", 9, 24, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 19.0, 1.9, 10.5, 0.25, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 80, 4), new PotionEffect(PotionEffectType.WEAKNESS, 70, 2))),
                new SimpleSkill("muchi_building_crush", "Tòa Nhà Nghe Lệnh (Fortress Crush)", "Quất roi ra lệnh 2 khối kiến trúc khổng lồ lao từ trên trời xuống đè bẹp đối thủ!", 17, 42, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.summonMeteor(plugin, p, prof, 2, 14.5, 6.5, Particle.EXPLOSION))
        ));
    }

    private static DevilFruit createNagiNagi() {
        return new ExtraFruit("nagi_nagi", "Nagi Nagi no Mi", "Trái Tĩnh Lặng", "Donquixote Rosinante", FruitType.PARAMECIA, Material.PHANTOM_MEMBRANE, "Hệ Paramecia Tĩnh Lặng (Corazon): Tạo kết giới cách âm Silent tuyệt đối, ẩn thân ám sát không tiếng động và triệt tiêu sóng âm!", null, null, List.of(
                new SimpleSkill("nagi_silent_step", "Bước Chân Vô Thanh (Silent Step)", "Triệt tiêu mọi tiếng động tàng hình 5 giây & dịch chuyển chớp nhoáng 14 block tấn công bất ngờ!", 8, 20, Material.PHANTOM_MEMBRANE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 100, 0)); p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, true, 10.0, Particle.WHITE_ASH, Sound.BLOCK_SNOW_BREAK); }),
                new SimpleSkill("nagi_calm_dome", "Kết Giới Cách Âm (Calm Barrier)", "Dựng vòm tĩnh lặng bảo hộ 5.5 giây chặn đòn và làm câm lặng kẻ địch áp sát.", 11, 24, Material.LIGHT_BLUE_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.5, 5.5, Particle.WHITE_ASH, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2))),
                new SimpleSkill("nagi_mute_shot", "Phát Bắn Vô Thanh (Silenced Shot)", "Bắn liên hoàn 7 viên đạn vô thanh chính xác cực cao tầm 22 block gây suy yếu.", 7, 22, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 22.0, 3.3, Particle.SMOKE, null, Sound.BLOCK_SNOW_BREAK, new PotionEffect(PotionEffectType.WEAKNESS, 60, 1))),
                new SimpleSkill("nagi_hush", "Hủy Diệt Âm Thanh (Sound Nullify)", "Phóng luồng không gian tĩnh lặng xuyên 20 block gây mù và làm đứt nhịp đối thủ.", 9, 24, Material.BLUE_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.9, 11.0, 0.7, Particle.WHITE_ASH, null, Sound.BLOCK_SNOW_BREAK, 0, false, new PotionEffect(PotionEffectType.DARKNESS, 65, 0), new PotionEffect(PotionEffectType.SLOWNESS, 65, 3))),
                new SimpleSkill("nagi_sanctuary", "Lãnh Địa Tĩnh Lặng Tuyệt Đối (Corazon Calm)", "Trải kết giới tĩnh lặng 9 block trong 5.5 giây làm câm lặng, tối mịt & suy yếu mọi kẻ địch bên trong!", 17, 40, Material.NETHER_STAR,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 80, 0)); return SkillEffects.castDomainDome(plugin, p, prof, 9.0, 110, 3.5, 0.1, Particle.WHITE_ASH, null, Sound.BLOCK_AMETHYST_BLOCK_CHIME, new PotionEffect(PotionEffectType.DARKNESS, 80, 0), new PotionEffect(PotionEffectType.WEAKNESS, 85, 2), new PotionEffect(PotionEffectType.SLOWNESS, 80, 3)); })
        ));
    }

    private static DevilFruit createNetsuNetsu() {
        return new ExtraFruit("netsu_netsu", "Netsu Netsu no Mi", "Trái Nhiệt Độ", "Charlotte Oven", FruitType.PARAMECIA, Material.MAGMA_CREAM, "Hệ Paramecia Nhiệt Độ Cực Cao (Oven): Miễn nhiễm lửa cháy, đun sôi cả vùng biển & tung đòn Netsu Denpun nóng chảy thép!", null, null, List.of(
                new SimpleSkill("netsu_gaze", "Ánh Nhìn Nhiệt Lượng (Heat Gaze)", "Chiếu luồng bức xạ siêu nhiệt từ mắt xuyên thẳng 22 block thiêu cháy mục tiêu tức thì!", 6, 20, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 1.7, 11.0, 0.65, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, 120, false)),
                new SimpleSkill("netsu_denpun", "Hỏa Đao Siêu Nhiệt (Netsu Denpun)", "Nung đỏ trường đao chém vòng cung 18 block làm tan chảy mọi lớp giáp!", 8, 24, Material.GOLDEN_SWORD,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 80.0, 12.0, 0.9, Particle.LAVA, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 100)),
                new SimpleSkill("netsu_punch", "Nhiệt Quyền Rực Đỏ (Heat Knuckle)", "Nung đỏ cánh tay tung 6 cú đấm siêu nhiệt dồn dập tầm 15 block!", 8, 24, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 2, 15.0, 3.7, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT)),
                new SimpleSkill("netsu_radiance", "Lớp Nhiệt Hộ Thân (Radiant Heat Shield)", "Tỏa nhiệt bức xạ 5 giây đốt cháy và đẩy bật mọi kẻ địch dám chạm vào!", 12, 26, Material.MAGMA_CREAM,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 6.5, Particle.FLAME, null, Sound.ENTITY_BLAZE_SHOOT, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 160, 0))),
                new SimpleSkill("netsu_kaiko", "Đun Sôi Đại Dương (Nekkai Jigoku)", "Truyền nhiệt lượng cực đại đun sôi cả khu vực 9 block trong 5 giây thiêu rụi mọi sinh vật!", 17, 42, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 100, 4.2, 0.0, Particle.LAVA, null, Sound.ENTITY_GENERIC_EXPLODE, new PotionEffect(PotionEffectType.WEAKNESS, 70, 1), new PotionEffect(PotionEffectType.SLOWNESS, 60, 2)))
        ));
    }

    private static DevilFruit createNomiNomi() {
        return new ExtraFruit("nomi_nomi", "Nomi Nomi no Mi", "Trái Trí Não", "Tiến sĩ Vegapunk", FruitType.PARAMECIA, Material.ECHO_SHARD, "Hệ Paramecia Siêu Trí Tuệ (Tiến sĩ Vegapunk): Truy xuất kho công nghệ Punk Records triển khai tia Laser, Hào quang Photon & Khiên Đảo Egghead!", null, null, List.of(
                new SimpleSkill("nomi_laser", "Tia Laser Công Nghệ Egghead (Pacifista Beam)", "Kích hoạt công nghệ laser ánh sáng xuyên thẳng 24 block phát nổ chính xác!", 6, 22, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 24.0, 1.8, 11.5, 0.9, Particle.END_ROD, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 60, false)),
                new SimpleSkill("nomi_frontier_dome", "Kết Giới Frontier Dome (Egghead Dome)", "Bật màng chắn laser Frontier Dome 5.5 giây bảo vệ tuyệt đối và giật điện kẻ chạm vào!", 12, 28, Material.LIGHT_BLUE_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.8, 7.0, Particle.ELECTRIC_SPARK, null, Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.RESISTANCE, 110, 3))),
                new SimpleSkill("nomi_antigrav", "Giày Phản Trọng Lực (DOM Shoes Flight)", "Kích hoạt động cơ phản trọng lực Egghead bay lượn tự do trên không trong 11 giây!", 12, 26, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 11000L, "ĐỘNG CƠ PHẢN TRỌNG LỰC", Particle.END_ROD, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, new PotionEffect(PotionEffectType.SPEED, 220, 2))),
                new SimpleSkill("nomi_seraphim_barrage", "Loạt Pháo Vệ Tinh (Six Satellites Volley)", "6 Vệ tinh Punk cùng lúc khai hỏa 6 loạt đạn năng lượng xuyên 24 block!", 10, 28, Material.REDSTONE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 24.0, 3.9, Particle.ELECTRIC_SPARK, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST)),
                new SimpleSkill("nomi_mother_flame", "Siêu Vũ Khí Tia Quỹ Đạo (Punk Orbital Strike)", "Tính toán tọa độ hoàn hảo gọi 6 cột tia năng lượng quỹ đạo giáng xuống hủy diệt chiến trường!", 18, 44, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 6.0, 9.0, Particle.END_ROD, null, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, true, 80))
        ));
    }

    private static DevilFruit createNoriNori() {
        return new ExtraFruit("nori_nori", "Nori Nori no Mi", "Trái Cưỡi", "Bluegrass", FruitType.PARAMECIA, Material.SADDLE, "Hệ Paramecia Điều Khiển Vật Cưỡi (Phó Đô Đốc Bluegrass): Cưỡi điều khiển Hải Thú cơ khí Pacifista oanh tạc tầm xa!", null, null, List.of(
                new SimpleSkill("nori_mount_charge", "Hải Thú Cơ Khí Xung Kích (Sea Beast Charge)", "Điều khiển Hải Thú cơ khí lao vút 14 block húc văng toàn bộ đối thủ!", 6, 20, Material.SADDLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 11.0, Particle.SPLASH, Sound.ENTITY_RAVAGER_ROAR); }),
                new SimpleSkill("nori_pacifista_beam", "Cưỡi Pacifista Khai Hỏa (Mounted Laser)", "Điều khiển Pacifista bắn tia laser hủy diệt xuyên thẳng 22 block!", 8, 24, Material.BLAZE_ROD,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 1.9, 11.5, 1.0, Particle.END_ROD, null, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 60, false)),
                new SimpleSkill("nori_salvo", "Loạt Pháo Hải Thú (Mecha Volley)", "Hải thú cơ khí xả liên hoàn 6 quả đạn pháo tầm 22 block.", 9, 26, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 22.0, 3.6, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("nori_hijack", "Cưỡng Chế Khống Chế (Override Control)", "Áp đặt quyền điều khiển làm kẻ địch trong 8 block bất động và mất phương hướng!", 12, 28, Material.LEAD,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 10.0, 0.4, Particle.ENCHANT, null, Sound.ENTITY_EVOKER_CAST_SPELL, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 85, 5), new PotionEffect(PotionEffectType.WEAKNESS, 80, 2))),
                new SimpleSkill("nori_titan_mount", "Thiết Giáp Hải Thú Khổng Lồ (Titan Sea Beast)", "Cưỡi Hải Thú cơ khí khổng lồ 14 giây (scale 1.55x + Speed II + Resistance II + Strength II) đập sóng 9 block!", 19, 44, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "nori_sea_beast", 14000L, "HẢI THÚ CƠ KHÍ KHỔNG LỒ", Particle.SPLASH, Color.fromRGB(62, 132, 224), Sound.ENTITY_ELDER_GUARDIAN_CURSE, 9.0, 14.5, new PotionEffect(PotionEffectType.SPEED, 280, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 2, true, false), new PotionEffect(PotionEffectType.STRENGTH, 280, 1, true, false)))
        ));
    }

    private static DevilFruit createNoroNoro() {
        return new ExtraFruit("noro_noro", "Noro Noro no Mi", "Trái Chậm Chạp", "Foxy", FruitType.PARAMECIA, Material.GOLD_NUGGET, "Hệ Paramecia Chậm Chạp (Foxy): Bắn chùm tia Noroma Photon làm đóng băng chuyển động mục tiêu tới 30 giây rồi dồn combo đấm bốc!", null, null, List.of(
                new SimpleSkill("noro_beam", "Tia Chậm Chạp (Noro Noro Beam)", "Bắn chùm tia Noroma Photon dài 22 block làm mục tiêu chậm cực độ (Slowness V) trong thời gian dài!", 6, 20, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 2.0, 9.0, 0.1, Particle.DUST, Color.fromRGB(248, 138, 216), Sound.BLOCK_AMETHYST_BLOCK_CHIME, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 160, 5), new PotionEffect(PotionEffectType.WEAKNESS, 100, 1))),
                new SimpleSkill("noro_megaton", "Liên Hoàn Đấm Chín Đuôi (Megaton Kyubi Rush)", "Tung liên hoàn 9 cú đấm dồn tích động năng vào mục tiêu đang bị làm chậm!", 8, 24, Material.GOLD_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 9, 2, 15.0, 3.1, Particle.CRIT, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP)),
                new SimpleSkill("noro_sword", "Kiếm Photon Chậm Chạp (Noro Noro Beam Sword)", "Ngưng tụ hạt photon thành roi kiếm chém rộng 18 block làm tê liệt mọi kẻ trúng đòn!", 9, 24, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 75.0, 11.0, 0.6, Particle.DUST, Color.fromRGB(255, 162, 228), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.SLOWNESS, 100, 4))),
                new SimpleSkill("noro_mirror_field", "Trường Photon Làm Chậm (Slow Field)", "Dựng màn hạt photon quanh thân 5 giây làm chậm mọi đòn tấn công và phản ngược!", 12, 26, Material.AMETHYST_SHARD,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 5.5, Particle.DUST, Color.fromRGB(242, 138, 212), Sound.BLOCK_AMETHYST_BLOCK_CHIME, new PotionEffect(PotionEffectType.RESISTANCE, 100, 2), new PotionEffect(PotionEffectType.SPEED, 100, 2))),
                new SimpleSkill("noro_kyubi_dome", "Phòng Gương Photon (Mirror Photon Dome)", "Phản xạ tia Noro Noro phủ kín 9 block trong 5.5 giây đóng băng thời gian toàn bộ kẻ địch!", 17, 42, Material.NETHER_STAR,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 110, 3.6, 0.0, Particle.DUST, Color.fromRGB(252, 148, 224), Sound.BLOCK_BEACON_ACTIVATE, new PotionEffect(PotionEffectType.SLOWNESS, 140, 5), new PotionEffect(PotionEffectType.WEAKNESS, 100, 2)))
        ));
    }

    private static DevilFruit createNuiNui() {
        return new ExtraFruit("nui_nui", "Nui Nui no Mi", "Trái Khâu Vá", "Leo", FruitType.PARAMECIA, Material.STRING, "Hệ Paramecia Khâu Vá (Tộc Tontatta Leo): Tốc độ siêu nhanh khâu dính kẻ địch xuống đất & buộc đối thủ đâm sầm vào nhau!", null, null, List.of(
                new SimpleSkill("nui_stitch", "Mũi Khâu Trói Chặt (Stitch Bind)", "Phóng kim chỉ xuyên 19 block khâu dính chân kẻ địch xuống mặt đất bất động hoàn toàn!", 6, 18, Material.STRING,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 19.0, 1.8, 9.5, 0.15, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 85, 5))),
                new SimpleSkill("nui_tontatta_dash", "Khâu Tốc Độ Tontatta (Needle Dash)", "Lao vút 14 block với tốc độ tí hon Tontatta khâu xuyên mọi kẻ địch trên đường đi!", 7, 22, Material.ARROW,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 3)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 10.5, Particle.SWEEP_ATTACK, Sound.ENTITY_PLAYER_ATTACK_SWEEP, new PotionEffect(PotionEffectType.SLOWNESS, 60, 3)); }),
                new SimpleSkill("nui_needles", "Mưa Kim Chỉ Khâu (Needle Volley)", "Bắn liên hoàn 8 mũi kim chỉ siêu tốc tầm 20 block gây chảy máu và chậm nặng.", 8, 24, Material.SPECTRAL_ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 20.0, 3.1, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.SLOWNESS, 50, 2))),
                new SimpleSkill("nui_patchwork", "Khâu Chắp Vá Đập Nhau (Haute Couture: Patchwork)", "Khâu dính toàn bộ kẻ địch trong 8.5 block rồi kéo mạnh cho chúng va đập dữ dội vào nhau!", 13, 32, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 90, 3.7, 0.65, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.SLOWNESS, 80, 4))),
                new SimpleSkill("nui_grand_seam", "Đại Đường Khâu Tontatta (Grand Seam)", "Khâu liền chiến trường kéo giật tung toàn bộ mục tiêu lên không rồi giáng xuống đất!", 16, 38, Material.SHEARS,
                        (plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, 9.0, 13.5, 0.0))
        ));
    }

    private static DevilFruit createOriOri() {
        return new ExtraFruit("ori_ori", "Ori Ori no Mi", "Trái Lồng Sắt", "Hina", FruitType.PARAMECIA, Material.IRON_INGOT, "Hệ Paramecia Lồng Sắt Hải Quân (Hina): Biến cơ thể thành gông cùm sắt Awase Baori khóa cứng phạm nhân tại chỗ!", null, null, List.of(
                new SimpleSkill("ori_awase", "Hợp Vũ Chức Gông Sắt (Awase Baori)", "Phóng hai thanh gông sắt kẹp xuyên 20 block khóa cứng kẻ địch không thể nhúc nhích!", 6, 20, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.0, 10.5, 0.2, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 90, 5), new PotionEffect(PotionEffectType.WEAKNESS, 80, 1))),
                new SimpleSkill("ori_shackles", "Còng Sắt Liên Hoàn (Iron Shackle Volley)", "Phóng 6 chiếc vòng gông sắt bay tới trói chặt đối thủ tầm 20 block.", 8, 24, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 20.0, 3.4, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.SLOWNESS, 60, 3))),
                new SimpleSkill("ori_cage_guard", "Lồng Sắt Hộ Thân (Cage Barrier)", "Biến cơ thể thành lưới sắt 5 giây giảm sát thương và phản sát thương sắc bén.", 12, 26, Material.GRAY_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 6.0, Particle.CRIT, null, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 100, 3))),
                new SimpleSkill("ori_bind_dash", "Lướt Gông Bắt Giữ (Black Cage Arrest)", "Lao xuyên qua 12 block tự động còng sắt khóa chặt toàn bộ kẻ địch bị lướt qua!", 9, 24, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 10.5, Particle.CRIT, Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.SLOWNESS, 85, 5))),
                new SimpleSkill("ori_prison", "Đại Lao Lồng Sắt (Grand Black Cage)", "Triệu hồi đại lồng sắt 8.5 block trong 5.5 giây giam cầm & siết chặt toàn bộ kẻ địch!", 17, 40, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 110, 3.7, 0.45, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_REPAIR, new PotionEffect(PotionEffectType.SLOWNESS, 90, 5), new PotionEffect(PotionEffectType.WEAKNESS, 80, 2)))
        ));
    }

    private static DevilFruit createOshiOshi() {
        return new ExtraFruit("oshi_oshi", "Oshi Oshi no Mi", "Trái Đẩy Đất", "Morley", FruitType.PARAMECIA, Material.CLAY_BALL, "Hệ Paramecia Nhào Nặn Đất (Morley): Đẩy nặn mặt đất như đất sét, độn thổ di chuyển ngầm và tung địa chấn khổng lồ!", null, null, List.of(
                new SimpleSkill("oshi_tunnel", "Độn Thổ Đẩy Đất (Clay Tunnel)", "Đẩy nặn mặt đất như đất sét lặn xuyên 14 block trồi lên hất tung kẻ địch!", 7, 20, Material.CLAY_BALL,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 80, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 10.5, Particle.CLOUD, Sound.BLOCK_STONE_HIT); }),
                new SimpleSkill("oshi_harpoon", "Xiên Đất Nhào Nặn (Morley Harpoon)", "Đẩy sóng đất đá sắc nhọn lao thẳng 20 block đâm xuyên hàng ngũ địch.", 6, 22, Material.IRON_SHOVEL,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.0, 11.0, 1.15, Particle.EXPLOSION, null, Sound.BLOCK_STONE_HIT, 0, false)),
                new SimpleSkill("oshi_earth_wall", "Tường Đất Dẻo (Clay Bulwark)", "Nâng bức tường đất sét khổng lồ bảo vệ trong 5 giây và đẩy bật kẻ tấn công.", 12, 26, Material.BRICK,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 100, 4.5, 6.0, Particle.CLOUD, null, Sound.BLOCK_STONE_HIT, new PotionEffect(PotionEffectType.RESISTANCE, 100, 3))),
                new SimpleSkill("oshi_pillars", "Cột Đất Trồi Lên (Earth Spires)", "Đẩy trồi 5 cột đất khổng lồ từ dưới chân đối thủ hất văng cả đội hình!", 12, 30, Material.BROWN_DYE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 5, 5.5, 8.2, Particle.EXPLOSION, null, Sound.BLOCK_STONE_HIT, false, 0, new PotionEffect(PotionEffectType.SLOWNESS, 60, 2))),
                new SimpleSkill("oshi_tectonic", "Đại Địa Chấn Nhào Nặn (Tectonic Push)", "Dồn sức người khổng lồ đẩy lật mặt đất 9 block gây động đất long trời!", 17, 42, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.0, 14.5, 1.45, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true))
        ));
    }

    private static DevilFruit createPamuPamu() {
        return new ExtraFruit("pamu_pamu", "Pamu Pamu no Mi", "Trái Phồng Nổ", "Gladius", FruitType.PARAMECIA, Material.GUNPOWDER, "Hệ Paramecia Phồng Nổ (Gladius): Miễn nhiễm vụ nổ! Làm phồng nổ mặt đất, tường đá và bắn chùm tóc gai tẩm độc!", null, null, List.of(
                new SimpleSkill("pamu_met_punc", "Mũ Nổ Xung Kích (Met Punc)", "Làm phồng mũ sắt phát nổ tạo luồng sóng xung kích xuyên 19 block!", 6, 22, Material.FIRE_CHARGE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 19.0, 2.0, 11.5, 1.25, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, 50, false)),
                new SimpleSkill("pamu_catapult", "Liên Hoàn Đạn Phồng (Catapult Punc)", "Phóng 7 loạt đạn mảnh vỡ phồng nổ liên hoàn tầm 20 block!", 8, 24, Material.GUNPOWDER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 20.0, 3.5, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE)),
                new SimpleSkill("pamu_hair_needles", "Tóc Gai Tẩm Độc (Punc Hair)", "Phồng nổ mái tóc bắn tỏa 360 độ 8 block hàng trăm mũi kim độc làm tê liệt kẻ địch!", 11, 28, Material.SPIDER_EYE,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.0, 11.5, 0.9, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER, 0, false, new PotionEffect(PotionEffectType.POISON, 80, 1), new PotionEffect(PotionEffectType.SLOWNESS, 70, 3))),
                new SimpleSkill("pamu_landmines", "Bãi Mìn Địa Chấn (Jiraigen Punc)", "Làm phồng mặt đất tạo 6 vụ nổ liên hoàn dưới chân đối thủ!", 13, 34, Material.REDSTONE,
                        (plugin, p, prof) -> SkillEffects.castOrbitalStrike(plugin, p, prof, 6, 5.5, 8.5, Particle.EXPLOSION, null, Sound.ENTITY_GENERIC_EXPLODE, false, 60)),
                new SimpleSkill("pamu_rock_fest", "Đại Nổ Phồng Cực Đại (Fashion Punc)", "Thổi phồng cơ thể cực đại phát nổ chấn động hủy diệt 9.5 block (bản thân miễn nhiễm hoàn toàn)!", 17, 42, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 9.5, 15.0, 1.5, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 80, true))
        ));
    }

    private static DevilFruit createPeroPero() {
        return new ExtraFruit("pero_pero", "Pero Pero no Mi", "Trái Kẹo", "Charlotte Perospero", FruitType.PARAMECIA, Material.SUGAR, "Hệ Paramecia Kẹo Ngọt Cứng Như Sắt (Perospero): Tạo Bức Tường Kẹo, Cung Tên Kẹo, Sóng Kẹo & Bọc Kẹo Làm Ngạt Candy Maiden!", null, null, List.of(
                new SimpleSkill("pero_arrows", "Mưa Tên Kẹo Ngọt (Candy Shower)", "Dương cung kẹo bắn liên hoàn 8 mũi tên kẹo sắc nhọn tầm 22 block!", 6, 22, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 22.0, 3.3, Particle.DUST, Color.fromRGB(248, 112, 188), Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.SLOWNESS, 55, 2))),
                new SimpleSkill("pero_wall", "Bức Tường Kẹo Siêu Cứng (Candy Wall)", "Dựng tường kẹo dày đặc trong 5.5 giây chặn đòn mạnh và làm dính đối thủ.", 11, 26, Material.PINK_DYE,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.5, 6.0, Particle.DUST, Color.fromRGB(248, 148, 206), Sound.ITEM_SHIELD_BLOCK, new PotionEffect(PotionEffectType.RESISTANCE, 110, 3))),
                new SimpleSkill("pero_wave", "Sóng Kẹo Cuốn Phăng (Candy Wave)", "Phóng làn sóng siro kẹo dài 20 block cuốn trôi và đông cứng đối thủ tại chỗ!", 9, 26, Material.MAGENTA_DYE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 2.0, 11.5, 0.9, Particle.DUST, Color.fromRGB(252, 108, 178), Sound.ENTITY_SLIME_SQUISH, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 85, 4))),
                new SimpleSkill("pero_slug", "Lướt Sên Kẹo Siêu Tốc (Candy Slug)", "Tạo con sên kẹo khổng lồ lướt vút 14 block húc bay kẻ địch!", 9, 22, Material.SUGAR,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 14.0, false, 10.5, Particle.DUST, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 60, 2))),
                new SimpleSkill("pero_maiden", "Trinh Nữ Kẹo Sắt (Candy Maiden)", "Triệu hồi chiếc quan tài kẹo gai 8.5 block trong 5 giây bọc kín & nghiền nát toàn bộ kẻ địch!", 17, 42, Material.SWEET_BERRIES,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.5, 100, 4.0, 0.45, Particle.DUST, Color.fromRGB(242, 72, 152), Sound.ENTITY_IRON_GOLEM_ATTACK, new PotionEffect(PotionEffectType.SLOWNESS, 90, 5), new PotionEffect(PotionEffectType.WEAKNESS, 80, 2)))
        ));
    }

    private static DevilFruit createPokePoke() {
        return new ExtraFruit("poke_poke", "Poke Poke no Mi", "Trái Túi", "Blamenco", FruitType.PARAMECIA, Material.LEATHER, "Hệ Paramecia Túi Không Gian (Đội Trưởng Blamenco): Rút siêu búa khổng lồ từ túi cằm giáng đòn sấm sét hủy diệt!", null, null, List.of(
                new SimpleSkill("poke_mallet", "Siêu Búa Túi Không Gian (Pocket Mallet)", "Rút cây búa khổng lồ từ túi cổ đập sóng chấn động xuyên 18 block!", 6, 22, Material.IRON_AXE,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 18.0, 2.1, 11.5, 1.4, Particle.EXPLOSION, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0, false)),
                new SimpleSkill("poke_arsenal", "Kho Vũ Khí Không Đáy (Pocket Arsenal)", "Móc liên hoàn 7 món vũ khí hạng nặng ném dồn dập tầm 20 block!", 8, 24, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 20.0, 3.4, Particle.CRIT, null, Sound.ENTITY_ARROW_HIT_PLAYER)),
                new SimpleSkill("poke_stash_heal", "Lương Thực Túi Cứu Trợ (Emergency Stash)", "Lấy thuốc & lương thực dự trữ trong túi không gian hồi phục tức thì máu & tăng sức mạnh!", 12, 24, Material.GOLDEN_APPLE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1)); p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 100, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 9.5, 7.0); }),
                new SimpleSkill("poke_hammer_sweep", "Quét Búa Râu Trắng (Division Sweep)", "Quay ngang cây búa khổng lồ quét vòng cung 17 block hất bay toàn bộ kẻ địch!", 10, 26, Material.NETHERITE_AXE,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 17.0, 85.0, 12.0, 1.2, Particle.SWEEP_ATTACK, null, Sound.ENTITY_IRON_GOLEM_ATTACK, 0)),
                new SimpleSkill("poke_grand_hammer", "Đại Búa Thiên Thạch (Colossal Pocket Hammer)", "Rút siêu búa khổng lồ gấp 10 lần thân người giáng xuống tạo địa chấn 8.5 block!", 16, 40, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 14.5, 1.5, Particle.EXPLOSION_EMITTER, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true))
        ));
    }

    private static DevilFruit createRikiRiki() {
        return new ExtraFruit("riki_riki", "Riki Riki no Mi", "Trái Sức Mạnh", "Jesus Burgess", FruitType.PARAMECIA, Material.NETHERITE_INGOT, "Hệ Paramecia Siêu Sức Mạnh (Jesus Burgess): Cơ bắp siêu phàm (Strength), nhấc bổng ném cả ngọn núi & tung Hado Elbow phá hủy!", null, null, List.of(
                new SimpleSkill("riki_hado_elbow", "Khuỷu Tay Ba Động (Hado Elbow)", "Dồn siêu sức mạnh vung khuỷu tay tạo sóng xung kích xé gió xuyên 22 block!", 6, 22, Material.BLAZE_POWDER,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 22.0, 2.2, 12.5, 1.5, Particle.SONIC_BOOM, null, Sound.ENTITY_WARDEN_SONIC_BOOM, 0, false)),
                new SimpleSkill("riki_galleon_lariat", "Thiết Cánh Tay Galleon (Galleon Lariat)", "Lao vút 13 block giáng đòn Lariat chẻ đôi cả chiến trường phía trước!", 8, 24, Material.IRON_INGOT,
                        (plugin, p, prof) -> SkillEffects.dashOrBlink(plugin, p, prof, 13.0, false, 12.5, Particle.EXPLOSION, Sound.ENTITY_IRON_GOLEM_ATTACK)),
                new SimpleSkill("riki_mountain_throw", "Nhấc Bổng Ném Ngọn Núi (Mountain Throw)", "Nhổ cả một ngọn núi đá khổng lồ ném rơi từ trên trời xuống nghiền nát mục tiêu!", 13, 36, Material.NETHER_BRICK,
                        (plugin, p, prof) -> SkillEffects.summonMeteor(plugin, p, prof, 2, 15.0, 7.0, Particle.EXPLOSION)),
                new SimpleSkill("riki_muscle_guard", "Cơ Bắp Thép Đô Vật (Champion Flex)", "Gồng cơ bắp siêu phàm 5.5 giây nhận Resistance III, Strength II và bật văng đối thủ!", 13, 28, Material.GOLD_INGOT,
                        (plugin, p, prof) -> SkillEffects.castDefenseShield(plugin, p, prof, 110, 4.5, 6.5, Particle.CRIT, null, Sound.ENTITY_IRON_GOLEM_REPAIR, new PotionEffect(PotionEffectType.RESISTANCE, 110, 2), new PotionEffect(PotionEffectType.STRENGTH, 140, 2))),
                new SimpleSkill("riki_champion_quake", "Siêu Lực Hủy Diệt (Riki Riki Overdrive)", "Gồng tối đa sức mạnh cơ bắp 14 giây (scale 1.38x + Strength IV + Resistance II) giậm sập 9 block!", 20, 46, Material.NETHERITE_INGOT,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "riki_champion", 14000L, "SIÊU LỰC CHAMPION", Particle.EXPLOSION, Color.fromRGB(212, 72, 48), Sound.ENTITY_WARDEN_ROAR, 9.0, 15.5, new PotionEffect(PotionEffectType.STRENGTH, 280, 3, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 1, true, false)))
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
