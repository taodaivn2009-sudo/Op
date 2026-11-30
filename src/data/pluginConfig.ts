import { PLAYABLE_FRUITS } from './pdfFruitsCatalog';

export interface PluginConfig {
  pluginName: string;
  pluginVersion: string;
  paperApiVersion: string;
  autoResolvePaper263: boolean;
  chatPrefix: string;
  maxStamina: number;
  staminaRegenPerSec: number;
  armamentDrainPerSec: number;
  armamentDamageMultiplier: number;
  armamentDamageReduction: number;
  observationMaxDodges: number;
  observationRadarRange: number;
  conquerorCooldownSec: number;
  conquerorRadius: number;
  conquerorStaminaCost: number;
  waterSinkStrength: number;
  giveEncyclopediaBookOnJoin: boolean;
  giveHakiToggleItemsOnJoin: boolean;
  giveCreativeRemoverInCreative: boolean;
  useItemModelComponent: boolean;
  uniqueFruitsPerServer: boolean;
  blockDestructionEnabled: boolean;
  blockDestructionHeavySkills: boolean;
  blockDestructionSwordSlashes: boolean;
  blockDestructionMaxPerCast: number;
  hakiCmds: {
    armament: number;
    observation: number;
    conqueror: number;
    book: number;
    fruitRemover: number;
    seaprismEssence: number;
    conquerorScroll: number;
  };
  weaponCmds: {
    pirateDagger: number;
    flintlockPistol: number;
    marineMusket: number;
    leadBullet: number;
  };
  raceCmds: {
    raceSkill1: number;
    raceSkill2: number;
    raceSkill3: number;
    raceAwakening: number;
    raceRerollTicket: number;
    raceMaterial: number;
    raceFlameToggle: number;
  };
  gomuGearCmds: {
    gearOff: number;
    gear2: number;
    gear3: number;
    gear4Boundman: number;
    gear4Snakeman: number;
    gear5Nika: number;
  };
  fruitCmds: Record<string, number>;
  skillCmds: Record<string, number>;
}

export function buildDefaultPluginConfig(): PluginConfig {
  const fruitCmds: Record<string, number> = {};
  const skillCmds: Record<string, number> = {};

  for (const entry of PLAYABLE_FRUITS) {
    if (!entry.playable) continue;
    fruitCmds[entry.playable.fruitId] = entry.playable.defaultFruitCmd;
    for (const sk of entry.playable.skills) {
      skillCmds[sk.id] = sk.defaultCmd;
    }
  }

  return {
    pluginName: 'OnePieceFruits',
    pluginVersion: '1.0.0',
    paperApiVersion: '26.3.build.265-stable',
    autoResolvePaper263: true,
    chatPrefix: '[OnePiece]',
    maxStamina: 100,
    staminaRegenPerSec: 8,
    armamentDrainPerSec: 5,
    armamentDamageMultiplier: 1.35,
    armamentDamageReduction: 0.25,
    observationMaxDodges: 3,
    observationRadarRange: 32,
    conquerorCooldownSec: 45,
    conquerorRadius: 12,
    conquerorStaminaCost: 45,
    waterSinkStrength: 0.14,
    giveEncyclopediaBookOnJoin: true,
    giveHakiToggleItemsOnJoin: true,
    giveCreativeRemoverInCreative: true,
    useItemModelComponent: false,
    uniqueFruitsPerServer: true,
    blockDestructionEnabled: true,
    blockDestructionHeavySkills: true,
    blockDestructionSwordSlashes: true,
    blockDestructionMaxPerCast: 180,
    hakiCmds: {
      armament: 3001,
      observation: 3002,
      conqueror: 3003,
      book: 3100,
      fruitRemover: 3101,
      seaprismEssence: 3102,
      conquerorScroll: 3103,
    },
    weaponCmds: {
      pirateDagger: 3201,
      flintlockPistol: 3202,
      marineMusket: 3203,
      leadBullet: 3204,
    },
    raceCmds: {
      raceSkill1: 3301,
      raceSkill2: 3302,
      raceSkill3: 3303,
      raceAwakening: 3304,
      raceRerollTicket: 3305,
      raceMaterial: 3306,
      raceFlameToggle: 3307,
    },
    gomuGearCmds: {
      gearOff: 3421,
      gear2: 2053,
      gear3: 2151,
      gear4Boundman: 2152,
      gear4Snakeman: 3422,
      gear5Nika: 2153,
    },
    fruitCmds,
    skillCmds,
  };
}
