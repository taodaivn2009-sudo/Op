import type { FruitCategory } from './pdfFruitsCatalog';

export type ExtraRGB = [number, number, number];
export type ExtraFruitShape = 'sphere' | 'heart' | 'flame' | 'crystal' | 'melon' | 'vortex' | 'dragon' | 'crown';
export type ExtraSkillArchetype =
  | 'fist'
  | 'beam'
  | 'barrage'
  | 'meteor'
  | 'lightning'
  | 'ice'
  | 'wave'
  | 'blade'
  | 'shield'
  | 'dash'
  | 'zoan'
  | 'poison'
  | 'heart'
  | 'vortex';

export interface PotionSpec {
  type: string;
  ticks: number;
  amp: number;
}

export type SkillActionSpec =
  | {
      kind: 'beam';
      range: number;
      hitRadius: number;
      damage: number;
      knockback: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      fireTicks?: number;
      lightning?: boolean;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'barrage';
      waves: number;
      periodTicks: number;
      range: number;
      damagePerWave: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'wave';
      radius: number;
      damage: number;
      knockback: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      fireTicks?: number;
      upwardPillar?: boolean;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'dash';
      distance: number;
      teleportInstant: boolean;
      damage: number;
      particle: string;
      sound: string;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'vortex';
      range: number;
      funnelRadius: number;
      damage: number;
      liftY: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      fireTicks?: number;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'slash';
      range: number;
      arcDeg: number;
      damage: number;
      knockback: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      fireTicks?: number;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'domain';
      radius: number;
      durationTicks: number;
      damagePerPulse: number;
      pullStrength: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'orbital';
      strikes: number;
      spreadRadius: number;
      damage: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      lightning?: boolean;
      fireTicks?: number;
      effects?: PotionSpec[];
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'shield';
      durationTicks: number;
      radius: number;
      reflectDamage: number;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'meteor';
      count: number;
      damage: number;
      radius: number;
      particle: string;
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'zoan_toggle';
      formName: string;
      sound: string;
      particle: string;
    }
  | {
      kind: 'flight';
      durationMs: number;
      label: string;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'form';
      formId: string;
      durationMs: number;
      label: string;
      particle: string;
      dust?: ExtraRGB;
      sound: string;
      burstRadius: number;
      burstDamage: number;
      selfEffects?: PotionSpec[];
      activateZoanHybrid?: boolean;
    }
  | {
      kind: 'takt';
      radius: number;
      slamDamage: number;
      selfHeal: number;
    }
  | {
      kind: 'heal_bubble';
      healAmount: number;
      damage: number;
      selfEffects?: PotionSpec[];
    }
  | {
      kind: 'swap';
      range: number;
      selfEffects?: PotionSpec[];
    };

export interface ExtraSkillDef {
  id: string;
  name: string;
  description: string;
  cooldownSec: number;
  staminaCost: number;
  damage: number;
  material: string;
  archetype: ExtraSkillArchetype;
  action: SkillActionSpec;
}

export interface ExtraFruitDef {
  fruitId: string;
  japaneseName: string;
  vietnameseName: string;
  owner: string;
  category: FruitCategory;
  javaGroup: 'extra_logia' | 'extra_zoan' | 'extra_paramecia_a' | 'extra_paramecia_b' | 'extra_paramecia_c' | 'special_movie';
  fruitMaterial: string;
  passiveSummary: string;
  logiaParticle?: string;
  zoanBuffs?: PotionSpec[];
  zoanParticle?: string;
  visual: {
    primary: ExtraRGB;
    secondary: ExtraRGB;
    stem: ExtraRGB;
    shape: ExtraFruitShape;
  };
  skills: ExtraSkillDef[];
}

export const pfx = (type: string, ticks: number, amp: number): PotionSpec => ({ type, ticks, amp });
