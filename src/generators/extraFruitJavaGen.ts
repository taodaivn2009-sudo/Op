import { EXTRA_FRUITS, EXTRA_FRUIT_CMDS, EXTRA_SKILL_CMDS, JAVA_GROUP_FILE_PATH } from '../data/extraFruitsCatalog';
import type { ExtraFruitDef, ExtraRGB, ExtraSkillDef, PotionSpec, SkillActionSpec } from '../data/extraFruitsTypes';
import type { ProjectFile } from './javaCoreFiles';

function escapeJava(str: string): string {
  return str
    .replace(/\\/g, '\\\\')
    .replace(/"/g, '\\"')
    .replace(/\r/g, '\\r')
    .replace(/\n/g, '\\n');
}

function fmtNum(n: number): string {
  return Number.isInteger(n) ? `${n}.0` : String(n);
}

function fmtDust(rgb?: ExtraRGB): string {
  if (!rgb) return 'null';
  return `Color.fromRGB(${rgb[0]}, ${rgb[1]}, ${rgb[2]})`;
}

function fmtPotion(p: PotionSpec, ambient = false): string {
  return ambient
    ? `new PotionEffect(PotionEffectType.${p.type}, ${p.ticks}, ${p.amp}, true, false)`
    : `new PotionEffect(PotionEffectType.${p.type}, ${p.ticks}, ${p.amp})`;
}

function fmtVarargsPotions(list?: PotionSpec[], ambient = false): string {
  if (!list || list.length === 0) return '';
  return ', ' + list.map((p) => fmtPotion(p, ambient)).join(', ');
}

function fmtSelfEffectsBlock(selfEffects?: PotionSpec[]): string {
  if (!selfEffects || selfEffects.length === 0) return '';
  return selfEffects
    .map((e) => `p.addPotionEffect(${fmtPotion(e)});`)
    .join(' ');
}

function emitSkillActionLambda(action: SkillActionSpec): string {
  switch (action.kind) {
    case 'beam': {
      const call = `SkillEffects.fireBeam(plugin, p, prof, ${fmtNum(action.range)}, ${fmtNum(action.hitRadius)}, ${fmtNum(action.damage)}, ${fmtNum(action.knockback)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}, ${action.fireTicks ?? 0}, ${action.lightning ? 'true' : 'false'}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'barrage': {
      const call = `SkillEffects.fireBarrage(plugin, p, prof, ${action.waves}, ${action.periodTicks}, ${fmtNum(action.range)}, ${fmtNum(action.damagePerWave)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'wave': {
      const call = `SkillEffects.areaWave(plugin, p, prof, ${fmtNum(action.radius)}, ${fmtNum(action.damage)}, ${fmtNum(action.knockback)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}, ${action.fireTicks ?? 0}, ${action.upwardPillar ? 'true' : 'false'}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'dash': {
      const call = `SkillEffects.dashOrBlink(plugin, p, prof, ${fmtNum(action.distance)}, ${action.teleportInstant ? 'true' : 'false'}, ${fmtNum(action.damage)}, Particle.${action.particle}, Sound.${action.sound}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'vortex': {
      const call = `SkillEffects.fireSpiralVortex(plugin, p, prof, ${fmtNum(action.range)}, ${fmtNum(action.funnelRadius)}, ${fmtNum(action.damage)}, ${fmtNum(action.liftY)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}, ${action.fireTicks ?? 0}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'slash': {
      const call = `SkillEffects.fireSlashArc(plugin, p, prof, ${fmtNum(action.range)}, ${fmtNum(action.arcDeg)}, ${fmtNum(action.damage)}, ${fmtNum(action.knockback)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}, ${action.fireTicks ?? 0}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'domain': {
      const call = `SkillEffects.castDomainDome(plugin, p, prof, ${fmtNum(action.radius)}, ${action.durationTicks}, ${fmtNum(action.damagePerPulse)}, ${fmtNum(action.pullStrength)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'orbital': {
      const call = `SkillEffects.castOrbitalStrike(plugin, p, prof, ${action.strikes}, ${fmtNum(action.spreadRadius)}, ${fmtNum(action.damage)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}, ${action.lightning ? 'true' : 'false'}, ${action.fireTicks ?? 0}${fmtVarargsPotions(action.effects)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'shield': {
      const call = `SkillEffects.castDefenseShield(plugin, p, prof, ${action.durationTicks}, ${fmtNum(action.radius)}, ${fmtNum(action.reflectDamage)}, Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}${fmtVarargsPotions(action.selfEffects)})`;
      return `(plugin, p, prof) -> ${call}`;
    }
    case 'meteor': {
      const call = `SkillEffects.summonMeteor(plugin, p, prof, ${action.count}, ${fmtNum(action.damage)}, ${fmtNum(action.radius)}, Particle.${action.particle})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'zoan_toggle': {
      return `(plugin, p, prof) -> SkillEffects.toggleZoanForm(plugin, p, prof, "${escapeJava(action.formName)}", Sound.${action.sound}, Particle.${action.particle})`;
    }
    case 'flight': {
      const call = `SkillEffects.grantTemporaryFruitFlight(plugin, p, prof, ${action.durationMs}L, "${escapeJava(action.label)}", Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}${fmtVarargsPotions(action.selfEffects)})`;
      return `(plugin, p, prof) -> ${call}`;
    }
    case 'form': {
      const call = `SkillEffects.activateFruitFormWithVisual(plugin, p, prof, "${escapeJava(action.formId)}", ${action.durationMs}L, "${escapeJava(action.label)}", Particle.${action.particle}, ${fmtDust(action.dust)}, Sound.${action.sound}, ${fmtNum(action.burstRadius)}, ${fmtNum(action.burstDamage)}${fmtVarargsPotions(action.selfEffects, true)})`;
      if (action.activateZoanHybrid) {
        return `(plugin, p, prof) -> { prof.setZoanHybridActive(true); return ${call}; }`;
      }
      return `(plugin, p, prof) -> ${call}`;
    }
    case 'takt': {
      return `(plugin, p, prof) -> SkillEffects.castTaktLift(plugin, p, prof, ${fmtNum(action.radius)}, ${fmtNum(action.slamDamage)}, ${fmtNum(action.selfHeal)})`;
    }
    case 'heal_bubble': {
      const call = `SkillEffects.castPainBubble(plugin, p, prof, ${fmtNum(action.healAmount)}, ${fmtNum(action.damage)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
    case 'swap': {
      const call = `SkillEffects.shamblesSwap(plugin, p, prof, ${fmtNum(action.range)})`;
      const pre = fmtSelfEffectsBlock(action.selfEffects);
      return pre ? `(plugin, p, prof) -> { ${pre} return ${call}; }` : `(plugin, p, prof) -> ${call}`;
    }
  }
}

function emitSkillLine(sk: ExtraSkillDef): string {
  return `                new SimpleSkill("${escapeJava(sk.id)}", "${escapeJava(sk.name)}", "${escapeJava(sk.description)}", ${sk.cooldownSec}, ${sk.staminaCost}, Material.${sk.material},
                        ${emitSkillActionLambda(sk.action)})`;
}

function toMethodName(fruitId: string): string {
  const camel = fruitId
    .split('_')
    .map((part) => part.charAt(0).toUpperCase() + part.slice(1))
    .join('');
  return `create${camel}`;
}

function emitFruitMethod(fruit: ExtraFruitDef): string {
  const method = toMethodName(fruit.fruitId);
  const skillsBlock = fruit.skills.map(emitSkillLine).join(',\n');
  const commonArgs = `"${escapeJava(fruit.fruitId)}", "${escapeJava(fruit.japaneseName)}", "${escapeJava(fruit.vietnameseName)}", "${escapeJava(fruit.owner)}", FruitType.${fruit.category}, Material.${fruit.fruitMaterial}, "${escapeJava(fruit.passiveSummary)}"`;

  if (fruit.category === 'LOGIA') {
    const lp = fruit.logiaParticle ?? 'CLOUD';
    return `    private static DevilFruit ${method}() {
        return new ExtraFruit(${commonArgs}, Particle.${lp}, null, List.of(
${skillsBlock}
        ));
    }`;
  }

  if (fruit.zoanBuffs && fruit.zoanBuffs.length > 0) {
    const buffLines = fruit.zoanBuffs
      .map((b) => `            p.addPotionEffect(${fmtPotion(b, true)});`)
      .join('\n');
    const zp = fruit.zoanParticle ?? 'CRIT';
    return `    private static DevilFruit ${method}() {
        return new ExtraFruit(${commonArgs}, null, p -> {
${buffLines}
            p.getWorld().spawnParticle(Particle.${zp}, p.getLocation().add(0, 1.0, 0), 4, 0.35, 0.4, 0.35, 0.02);
        }, List.of(
${skillsBlock}
        ));
    }`;
  }

  return `    private static DevilFruit ${method}() {
        return new ExtraFruit(${commonArgs}, null, null, List.of(
${skillsBlock}
        ));
    }`;
}

interface GroupMeta {
  group: ExtraFruitDef['javaGroup'];
  className: string;
  comment: string;
}

const JAVA_GROUPS: GroupMeta[] = [
  { group: 'extra_logia', className: 'ExtraLogiaFruits', comment: '3 Extra Logia Devil Fruits (Numa, Mori, Susu — 15 canon skills)' },
  { group: 'extra_zoan', className: 'ExtraZoanFruits', comment: '26 Extra Zoan Devil Fruits (15 Normal + 7 Ancient + 4 Mythical — 130 canon skills)' },
  { group: 'extra_paramecia_a', className: 'ExtraParameciaFruitsA', comment: '37 Extra Paramecia Devil Fruits (Ato -> Kuku — 185 canon skills)' },
  { group: 'extra_paramecia_b', className: 'ExtraParameciaFruitsB', comment: '19 Extra Paramecia Devil Fruits (Kuri -> Riki — 95 canon skills)' },
  { group: 'extra_paramecia_c', className: 'ExtraParameciaFruitsC', comment: '18 Extra Paramecia Devil Fruits (Sabi -> Woshu — 90 canon skills)' },
  { group: 'special_movie', className: 'SpecialMovieFruits', comment: '6 Artificial & Movie Devil Fruits (Vegapunk Seiryu, SMILE, Uta, Goru, Gasha, Moa — 30 canon skills)' },
];

function emitJavaClass(meta: GroupMeta, fruits: ExtraFruitDef[]): string {
  const listEntries = fruits.map((f) => `                ${toMethodName(f.fruitId)}()`).join(',\n');
  const methods = fruits.map(emitFruitMethod).join('\n\n');

  return `package com.onepiece.fruits.fruit;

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
 * ${meta.comment}.
 */
public final class ${meta.className} {

    private ${meta.className}() {
    }

    public static List<DevilFruit> createAll() {
        return List.of(
${listEntries}
        );
    }

${methods}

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
`;
}

export function generateExtraFruitJavaFiles(): ProjectFile[] {
  return JAVA_GROUPS.map((meta) => {
    const groupFruits = EXTRA_FRUITS.filter((f) => f.javaGroup === meta.group);
    return {
      path: JAVA_GROUP_FILE_PATH[meta.group],
      language: 'java' as const,
      category: 'java' as const,
      description: meta.comment,
      content: emitJavaClass(meta, groupFruits),
    };
  });
}

export function formatJavaExtraFruitCmdPuts(): string {
  const entries = Object.entries(EXTRA_FRUIT_CMDS);
  const lines: string[] = [];
  for (let i = 0; i < entries.length; i += 4) {
    const chunk = entries
      .slice(i, i + 4)
      .map(([id, cmd]) => `DEFAULT_FRUIT_CMDS.put("${id}", ${cmd});`)
      .join(' ');
    lines.push(`        ${chunk}`);
  }
  return lines.join('\n');
}

export function formatJavaExtraSkillCmdPuts(): string {
  const entries = Object.entries(EXTRA_SKILL_CMDS);
  const lines: string[] = [];
  for (let i = 0; i < entries.length; i += 4) {
    const chunk = entries
      .slice(i, i + 4)
      .map(([id, cmd]) => `DEFAULT_SKILL_CMDS.put("${id}", ${cmd});`)
      .join(' ');
    lines.push(`        ${chunk}`);
  }
  return lines.join('\n');
}
