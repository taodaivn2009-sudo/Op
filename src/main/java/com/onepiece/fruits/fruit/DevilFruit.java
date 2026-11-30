package com.onepiece.fruits.fruit;

import com.onepiece.fruits.model.FruitRarity;
import com.onepiece.fruits.model.FruitType;
import com.onepiece.fruits.model.PlayerProfile;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public abstract class DevilFruit {

    private static final Set<String> LEGENDARY_IDS = Set.of(
            "gura_gura", "ope_ope", "yami_yami", "pika_pika", "magu_magu", "gomu_gomu",
            "mori_mori", "fuwa_fuwa", "jiki_jiki", "soru_soru", "uta_uta", "goru_goru",
            "gasha_gasha", "vegapunk_seiryu"
    );

    private static final Set<String> RARE_PARAMECIA_IDS = Set.of(
            "zushi_zushi", "mochi_mochi", "ito_ito", "nikyu_nikyu", "yomi_yomi",
            "kage_kage", "hana_hana", "bisu_bisu", "pero_pero", "ishi_ishi",
            "riki_riki", "toshi_toshi", "wapu_wapu", "toki_toki", "moa_moa",
            "chiyu_chiyu", "nomi_nomi", "horu_horu", "shibo_shibo", "shiro_shiro",
            "shima_shima", "deka_deka", "suke_suke", "mira_mira", "wara_wara", "bara_bara"
    );

    private final String id;
    private final String japaneseName;
    private final String vietnameseName;
    private final String canonOwner;
    private final FruitType type;
    private final Material iconMaterial;
    private final String passiveSummary;
    private final List<Skill> skills;

    protected DevilFruit(String id, String japaneseName, String vietnameseName, String canonOwner,
                         FruitType type, Material iconMaterial, String passiveSummary, List<Skill> skills) {
        this.id = id;
        this.japaneseName = japaneseName;
        this.vietnameseName = vietnameseName;
        this.canonOwner = canonOwner;
        this.type = type;
        this.iconMaterial = iconMaterial;
        this.passiveSummary = passiveSummary;
        // Giữ đúng thứ tự chiêu thức đã sắp đặt theo tiến trình canon (VD: Gomu Gear 1 -> 2 -> 3 -> 4 -> 5)
        this.skills = Collections.unmodifiableList(new ArrayList<>(skills));
    }

    /**
     * Chiêu cơ bản (Chiêu 1 & 2 mở sẵn Lv.0) có thời gian hồi ngắn (2.0s - 5.0s).
     * Chiêu đặc biệt mở khóa sau (Chiêu 3, 4, 5) giữ hồi chiêu tiêu chuẩn tương ứng sức mạnh.
     */
    public static double getTierAdjustedBaseCooldown(Skill skill, int skillIndex) {
        double raw = skill.getCooldownSeconds();
        if (skillIndex == 0) {
            return Math.min(3.5, Math.max(2.0, Math.round(raw * 0.45 * 2.0) / 2.0));
        }
        if (skillIndex == 1) {
            return Math.min(5.0, Math.max(3.5, Math.round(raw * 0.55 * 2.0) / 2.0));
        }
        return raw;
    }

    public static double getTierAdjustedStamina(Skill skill, int skillIndex) {
        double raw = skill.getStaminaCost();
        if (skillIndex == 0) {
            return Math.min(16.0, raw);
        }
        if (skillIndex == 1) {
            return Math.min(20.0, raw);
        }
        return raw;
    }

    public String getId() {
        return id;
    }

    public String getJapaneseName() {
        return japaneseName;
    }

    public String getVietnameseName() {
        return vietnameseName;
    }

    public String getCanonOwner() {
        return canonOwner;
    }

    public FruitType getType() {
        return type;
    }

    public FruitRarity getRarity() {
        if (type == FruitType.ZOAN_MYTHICAL || LEGENDARY_IDS.contains(id)) {
            return FruitRarity.LEGENDARY;
        }
        if (type == FruitType.LOGIA || type == FruitType.ZOAN_ANCIENT || RARE_PARAMECIA_IDS.contains(id)) {
            return FruitRarity.RARE;
        }
        return FruitRarity.COMMON;
    }

    public Material getIconMaterial() {
        return iconMaterial;
    }

    public String getPassiveSummary() {
        return passiveSummary;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public Skill getSkillById(String skillId) {
        for (Skill skill : skills) {
            if (skill.getId().equalsIgnoreCase(skillId)) {
                return skill;
            }
        }
        return null;
    }

    public int getSkillIndex(String skillId) {
        for (int i = 0; i < skills.size(); i++) {
            if (skills.get(i).getId().equalsIgnoreCase(skillId)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Hệ Logia miễn nhiễm sát thương vật lý nếu kẻ địch không bật Haki Vũ Trang (trừ Yami Yami dị biệt).
     */
    public boolean isLogiaIntangible() {
        return type == FruitType.LOGIA && !"yami_yami".equals(id);
    }

    public Particle getLogiaParticle() {
        return Particle.CLOUD;
    }

    public boolean takesExtraDamageAsYami() {
        return "yami_yami".equals(id);
    }

    public boolean isImmuneToPoison() {
        return "doku_doku".equals(id) || "gasu_gasu".equals(id)
                || "hebi_cobra".equals(id) || "sara_axolotl".equals(id) || "kumo_rosamygale".equals(id);
    }

    public boolean isImmuneToExplosion() {
        return "bomu_bomu".equals(id) || "pamu_pamu".equals(id);
    }

    public boolean isImmuneToLightning() {
        return "gomu_gomu".equals(id) || "goro_goro".equals(id);
    }

    public boolean isImmuneToFire() {
        return "mera_mera".equals(id) || "magu_magu".equals(id) || "tori_phoenix".equals(id)
                || "netsu_netsu".equals(id) || "vegapunk_seiryu".equals(id);
    }

    public boolean isImmuneToFall() {
        return "moku_moku".equals(id) || "ito_ito".equals(id)
                || "fuwa_fuwa".equals(id) || "guru_guru".equals(id) || "bane_bane".equals(id)
                || "kilo_kilo".equals(id) || "uma_pegasus".equals(id) || "mushi_kabuto".equals(id)
                || "mushi_suzumebachi".equals(id) || "bara_bara".equals(id) || "tori_falcon".equals(id)
                || "ryu_pteranodon".equals(id) || "tori_phoenix".equals(id);
    }

    public boolean isImmuneToSlashing() {
        return "bara_bara".equals(id);
    }

    /**
     * Gọi định kỳ mỗi 10 tick khi người dùng Zoan đang bật Dạng Bán Thú / Thú.
     */
    public void onZoanHybridTick(Player player, PlayerProfile profile) {
        // Override ở lớp con Zoan
    }
}
