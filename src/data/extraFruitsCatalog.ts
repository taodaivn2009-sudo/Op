import type { PlayableFruitSpec, PlayableSkillSpec } from './pdfFruitsCatalog';
import type { ExtraFruitDef, ExtraSkillArchetype } from './extraFruitsTypes';
import { EXTRA_FRUITS_PART1 } from './extraFruitsPart1';
import { EXTRA_FRUITS_PART2A1 } from './extraFruitsPart2A1';
import { EXTRA_FRUITS_PART2A2 } from './extraFruitsPart2A2';
import { EXTRA_FRUITS_PART2B } from './extraFruitsPart2B';
import { EXTRA_FRUITS_PART2C } from './extraFruitsPart2C';

/**
 * All 109 newly designed playable Devil Fruits (545 individually crafted canon skills),
 * bringing the plugin from 32 -> 141 fully playable fruits (100% of the One Piece Encyclopedia).
 */
export const EXTRA_FRUITS: ExtraFruitDef[] = [
  ...EXTRA_FRUITS_PART1,
  ...EXTRA_FRUITS_PART2A1,
  ...EXTRA_FRUITS_PART2A2,
  ...EXTRA_FRUITS_PART2B,
  ...EXTRA_FRUITS_PART2C,
];

export const JAVA_GROUP_FILE_PATH: Record<ExtraFruitDef['javaGroup'], string> = {
  extra_logia: 'src/main/java/com/onepiece/fruits/fruit/ExtraLogiaFruits.java',
  extra_zoan: 'src/main/java/com/onepiece/fruits/fruit/ExtraZoanFruits.java',
  extra_paramecia_a: 'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsA.java',
  extra_paramecia_b: 'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsB.java',
  extra_paramecia_c: 'src/main/java/com/onepiece/fruits/fruit/ExtraParameciaFruitsC.java',
  special_movie: 'src/main/java/com/onepiece/fruits/fruit/SpecialMovieFruits.java',
};

export const EXTRA_FRUIT_CMDS: Record<string, number> = {};
export const EXTRA_SKILL_CMDS: Record<string, number> = {};
export const EXTRA_PLAYABLE_FRUITS_MAP: Record<string, PlayableFruitSpec> = {};
export const EXTRA_FRUIT_VISUALS: Record<string, ExtraFruitDef['visual']> = {};
export const EXTRA_SKILL_ARCHETYPES: Record<string, ExtraSkillArchetype> = {};

let nextFruitCmd = 1033;
let nextSkillCmd = 2201;

for (const fruit of EXTRA_FRUITS) {
  const fruitCmd = nextFruitCmd++;
  EXTRA_FRUIT_CMDS[fruit.fruitId] = fruitCmd;
  EXTRA_FRUIT_VISUALS[fruit.fruitId] = fruit.visual;

  const playableSkills: PlayableSkillSpec[] = fruit.skills.map((sk) => {
    const skillCmd = nextSkillCmd++;
    EXTRA_SKILL_CMDS[sk.id] = skillCmd;
    EXTRA_SKILL_ARCHETYPES[sk.id] = sk.archetype;
    return {
      id: sk.id,
      name: sk.name,
      description: sk.description,
      damage: sk.damage,
      cooldownSec: sk.cooldownSec,
      staminaCost: sk.staminaCost,
      material: sk.material,
      defaultCmd: skillCmd,
    };
  });

  EXTRA_PLAYABLE_FRUITS_MAP[fruit.japaneseName] = {
    fruitId: fruit.fruitId,
    javaClassFile: JAVA_GROUP_FILE_PATH[fruit.javaGroup],
    fruitMaterial: fruit.fruitMaterial,
    defaultFruitCmd: fruitCmd,
    passiveSummary: fruit.passiveSummary,
    skills: playableSkills,
  };
}
