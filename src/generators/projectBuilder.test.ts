import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { buildDefaultPluginConfig } from '../data/pluginConfig';
import { buildFullProject } from './projectBuilder';

function walkJavaFiles(dir: string): string[] {
  const results: string[] = [];
  for (const entry of fs.readdirSync(dir, { withFileTypes: true })) {
    const full = path.join(dir, entry.name);
    if (entry.isDirectory()) {
      results.push(...walkJavaFiles(full));
    } else if (entry.isFile() && entry.name.endsWith('.java')) {
      results.push(full);
    }
  }
  return results;
}

test('generated project includes RaceManager.java with valid PaperMC 26.3 Sound.ENTITY_WOLF_GROWL', () => {
  const config = buildDefaultPluginConfig();
  const files = buildFullProject(config);
  const raceManager = files.find((f) => f.path.endsWith('/RaceManager.java'));
  assert.ok(raceManager, 'Expected generated RaceManager.java');
  assert.equal(
    raceManager.content.includes('Sound.ENTITY_WOLF_HOWL'),
    false,
    'Generated RaceManager.java must not reference invalid Sound.ENTITY_WOLF_HOWL'
  );
  assert.equal(
    raceManager.content.includes('Sound.ENTITY_WOLF_GROWL'),
    true,
    'Generated RaceManager.java must use valid Sound.ENTITY_WOLF_GROWL for Sulong'
  );
});

test('on-disk Java sources contain zero invalid Sound.ENTITY_WOLF_HOWL references', () => {
  const javaRoot = path.resolve(process.cwd(), 'src/main/java');
  const javaFiles = walkJavaFiles(javaRoot);
  assert.ok(javaFiles.length >= 40, `Expected at least 40 Java source files, found ${javaFiles.length}`);
  for (const filePath of javaFiles) {
    const content = fs.readFileSync(filePath, 'utf8');
    assert.equal(
      content.includes('Sound.ENTITY_WOLF_HOWL'),
      false,
      `${filePath} must not reference non-existent Sound.ENTITY_WOLF_HOWL`
    );
  }
  const diskRaceManager = fs.readFileSync(
    path.resolve(javaRoot, 'com/onepiece/fruits/manager/RaceManager.java'),
    'utf8'
  );
  assert.equal(
    diskRaceManager.includes('Sound.ENTITY_WOLF_GROWL'),
    true,
    'On-disk RaceManager.java must use Sound.ENTITY_WOLF_GROWL'
  );
});

test('GitHub Actions workflows use Node 24 compatible action versions (no @v4 checkout/setup-node/upload-artifact)', () => {
  const diskWorkflow = fs.readFileSync(
    path.resolve(process.cwd(), '.github/workflows/build-jar.yml'),
    'utf8'
  );
  for (const deprecated of ['actions/checkout@v4', 'actions/setup-node@v4', 'actions/upload-artifact@v4']) {
    assert.equal(
      diskWorkflow.includes(deprecated),
      false,
      `.github/workflows/build-jar.yml should not use deprecated ${deprecated}`
    );
  }
  assert.equal(diskWorkflow.includes('actions/checkout@v6'), true);
  assert.equal(diskWorkflow.includes('actions/setup-node@v6'), true);
  assert.equal(diskWorkflow.includes('actions/upload-artifact@v6'), true);

  const generatedFiles = buildFullProject(buildDefaultPluginConfig());
  const generatedWorkflow = generatedFiles.find((f) => f.path.startsWith('.github/workflows/'));
  assert.ok(generatedWorkflow, 'Expected generated GitHub Actions workflow');
  assert.equal(generatedWorkflow.content.includes('actions/checkout@v4'), false);
  assert.equal(generatedWorkflow.content.includes('actions/upload-artifact@v4'), false);
  assert.equal(generatedWorkflow.content.includes('actions/checkout@v6'), true);
  assert.equal(generatedWorkflow.content.includes('actions/upload-artifact@v6'), true);
});

test('3D transformations (BlockDisplay, TextDisplay, synced glow) and Gear 5 Nika stay 100% in sync between disk and generated project', () => {
  const generatedFiles = buildFullProject(buildDefaultPluginConfig());
  const byPath = new Map(generatedFiles.map((f) => [f.path, f.content]));

  const syncedPaths = [
    'src/main/java/com/onepiece/fruits/manager/ScoreboardManager.java',
    'src/main/java/com/onepiece/fruits/manager/VisualAuraManager.java',
    'src/main/java/com/onepiece/fruits/fruit/SkillEffects.java',
    'src/main/java/com/onepiece/fruits/fruit/ParameciaFruits.java',
    'src/main/java/com/onepiece/fruits/manager/FruitManager.java',
    'src/main/java/com/onepiece/fruits/listener/PlayerLifecycleListener.java',
    'src/main/java/com/onepiece/fruits/listener/CombatListener.java',
    'src/main/java/com/onepiece/fruits/task/PassiveTickTask.java',
    'src/main/java/com/onepiece/fruits/command/FruitCommand.java',
  ];

  for (const relPath of syncedPaths) {
    const diskContent = fs.readFileSync(path.resolve(process.cwd(), relPath), 'utf8');
    const genContent = byPath.get(relPath);
    assert.ok(genContent, `Expected generated file ${relPath}`);
    assert.equal(genContent, diskContent, `Generated ${relPath} must match on-disk source byte-for-byte`);
  }

  const visual = byPath.get('src/main/java/com/onepiece/fruits/manager/VisualAuraManager.java')!;
  for (const token of [
    'BlockDisplay',
    'TextDisplay',
    'Display.Brightness',
    'syncPlayerGlowColor',
    'player.setGlowing(true)',
    'forceRefresh',
    'announceTransformation',
    'cleanupPlayer',
    'gomu_gear5',
    'zoan_tori_phoenix',
    'zoan_uo_seiryu',
    'zoan_hito_daibutsu',
    'race_sulong',
  ]) {
    assert.equal(visual.includes(token), true, `VisualAuraManager.java missing ${token}`);
  }

  const scoreboard = byPath.get('src/main/java/com/onepiece/fruits/manager/ScoreboardManager.java')!;
  assert.equal(scoreboard.includes('syncPlayerGlowColor'), true);
  assert.equal(scoreboard.includes('clearPlayerGlow'), true);

  const paramecia = byPath.get('src/main/java/com/onepiece/fruits/fruit/ParameciaFruits.java')!;
  for (const token of ['GOMU_GEAR5_MASTERY', 'getGomuSkillIdsForGear', 'gomu_dawn_pistol', 'gomu_kaminari', 'gomu_gigant', 'gomu_bajrang']) {
    assert.equal(paramecia.includes(token), true, `ParameciaFruits.java missing ${token}`);
  }

  const passive = byPath.get('src/main/java/com/onepiece/fruits/task/PassiveTickTask.java')!;
  assert.equal(passive.includes('BLOCK_NOTE_BLOCK_BASEDRUM'), true);
  assert.equal(passive.includes('forceRefresh'), true);

  const combat = byPath.get('src/main/java/com/onepiece/fruits/listener/CombatListener.java')!;
  assert.equal(combat.includes('TOON FORCE'), true);
  assert.equal(combat.includes('ENTITY_SLIME_SQUISH'), true);

  const cmd = byPath.get('src/main/java/com/onepiece/fruits/command/FruitCommand.java')!;
  assert.equal(cmd.includes('case "gear" -> handleGear'), true);
  assert.equal(cmd.includes('fruitManager.setGomuGear'), true);
});

test('all 892 Java 26.3, Bedrock PE & Geyser textures use safe 2D flat base items with valid models, manifest, and synced Java code', async () => {
  const { buildResourcePackBundle } = await import('./resourcePackFiles');
  const config = buildDefaultPluginConfig();
  const bundle = buildResourcePackBundle(config);

  assert.equal(bundle.assets.length, 892, `Expected 892 texture assets, got ${bundle.assets.length}`);

  const FORBIDDEN_MATERIALS = new Set([
    'ANVIL', 'BEACON', 'BELL', 'BLUE_ICE', 'BONE_BLOCK', 'CAMPFIRE', 'COBBLESTONE',
    'COBWEB', 'CRYING_OBSIDIAN', 'DEAD_BUSH', 'ENCHANTED_GOLDEN_APPLE', 'END_CRYSTAL',
    'END_ROD', 'FIRE_CORAL', 'GLASS', 'GOLD_BLOCK', 'ICE', 'LIGHTNING_ROD',
    'LIGHT_BLUE_STAINED_GLASS', 'LIME_STAINED_GLASS', 'LINGERING_POTION', 'MAGMA_BLOCK',
    'OBSIDIAN', 'OCELOT_SPAWN_EGG', 'PACKED_ICE', 'PINK_PETALS', 'POINTED_DRIPSTONE',
    'POLISHED_BLACKSTONE', 'POWDER_SNOW_BUCKET', 'RED_SAND', 'RED_TULIP', 'RESPAWN_ANCHOR',
    'ROSE_BUSH', 'SAND', 'SANDSTONE', 'SHIELD', 'SLIME_BLOCK', 'SNOW_BLOCK', 'SOUL_CAMPFIRE',
    'SOUL_LANTERN', 'SOUL_SAND', 'SOUL_TORCH', 'SUNFLOWER', 'TNT', 'TRIDENT', 'WHITE_WOOL',
    'WITHER_SKELETON_SKULL',
  ]);

  const seenMatCmd = new Set<string>();
  const javaPathSet = new Set(bundle.javaPackFiles.map((f) => f.relativePath));
  const bedrockPathSet = new Set(bundle.bedrockPackFiles.map((f) => f.relativePath));

  for (const asset of bundle.assets) {
    assert.equal(
      FORBIDDEN_MATERIALS.has(asset.material),
      false,
      `Asset ${asset.key} uses Geyser/Java-unsafe material ${asset.material}`
    );
    assert.ok(asset.customModelData > 0, `Asset ${asset.key} must have positive customModelData`);
    const matCmdKey = `${asset.material}:${asset.customModelData}`;
    assert.equal(seenMatCmd.has(matCmdKey), false, `Duplicate material+CMD pair ${matCmdKey}`);
    seenMatCmd.add(matCmdKey);

    assert.ok(asset.pngBytes.length > 60, `Asset ${asset.key} PNG bytes unexpectedly small`);
    // Valid PNG magic header 89 50 4E 47
    assert.equal(asset.pngBytes[0], 0x89);
    assert.equal(asset.pngBytes[1], 0x50);
    assert.equal(asset.pngBytes[2], 0x4e);
    assert.equal(asset.pngBytes[3], 0x47);

    assert.ok(javaPathSet.has(`assets/minecraft/items/${asset.material.toLowerCase()}.json`));
    assert.ok(javaPathSet.has(`assets/onepiece/items/${asset.key}.json`));
    assert.ok(javaPathSet.has(`assets/onepiece/models/item/${asset.key}.json`));
    assert.ok(javaPathSet.has(`assets/onepiece/textures/item/${asset.key}.png`));
    assert.ok(bedrockPathSet.has(`textures/items/${asset.key}.png`));
  }

  // Verify Java 26.3 range_dispatch files have exact upper-bound fallback resets
  const dispatchFiles = bundle.javaPackFiles.filter((f) => f.relativePath.startsWith('assets/minecraft/items/'));
  assert.equal(dispatchFiles.length, bundle.materialCount);
  for (const df of dispatchFiles) {
    const parsed = JSON.parse(String(df.content));
    assert.equal(parsed.model.type, 'minecraft:range_dispatch');
    assert.equal(parsed.model.property, 'minecraft:custom_model_data');
    assert.equal(parsed.model.index, 0);
    assert.ok(parsed.model.fallback.model.startsWith('minecraft:item/'));
    const entries = parsed.model.entries as Array<{ threshold: number; model: { model: string } }>;
    assert.ok(entries.length >= 2, `${df.relativePath} must include upper-bound reset entry`);
    assert.equal(
      entries[entries.length - 1].model.model,
      parsed.model.fallback.model,
      `${df.relativePath} last range_dispatch entry must reset to vanilla fallback`
    );
  }

  // Verify Bedrock manifest versions are identical and bumped to [2, 1, 0]
  const manifestRaw = bundle.bedrockPackFiles.find((f) => f.relativePath === 'manifest.json')?.content;
  assert.ok(manifestRaw);
  const manifest = JSON.parse(String(manifestRaw));
  assert.deepEqual(manifest.header.version, [2, 1, 0]);
  assert.deepEqual(manifest.modules[0].version, [2, 1, 0]);

  // Verify Geyser mapping covers every single asset
  const geyserMap = JSON.parse(bundle.geyserMappingJson);
  const mappedNames = new Set<string>();
  for (const entries of Object.values(geyserMap.items) as Array<Array<{ name: string; icon: string }>>) {
    for (const e of entries) {
      mappedNames.add(e.name);
      assert.equal(e.icon, e.name);
    }
  }
  assert.equal(mappedNames.size, 892);

  // Verify Java 26.3 pack.mcmeta uses clean modern min_format/max_format without deprecated supported_formats
  const packMcmetaRaw = bundle.javaPackFiles.find((f) => f.relativePath === 'pack.mcmeta')?.content;
  assert.ok(packMcmetaRaw);
  const packMcmeta = JSON.parse(String(packMcmetaRaw));
  assert.deepEqual(packMcmeta.pack.min_format, [65, 0]);
  assert.deepEqual(packMcmeta.pack.max_format, [199, 0]);
  assert.equal('supported_formats' in packMcmeta.pack, false, 'pack.mcmeta must not include deprecated supported_formats on 1.21.9+/26.3');
  assert.equal('pack_format' in packMcmeta.pack, false, 'pack.mcmeta must not include conflicting legacy pack_format when min_format >= 65');

  // Verify all texture-related Java files on disk match generated project byte-for-byte
  const generatedFiles = buildFullProject(config);
  const byPath = new Map(generatedFiles.map((f) => [f.path, f.content]));
  for (const relPath of [
    'src/main/java/com/onepiece/fruits/OnePiecePlugin.java',
    'src/main/java/com/onepiece/fruits/manager/ItemFactory.java',
    'src/main/java/com/onepiece/fruits/manager/ResourcePackManager.java',
    'src/main/java/com/onepiece/fruits/command/AdminCommand.java',
    'src/main/java/com/onepiece/fruits/book/EncyclopediaCatalog.java',
    'src/main/java/com/onepiece/fruits/book/EncyclopediaGUI.java',
    'src/main/java/com/onepiece/fruits/fruit/DevilFruit.java',
    'src/main/java/com/onepiece/fruits/fruit/LogiaFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ZoanFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ParameciaFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraLogiaFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraZoanFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsA.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsB.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsC.java',
    'src/main/java/com/onepiece/fruits/fruit/SpecialMovieFruits.java',
    'src/main/java/com/onepiece/fruits/manager/FruitManager.java',
    'src/main/java/com/onepiece/fruits/listener/WorldLootListener.java',
    'src/main/java/com/onepiece/fruits/manager/StructureManager.java',
    'src/main/resources/plugin.yml',
    'src/main/resources/config.yml',
  ]) {
    const diskContent = fs.readFileSync(path.resolve(process.cwd(), relPath), 'utf8');
    assert.equal(byPath.get(relPath), diskContent, `Generated ${relPath} must match disk byte-for-byte`);
  }

  const itemFactory = byPath.get('src/main/java/com/onepiece/fruits/manager/ItemFactory.java')!;
  assert.equal(itemFactory.includes('CustomModelDataComponent'), true);
  assert.equal(itemFactory.includes('DEFAULT_SKILL_CMDS'), true);
  assert.equal(itemFactory.includes('DEFAULT_FRUIT_CMDS'), true);
  assert.equal(itemFactory.includes('refreshExistingLootTextures'), true);
  assert.equal(itemFactory.includes('applyFruitModel'), true);

  const pluginMain = byPath.get('src/main/java/com/onepiece/fruits/OnePiecePlugin.java')!;
  assert.equal(pluginMain.includes('copyDefaults(true)'), true);
  assert.equal(pluginMain.includes('resourcePackManager.shutdown()'), true);
  assert.equal(pluginMain.includes('registerBetterStructuresHook'), true);

  const worldLoot = byPath.get('src/main/java/com/onepiece/fruits/listener/WorldLootListener.java')!;
  assert.equal(worldLoot.includes('com.magmaguy.betterstructures.api.ChestFillEvent'), true);
  assert.equal(worldLoot.includes('getSnapshotInventory'), true);
  assert.equal(worldLoot.includes('better-structures.fruit-chance'), true);
  assert.equal(worldLoot.includes('better-structures.seaprism-chance'), true);

  const structureMgr = byPath.get('src/main/java/com/onepiece/fruits/manager/StructureManager.java')!;
  assert.equal(structureMgr.includes('getBoolean("structures.enabled", false)'), true);

  const configYml = byPath.get('src/main/resources/config.yml')!;
  assert.equal(configYml.includes('structures:\n  enabled: false'), true);
  assert.equal(configYml.includes('better-structures:\n  enabled: true'), true);

  const rpMgr = byPath.get('src/main/java/com/onepiece/fruits/manager/ResourcePackManager.java')!;
  assert.equal(rpMgr.includes('java.pack.mirrors'), true);
  assert.equal(rpMgr.includes('tryNextMirrorOrFail'), true);
  assert.equal(rpMgr.includes('isValidZip'), true);
  assert.equal(rpMgr.includes('HttpServer'), true);

  const encGui = byPath.get('src/main/java/com/onepiece/fruits/book/EncyclopediaGUI.java')!;
  assert.equal(encGui.includes('applyFruitModel'), true);

  const diskWorkflow = fs.readFileSync(path.resolve(process.cwd(), '.github/workflows/build-jar.yml'), 'utf8');
  assert.equal(diskWorkflow.includes('pack-cdn'), true, 'build-jar.yml must publish zero-redirect pack-cdn mirror');
  assert.equal(diskWorkflow.includes('raw.githubusercontent.com'), true, 'build-jar.yml must include raw.githubusercontent.com mirror');
  assert.equal(diskWorkflow.includes('cdn.jsdelivr.net'), true, 'build-jar.yml must include jsDelivr CDN mirror');
  assert.equal(diskWorkflow.includes('java.pack.mirrors='), true, 'build-jar.yml must embed java.pack.mirrors into pack-meta.properties');
});

test('all 141 PDF Devil Fruits are 100% playable with >=5 unique canon skills each, valid Java classes, and PaperMC 26.3 safe constants', async () => {
  const { ENCYCLOPEDIA_FRUITS, PLAYABLE_FRUITS } = await import('../data/pdfFruitsCatalog');

  assert.equal(ENCYCLOPEDIA_FRUITS.length, 141, `Expected 141 encyclopedia fruits, got ${ENCYCLOPEDIA_FRUITS.length}`);
  assert.equal(PLAYABLE_FRUITS.length, 141, `Expected 141 playable fruits (100% coverage), got ${PLAYABLE_FRUITS.length}`);

  const fruitIds = new Set<string>();
  const skillIds = new Set<string>();
  let totalSkills = 0;

  for (const entry of ENCYCLOPEDIA_FRUITS) {
    assert.ok(entry.playable, `Fruit "${entry.japaneseName}" must be playable`);
    const p = entry.playable;
    assert.equal(fruitIds.has(p.fruitId), false, `Duplicate fruitId ${p.fruitId}`);
    fruitIds.add(p.fruitId);
    assert.ok(p.skills.length >= 5, `Fruit "${entry.japaneseName}" has only ${p.skills.length} skills (minimum 5 required)`);
    for (const sk of p.skills) {
      assert.equal(skillIds.has(sk.id), false, `Duplicate skillId ${sk.id}`);
      skillIds.add(sk.id);
      totalSkills++;
    }
  }

  assert.equal(fruitIds.size, 141);
  assert.equal(totalSkills, 727);

  // Verify FruitManager registers all 9 fruit classes and ItemFactory has all 141 fruits & 727 skills
  const fmDisk = fs.readFileSync(
    path.resolve(process.cwd(), 'src/main/java/com/onepiece/fruits/manager/FruitManager.java'),
    'utf8'
  );
  for (const cls of [
    'LogiaFruits.createAll()',
    'ExtraLogiaFruits.createAll()',
    'ZoanFruits.createAll()',
    'ExtraZoanFruits.createAll()',
    'ParameciaFruits.createAll()',
    'ExtraParameciaFruitsA.createAll()',
    'ExtraParameciaFruitsB.createAll()',
    'ExtraParameciaFruitsC.createAll()',
    'SpecialMovieFruits.createAll()',
  ]) {
    assert.equal(fmDisk.includes(cls), true, `FruitManager.java missing registration ${cls}`);
  }

  const itemFactoryDisk = fs.readFileSync(
    path.resolve(process.cwd(), 'src/main/java/com/onepiece/fruits/manager/ItemFactory.java'),
    'utf8'
  );
  for (const fid of fruitIds) {
    assert.equal(itemFactoryDisk.includes(`Map.entry("${fid}",`), true, `ItemFactory missing fruit CMD entry for ${fid}`);
  }
  for (const sid of skillIds) {
    assert.equal(itemFactoryDisk.includes(`Map.entry("${sid}",`), true, `ItemFactory missing skill CMD entry for ${sid}`);
  }

  // Static brace-balance & forbidden enum check across all 6 new Java fruit classes on disk
  for (const relPath of [
    'src/main/java/com/onepiece/fruits/fruit/ExtraLogiaFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraZoanFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsA.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsB.java',
    'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsC.java',
    'src/main/java/com/onepiece/fruits/fruit/SpecialMovieFruits.java',
  ]) {
    const src = fs.readFileSync(path.resolve(process.cwd(), relPath), 'utf8');
    let depth = 0;
    let inString = false;
    for (let i = 0; i < src.length; i++) {
      const ch = src[i];
      if (ch === '"' && src[i - 1] !== '\\') {
        inString = !inString;
      } else if (!inString) {
        if (ch === '{') depth++;
        else if (ch === '}') depth--;
      }
      assert.ok(depth >= 0, `Unmatched closing brace in ${relPath}`);
    }
    assert.equal(depth, 0, `Unbalanced braces in ${relPath} (final depth=${depth})`);
    assert.equal(src.includes('PotionEffectType.LUCK'), false, `${relPath} must not use PotionEffectType.LUCK`);
    assert.equal(src.includes('Sound.ENTITY_WOLF_HOWL'), false, `${relPath} must not use Sound.ENTITY_WOLF_HOWL`);
  }

  // Verify CombatListener supports Bara Bara slash immunity
  const combatDisk = fs.readFileSync(
    path.resolve(process.cwd(), 'src/main/java/com/onepiece/fruits/listener/CombatListener.java'),
    'utf8'
  );
  assert.equal(combatDisk.includes('isImmuneToSlashing()'), true, 'CombatListener must check isImmuneToSlashing() for Bara Bara');
});

test('Gomu Gomu 5-slot permanent Gear toggle, unique server-wide Devil Fruits, and no-drop block destruction stay synced and brace-balanced', () => {
  const config = buildDefaultPluginConfig();
  const generatedFiles = buildFullProject(config);
  const byPath = new Map(generatedFiles.map((f) => [f.path, f.content]));

  // 1. Verify Gomu Gomu strictly 5-slot permanent Gear toggle architecture
  const profileJava = byPath.get('src/main/java/com/onepiece/fruits/model/PlayerProfile.java')!;
  for (const token of ['setGomuGearPermanent', 'Long.MAX_VALUE', 'preferredGomuGear', 'grantPermanentFruitFlight']) {
    assert.equal(profileJava.includes(token), true, `PlayerProfile.java missing ${token}`);
  }

  const itemFactory = byPath.get('src/main/java/com/onepiece/fruits/manager/ItemFactory.java')!;
  for (const token of ['createGomuGearControllerItem', 'DEFAULT_GOMU_GEAR_CMDS', '"GOMU_GEAR"', 'gomu_gear_off', 'gomu_gear4_snake', 'gomu_gear5']) {
    assert.equal(itemFactory.includes(token), true, `ItemFactory.java missing ${token}`);
  }

  const skillListener = byPath.get('src/main/java/com/onepiece/fruits/listener/SkillInteractListener.java')!;
  for (const token of ['case "GOMU_GEAR"', 'handleGomuGearControllerClick', 'getRequiredGearForGomuSkill', 'getGomuSkillSlotIndex']) {
    assert.equal(skillListener.includes(token), true, `SkillInteractListener.java missing ${token}`);
  }

  const fruitManager = byPath.get('src/main/java/com/onepiece/fruits/manager/FruitManager.java')!;
  for (const token of [
    'setGomuGear',
    'handleGomuGearControllerClick',
    'placeAtSlotOrFallback',
    'createGomuGearControllerItem',
    'isUniqueFruitsEnabled',
    'isFruitOwnedByOther',
    'revokeFruitFromCurrentOwner',
    'loadInitialFruitOwners',
  ]) {
    assert.equal(fruitManager.includes(token), true, `FruitManager.java missing ${token}`);
  }

  // 2. Verify SQLite unique fruit ownership & force transfer commands
  const storageJava = byPath.get('src/main/java/com/onepiece/fruits/storage/SQLiteStorage.java')!;
  for (const token of ['FruitOwnershipRecord', 'loadAllOwnedFruitsSync', 'clearOfflinePlayerFruitSync', 'clearOfflinePlayerFruitAsync']) {
    assert.equal(storageJava.includes(token), true, `SQLiteStorage.java missing ${token}`);
  }

  const adminCmd = byPath.get('src/main/java/com/onepiece/fruits/command/AdminCommand.java')!;
  assert.equal(adminCmd.includes('isFruitOwnedByOther'), true);
  assert.equal(adminCmd.includes('assignFruit(target, fruit, false, force)'), true);

  const fruitCmd = byPath.get('src/main/java/com/onepiece/fruits/command/FruitCommand.java')!;
  assert.equal(fruitCmd.includes('isFruitOwnedByOther'), true);
  assert.equal(fruitCmd.includes('assignFruit(target, fruit, false, force)'), true);

  // 3. Verify no-drop block destruction for heavy skills and all sword slashes
  const skillEffects = byPath.get('src/main/java/com/onepiece/fruits/fruit/SkillEffects.java')!;
  for (const token of ['PROTECTED_BLOCKS', 'isProtectedFromSkillDestruction', 'destroyBlocksNoDrop', 'setType(Material.AIR, false)', 'combat.block-destruction.enabled']) {
    assert.equal(skillEffects.includes(token), true, `SkillEffects.java missing ${token}`);
  }
  assert.equal(skillEffects.includes('breakNaturally'), false, 'SkillEffects.java must never call breakNaturally (no item drops!)');

  const configYml = byPath.get('src/main/resources/config.yml')!;
  for (const token of ['unique-fruits-per-server: true', 'block-destruction:', 'heavy-skills: true', 'sword-slashes: true', 'drop-items: false', 'gomu-gears:']) {
    assert.equal(configYml.includes(token), true, `config.yml missing ${token}`);
  }

  // 4. Verify disk byte-for-byte sync & brace balance for all modified Java files
  const modifiedJavaPaths = [
    'src/main/java/com/onepiece/fruits/model/PlayerProfile.java',
    'src/main/java/com/onepiece/fruits/storage/SQLiteStorage.java',
    'src/main/java/com/onepiece/fruits/fruit/SkillEffects.java',
    'src/main/java/com/onepiece/fruits/fruit/ParameciaFruits.java',
    'src/main/java/com/onepiece/fruits/manager/FruitManager.java',
    'src/main/java/com/onepiece/fruits/manager/ItemFactory.java',
    'src/main/java/com/onepiece/fruits/listener/SkillInteractListener.java',
    'src/main/java/com/onepiece/fruits/task/PassiveTickTask.java',
    'src/main/java/com/onepiece/fruits/command/FruitCommand.java',
    'src/main/java/com/onepiece/fruits/command/PlayerCommand.java',
    'src/main/java/com/onepiece/fruits/command/AdminCommand.java',
    'src/main/java/com/onepiece/fruits/manager/SupplyDropManager.java',
    'src/main/java/com/onepiece/fruits/listener/WorldLootListener.java',
    'src/main/java/com/onepiece/fruits/manager/ScoreboardManager.java',
    'src/main/java/com/onepiece/fruits/manager/ResourcePackManager.java',
    'src/main/java/com/onepiece/fruits/manager/StructureManager.java',
  ];

  for (const relPath of modifiedJavaPaths) {
    const diskContent = fs.readFileSync(path.resolve(process.cwd(), relPath), 'utf8');
    assert.equal(byPath.get(relPath), diskContent, `Generated ${relPath} must match disk byte-for-byte`);

    let depth = 0;
    let inString = false;
    let inChar = false;
    let inLineComment = false;
    let inBlockComment = false;
    for (let i = 0; i < diskContent.length; i++) {
      const ch = diskContent[i];
      const next = i + 1 < diskContent.length ? diskContent[i + 1] : '';
      const prev = i > 0 ? diskContent[i - 1] : '';
      if (inLineComment) {
        if (ch === '\n') inLineComment = false;
        continue;
      }
      if (inBlockComment) {
        if (ch === '*' && next === '/') {
          inBlockComment = false;
          i++;
        }
        continue;
      }
      if (!inString && !inChar && ch === '/' && next === '/') {
        inLineComment = true;
        i++;
        continue;
      }
      if (!inString && !inChar && ch === '/' && next === '*') {
        inBlockComment = true;
        i++;
        continue;
      }
      if (!inChar && ch === '"' && prev !== '\\') {
        inString = !inString;
      } else if (!inString && ch === '\'' && prev !== '\\') {
        inChar = !inChar;
      } else if (!inString && !inChar) {
        if (ch === '{') depth++;
        else if (ch === '}') depth--;
      }
      assert.ok(depth >= 0, `Unmatched closing brace in ${relPath}`);
    }
    assert.equal(depth, 0, `Unbalanced braces in ${relPath} (final depth=${depth})`);
  }
});




