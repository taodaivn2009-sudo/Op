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
  for (const token of ['gomu_gear5', '45_000L', 'KAMINARI', 'GIGANT', 'BAJRANG GUN', 'forceRefresh']) {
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
  assert.equal(cmd.includes('GEAR 5: THẦN MẶT TRỜI NIKA'), true);
});

test('all 216 Java 26.3, Bedrock PE & Geyser textures use safe 2D flat base items with valid models, manifest, and synced Java code', async () => {
  const { buildResourcePackBundle } = await import('./resourcePackFiles');
  const config = buildDefaultPluginConfig();
  const bundle = buildResourcePackBundle(config);

  assert.equal(bundle.assets.length, 216, `Expected 216 texture assets, got ${bundle.assets.length}`);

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
  assert.equal(mappedNames.size, 216);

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
    'src/main/java/com/onepiece/fruits/book/EncyclopediaGUI.java',
    'src/main/java/com/onepiece/fruits/fruit/LogiaFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ZoanFruits.java',
    'src/main/java/com/onepiece/fruits/fruit/ParameciaFruits.java',
    'src/main/java/com/onepiece/fruits/manager/FruitManager.java',
    'src/main/java/com/onepiece/fruits/listener/WorldLootListener.java',
    'src/main/java/com/onepiece/fruits/manager/StructureManager.java',
    'src/main/resources/plugin.yml',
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


