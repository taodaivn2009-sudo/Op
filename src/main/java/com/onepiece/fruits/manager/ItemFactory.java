package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.model.HakiType;
import com.onepiece.fruits.race.RaceType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.Map;

public final class ItemFactory {

    private static final Map<String, Integer> DEFAULT_FRUIT_CMDS = Map.ofEntries(
            Map.entry("moku_moku", 1006),
            Map.entry("suna_suna", 1007),
            Map.entry("mera_mera", 1001),
            Map.entry("goro_goro", 1002),
            Map.entry("hie_hie", 1003),
            Map.entry("yami_yami", 1008),
            Map.entry("pika_pika", 1010),
            Map.entry("magu_magu", 1005),
            Map.entry("gasu_gasu", 1009),
            Map.entry("yuki_yuki", 1004),
            Map.entry("tori_falcon", 1012),
            Map.entry("neko_leopard", 1011),
            Map.entry("inu_wolf", 1013),
            Map.entry("ushi_giraffe", 1014),
            Map.entry("zou_mammoth", 1016),
            Map.entry("ryu_pteranodon", 1015),
            Map.entry("gomu_gomu", 1021),
            Map.entry("tori_phoenix", 1017),
            Map.entry("hito_daibutsu", 1019),
            Map.entry("uo_seiryu", 1018),
            Map.entry("inu_okuchi", 1020),
            Map.entry("bari_bari", 1028),
            Map.entry("bomu_bomu", 1030),
            Map.entry("doku_doku", 1029),
            Map.entry("gura_gura", 1023),
            Map.entry("ito_ito", 1024),
            Map.entry("mero_mero", 1031),
            Map.entry("mochi_mochi", 1026),
            Map.entry("nikyu_nikyu", 1027),
            Map.entry("ope_ope", 1022),
            Map.entry("yomi_yomi", 1032),
            Map.entry("zushi_zushi", 1025)
    );

    private static final Map<String, Integer> DEFAULT_HAKI_CMDS = Map.of(
            "armament", 3001,
            "observation", 3002,
            "conqueror", 3003
    );

    private static final Map<String, Integer> DEFAULT_SKILL_CMDS = Map.ofEntries(
            Map.entry("moku_whiteblow", 2015),
            Map.entry("moku_whitelauncher", 2088),
            Map.entry("moku_whitevine", 2129),
            Map.entry("moku_smokejet", 2130),
            Map.entry("moku_whiteout", 2016),
            Map.entry("suna_spada", 2017),
            Map.entry("suna_barjan", 2089),
            Map.entry("suna_sables", 2018),
            Map.entry("suna_desertlapis", 2131),
            Map.entry("suna_grounddeath", 2019),
            Map.entry("mera_hiken", 2001),
            Map.entry("mera_hotarubi", 2080),
            Map.entry("mera_kagero", 2081),
            Map.entry("mera_pillar", 2002),
            Map.entry("mera_entei", 2003),
            Map.entry("goro_vari", 2005),
            Map.entry("goro_sango", 2083),
            Map.entry("goro_elthor", 2004),
            Map.entry("goro_flash", 2006),
            Map.entry("goro_raigo", 2082),
            Map.entry("goro_amaru", 2125),
            Map.entry("hie_partisan", 2007),
            Map.entry("hie_iceball", 2009),
            Map.entry("hie_iceblock", 2126),
            Map.entry("hie_pheasant", 2084),
            Map.entry("hie_iceage", 2008),
            Map.entry("yami_kurouzu", 2090),
            Map.entry("yami_blackhole", 2020),
            Map.entry("yami_liberation", 2021),
            Map.entry("yami_darkvortex", 2132),
            Map.entry("yami_darkmatter", 2091),
            Map.entry("pika_sword", 2012),
            Map.entry("pika_yasakani", 2010),
            Map.entry("pika_mirror", 2011),
            Map.entry("pika_lightform", 2127),
            Map.entry("pika_laser", 2085),
            Map.entry("magu_daifunka", 2013),
            Map.entry("magu_meigo", 2086),
            Map.entry("magu_inugami", 2087),
            Map.entry("magu_ryusei", 2014),
            Map.entry("magu_volcano", 2128),
            Map.entry("gasu_gastille", 2022),
            Map.entry("gasu_bluesword", 2133),
            Map.entry("gasu_shinokuni", 2092),
            Map.entry("gasu_gasflight", 2134),
            Map.entry("gasu_karakuni", 2023),
            Map.entry("yuki_rabi", 2024),
            Map.entry("yuki_tabira", 2135),
            Map.entry("yuki_kamakura", 2025),
            Map.entry("yuki_mannen_monster", 2136),
            Map.entry("yuki_mannenyuki", 2093),
            Map.entry("falcon_hybrid", 2029),
            Map.entry("falcon_dive", 2030),
            Map.entry("falcon_talon", 2138),
            Map.entry("falcon_gale", 2095),
            Map.entry("falcon_flight", 2139),
            Map.entry("neko_hybrid", 2026),
            Map.entry("neko_pounce", 2027),
            Map.entry("neko_rankyaku", 2094),
            Map.entry("neko_rokuogan", 2028),
            Map.entry("neko_awakening", 2137),
            Map.entry("wolf_hybrid", 2031),
            Map.entry("wolf_claw", 2032),
            Map.entry("wolf_fang", 2140),
            Map.entry("wolf_howl", 2096),
            Map.entry("wolf_moonrush", 2141),
            Map.entry("giraffe_hybrid", 2033),
            Map.entry("giraffe_bigan", 2097),
            Map.entry("giraffe_rankyaku_rain", 2142),
            Map.entry("giraffe_amanedachi", 2034),
            Map.entry("giraffe_awakening", 2143),
            Map.entry("mammoth_hybrid", 2038),
            Map.entry("mammoth_stampede", 2039),
            Map.entry("mammoth_trunk", 2099),
            Map.entry("mammoth_roar", 2145),
            Map.entry("mammoth_meteor_stomp", 2146),
            Map.entry("ptera_hybrid", 2035),
            Map.entry("ptera_tempura", 2036),
            Map.entry("ptera_barizodon", 2098),
            Map.entry("ptera_skyflight", 2144),
            Map.entry("ptera_karyudon", 2037),
            Map.entry("gomu_pistol", 2051),
            Map.entry("gomu_gatling", 2052),
            Map.entry("gomu_gear2", 2053),
            Map.entry("gomu_redhawk", 2106),
            Map.entry("gomu_gear3", 2151),
            Map.entry("gomu_gear4", 2152),
            Map.entry("gomu_gear5", 2153),
            Map.entry("gomu_bajrang", 2107),
            Map.entry("phoenix_hybrid", 2040),
            Map.entry("phoenix_bluebird", 2042),
            Map.entry("phoenix_heal", 2041),
            Map.entry("phoenix_brand", 2100),
            Map.entry("phoenix_flight", 2147),
            Map.entry("daibutsu_hybrid", 2046),
            Map.entry("daibutsu_palm", 2103),
            Map.entry("daibutsu_shockwave", 2047),
            Map.entry("daibutsu_sanctuary", 2104),
            Map.entry("daibutsu_buddha_wrath", 2149),
            Map.entry("seiryu_hybrid", 2043),
            Map.entry("seiryu_kaifu", 2045),
            Map.entry("seiryu_bolo", 2044),
            Map.entry("seiryu_raimei", 2102),
            Map.entry("seiryu_tatsumaki", 2101),
            Map.entry("seiryu_flameclouds", 2148),
            Map.entry("okuchi_hybrid", 2048),
            Map.entry("okuchi_glacier", 2049),
            Map.entry("okuchi_raimei", 2050),
            Map.entry("okuchi_mirror", 2105),
            Map.entry("okuchi_frost_wolf", 2150),
            Map.entry("bari_pistol", 2117),
            Map.entry("bari_crash", 2071),
            Map.entry("bari_stairs", 2160),
            Map.entry("bari_shield", 2070),
            Map.entry("bari_dome", 2161),
            Map.entry("bomu_breath", 2074),
            Map.entry("bomu_nosecannon", 2163),
            Map.entry("bomu_jetblast", 2164),
            Map.entry("bomu_kick", 2075),
            Map.entry("bomu_breeze", 2120),
            Map.entry("doku_hydra", 2072),
            Map.entry("doku_chloroball", 2118),
            Map.entry("doku_venom", 2073),
            Map.entry("doku_swamp", 2119),
            Map.entry("doku_demonform", 2162),
            Map.entry("gura_punch", 2057),
            Map.entry("gura_helm", 2110),
            Map.entry("gura_tsunami", 2111),
            Map.entry("gura_seaquake", 2058),
            Map.entry("gura_aircrack", 2155),
            Map.entry("ito_fivecolor", 2059),
            Map.entry("ito_skywalk", 2060),
            Map.entry("ito_overheat", 2112),
            Map.entry("ito_birdcage", 2061),
            Map.entry("ito_awakening", 2156),
            Map.entry("mero_arrow", 2077),
            Map.entry("mero_perfume", 2121),
            Map.entry("mero_pistol_kiss", 2165),
            Map.entry("mero_mellow", 2076),
            Map.entry("mero_domain", 2166),
            Map.entry("mochi_dodge", 2066),
            Map.entry("mochi_barrage", 2064),
            Map.entry("mochi_trap", 2065),
            Map.entry("mochi_buzzcut", 2115),
            Map.entry("mochi_awakening", 2158),
            Map.entry("nikyu_padcannon", 2067),
            Map.entry("nikyu_repel", 2068),
            Map.entry("nikyu_tsuppari", 2116),
            Map.entry("nikyu_painbubble", 2159),
            Map.entry("nikyu_ursus", 2069),
            Map.entry("ope_shambles", 2055),
            Map.entry("ope_injection", 2108),
            Map.entry("ope_room", 2054),
            Map.entry("ope_takt", 2154),
            Map.entry("ope_gamma", 2056),
            Map.entry("ope_puncture", 2109),
            Map.entry("yomi_soulsolid", 2078),
            Map.entry("yomi_hanauta", 2122),
            Map.entry("yomi_astral", 2167),
            Map.entry("yomi_lullaby", 2079),
            Map.entry("yomi_soulking", 2123),
            Map.entry("zushi_press", 2062),
            Map.entry("zushi_ragingtiger", 2113),
            Map.entry("zushi_float", 2157),
            Map.entry("zushi_gravwell", 2114),
            Map.entry("zushi_meteor", 2063)
    );

    private final OnePiecePlugin plugin;
    private final NamespacedKey keyFruitId;
    private final NamespacedKey keySkillId;
    private final NamespacedKey keyHakiType;
    private final NamespacedKey keyItemRole;
    private final NamespacedKey keyLootRole;
    private final NamespacedKey keyWeaponType;
    private final NamespacedKey keyRaceSkillSlot;
    private final NamespacedKey keyRaceMaterialId;

    public ItemFactory(OnePiecePlugin plugin) {
        this.plugin = plugin;
        this.keyFruitId = new NamespacedKey(plugin, "fruit_id");
        this.keySkillId = new NamespacedKey(plugin, "skill_id");
        this.keyHakiType = new NamespacedKey(plugin, "haki_type");
        this.keyItemRole = new NamespacedKey(plugin, "item_role");
        this.keyLootRole = new NamespacedKey(plugin, "loot_role");
        this.keyWeaponType = new NamespacedKey(plugin, "weapon_type");
        this.keyRaceSkillSlot = new NamespacedKey(plugin, "race_skill_slot");
        this.keyRaceMaterialId = new NamespacedKey(plugin, "race_material_id");
    }

    private int resolveCmd(String configPath, int builtInDefault) {
        int configured = plugin.getConfig().getInt(configPath, builtInDefault);
        return configured > 0 ? configured : builtInDefault;
    }

    private void applyResourcePackModel(ItemMeta meta, int customModelData, String modelPath) {
        if (customModelData > 0) {
            CustomModelDataComponent cmdComp = meta.getCustomModelDataComponent();
            cmdComp.setFloats(List.of((float) customModelData));
            meta.setCustomModelDataComponent(cmdComp);
        }
        if (plugin.getConfig().getBoolean("general.use-item-model-component", false) && modelPath != null) {
            meta.setItemModel(new NamespacedKey("onepiece", modelPath));
        }
    }

    public void applyFruitModel(ItemMeta meta, String fruitId) {
        if (meta == null || fruitId == null) return;
        int cmd = resolveCmd("custom-model-data.fruits." + fruitId, DEFAULT_FRUIT_CMDS.getOrDefault(fruitId, 0));
        applyResourcePackModel(meta, cmd, "fruit_" + fruitId);
    }

    public ItemStack createSkillItem(DevilFruit fruit, Skill skill, int skillIndex, boolean unlocked, int requiredMastery) {
        ItemStack item = new ItemStack(skill.getIconMaterial());
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            String tierLabel = com.onepiece.fruits.model.PlayerProfile.getSkillTierLabel(skillIndex);
            String specialDesc = com.onepiece.fruits.model.PlayerProfile.getSpecialAbilitySummary(fruit.getType(), skillIndex);
            double adjCd = DevilFruit.getTierAdjustedBaseCooldown(skill, skillIndex);
            double adjSta = DevilFruit.getTierAdjustedStamina(skill, skillIndex);

            String titleText = unlocked
                    ? (skillIndex >= 2 ? "★ " : "") + skill.getDisplayName()
                    : "[KHÓA - TT." + requiredMastery + "] " + skill.getDisplayName();
            meta.displayName(Component.text(titleText, unlocked ? fruit.getType().getColor() : NamedTextColor.RED)
                    .decoration(TextDecoration.ITALIC, false));
            Component statusLine = unlocked
                    ? Component.text("✔ " + tierLabel + " • [PC: Chuột phải | PE: Chạm giữ]", NamedTextColor.GREEN)
                    : Component.text("✖ Chưa mở khóa (" + tierLabel + ") • Cần Thông Thạo Lv." + requiredMastery, NamedTextColor.RED);

            java.util.List<Component> lore = new java.util.ArrayList<>();
            lore.add(Component.text(fruit.getJapaneseName() + " (" + fruit.getVietnameseName() + ")", NamedTextColor.GRAY)
                    .decoration(TextDecoration.ITALIC, false));
            lore.add(Component.text(skill.getDescription(), NamedTextColor.WHITE)
                    .decoration(TextDecoration.ITALIC, false));
            if (specialDesc != null) {
                lore.add(Component.text(specialDesc, NamedTextColor.LIGHT_PURPLE)
                        .decoration(TextDecoration.ITALIC, false));
            }
            lore.add(Component.text(String.format("Hồi chiêu: %.1fs | Stamina: %d", adjCd, (int) adjSta), NamedTextColor.YELLOW)
                    .decoration(TextDecoration.ITALIC, false));
            lore.add(statusLine.decoration(TextDecoration.ITALIC, false));
            meta.lore(lore);
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);

            int cmd = resolveCmd("custom-model-data.skills." + skill.getId(), DEFAULT_SKILL_CMDS.getOrDefault(skill.getId(), 0));
            applyResourcePackModel(meta, cmd, "skill_" + skill.getId());

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyItemRole, PersistentDataType.STRING, "SKILL");
            pdc.set(keyFruitId, PersistentDataType.STRING, fruit.getId());
            pdc.set(keySkillId, PersistentDataType.STRING, skill.getId());
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Trái Ác Quỷ vật lý có thể nhặt từ rương / Boss / Supply Drop và cất rương / trao đổi bình thường.
     */
    public ItemStack createPhysicalFruitItem(DevilFruit fruit) {
        ItemStack item = new ItemStack(fruit.getIconMaterial());
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Trái Ác Quỷ: " + fruit.getJapaneseName(), fruit.getType().getColor())
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text(fruit.getVietnameseName() + " • Độ hiếm: " + fruit.getRarity().getDisplayName(), fruit.getRarity().getColor())
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Hệ: " + fruit.getType().getDisplayName(), NamedTextColor.GRAY)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Nội tại: " + fruit.getPassiveSummary(), NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Chỉ ăn được khi chưa có Trái Ác Quỷ (tẩy bằng Tinh Chất Đá Biển).", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để ăn Trái Ác Quỷ]", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);

            applyFruitModel(meta, fruit.getId());

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyLootRole, PersistentDataType.STRING, "FRUIT_ITEM");
            pdc.set(keyFruitId, PersistentDataType.STRING, fruit.getId());
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Tinh Chất Đá Biển (Sinh Tồn): Rơi từ Elder Guardian / Drowned hoặc mua tại /shop.
     * Mở GUI xác nhận 2 bước xóa Trái Ác Quỷ + Thông Thạo mà giữ nguyên Cấp, Thể Lực, Bounty & Haki.
     */
    public ItemStack createSeaPrismEssenceItem() {
        ItemStack item = new ItemStack(Material.PRISMARINE_CRYSTALS);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Tinh Chất Đá Biển", NamedTextColor.AQUA)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Vật phẩm tẩy Trái Ác Quỷ an toàn (có GUI xác nhận 2 bước).", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("✖ Xóa Trái hiện tại & Cấp Thông Thạo Trái.", NamedTextColor.RED)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("✔ Giữ nguyên Cấp, Thể Chất/Thể Lực/Cận Chiến, Bounty & Haki!", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để mở GUI xác nhận]", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);

            int cmd = resolveCmd("custom-model-data.haki.seaprism_essence", 3102);
            applyResourcePackModel(meta, cmd, "seaprism_essence");

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyLootRole, PersistentDataType.STRING, "SEAPRISM_ESSENCE");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Cuộn Thức Tỉnh Haki Bá Vương (Endgame): Rơi từ Boss (Wither, Warden, Elder Guardian) & Rương Sự Kiện.
     */
    public ItemStack createConquerorScrollItem() {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Cuộn Thức Tỉnh Haki Bá Vương", NamedTextColor.GOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Cổ thư hiếm rơi từ Boss tối thượng & Rương Sự Kiện.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Sử dụng để thức tỉnh vĩnh viễn Haki Bá Vương!", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để thức tỉnh]", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);

            int cmd = resolveCmd("custom-model-data.haki.conqueror_scroll", 3103);
            applyResourcePackModel(meta, cmd, "conqueror_scroll");

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyLootRole, PersistentDataType.STRING, "CONQUEROR_SCROLL");
            item.setItemMeta(meta);
        }
        return item;
    }

    public ItemStack createHakiItem(HakiType type) {
        Material mat = switch (type) {
            case ARMAMENT -> Material.NETHERITE_INGOT;
            case OBSERVATION -> Material.ENDER_EYE;
            case CONQUEROR -> Material.NETHER_STAR;
        };
        String desc = switch (type) {
            case ARMAMENT -> "Bật/tắt Haki Vũ Trang: Đánh xuyên Logia, tăng sát thương & giảm sát thương nhận vào.";
            case OBSERVATION -> "Bật/tắt Haki Quan Sát: Né đòn tự động & radar đo khoảng cách kẻ địch gần nhất.";
            case CONQUEROR -> "Kích hoạt Haki Bá Vương diện rộng gây choáng, chậm & đẩy lùi mục tiêu.";
        };
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(type.getDisplayName(), type.getColor())
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text(desc, NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để kích hoạt]", NamedTextColor.DARK_GRAY)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);

            int cmd = resolveCmd("custom-model-data.haki." + type.getId(), DEFAULT_HAKI_CMDS.getOrDefault(type.getId(), 0));
            applyResourcePackModel(meta, cmd, "haki_" + type.getId());

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyItemRole, PersistentDataType.STRING, "HAKI");
            pdc.set(keyHakiType, PersistentDataType.STRING, type.getId());
            item.setItemMeta(meta);
        }
        return item;
    }

    public ItemStack createEncyclopediaBookItem() {
        ItemStack item = new ItemStack(Material.BOOK);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Bách Khoa Trái Ác Quỷ", NamedTextColor.GOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Tra cứu toàn bộ 126 Trái Ác Quỷ One Piece theo hệ.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Hiển thị rõ 32 trái đang kích hoạt trên máy chủ.", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để mở Sách]", NamedTextColor.DARK_GRAY)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            int cmd = resolveCmd("custom-model-data.haki.encyclopedia_book", 3100);
            applyResourcePackModel(meta, cmd, "encyclopedia_book");

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyItemRole, PersistentDataType.STRING, "BOOK");
            item.setItemMeta(meta);
        }
        return item;
    }

    public ItemStack createFruitRemoverItem() {
        ItemStack item = new ItemStack(Material.NETHERITE_SCRAP);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Đá Hải Lâu Tẩy Trái (Sáng Tạo)", NamedTextColor.AQUA)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Xóa ngay Trái Ác Quỷ hiện tại để thử trái mới hoặc trở về bình thường.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Chỉ kích hoạt được trong chế độ Sáng tạo (Creative) hoặc quyền Admin.", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để xóa Trái Ác Quỷ]", NamedTextColor.DARK_GRAY)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);

            int cmd = resolveCmd("custom-model-data.haki.fruit_remover", 3101);
            applyResourcePackModel(meta, cmd, "fruit_remover");

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyItemRole, PersistentDataType.STRING, "REMOVER");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Dao Hải Tặc (Vũ khí cận chiến nhanh của Cướp Biển).
     */
    public ItemStack createPirateDaggerItem() {
        ItemStack item = new ItemStack(Material.IRON_SWORD);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Dao Hải Tặc", NamedTextColor.GOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Đoản đao sắc bén của Cướp Biển (+1.5 sát thương cận chiến).", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Có thể kết hợp với Haki Vũ Trang để đánh xuyên Logia.", NamedTextColor.GRAY)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            int cmd = resolveCmd("custom-model-data.weapons.pirate_dagger", 3201);
            applyResourcePackModel(meta, cmd, "pirate_dagger");
            meta.getPersistentDataContainer().set(keyWeaponType, PersistentDataType.STRING, "PIRATE_DAGGER");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Súng Lục Hỏa Mai Hải Tặc (Cực hiếm — rơi từ Xạ Thủ Cướp Biển / Thuyền Trưởng / Rương tàu).
     */
    public ItemStack createFlintlockPistolItem() {
        ItemStack item = new ItemStack(Material.CARROT_ON_A_STICK);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Súng Lục Hỏa Mai Hải Tặc", NamedTextColor.RED, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Vũ khí CỰC HIẾM của Xạ Thủ & Thuyền Trưởng Hải Tặc.", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Tầm bắn: 30 block | Hồi nạp: 1.4s | Tốn 1 Đạn Chì/phát.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("★ Bật Haki Vũ Trang để bắn Đạn Haki xuyên hệ Logia!", NamedTextColor.LIGHT_PURPLE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để khai hỏa]", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.setUnbreakable(true);
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE);
            int cmd = resolveCmd("custom-model-data.weapons.flintlock_pistol", 3202);
            applyResourcePackModel(meta, cmd, "flintlock_pistol");
            meta.getPersistentDataContainer().set(keyWeaponType, PersistentDataType.STRING, "FLINTLOCK_PISTOL");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Súng Trường Hải Quân (Cực hiếm — rơi từ Lính/Đại Tá Hải Quân & Rương Chiến Hạm).
     */
    public ItemStack createMarineMusketItem() {
        ItemStack item = new ItemStack(Material.WARPED_FUNGUS_ON_A_STICK);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Súng Trường Hải Quân", NamedTextColor.AQUA, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Súng trường tầm xa CỰC HIẾM của lực lượng Hải Quân.", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Tầm bắn: 44 block | Hồi nạp: 2.2s | Tốn 1 Đạn Chì/phát.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("★ Bật Haki Vũ Trang để bắn Đạn Haki xuyên hệ Logia!", NamedTextColor.LIGHT_PURPLE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để khai hỏa]", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.setUnbreakable(true);
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE);
            int cmd = resolveCmd("custom-model-data.weapons.marine_musket", 3203);
            applyResourcePackModel(meta, cmd, "marine_musket");
            meta.getPersistentDataContainer().set(keyWeaponType, PersistentDataType.STRING, "MARINE_MUSKET");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Đạn Chì (Cực hiếm — tiêu thụ 1 viên mỗi phát bắn súng).
     */
    public ItemStack createLeadBulletItem(int amount) {
        ItemStack item = new ItemStack(Material.IRON_NUGGET, Math.max(1, Math.min(64, amount)));
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Đạn Chì", NamedTextColor.GRAY, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Đạn CỰC HIẾM dùng cho Súng Lục Hỏa Mai & Súng Trường Hải Quân.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Chỉ cần để trong túi đồ, súng sẽ tự động nạp khi bắn.", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            int cmd = resolveCmd("custom-model-data.weapons.lead_bullet", 3204);
            applyResourcePackModel(meta, cmd, "lead_bullet");
            meta.getPersistentDataContainer().set(keyWeaponType, PersistentDataType.STRING, "LEAD_BULLET");
            item.setItemMeta(meta);
        }
        return item;
    }

    public String getWeaponType(ItemStack item) {
        if (item == null || item.getType().isAir() || !item.hasItemMeta()) {
            return null;
        }
        return item.getItemMeta().getPersistentDataContainer().get(keyWeaponType, PersistentDataType.STRING);
    }

    public boolean isLeadBullet(ItemStack item) {
        return "LEAD_BULLET".equalsIgnoreCase(getWeaponType(item));
    }

    public boolean isPluginProtectedItem(ItemStack item) {
        if (item == null || item.getType().isAir() || !item.hasItemMeta()) {
            return false;
        }
        PersistentDataContainer pdc = item.getItemMeta().getPersistentDataContainer();
        return pdc.has(keyItemRole, PersistentDataType.STRING);
    }

    public String getItemRole(ItemStack item) {
        if (!isPluginProtectedItem(item)) return null;
        return item.getItemMeta().getPersistentDataContainer().get(keyItemRole, PersistentDataType.STRING);
    }

    public String getLootRole(ItemStack item) {
        if (item == null || item.getType().isAir() || !item.hasItemMeta()) {
            return null;
        }
        return item.getItemMeta().getPersistentDataContainer().get(keyLootRole, PersistentDataType.STRING);
    }

    public String getLootFruitId(ItemStack item) {
        if (getLootRole(item) == null) return null;
        return item.getItemMeta().getPersistentDataContainer().get(keyFruitId, PersistentDataType.STRING);
    }

    public String getFruitId(ItemStack item) {
        if (!isPluginProtectedItem(item)) return null;
        return item.getItemMeta().getPersistentDataContainer().get(keyFruitId, PersistentDataType.STRING);
    }

    public String getSkillId(ItemStack item) {
        if (!isPluginProtectedItem(item)) return null;
        return item.getItemMeta().getPersistentDataContainer().get(keySkillId, PersistentDataType.STRING);
    }

    /**
     * Vật phẩm Kỹ Năng Chủng Tộc (slot 1..3 kỹ năng thường, slot 4 Thức Tỉnh) — soulbound chống rơi/dupe.
     */
    public ItemStack createRaceSkillItem(RaceType race, int slot) {
        Material mat = switch (slot) {
            case 1 -> Material.EMERALD;
            case 2 -> Material.DIAMOND;
            case 3 -> Material.AMETHYST_SHARD;
            default -> Material.ECHO_SHARD;
        };
        String cmdKey = switch (slot) {
            case 1 -> "race_skill_1";
            case 2 -> "race_skill_2";
            case 3 -> "race_skill_3";
            default -> "race_awakening";
        };
        int fallbackCmd = switch (slot) {
            case 1 -> 3301;
            case 2 -> 3302;
            case 3 -> 3303;
            default -> 3304;
        };
        String prefix = slot == 4 ? "★ THỨC TỈNH: " : "[Tộc " + slot + "] ";
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(prefix + race.getSkillName(slot), slot == 4 ? NamedTextColor.GOLD : race.getColor(), TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Chủng Tộc: " + race.getViName() + " (" + race.getEnName() + ")", NamedTextColor.GRAY)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text(race.getSkillDesc(slot), NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text(String.format("Hồi chiêu gốc: %.0fs (giảm thêm theo Race Mastery)", race.getSkillCooldown(slot)), NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để kích hoạt]", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);

            int cmd = resolveCmd("custom-model-data.races." + cmdKey, fallbackCmd);
            applyResourcePackModel(meta, cmd, cmdKey);

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyItemRole, PersistentDataType.STRING, "RACE_SKILL");
            pdc.set(keyRaceSkillSlot, PersistentDataType.INTEGER, slot);
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Công tắc chuyển đổi Flame Mode (Defense Mode <-> Speed Mode) cho Lunarian.
     */
    public ItemStack createFlameModeToggleItem() {
        ItemStack item = new ItemStack(Material.BLAZE_POWDER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Flame Mode: Phòng Thủ / Tốc Độ", NamedTextColor.RED, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Chuyển đổi trạng thái Ngọn Lửa Cổ Đại của Lunarian:", NamedTextColor.GRAY)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("• Defense Mode: +20% Thủ, -10% Tốc độ (Lửa lưng bùng lớn)", NamedTextColor.GOLD)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("• Speed Mode: +15% Tốc độ, tắt giảm sát thương (Lửa thu nhỏ)", NamedTextColor.AQUA)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để chuyển Mode]", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            int cmd = resolveCmd("custom-model-data.races.race_flame_toggle", 3307);
            applyResourcePackModel(meta, cmd, "race_flame_toggle");
            meta.getPersistentDataContainer().set(keyItemRole, PersistentDataType.STRING, "RACE_MODE");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Vé Đổi Chủng Tộc (Race Reroll Ticket) — mua ở /shop, sự kiện hoặc Admin cấp.
     */
    public ItemStack createRaceRerollTicketItem() {
        ItemStack item = new ItemStack(Material.NAME_TAG);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Vé Đổi Chủng Tộc (Race Reroll Ticket)", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Cho phép chọn lại 1 trong 10 Chủng Tộc One Piece.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("✔ Giữ nguyên Mastery & tiến độ nhiệm vụ tộc cũ trong SQLite!", NamedTextColor.GREEN)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("[PC: Chuột phải | PE: Chạm giữ để mở bảng đổi tộc]", NamedTextColor.YELLOW)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            int cmd = resolveCmd("custom-model-data.races.race_reroll_ticket", 3305);
            applyResourcePackModel(meta, cmd, "race_reroll_ticket");
            meta.getPersistentDataContainer().set(keyLootRole, PersistentDataType.STRING, "RACE_REROLL_TICKET");
            item.setItemMeta(meta);
        }
        return item;
    }

    /**
     * Nguyên Liệu Tiến Hóa Chủng Tộc (Ocean Crystal, Electro Crystal, Flame Core, Cloud Fragment, ...).
     */
    public ItemStack createRaceMaterialItem(String materialId, String displayName, int amount) {
        ItemStack item = new ItemStack(Material.QUARTZ, Math.max(1, Math.min(64, amount)));
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(displayName, NamedTextColor.AQUA, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(List.of(
                    Component.text("Nguyên liệu đặc thù dùng cho Nhiệm Vụ & Tiến Hóa Chủng Tộc.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("Rơi từ quái vật, Boss Chủng Tộc & Daily Race Quest (/race).", NamedTextColor.GRAY)
                            .decoration(TextDecoration.ITALIC, false)
            ));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            int cmd = resolveCmd("custom-model-data.races.race_material", 3306);
            applyResourcePackModel(meta, cmd, "race_material");
            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyLootRole, PersistentDataType.STRING, "RACE_MATERIAL");
            pdc.set(keyRaceMaterialId, PersistentDataType.STRING, materialId);
            item.setItemMeta(meta);
        }
        return item;
    }

    public int getRaceSkillSlot(ItemStack item) {
        if (!isPluginProtectedItem(item)) return -1;
        Integer slot = item.getItemMeta().getPersistentDataContainer().get(keyRaceSkillSlot, PersistentDataType.INTEGER);
        return slot != null ? slot : -1;
    }

    public String getRaceMaterialId(ItemStack item) {
        if (item == null || item.getType().isAir() || !item.hasItemMeta()) return null;
        return item.getItemMeta().getPersistentDataContainer().get(keyRaceMaterialId, PersistentDataType.STRING);
    }

    public HakiType getHakiType(ItemStack item) {
        if (!isPluginProtectedItem(item)) return null;
        String raw = item.getItemMeta().getPersistentDataContainer().get(keyHakiType, PersistentDataType.STRING);
        return HakiType.fromId(raw);
    }

    /**
     * Nâng cấp vật liệu nền (2D thuần) & gắn lại CustomModelData cho các vật phẩm loot/vũ khí/Trái Ác Quỷ
     * đã có sẵn trong túi đồ người chơi từ phiên bản cũ để 100% hiển thị đúng texture mới.
     */
    public void refreshExistingLootTextures(Player player, FruitManager fruitManager) {
        if (player == null) return;
        PlayerInventory inv = player.getInventory();
        for (int slot = 0; slot < inv.getSize(); slot++) {
            ItemStack item = inv.getItem(slot);
            if (item == null || item.getType().isAir() || !item.hasItemMeta()) {
                continue;
            }
            String lootRole = getLootRole(item);
            if (lootRole != null) {
                switch (lootRole) {
                    case "FRUIT_ITEM" -> {
                        String fruitId = getLootFruitId(item);
                        DevilFruit fruit = fruitId != null ? fruitManager.getFruit(fruitId) : null;
                        if (fruit != null) {
                            ItemStack fresh = createPhysicalFruitItem(fruit);
                            fresh.setAmount(item.getAmount());
                            inv.setItem(slot, fresh);
                        }
                    }
                    case "SEAPRISM_ESSENCE" -> {
                        ItemStack fresh = createSeaPrismEssenceItem();
                        fresh.setAmount(item.getAmount());
                        inv.setItem(slot, fresh);
                    }
                    case "CONQUEROR_SCROLL" -> {
                        ItemStack fresh = createConquerorScrollItem();
                        fresh.setAmount(item.getAmount());
                        inv.setItem(slot, fresh);
                    }
                    case "RACE_REROLL_TICKET" -> {
                        ItemStack fresh = createRaceRerollTicketItem();
                        fresh.setAmount(item.getAmount());
                        inv.setItem(slot, fresh);
                    }
                    case "RACE_MATERIAL" -> {
                        ItemMeta meta = item.getItemMeta();
                        if (meta != null) {
                            int cmd = resolveCmd("custom-model-data.races.race_material", 3306);
                            applyResourcePackModel(meta, cmd, "race_material");
                            item.setItemMeta(meta);
                        }
                    }
                    default -> {
                    }
                }
                continue;
            }

            String weaponType = getWeaponType(item);
            if (weaponType != null) {
                ItemMeta meta = item.getItemMeta();
                if (meta != null) {
                    switch (weaponType) {
                        case "PIRATE_DAGGER" -> applyResourcePackModel(meta, resolveCmd("custom-model-data.weapons.pirate_dagger", 3201), "pirate_dagger");
                        case "FLINTLOCK_PISTOL" -> applyResourcePackModel(meta, resolveCmd("custom-model-data.weapons.flintlock_pistol", 3202), "flintlock_pistol");
                        case "MARINE_MUSKET" -> applyResourcePackModel(meta, resolveCmd("custom-model-data.weapons.marine_musket", 3203), "marine_musket");
                        case "LEAD_BULLET" -> applyResourcePackModel(meta, resolveCmd("custom-model-data.weapons.lead_bullet", 3204), "lead_bullet");
                        default -> {
                        }
                    }
                    item.setItemMeta(meta);
                }
            }
        }
    }
}
