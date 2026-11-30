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
 * 3 Extra Logia Devil Fruits (Numa, Mori, Susu — 15 canon skills).
 */
public final class ExtraLogiaFruits {

    private ExtraLogiaFruits() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
                createNumaNuma(),
                createMoriMori(),
                createSusuSusu()
        );
    }

    private static DevilFruit createNumaNuma() {
        return new ExtraFruit("numa_numa", "Numa Numa no Mi", "Trái Đầm Lầy", "Caribou", FruitType.LOGIA, Material.BROWN_DYE, "Miễn nhiễm vật lý Logia + Bùn lầy không đáy cất giữ vũ khí & nhấn chìm kẻ địch vào vũng lầy làm chậm nặng.", Particle.SQUID_INK, null, List.of(
                new SimpleSkill("numa_mudshot", "Bùn Bắn Liên Hoàn (Numa Shot)", "Bắn 6 khối bùn đặc sệt xuyên 18 block làm chậm và mù tạm kẻ địch.", 6, 20, Material.CLAY_BALL,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 6, 3, 18.0, 3.4, Particle.DUST, Color.fromRGB(92, 68, 42), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 55, 2))),
                new SimpleSkill("numa_gatling", "Kho Vũ Khí Đầm Lầy (Numa Gatling)", "Rút khẩu súng máy giấu trong cơ thể bùn xả 10 loạt đạn áp đảo tầm xa 22 block.", 8, 24, Material.IRON_NUGGET,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 10, 2, 22.0, 2.5, Particle.SMOKE, null, Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.WEAKNESS, 50, 0))),
                new SimpleSkill("numa_sink", "Lặn Bùn Đầm Lầy (Swamp Dive)", "Hóa bùn lầy chui xuyên mặt đất lao vút 12 block trồi lên gây bất ngờ.", 9, 22, Material.BROWN_DYE,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 60, 1)); return SkillEffects.dashOrBlink(plugin, p, prof, 12.0, false, 9.0, Particle.SQUID_INK, Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 60, 2)); }),
                new SimpleSkill("numa_mire", "Vũng Lầy Không Đáy (Bottomless Swamp)", "Tạo lãnh địa đầm lầy 8 block trong 5 giây hút chặt và làm ngạt mọi kẻ địch bước vào.", 14, 34, Material.COAL,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 8.0, 100, 3.4, 0.42, Particle.DUST, Color.fromRGB(72, 52, 32), Sound.ENTITY_SLIME_SQUISH, new PotionEffect(PotionEffectType.SLOWNESS, 75, 4), new PotionEffect(PotionEffectType.BLINDNESS, 45, 0))),
                new SimpleSkill("numa_abyss", "Đầm Lầy Nuốt Chửng (Numa Abyss)", "Bùng nổ cột bùn lầy khổng lồ cuốn phăng và nhấn chìm toàn bộ kẻ địch trong bán kính 8.5 block.", 17, 42, Material.CHARCOAL,
                        (plugin, p, prof) -> SkillEffects.areaWave(plugin, p, prof, 8.5, 14.0, 0.6, Particle.SQUID_INK, null, Sound.ENTITY_GENERIC_EXPLODE, 0, true, new PotionEffect(PotionEffectType.SLOWNESS, 90, 4), new PotionEffect(PotionEffectType.WEAKNESS, 90, 1)))
        ));
    }

    private static DevilFruit createMoriMori() {
        return new ExtraFruit("mori_mori", "Mori Mori no Mi", "Trái Rừng Rậm", "Aramaki (Ryokugyu)", FruitType.LOGIA, Material.GREEN_DYE, "Miễn nhiễm vật lý Logia + Tái tạo từ thực vật + Đâm rễ hút cạn sinh lực đối thủ để hồi máu cho bản thân.", Particle.TOTEM_OF_UNDYING, null, List.of(
                new SimpleSkill("mori_roots", "Rễ Cây Xuyên Thấu (Root Pierce)", "Phóng chuỗi rễ cây khổng lồ xuyên 20 block trói chặt và hút sinh lực mục tiêu.", 6, 20, Material.STICK,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 50, 1)); return SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.8, 10.0, 0.4, Particle.DUST, Color.fromRGB(52, 168, 68), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, false, new PotionEffect(PotionEffectType.SLOWNESS, 65, 3), new PotionEffect(PotionEffectType.WEAKNESS, 65, 1)); }),
                new SimpleSkill("mori_thorns", "Mưa Gai Rừng Rậm (Thorn Barrage)", "Bắn liên hoàn 7 đợt gai mộc sắc nhọn từ cánh tay cây xuyên 20 block.", 8, 24, Material.ARROW,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 7, 2, 20.0, 3.4, Particle.DUST, Color.fromRGB(88, 196, 62), Sound.ENTITY_ARROW_HIT_PLAYER, new PotionEffect(PotionEffectType.POISON, 60, 0))),
                new SimpleSkill("mori_flower_flight", "Hoa Chóng Chóng Bay Lượn (Flora Flight)", "Nở bông hoa khổng lồ sau lưng xoay như trực thăng bay tự do trên không trong 10 giây.", 12, 26, Material.LIME_DYE,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 10000L, "HOA BAY RỪNG RẬM", Particle.TOTEM_OF_UNDYING, Color.fromRGB(120, 235, 92), Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.REGENERATION, 120, 0))),
                new SimpleSkill("mori_drain", "Rễ Hút Sinh Lực (Nutrient Drain)", "Đâm rễ hút kiệt sinh khí kẻ địch xung quanh, vừa gây sát thương nặng vừa hồi phục máu lớn.", 14, 34, Material.EMERALD,
                        (plugin, p, prof) -> { p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1)); return SkillEffects.castPainBubble(plugin, p, prof, 9.0, 11.5); }),
                new SimpleSkill("mori_kinniku", "Cấm Lâm Sâm Thần (Kinniku Mori Mori)", "Biến hình thành Người Rừng Khổng Lồ trong 14 giây (scale 1.50x + giáp mộc + sóng rừng 9 block)!", 20, 46, Material.GREEN_DYE,
                        (plugin, p, prof) -> SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "mori_forest_god", 14000L, "CẤM LÂM SÂM THẦN", Particle.TOTEM_OF_UNDYING, Color.fromRGB(48, 172, 68), Sound.ENTITY_RAVAGER_ROAR, 9.0, 14.5, new PotionEffect(PotionEffectType.STRENGTH, 280, 1, true, false), new PotionEffect(PotionEffectType.RESISTANCE, 280, 2, true, false), new PotionEffect(PotionEffectType.REGENERATION, 280, 1, true, false)))
        ));
    }

    private static DevilFruit createSusuSusu() {
        return new ExtraFruit("susu_susu", "Susu Susu no Mi", "Trái Bồ Hóng", "Karasu", FruitType.LOGIA, Material.CHARCOAL, "Miễn nhiễm vật lý Logia + Phân thân thành đàn quạ muội than bay lượn do thám và áp đảo tầm xa.", Particle.LARGE_SMOKE, null, List.of(
                new SimpleSkill("susu_crow_shot", "Quạ Bồ Hóng Xuyên Kích (Karasu Renga)", "Phóng luồng quạ đen bồ hóng lao thẳng 20 block làm mù và hất lùi kẻ địch.", 6, 20, Material.COAL,
                        (plugin, p, prof) -> SkillEffects.fireBeam(plugin, p, prof, 20.0, 1.7, 9.5, 0.7, Particle.LARGE_SMOKE, null, Sound.ENTITY_PHANTOM_FLAP, 0, false, new PotionEffect(PotionEffectType.BLINDNESS, 45, 0))),
                new SimpleSkill("susu_murder", "Đàn Quạ Muội Than (Murder of Crows)", "Giải phóng 8 đợt quạ bồ hóng rỉa liên tục kẻ địch trong tầm 22 block.", 8, 24, Material.FEATHER,
                        (plugin, p, prof) -> SkillEffects.fireBarrage(plugin, p, prof, 8, 2, 22.0, 3.1, Particle.SQUID_INK, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.DARKNESS, 55, 0))),
                new SimpleSkill("susu_flight", "Hóa Đàn Quạ Bay (Soot Flight)", "Tan biến thành đàn quạ đen bay vút tự do trên bầu trời trong 10 giây.", 12, 26, Material.BLACK_DYE,
                        (plugin, p, prof) -> SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, 10000L, "ĐÀN QUẠ BỒ HÓNG", Particle.LARGE_SMOKE, null, Sound.ENTITY_PHANTOM_FLAP, new PotionEffect(PotionEffectType.SPEED, 180, 1))),
                new SimpleSkill("susu_slash", "Cánh Quạ Trảm Phong (Crow Slash)", "Vung làn sóng cánh quạ đen hình trăng khuyết quét sạch mục tiêu trong 18 block.", 10, 28, Material.FLINT,
                        (plugin, p, prof) -> SkillEffects.fireSlashArc(plugin, p, prof, 18.0, 75.0, 11.5, 0.85, Particle.SQUID_INK, null, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0, new PotionEffect(PotionEffectType.BLINDNESS, 40, 0))),
                new SimpleSkill("susu_obelisk", "Lãnh Địa Bồ Hóng (Obelisk of Crows)", "Bao phủ chiến trường 9 block trong bão muội than 5 giây gây mù và sát thương liên tục.", 16, 40, Material.CHARCOAL,
                        (plugin, p, prof) -> SkillEffects.castDomainDome(plugin, p, prof, 9.0, 100, 3.8, 0.25, Particle.LARGE_SMOKE, null, Sound.ENTITY_WITHER_AMBIENT, new PotionEffect(PotionEffectType.DARKNESS, 80, 0), new PotionEffect(PotionEffectType.SLOWNESS, 60, 2)))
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
