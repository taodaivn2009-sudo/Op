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
