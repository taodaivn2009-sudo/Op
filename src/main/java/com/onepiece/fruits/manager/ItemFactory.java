package com.onepiece.fruits.manager;

import com.onepiece.fruits.OnePiecePlugin;
import com.onepiece.fruits.fruit.DevilFruit;
import com.onepiece.fruits.fruit.Skill;
import com.onepiece.fruits.model.HakiType;
import com.onepiece.fruits.model.PlayerProfile;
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
            Map.entry("numa_numa", 1033),
            Map.entry("gasu_gasu", 1009),
            Map.entry("yuki_yuki", 1004),
            Map.entry("mori_mori", 1034),
            Map.entry("susu_susu", 1035),
            Map.entry("ushi_bison", 1036),
            Map.entry("hito_hito", 1037),
            Map.entry("tori_falcon", 1012),
            Map.entry("mogu_mogu", 1038),
            Map.entry("inu_dachshund", 1039),
            Map.entry("inu_jackal", 1040),
            Map.entry("uma_uma", 1041),
            Map.entry("neko_leopard", 1011),
            Map.entry("zou_zou", 1042),
            Map.entry("inu_wolf", 1013),
            Map.entry("ushi_giraffe", 1014),
            Map.entry("hebi_cobra", 1043),
            Map.entry("hebi_anaconda", 1044),
            Map.entry("sara_axolotl", 1045),
            Map.entry("mushi_kabuto", 1046),
            Map.entry("mushi_suzumebachi", 1047),
            Map.entry("kame_kame", 1048),
            Map.entry("inu_tanuki", 1049),
            Map.entry("tama_tama", 1050),
            Map.entry("ryu_allosaurus", 1051),
            Map.entry("zou_mammoth", 1016),
            Map.entry("ryu_spinosaurus", 1052),
            Map.entry("ryu_pteranodon", 1015),
            Map.entry("ryu_brachiosaurus", 1053),
            Map.entry("ryu_pachy", 1054),
            Map.entry("neko_sabertiger", 1055),
            Map.entry("kumo_rosamygale", 1056),
            Map.entry("ryu_triceratops", 1057),
            Map.entry("gomu_gomu", 1021),
            Map.entry("tori_phoenix", 1017),
            Map.entry("hito_daibutsu", 1019),
            Map.entry("inu_kyubi", 1058),
            Map.entry("hebi_orochi", 1059),
            Map.entry("uo_seiryu", 1018),
            Map.entry("hito_onyudo", 1060),
            Map.entry("inu_okuchi", 1020),
            Map.entry("uma_pegasus", 1061),
            Map.entry("ato_ato", 1068),
            Map.entry("awa_awa", 1069),
            Map.entry("bane_bane", 1070),
            Map.entry("bara_bara", 1071),
            Map.entry("bari_bari", 1028),
            Map.entry("bata_bata", 1072),
            Map.entry("beri_beri", 1073),
            Map.entry("beta_beta", 1074),
            Map.entry("bisu_bisu", 1075),
            Map.entry("bomu_bomu", 1030),
            Map.entry("buki_buki", 1076),
            Map.entry("buku_buku", 1077),
            Map.entry("chiyu_chiyu", 1078),
            Map.entry("choki_choki", 1079),
            Map.entry("deka_deka", 1080),
            Map.entry("doa_doa", 1081),
            Map.entry("doku_doku", 1029),
            Map.entry("doru_doru", 1082),
            Map.entry("fude_fude", 1083),
            Map.entry("fuku_fuku", 1084),
            Map.entry("fuwa_fuwa", 1085),
            Map.entry("gabu_gabu", 1086),
            Map.entry("giro_giro", 1087),
            Map.entry("gocha_gocha", 1088),
            Map.entry("gura_gura", 1023),
            Map.entry("guru_guru", 1089),
            Map.entry("hana_hana", 1090),
            Map.entry("hira_hira", 1091),
            Map.entry("hobi_hobi", 1092),
            Map.entry("horo_horo", 1093),
            Map.entry("horu_horu", 1094),
            Map.entry("hoya_hoya", 1095),
            Map.entry("ishi_ishi", 1096),
            Map.entry("ito_ito", 1024),
            Map.entry("jake_jake", 1097),
            Map.entry("jiki_jiki", 1098),
            Map.entry("juku_juku", 1099),
            Map.entry("kage_kage", 1100),
            Map.entry("kibi_kibi", 1101),
            Map.entry("kilo_kilo", 1102),
            Map.entry("kobu_kobu", 1103),
            Map.entry("kuku_kuku", 1104),
            Map.entry("kuri_kuri", 1105),
            Map.entry("maki_maki", 1106),
            Map.entry("mane_mane", 1107),
            Map.entry("mato_mato", 1108),
            Map.entry("memo_memo", 1109),
            Map.entry("mero_mero", 1031),
            Map.entry("mira_mira", 1110),
            Map.entry("mochi_mochi", 1026),
            Map.entry("muchi_muchi", 1111),
            Map.entry("nagi_nagi", 1112),
            Map.entry("netsu_netsu", 1113),
            Map.entry("nikyu_nikyu", 1027),
            Map.entry("nomi_nomi", 1114),
            Map.entry("nori_nori", 1115),
            Map.entry("noro_noro", 1116),
            Map.entry("nui_nui", 1117),
            Map.entry("ope_ope", 1022),
            Map.entry("ori_ori", 1118),
            Map.entry("oshi_oshi", 1119),
            Map.entry("pamu_pamu", 1120),
            Map.entry("pero_pero", 1121),
            Map.entry("poke_poke", 1122),
            Map.entry("riki_riki", 1123),
            Map.entry("sabi_sabi", 1124),
            Map.entry("shari_shari", 1125),
            Map.entry("shibo_shibo", 1126),
            Map.entry("shiku_shiku", 1127),
            Map.entry("shima_shima", 1128),
            Map.entry("shiro_shiro", 1129),
            Map.entry("soru_soru", 1130),
            Map.entry("sube_sube", 1131),
            Map.entry("sui_sui", 1132),
            Map.entry("suke_suke", 1133),
            Map.entry("supa_supa", 1134),
            Map.entry("toge_toge", 1135),
            Map.entry("toki_toki", 1136),
            Map.entry("ton_ton", 1137),
            Map.entry("toshi_toshi", 1138),
            Map.entry("wapu_wapu", 1139),
            Map.entry("wara_wara", 1140),
            Map.entry("woshu_woshu", 1141),
            Map.entry("yomi_yomi", 1032),
            Map.entry("zushi_zushi", 1025),
            Map.entry("vegapunk_seiryu", 1062),
            Map.entry("smile_fruit", 1063),
            Map.entry("uta_uta", 1064),
            Map.entry("goru_goru", 1065),
            Map.entry("gasha_gasha", 1066),
            Map.entry("moa_moa", 1067)
    );

    private static final Map<String, Integer> DEFAULT_HAKI_CMDS = Map.of(
            "armament", 3001,
            "observation", 3002,
            "conqueror", 3003
    );

    private static final Map<String, Integer> DEFAULT_GOMU_GEAR_CMDS = Map.of(
            "gear_off", 3421,
            "gear2", 2053,
            "gear3", 2151,
            "gear4_boundman", 2152,
            "gear4_snakeman", 3422,
            "gear5_nika", 2153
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
            Map.entry("numa_mudshot", 2201),
            Map.entry("numa_gatling", 2202),
            Map.entry("numa_sink", 2203),
            Map.entry("numa_mire", 2204),
            Map.entry("numa_abyss", 2205),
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
            Map.entry("mori_roots", 2206),
            Map.entry("mori_thorns", 2207),
            Map.entry("mori_flower_flight", 2208),
            Map.entry("mori_drain", 2209),
            Map.entry("mori_kinniku", 2210),
            Map.entry("susu_crow_shot", 2211),
            Map.entry("susu_murder", 2212),
            Map.entry("susu_flight", 2213),
            Map.entry("susu_slash", 2214),
            Map.entry("susu_obelisk", 2215),
            Map.entry("bison_hybrid", 2216),
            Map.entry("bison_fiddle", 2217),
            Map.entry("bison_cleave", 2218),
            Map.entry("bison_stomp", 2219),
            Map.entry("bison_stampede", 2220),
            Map.entry("hito_kungfu", 2221),
            Map.entry("hito_kokutei", 2222),
            Map.entry("hito_guard", 2223),
            Map.entry("hito_horn", 2224),
            Map.entry("hito_monster", 2225),
            Map.entry("falcon_hybrid", 2029),
            Map.entry("falcon_dive", 2030),
            Map.entry("falcon_talon", 2138),
            Map.entry("falcon_gale", 2095),
            Map.entry("falcon_flight", 2139),
            Map.entry("mogu_hybrid", 2226),
            Map.entry("mogu_claw", 2227),
            Map.entry("mogu_highway", 2228),
            Map.entry("mogu_trap", 2229),
            Map.entry("mogu_banana", 2230),
            Map.entry("dachshund_hybrid", 2231),
            Map.entry("dachshund_sneeze", 2232),
            Map.entry("dachshund_barrage", 2233),
            Map.entry("dachshund_dash", 2234),
            Map.entry("dachshund_salvo", 2235),
            Map.entry("jackal_hybrid", 2236),
            Map.entry("jackal_fang", 2237),
            Map.entry("jackal_lunge", 2238),
            Map.entry("jackal_roar", 2239),
            Map.entry("jackal_execution", 2240),
            Map.entry("uma_hybrid", 2241),
            Map.entry("uma_gallop", 2242),
            Map.entry("uma_kick", 2243),
            Map.entry("uma_soar", 2244),
            Map.entry("uma_charge", 2245),
            Map.entry("neko_hybrid", 2026),
            Map.entry("neko_pounce", 2027),
            Map.entry("neko_rankyaku", 2094),
            Map.entry("neko_rokuogan", 2028),
            Map.entry("neko_awakening", 2137),
            Map.entry("zou_hybrid", 2246),
            Map.entry("zou_ivory_dart", 2247),
            Map.entry("zou_trunk_sweep", 2248),
            Map.entry("zou_stomp", 2249),
            Map.entry("zou_charge", 2250),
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
            Map.entry("cobra_hybrid", 2251),
            Map.entry("cobra_venom_spit", 2252),
            Map.entry("cobra_salamander", 2253),
            Map.entry("cobra_coil", 2254),
            Map.entry("cobra_domain", 2255),
            Map.entry("anaconda_hybrid", 2256),
            Map.entry("anaconda_crush", 2257),
            Map.entry("anaconda_slam", 2258),
            Map.entry("anaconda_yamata", 2259),
            Map.entry("anaconda_colossus", 2260),
            Map.entry("axolotl_hybrid", 2261),
            Map.entry("axolotl_slime", 2262),
            Map.entry("axolotl_regen", 2263),
            Map.entry("axolotl_ignite", 2264),
            Map.entry("axolotl_shinokuni", 2265),
            Map.entry("kabuto_hybrid", 2266),
            Map.entry("kabuto_uppercut", 2267),
            Map.entry("kabuto_shell", 2268),
            Map.entry("kabuto_flight", 2269),
            Map.entry("kabuto_cannon", 2270),
            Map.entry("hornet_hybrid", 2271),
            Map.entry("hornet_sting", 2272),
            Map.entry("hornet_needles", 2273),
            Map.entry("hornet_flight", 2274),
            Map.entry("hornet_swarm", 2275),
            Map.entry("kame_hybrid", 2276),
            Map.entry("kame_fortress", 2277),
            Map.entry("kame_spin", 2278),
            Map.entry("kame_punch", 2279),
            Map.entry("kame_quake", 2280),
            Map.entry("tanuki_hybrid", 2281),
            Map.entry("tanuki_steam", 2282),
            Map.entry("tanuki_leaf_trick", 2283),
            Map.entry("tanuki_belly_drum", 2284),
            Map.entry("tanuki_boil", 2285),
            Map.entry("tama_hybrid", 2286),
            Map.entry("tama_leg_bene", 2287),
            Map.entry("tama_hiyoko", 2288),
            Map.entry("tama_yolk_shield", 2289),
            Map.entry("tama_niwatori", 2290),
            Map.entry("allo_hybrid", 2291),
            Map.entry("allo_bite", 2292),
            Map.entry("allo_xcaliber", 2293),
            Map.entry("allo_tail", 2294),
            Map.entry("allo_predator", 2295),
            Map.entry("mammoth_hybrid", 2038),
            Map.entry("mammoth_stampede", 2039),
            Map.entry("mammoth_trunk", 2099),
            Map.entry("mammoth_roar", 2145),
            Map.entry("mammoth_meteor_stomp", 2146),
            Map.entry("spino_hybrid", 2296),
            Map.entry("spino_claw", 2297),
            Map.entry("spino_pounce", 2298),
            Map.entry("spino_tail", 2299),
            Map.entry("spino_frenzy", 2300),
            Map.entry("ptera_hybrid", 2035),
            Map.entry("ptera_tempura", 2036),
            Map.entry("ptera_barizodon", 2098),
            Map.entry("ptera_skyflight", 2144),
            Map.entry("ptera_karyudon", 2037),
            Map.entry("brachio_hybrid", 2301),
            Map.entry("brachio_laser", 2302),
            Map.entry("brachio_bomber", 2303),
            Map.entry("brachio_snake", 2304),
            Map.entry("brachio_barrage", 2305),
            Map.entry("pachy_hybrid", 2306),
            Map.entry("pachy_ulti_mortar", 2307),
            Map.entry("pachy_meteor", 2308),
            Map.entry("pachy_skull_guard", 2309),
            Map.entry("pachy_gun", 2310),
            Map.entry("saber_hybrid", 2311),
            Map.entry("saber_gagan", 2312),
            Map.entry("saber_shigan", 2313),
            Map.entry("saber_rankyaku", 2314),
            Map.entry("saber_hunt", 2315),
            Map.entry("kumo_hybrid", 2316),
            Map.entry("kumo_web_trap", 2317),
            Map.entry("kumo_ocho", 2318),
            Map.entry("kumo_knuckle", 2319),
            Map.entry("kumo_wanyudo", 2320),
            Map.entry("tricera_hybrid", 2321),
            Map.entry("tricera_heli", 2322),
            Map.entry("tricera_tamakera", 2323),
            Map.entry("tricera_shield", 2324),
            Map.entry("tricera_magnum", 2325),
            Map.entry("gomu_pistol", 2051),
            Map.entry("gomu_gatling", 2052),
            Map.entry("gomu_bazooka", 3401),
            Map.entry("gomu_whip", 3402),
            Map.entry("gomu_jet_pistol", 3403),
            Map.entry("gomu_jet_gatling", 3404),
            Map.entry("gomu_redhawk", 2106),
            Map.entry("gomu_jet_bazooka", 3405),
            Map.entry("gomu_gigant_pistol", 3406),
            Map.entry("gomu_elephant_gun", 3407),
            Map.entry("gomu_elephant_gatling", 3408),
            Map.entry("gomu_grizzly_magnum", 3409),
            Map.entry("gomu_kong_gun", 3410),
            Map.entry("gomu_rhino_schneider", 3411),
            Map.entry("gomu_kong_organ", 3412),
            Map.entry("gomu_king_kong_gun", 3413),
            Map.entry("gomu_jet_culverin", 3414),
            Map.entry("gomu_python", 3415),
            Map.entry("gomu_black_mamba", 3416),
            Map.entry("gomu_king_cobra", 3417),
            Map.entry("gomu_dawn_pistol", 3418),
            Map.entry("gomu_kaminari", 3419),
            Map.entry("gomu_gigant", 3420),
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
            Map.entry("kyubi_hybrid", 2326),
            Map.entry("kyubi_fox_fire", 2327),
            Map.entry("kyubi_mimic", 2328),
            Map.entry("kyubi_tail_slash", 2329),
            Map.entry("kyubi_domain", 2330),
            Map.entry("orochi_hybrid", 2331),
            Map.entry("orochi_eight_fangs", 2332),
            Map.entry("orochi_breath", 2333),
            Map.entry("orochi_rebirth", 2334),
            Map.entry("orochi_cataclysm", 2335),
            Map.entry("seiryu_hybrid", 2043),
            Map.entry("seiryu_kaifu", 2045),
            Map.entry("seiryu_bolo", 2044),
            Map.entry("seiryu_raimei", 2102),
            Map.entry("seiryu_tatsumaki", 2101),
            Map.entry("seiryu_flameclouds", 2148),
            Map.entry("onyudo_hybrid", 2336),
            Map.entry("onyudo_naginata", 2337),
            Map.entry("onyudo_ward", 2338),
            Map.entry("onyudo_stomp", 2339),
            Map.entry("onyudo_colossus", 2340),
            Map.entry("okuchi_hybrid", 2048),
            Map.entry("okuchi_glacier", 2049),
            Map.entry("okuchi_raimei", 2050),
            Map.entry("okuchi_mirror", 2105),
            Map.entry("okuchi_frost_wolf", 2150),
            Map.entry("pegasus_hybrid", 2341),
            Map.entry("pegasus_flight", 2342),
            Map.entry("pegasus_dive", 2343),
            Map.entry("pegasus_gale", 2344),
            Map.entry("pegasus_meteor", 2345),
            Map.entry("ato_broken_fuja", 2376),
            Map.entry("ato_modern_art", 2377),
            Map.entry("ato_abstract_canvas", 2378),
            Map.entry("ato_dying_art", 2379),
            Map.entry("ato_heavens_doormat", 2380),
            Map.entry("awa_bubble_master", 2381),
            Map.entry("awa_golden_hour", 2382),
            Map.entry("awa_sheep_cloud", 2383),
            Map.entry("awa_relax_foam", 2384),
            Map.entry("awa_tidal_foam", 2385),
            Map.entry("bane_spring_snipe", 2386),
            Map.entry("bane_spring_deathknock", 2387),
            Map.entry("bane_spring_rebound", 2388),
            Map.entry("bane_spring_leap", 2389),
            Map.entry("bane_spring_hopper", 2390),
            Map.entry("bara_cannon", 2391),
            Map.entry("bara_senbei", 2392),
            Map.entry("bara_car_flight", 2393),
            Map.entry("bara_festival", 2394),
            Map.entry("bara_muggy_ball", 2395),
            Map.entry("bari_pistol", 2117),
            Map.entry("bari_crash", 2071),
            Map.entry("bari_stairs", 2160),
            Map.entry("bari_shield", 2070),
            Map.entry("bari_dome", 2161),
            Map.entry("bata_butter_bind", 2396),
            Map.entry("bata_melted_barrage", 2397),
            Map.entry("bata_butter_wall", 2398),
            Map.entry("bata_churn_vortex", 2399),
            Map.entry("bata_butter_prison", 2400),
            Map.entry("beri_orb_barrage", 2401),
            Map.entry("beri_scatter_dodge", 2402),
            Map.entry("beri_blunt_immunity", 2403),
            Map.entry("beri_orb_storm", 2404),
            Map.entry("beri_meteor_cluster", 2405),
            Map.entry("beta_beto_launcher", 2406),
            Map.entry("beta_chain", 2407),
            Map.entry("beta_sticky_coat", 2408),
            Map.entry("beta_hana_sniper", 2409),
            Map.entry("beta_sticky_meteor", 2410),
            Map.entry("bisu_roll_pretzel", 2411),
            Map.entry("bisu_honey_pretzel", 2412),
            Map.entry("bisu_biscuit_wall", 2413),
            Map.entry("bisu_soldier_army", 2414),
            Map.entry("bisu_soldier_armor", 2415),
            Map.entry("bomu_breath", 2074),
            Map.entry("bomu_nosecannon", 2163),
            Map.entry("bomu_jetblast", 2164),
            Map.entry("bomu_kick", 2075),
            Map.entry("bomu_breeze", 2120),
            Map.entry("buki_revolver_girl", 2416),
            Map.entry("buki_sickle_girl", 2417),
            Map.entry("buki_espada_girl", 2418),
            Map.entry("buki_flamethrower", 2419),
            Map.entry("buki_missile_girl", 2420),
            Map.entry("buku_paper_barrage", 2421),
            Map.entry("buku_book_flight", 2422),
            Map.entry("buku_illusion_beam", 2423),
            Map.entry("buku_bookmark_swap", 2424),
            Map.entry("buku_book_world", 2425),
            Map.entry("chiyu_healing_tear", 2426),
            Map.entry("chiyu_chiyupopo", 2427),
            Map.entry("chiyu_restoration_ray", 2428),
            Map.entry("chiyu_sanctuary_shield", 2429),
            Map.entry("chiyu_miracle_restore", 2430),
            Map.entry("choki_giant_snip", 2431),
            Map.entry("choki_paper_stone", 2432),
            Map.entry("choki_scissor_dash", 2433),
            Map.entry("choki_folded_wall", 2434),
            Map.entry("choki_earth_ribbon", 2435),
            Map.entry("deka_titan_stomp", 2436),
            Map.entry("deka_giant_punch", 2437),
            Map.entry("deka_sweeping_arm", 2438),
            Map.entry("deka_sea_splash", 2439),
            Map.entry("deka_colossus", 2440),
            Map.entry("doa_air_door", 2441),
            Map.entry("doa_kaiten_door", 2442),
            Map.entry("doa_tekkai_rin", 2443),
            Map.entry("doa_door_swap", 2444),
            Map.entry("doa_dimension_ambush", 2445),
            Map.entry("doku_hydra", 2072),
            Map.entry("doku_chloroball", 2118),
            Map.entry("doku_venom", 2073),
            Map.entry("doku_swamp", 2119),
            Map.entry("doku_demonform", 2162),
            Map.entry("doru_candle_lock", 2446),
            Map.entry("doru_candle_wall", 2447),
            Map.entry("doru_wax_harpoon", 2448),
            Map.entry("doru_candle_service", 2449),
            Map.entry("doru_champion", 2450),
            Map.entry("fude_ukiyo_arrows", 2451),
            Map.entry("fude_ink_crane", 2452),
            Map.entry("fude_ink_serpent", 2453),
            Map.entry("fude_ink_clone", 2454),
            Map.entry("fude_kazenbo", 2455),
            Map.entry("fuku_foxfire_slash", 2456),
            Map.entry("fuku_samurai_armor", 2457),
            Map.entry("fuku_ninja_disguise", 2458),
            Map.entry("fuku_karyu_issen", 2459),
            Map.entry("fuku_akazaya_oath", 2460),
            Map.entry("fuwa_zamba", 2461),
            Map.entry("fuwa_sky_float", 2462),
            Map.entry("fuwa_shishi_odoshi", 2463),
            Map.entry("fuwa_shishi_senjindani", 2464),
            Map.entry("fuwa_earth_lions", 2465),
            Map.entry("gabu_heavy_flame", 2466),
            Map.entry("gabu_molotov_barrage", 2467),
            Map.entry("gabu_drunken_sip", 2468),
            Map.entry("gabu_alcohol_vortex", 2469),
            Map.entry("gabu_inferno_tavern", 2470),
            Map.entry("giro_clairvoyance", 2471),
            Map.entry("giro_peeping_mind", 2472),
            Map.entry("giro_mekujira", 2473),
            Map.entry("giro_tear_barrage", 2474),
            Map.entry("giro_all_seeing_domain", 2475),
            Map.entry("gocha_scythe_arc", 2476),
            Map.entry("gocha_tenfold_barrage", 2477),
            Map.entry("gocha_split_dash", 2478),
            Map.entry("gocha_united_wall", 2479),
            Map.entry("gocha_decuplet_colossus", 2480),
            Map.entry("gura_punch", 2057),
            Map.entry("gura_helm", 2110),
            Map.entry("gura_tsunami", 2111),
            Map.entry("gura_seaquake", 2058),
            Map.entry("gura_aircrack", 2155),
            Map.entry("guru_toppu_matasaburo", 2481),
            Map.entry("guru_propeller_flight", 2482),
            Map.entry("guru_rotor_charge", 2483),
            Map.entry("guru_typhoon_spiral", 2484),
            Map.entry("guru_hurricane_burst", 2485),
            Map.entry("hana_clutch", 2486),
            Map.entry("hana_cien_fleur_wing", 2487),
            Map.entry("hana_mil_fleur_stomp", 2488),
            Map.entry("hana_fishman_karate", 2489),
            Map.entry("hana_demonio_fleur", 2490),
            Map.entry("hira_corrida_glaive", 2491),
            Map.entry("hira_steel_cape", 2492),
            Map.entry("hira_half_moon", 2493),
            Map.entry("hira_army_bandera", 2494),
            Map.entry("hira_death_enjambre", 2495),
            Map.entry("hobi_toy_touch", 2496),
            Map.entry("hobi_contract_curse", 2497),
            Map.entry("hobi_headcracker", 2498),
            Map.entry("hobi_memory_erase", 2499),
            Map.entry("hobi_toy_factory", 2500),
            Map.entry("horo_negative_hollow", 2501),
            Map.entry("horo_mini_hollow", 2502),
            Map.entry("horo_astral_flight", 2503),
            Map.entry("horo_ghost_shield", 2504),
            Map.entry("horo_toku_hollow", 2505),
            Map.entry("horu_death_wink", 2506),
            Map.entry("horu_healing_hormone", 2507),
            Map.entry("horu_tension_hormone", 2508),
            Map.entry("horu_rolling_esthe", 2509),
            Map.entry("horu_hell_wink", 2510),
            Map.entry("hoya_genie_slash", 2511),
            Map.entry("hoya_majin_thrust", 2512),
            Map.entry("hoya_majin_barrage", 2513),
            Map.entry("hoya_smoke_guard", 2514),
            Map.entry("hoya_majin_colossus", 2515),
            Map.entry("ishi_charlestone", 2516),
            Map.entry("ishi_stone_merge", 2517),
            Map.entry("ishi_bitestone", 2518),
            Map.entry("ishi_pulpostone", 2519),
            Map.entry("ishi_golem_colossus", 2520),
            Map.entry("ito_fivecolor", 2059),
            Map.entry("ito_skywalk", 2060),
            Map.entry("ito_overheat", 2112),
            Map.entry("ito_birdcage", 2061),
            Map.entry("ito_awakening", 2156),
            Map.entry("jake_boxer_barrage", 2521),
            Map.entry("jake_iron_body", 2522),
            Map.entry("jake_zip_rush", 2523),
            Map.entry("jake_knockout_hook", 2524),
            Map.entry("jake_bobby_fusion", 2525),
            Map.entry("jiki_punk_gibson", 2526),
            Map.entry("jiki_repel_vortex", 2527),
            Map.entry("jiki_corna_dio", 2528),
            Map.entry("jiki_assign", 2529),
            Map.entry("jiki_damned_punk", 2530),
            Map.entry("juku_mature_decay", 2531),
            Map.entry("juku_kunoichi_kunai", 2532),
            Map.entry("juku_smoke_vanish", 2533),
            Map.entry("juku_ground_collapse", 2534),
            Map.entry("juku_prime_bloom", 2535),
            Map.entry("kage_brick_bat", 2536),
            Map.entry("kage_doppelman_swap", 2537),
            Map.entry("kage_tsuno_tokage", 2538),
            Map.entry("kage_black_box", 2539),
            Map.entry("kage_shadows_asgard", 2540),
            Map.entry("kibi_dango_toss", 2541),
            Map.entry("kibi_dango_heal", 2542),
            Map.entry("kibi_komachiyo_rush", 2543),
            Map.entry("kibi_gifters_volley", 2544),
            Map.entry("kibi_onigashima_command", 2545),
            Map.entry("kilo_1kg_float", 2546),
            Map.entry("kilo_1000kg_press", 2547),
            Map.entry("kilo_5000kg_drop", 2548),
            Map.entry("kilo_heavy_anchor", 2549),
            Map.entry("kilo_10000kg_guillotine", 2550),
            Map.entry("kobu_flag_rally", 2551),
            Map.entry("kobu_flag_spear", 2552),
            Map.entry("kobu_battle_cry", 2553),
            Map.entry("kobu_iron_morale", 2554),
            Map.entry("kobu_awaken_spirit", 2555),
            Map.entry("kuku_chef_cleaver", 2556),
            Map.entry("kuku_gourmet_feast", 2557),
            Map.entry("kuku_sponge_cushion", 2558),
            Map.entry("kuku_meat_cleave", 2559),
            Map.entry("kuku_whole_cake_slice", 2560),
            Map.entry("kuri_monster", 2561),
            Map.entry("kuri_whip", 2562),
            Map.entry("kuri_coat", 2563),
            Map.entry("kuri_surge", 2564),
            Map.entry("kuri_swamp", 2565),
            Map.entry("maki_absorb", 2566),
            Map.entry("maki_bolo_return", 2567),
            Map.entry("maki_shuriken", 2568),
            Map.entry("maki_bunshin", 2569),
            Map.entry("maki_zou_flood", 2570),
            Map.entry("mane_swan_kick", 2571),
            Map.entry("mane_montage", 2572),
            Map.entry("mane_barrage", 2573),
            Map.entry("mane_copy_swap", 2574),
            Map.entry("mane_bombardier", 2575),
            Map.entry("mato_mark", 2576),
            Map.entry("mato_axes", 2577),
            Map.entry("mato_daggers", 2578),
            Map.entry("mato_coral", 2579),
            Map.entry("mato_noah", 2580),
            Map.entry("memo_flashback", 2581),
            Map.entry("memo_snip", 2582),
            Map.entry("memo_edit", 2583),
            Map.entry("memo_film_shield", 2584),
            Map.entry("memo_erase", 2585),
            Map.entry("mero_arrow", 2077),
            Map.entry("mero_perfume", 2121),
            Map.entry("mero_pistol_kiss", 2165),
            Map.entry("mero_mellow", 2076),
            Map.entry("mero_domain", 2166),
            Map.entry("mira_reflection", 2586),
            Map.entry("mira_beam", 2587),
            Map.entry("mira_warp", 2588),
            Map.entry("mira_shards", 2589),
            Map.entry("mira_world", 2590),
            Map.entry("mochi_dodge", 2066),
            Map.entry("mochi_barrage", 2064),
            Map.entry("mochi_trap", 2065),
            Map.entry("mochi_buzzcut", 2115),
            Map.entry("mochi_awakening", 2158),
            Map.entry("muchi_crack", 2591),
            Map.entry("muchi_lash_barrage", 2592),
            Map.entry("muchi_command_earth", 2593),
            Map.entry("muchi_bind", 2594),
            Map.entry("muchi_building_crush", 2595),
            Map.entry("nagi_silent_step", 2596),
            Map.entry("nagi_calm_dome", 2597),
            Map.entry("nagi_mute_shot", 2598),
            Map.entry("nagi_hush", 2599),
            Map.entry("nagi_sanctuary", 2600),
            Map.entry("netsu_gaze", 2601),
            Map.entry("netsu_denpun", 2602),
            Map.entry("netsu_punch", 2603),
            Map.entry("netsu_radiance", 2604),
            Map.entry("netsu_kaiko", 2605),
            Map.entry("nikyu_padcannon", 2067),
            Map.entry("nikyu_repel", 2068),
            Map.entry("nikyu_tsuppari", 2116),
            Map.entry("nikyu_painbubble", 2159),
            Map.entry("nikyu_ursus", 2069),
            Map.entry("nomi_laser", 2606),
            Map.entry("nomi_frontier_dome", 2607),
            Map.entry("nomi_antigrav", 2608),
            Map.entry("nomi_seraphim_barrage", 2609),
            Map.entry("nomi_mother_flame", 2610),
            Map.entry("nori_mount_charge", 2611),
            Map.entry("nori_pacifista_beam", 2612),
            Map.entry("nori_salvo", 2613),
            Map.entry("nori_hijack", 2614),
            Map.entry("nori_titan_mount", 2615),
            Map.entry("noro_beam", 2616),
            Map.entry("noro_megaton", 2617),
            Map.entry("noro_sword", 2618),
            Map.entry("noro_mirror_field", 2619),
            Map.entry("noro_kyubi_dome", 2620),
            Map.entry("nui_stitch", 2621),
            Map.entry("nui_tontatta_dash", 2622),
            Map.entry("nui_needles", 2623),
            Map.entry("nui_patchwork", 2624),
            Map.entry("nui_grand_seam", 2625),
            Map.entry("ope_shambles", 2055),
            Map.entry("ope_injection", 2108),
            Map.entry("ope_room", 2054),
            Map.entry("ope_takt", 2154),
            Map.entry("ope_gamma", 2056),
            Map.entry("ope_puncture", 2109),
            Map.entry("ori_awase", 2626),
            Map.entry("ori_shackles", 2627),
            Map.entry("ori_cage_guard", 2628),
            Map.entry("ori_bind_dash", 2629),
            Map.entry("ori_prison", 2630),
            Map.entry("oshi_tunnel", 2631),
            Map.entry("oshi_harpoon", 2632),
            Map.entry("oshi_earth_wall", 2633),
            Map.entry("oshi_pillars", 2634),
            Map.entry("oshi_tectonic", 2635),
            Map.entry("pamu_met_punc", 2636),
            Map.entry("pamu_catapult", 2637),
            Map.entry("pamu_hair_needles", 2638),
            Map.entry("pamu_landmines", 2639),
            Map.entry("pamu_rock_fest", 2640),
            Map.entry("pero_arrows", 2641),
            Map.entry("pero_wall", 2642),
            Map.entry("pero_wave", 2643),
            Map.entry("pero_slug", 2644),
            Map.entry("pero_maiden", 2645),
            Map.entry("poke_mallet", 2646),
            Map.entry("poke_arsenal", 2647),
            Map.entry("poke_stash_heal", 2648),
            Map.entry("poke_hammer_sweep", 2649),
            Map.entry("poke_grand_hammer", 2650),
            Map.entry("riki_hado_elbow", 2651),
            Map.entry("riki_galleon_lariat", 2652),
            Map.entry("riki_mountain_throw", 2653),
            Map.entry("riki_muscle_guard", 2654),
            Map.entry("riki_champion_quake", 2655),
            Map.entry("sabi_rust_touch", 2656),
            Map.entry("sabi_blade_crumble", 2657),
            Map.entry("sabi_corrosion_cloud", 2658),
            Map.entry("sabi_iron_decay", 2659),
            Map.entry("sabi_scrap_domain", 2660),
            Map.entry("shari_wheel_dash", 2661),
            Map.entry("shari_spin_punch", 2662),
            Map.entry("shari_drift_cyclone", 2663),
            Map.entry("shari_tire_grind", 2664),
            Map.entry("shari_turbo_overdrive", 2665),
            Map.entry("shibo_wring_drain", 2666),
            Map.entry("shibo_juice_slash", 2667),
            Map.entry("shibo_detox_wring", 2668),
            Map.entry("shibo_hydro_torrent", 2669),
            Map.entry("shibo_giant_absorb", 2670),
            Map.entry("shiku_feminization", 2671),
            Map.entry("shiku_sick_apples", 2672),
            Map.entry("shiku_reaper_scythe", 2673),
            Map.entry("shiku_plague_wind", 2674),
            Map.entry("shiku_pandemic_dome", 2675),
            Map.entry("shima_island_hand", 2676),
            Map.entry("shima_rock_barrage", 2677),
            Map.entry("shima_tectonic_lift", 2678),
            Map.entry("shima_island_quake", 2679),
            Map.entry("shima_island_giant", 2680),
            Map.entry("shiro_castle_cannon", 2681),
            Map.entry("shiro_castle_tank", 2682),
            Map.entry("shiro_fortress_wall", 2683),
            Map.entry("shiro_artillery_rain", 2684),
            Map.entry("shiro_big_father", 2685),
            Map.entry("soru_soul_pocus", 2686),
            Map.entry("soru_ikoku", 2687),
            Map.entry("soru_heavenly_fire", 2688),
            Map.entry("soru_fulgora", 2689),
            Map.entry("soru_misery_homies", 2690),
            Map.entry("sube_spur", 2691),
            Map.entry("sube_deflect_skin", 2692),
            Map.entry("sube_mace_swing", 2693),
            Map.entry("sube_slip_field", 2694),
            Map.entry("sube_charm_whirl", 2695),
            Map.entry("sui_ground_swim", 2696),
            Map.entry("sui_diaper_bomb", 2697),
            Map.entry("sui_shark_torpedo", 2698),
            Map.entry("sui_wall_dive", 2699),
            Map.entry("sui_nyan_suplex", 2700),
            Map.entry("suke_vanish", 2701),
            Map.entry("suke_phantom_stab", 2702),
            Map.entry("suke_hidden_bazooka", 2703),
            Map.entry("suke_invisible_slash", 2704),
            Map.entry("suke_ghost_mist", 2705),
            Map.entry("supa_sparkling_daisy", 2706),
            Map.entry("supa_spider_guard", 2707),
            Map.entry("supa_spiral_hollow", 2708),
            Map.entry("supa_atomic_spurt", 2709),
            Map.entry("supa_atomic_spar", 2710),
            Map.entry("toge_stinger_finger", 2711),
            Map.entry("toge_hedgehog", 2712),
            Map.entry("toge_sea_urchin", 2713),
            Map.entry("toge_flail", 2714),
            Map.entry("toge_doping", 2715),
            Map.entry("toki_time_leap", 2716),
            Map.entry("toki_chrono_swap", 2717),
            Map.entry("toki_future_ray", 2718),
            Map.entry("toki_time_stasis", 2719),
            Map.entry("toki_chrono_vortex", 2720),
            Map.entry("ton_10_ton_vise", 2721),
            Map.entry("ton_100_ton_press", 2722),
            Map.entry("ton_shield_weight", 2723),
            Map.entry("ton_1000_ton_meteor", 2724),
            Map.entry("ton_10000_ton_vise", 2725),
            Map.entry("toshi_age_ray", 2726),
            Map.entry("toshi_nde", 2727),
            Map.entry("toshi_youth_heal", 2728),
            Map.entry("toshi_distorted_giant", 2729),
            Map.entry("toshi_nika_future", 2730),
            Map.entry("wapu_blink", 2731),
            Map.entry("wapu_senriku_snipe", 2732),
            Map.entry("wapu_warp_swap", 2733),
            Map.entry("wapu_warp_barrage", 2734),
            Map.entry("wapu_void_ambush", 2735),
            Map.entry("wara_straw_doll", 2736),
            Map.entry("wara_straw_sword", 2737),
            Map.entry("wara_nail_barrage", 2738),
            Map.entry("wara_tarot_curse", 2739),
            Map.entry("wara_straw_man", 2740),
            Map.entry("woshu_wash_wave", 2741),
            Map.entry("woshu_hang_dry", 2742),
            Map.entry("woshu_pure_cleanse", 2743),
            Map.entry("woshu_spin_cycle", 2744),
            Map.entry("woshu_justice_laundry", 2745),
            Map.entry("yomi_soulsolid", 2078),
            Map.entry("yomi_hanauta", 2122),
            Map.entry("yomi_astral", 2167),
            Map.entry("yomi_lullaby", 2079),
            Map.entry("yomi_soulking", 2123),
            Map.entry("zushi_press", 2062),
            Map.entry("zushi_ragingtiger", 2113),
            Map.entry("zushi_float", 2157),
            Map.entry("zushi_gravwell", 2114),
            Map.entry("zushi_meteor", 2063),
            Map.entry("pink_seiryu_form", 2346),
            Map.entry("pink_seiryu_bolo", 2347),
            Map.entry("pink_seiryu_clouds", 2348),
            Map.entry("pink_seiryu_bite", 2349),
            Map.entry("pink_seiryu_wind", 2350),
            Map.entry("smile_lion_roar", 2351),
            Map.entry("smile_gazelle", 2352),
            Map.entry("smile_batman", 2353),
            Map.entry("smile_laugh", 2354),
            Map.entry("smile_chimera", 2355),
            Map.entry("uta_aria", 2356),
            Map.entry("uta_knight", 2357),
            Map.entry("uta_lullaby", 2358),
            Map.entry("uta_tot_musica", 2359),
            Map.entry("uta_world", 2360),
            Map.entry("goru_splash", 2361),
            Map.entry("goru_rain", 2362),
            Map.entry("goru_shield", 2363),
            Map.entry("goru_inferno", 2364),
            Map.entry("goru_tesoro", 2365),
            Map.entry("gasha_punch", 2366),
            Map.entry("gasha_cannons", 2367),
            Map.entry("gasha_magnet", 2368),
            Map.entry("gasha_meteor", 2369),
            Map.entry("gasha_colossus", 2370),
            Map.entry("moa_speed100", 2371),
            Map.entry("moa_rock100", 2372),
            Map.entry("moa_cannon100", 2373),
            Map.entry("moa_punch100", 2374),
            Map.entry("moa_overdrive", 2375)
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
     * Công tắc điều khiển Gear thống nhất (Ô thứ 5 duy nhất của Gomu Gomu — giới hạn tối đa 5 vật phẩm kích hoạt!).
     * - Chuột phải / Chạm giữ: Bật hoặc Tắt Gear (duy trì vĩnh viễn, 0 Stamina).
     * - Shift + Chuột phải: Chuyển đổi Gear tiếp theo đã mở khóa (Gear 2 -> 3 -> 4 Boundman -> 4 Snakeman -> 5 Nika).
     */
    public ItemStack createGomuGearControllerItem(PlayerProfile profile, int maxUnlockedGear) {
        int activeGear = profile != null ? profile.getActiveGomuGear() : 1;
        boolean activeSnake = profile != null && profile.isGomuSnakeman();
        int prefGear = profile != null ? Math.max(2, Math.min(maxUnlockedGear, profile.getPreferredGomuGear())) : Math.max(2, maxUnlockedGear);
        boolean prefSnake = profile != null && profile.isPreferredGomuSnakeman() && prefGear == 4;

        Material mat;
        String cfgKey;
        String modelPath;
        String displayTitle;
        NamedTextColor titleColor;
        String activeSummary;

        if (activeGear == 2) {
            mat = Material.REDSTONE;
            cfgKey = "gear2";
            modelPath = "gomu_gear2";
            displayTitle = "★ GEAR 2: HƠI NƯỚC [ĐANG BẬT]";
            titleColor = NamedTextColor.RED;
            activeSummary = "Đang dùng 4 chiêu Gear 2 (Jet Pistol / Gatling / Bazooka / Red Hawk).";
        } else if (activeGear == 3) {
            mat = Material.IRON_INGOT;
            cfgKey = "gear3";
            modelPath = "gomu_gear3";
            displayTitle = "★ GEAR 3: BÓNG XƯƠNG [ĐANG BẬT]";
            titleColor = NamedTextColor.GOLD;
            activeSummary = "Đang dùng 4 chiêu Gear 3 (Gigant / Elephant / Thor / Red Roc).";
        } else if (activeGear == 4 && activeSnake) {
            mat = Material.AMETHYST_SHARD;
            cfgKey = "gear4_snakeman";
            modelPath = "gomu_gear4_snake";
            displayTitle = "★ GEAR 4: SNAKEMAN [ĐANG BẬT]";
            titleColor = NamedTextColor.LIGHT_PURPLE;
            activeSummary = "Đang dùng 4 chiêu Snakeman (Jet Culverin / Black Mamba / Python / King Cobra).";
        } else if (activeGear == 4) {
            mat = Material.NETHERITE_INGOT;
            cfgKey = "gear4_boundman";
            modelPath = "gomu_gear4";
            displayTitle = "★ GEAR 4: BOUNDMAN [ĐANG BẬT]";
            titleColor = NamedTextColor.DARK_RED;
            activeSummary = "Đang dùng 4 chiêu Boundman (Kong Gun / Rhino / Leo Bazooka / King Kong Gun).";
        } else if (activeGear == 5) {
            mat = Material.BLAZE_ROD;
            cfgKey = "gear5_nika";
            modelPath = "gomu_gear5";
            displayTitle = "☀ GEAR 5: THẦN MẶT TRỜI NIKA [ĐANG BẬT]";
            titleColor = NamedTextColor.WHITE;
            activeSummary = "Đang dùng 4 chiêu Gear 5 (Dawn Pistol / Kaminari / Gigant / Bajrang Gun).";
        } else {
            mat = Material.SLIME_BALL;
            cfgKey = "gear_off";
            modelPath = "gomu_gear_off";
            String prefLabel = switch (prefGear) {
                case 2 -> "Gear 2";
                case 3 -> "Gear 3";
                case 4 -> prefSnake ? "Gear 4 Snakeman" : "Gear 4 Boundman";
                default -> "Gear 5 Nika";
            };
            displayTitle = "⚙ CÔNG TẮC GEAR [TẮT • Sẵn sàng: " + prefLabel + "]";
            titleColor = NamedTextColor.YELLOW;
            activeSummary = "Đang ở dạng Gomu Cơ Bản (Gear 1) • Bấm để bật " + prefLabel + ".";
        }

        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(displayTitle, titleColor, TextDecoration.BOLD)
                    .decoration(TextDecoration.ITALIC, false));
            java.util.List<Component> lore = new java.util.ArrayList<>();
            lore.add(Component.text(activeSummary, NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false));
            lore.add(Component.text("Gear đã mở khóa: Gear 2" + (maxUnlockedGear >= 5 ? " → Gear 5 Nika" : (maxUnlockedGear > 2 ? " → Gear " + maxUnlockedGear : "")), NamedTextColor.AQUA)
                    .decoration(TextDecoration.ITALIC, false));
            lore.add(Component.text("• [Chuột phải / PE: Chạm giữ]: Bật / Tắt Gear (Vĩnh viễn · 0 Stamina)", NamedTextColor.GREEN)
                    .decoration(TextDecoration.ITALIC, false));
            lore.add(Component.text("• [Shift + Chuột phải]: Chuyển đổi Gear & tự đổi 4 chiêu Hotbar!", NamedTextColor.GOLD)
                    .decoration(TextDecoration.ITALIC, false));
            lore.add(Component.text("• Lệnh nhanh: /fruit gear <1|2|3|4|4s|5|off>", NamedTextColor.GRAY)
                    .decoration(TextDecoration.ITALIC, false));
            meta.lore(lore);
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);

            int cmd = resolveCmd("custom-model-data.gomu-gears." + cfgKey, DEFAULT_GOMU_GEAR_CMDS.getOrDefault(cfgKey, 3421));
            applyResourcePackModel(meta, cmd, modelPath);

            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            pdc.set(keyItemRole, PersistentDataType.STRING, "GOMU_GEAR");
            pdc.set(keyFruitId, PersistentDataType.STRING, "gomu_gomu");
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
                    Component.text("Tra cứu toàn bộ 141 Trái Ác Quỷ One Piece theo hệ.", NamedTextColor.WHITE)
                            .decoration(TextDecoration.ITALIC, false),
                    Component.text("100% (141 trái · 727 chiêu) đang kích hoạt!", NamedTextColor.GREEN)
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
