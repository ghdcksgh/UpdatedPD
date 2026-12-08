package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Blob;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.CorrosiveGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Electricity;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Fire;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ThunderCloud;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barrier;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corrosion;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Ooze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Roots;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ThunderImbue;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlameParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.bow.BowWeapon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.PotionBandolier;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfMindVision;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.AquaBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.BlizzardBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.Brew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.CausticBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.InfernalBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.ShockingBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.UnstableBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.Elixir;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCleansing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCorrosiveGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfDivineInspiration;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfDragonsBreath;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfEarthenArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfMagicalSight;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfMastery;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfShielding;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfShroudingFog;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfSnapFreeze;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfStamina;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfStormClouds;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.BArray;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class ArrowBag extends Item {
    {
        image = ItemSpriteSheet.ARROW_BAG;
        levelKnown = true;
        unique = true;
        bones = false;

        defaultAction = AC_INJECT;
    }

    private static final String AC_INJECT = "INJECT";

    private static final String TXT_STATUS	= "%d";

    public Potion potion;
    public int uses;

    //MERGE: Old Amulet effect - an old quiver keeps up to 2 infused potions permanently, and only
    //potions whose effect lands on the hit enemy (never on the hero) can be infused
    public boolean oldQuiver = false;
    public ArrayList<Potion> permPotions = new ArrayList<>();

    public void makeOld() {
        oldQuiver = true;
        if (potion != null) {
            addPermanent(potion);
            potion = null;
            uses = 0;
        }
        updateQuickslot();
    }

    public void addPermanent(Potion p) {
        for (int i = permPotions.size()-1; i >= 0; i--) {
            if (permPotions.get(i).getClass() == p.getClass()) permPotions.remove(i);
        }
        permPotions.add(p);
        while (permPotions.size() > 2) permPotions.remove(0); //the oldest effect is replaced
    }

    //MERGE: Old Amulet effect - two infused potions can react with each other, producing one
    //different effect that replaces both of their normal arrow effects
    public enum PotionCombo {
        EXPLOSION, THERMAL_SHOCK, STEAM_BLAST, FIREBALL, FLASH_FREEZE,
        ELECTRIFIED_WATER, SUPERCHARGED_STORM, SHATTER,
        PLAGUE_CLOUD, ACID_BATH, NAPALM,
        DISORIENT, NERVE_GAS, DEEP_FREEZE,
        RESTORATION, SIPHON, LEECH, HUNTERS_MARK, FLASH_OF_LIGHT, PIN_DOWN
    }

    private static final Object[][] COMBO_PAIRS = {
            {PotionOfToxicGas.class,      PotionOfLiquidFlame.class,  PotionCombo.EXPLOSION},
            {PotionOfFrost.class,         PotionOfLiquidFlame.class,  PotionCombo.THERMAL_SHOCK},
            {BlizzardBrew.class,          InfernalBrew.class,         PotionCombo.STEAM_BLAST},
            {PotionOfDragonsBreath.class, PotionOfLiquidFlame.class,  PotionCombo.FIREBALL},
            {AquaBrew.class,              PotionOfFrost.class,        PotionCombo.FLASH_FREEZE},
            {AquaBrew.class,              ShockingBrew.class,         PotionCombo.ELECTRIFIED_WATER},
            {PotionOfStormClouds.class,   ShockingBrew.class,         PotionCombo.SUPERCHARGED_STORM},
            {PotionOfFrost.class,         ShockingBrew.class,         PotionCombo.SHATTER},
            {PotionOfToxicGas.class,      PotionOfCorrosiveGas.class, PotionCombo.PLAGUE_CLOUD},
            {CausticBrew.class,           PotionOfCorrosiveGas.class, PotionCombo.ACID_BATH},
            {CausticBrew.class,           PotionOfLiquidFlame.class,  PotionCombo.NAPALM},
            {PotionOfInvisibility.class,  PotionOfLevitation.class,   PotionCombo.DISORIENT},
            {PotionOfToxicGas.class,      PotionOfParalyticGas.class, PotionCombo.NERVE_GAS},
            {PotionOfFrost.class,         PotionOfParalyticGas.class, PotionCombo.DEEP_FREEZE},
            {PotionOfHealing.class,       PotionOfPurity.class,       PotionCombo.RESTORATION},
            {PotionOfHealing.class,       PotionOfShielding.class,    PotionCombo.SIPHON},
            {PotionOfHealing.class,       PotionOfToxicGas.class,     PotionCombo.LEECH},
            {PotionOfMindVision.class,    PotionOfInvisibility.class, PotionCombo.HUNTERS_MARK},
            {PotionOfPurity.class,        PotionOfInvisibility.class, PotionCombo.FLASH_OF_LIGHT},
            {PotionOfHaste.class,         PotionOfParalyticGas.class, PotionCombo.PIN_DOWN}
    };

    //the pair the quiver currently holds, or null if those two potions do not react
    public PotionCombo combo() {
        if (!oldQuiver || permPotions.size() != 2) return null;
        return comboOf(permPotions.get(0), permPotions.get(1));
    }

    //an unstable brew will not settle: it reacts differently with every arrow
    public boolean wildCombo() {
        return oldQuiver && permPotions.size() == 2
                && (permPotions.get(0) instanceof UnstableBrew || permPotions.get(1) instanceof UnstableBrew);
    }

    public static PotionCombo comboOf(Potion a, Potion b) {
        if (a == null || b == null) return null;
        for (Object[] pair : COMBO_PAIRS) {
            if ((a.getClass() == pair[0] && b.getClass() == pair[1])
                    || (a.getClass() == pair[1] && b.getClass() == pair[0])) {
                return (PotionCombo) pair[2];
            }
        }
        return null;
    }

    public static String comboName(PotionCombo combo) {
        return Messages.get(ArrowBag.class, "combo_" + combo.name() + "_name");
    }

    private static boolean noHealing() {
        return Dungeon.isChallenged(Challenges.NO_HEALING);
    }

    //frost is delayed through an actor so the freezing isn't broken by the damage of the hit itself
    private static void freezeLater(Char ch, final float duration) {
        new FlavourBuff() {
            {
                actPriority = VFX_PRIO;
            }

            @Override
            public boolean act() {
                Buff.affect(target, Frost.class, duration);
                return super.act();
            }
        }.attachTo(ch);
    }

    public void comboProc(Hero hero, Char enemy, float damage, PotionCombo combo) {
        switch (combo) {
            case EXPLOSION: default: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    GameScene.add(Blob.seed(cell, 5, Fire.class));
                    CellEmitter.get(cell).burst(FlameParticle.FACTORY, 2);
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero && !ch.isImmune(Fire.class)) {
                        ch.damage(Random.NormalIntRange(Math.round(damage * 0.3f), Math.round(damage * 0.6f)), new Fire());
                    }
                }
                break;
            }
            case THERMAL_SHOCK: {
                enemy.damage(Random.NormalIntRange(Math.round(damage * 0.5f), Math.round(damage * 1.0f)), this);
                Buff.detach(enemy, Burning.class);
                Buff.detach(enemy, Chill.class);
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero) Buff.prolong(ch, Blindness.class, 3f);
                }
                break;
            }
            case STEAM_BLAST: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    Dungeon.level.setCellToWater(true, cell);
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero) {
                        ch.damage(Random.NormalIntRange(Math.round(damage * 0.4f), Math.round(damage * 0.8f)), this);
                        Buff.prolong(ch, Blindness.class, 4f);
                    }
                }
                break;
            }
            case FIREBALL: {
                enemy.damage(Random.NormalIntRange(Math.round(damage * 0.6f), Math.round(damage * 1.2f)), new Fire());
                Buff.affect(enemy, Burning.class).reignite(enemy);
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    GameScene.add(Blob.seed(cell, 4, Fire.class));
                    CellEmitter.get(cell).burst(FlameParticle.FACTORY, 2);
                }
                break;
            }
            case FLASH_FREEZE: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    Dungeon.level.setCellToWater(true, cell);
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero && ch != enemy) Buff.affect(ch, Chill.class, 4f);
                }
                freezeLater(enemy, Frost.DURATION);
                Buff.prolong(enemy, Roots.class, Roots.DURATION);
                break;
            }
            case ELECTRIFIED_WATER: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (!Dungeon.level.solid[cell]) Dungeon.level.setCellToWater(true, cell);
                }
                PathFinder.buildDistanceMap(enemy.pos, BArray.not(Dungeon.level.solid, null), 3);
                for (int i = 0; i < PathFinder.distance.length; i++) {
                    if (PathFinder.distance[i] == Integer.MAX_VALUE || !Dungeon.level.water[i]) continue;
                    Char ch = Actor.findChar(i);
                    if (ch == null || ch == hero || ch.isImmune(Electricity.class)) continue;
                    ch.damage(Random.NormalIntRange(Math.round(damage * 0.25f), Math.round(damage * 0.6f)), new Electricity());
                    ThunderImbue.thunderEffect(ch.sprite);
                }
                break;
            }
            case SUPERCHARGED_STORM: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    GameScene.add(Blob.seed(cell, 120, ThunderCloud.class));
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero && !ch.isImmune(Electricity.class)) {
                        ch.damage(Random.NormalIntRange(Math.round(damage * 0.2f), Math.round(damage * 0.5f)), new Electricity());
                        ThunderImbue.thunderEffect(ch.sprite);
                    }
                }
                break;
            }
            case SHATTER: {
                if (enemy.buff(Frost.class) != null || enemy.buff(Chill.class) != null) {
                    Buff.detach(enemy, Frost.class);
                    enemy.damage(Random.NormalIntRange(Math.round(damage * 0.8f), Math.round(damage * 1.5f)), new Electricity());
                    ThunderImbue.thunderEffect(enemy.sprite);
                } else {
                    Buff.affect(enemy, Chill.class, 5f);
                }
                break;
            }
            case PLAGUE_CLOUD: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    GameScene.add(Blob.seed(cell, 40, ToxicGas.class));
                    GameScene.add(Blob.seed(cell, 15, CorrosiveGas.class).setStrength(1 + Dungeon.scalingDepth() / 8));
                }
                break;
            }
            case ACID_BATH: {
                Buff.affect(enemy, Ooze.class).set(Ooze.DURATION);
                Buff.affect(enemy, Corrosion.class).add(4, 2 + Math.round(damage * 0.15f));
                Buff.prolong(enemy, Vulnerable.class, 10f);
                break;
            }
            case NAPALM: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    GameScene.add(Blob.seed(cell, 4, Fire.class));
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero) {
                        Buff.affect(ch, Ooze.class).set(Ooze.DURATION);
                        if (!ch.isImmune(Fire.class)) Buff.affect(ch, Burning.class).reignite(ch);
                    }
                }
                break;
            }
            case DISORIENT: {
                Buff.prolong(enemy, Blindness.class, 3f);
                Buff.prolong(enemy, Vertigo.class, 4f);
                Buff.prolong(enemy, Amok.class, 4f);
                break;
            }
            case NERVE_GAS: {
                Buff.prolong(enemy, Paralysis.class, 4f);
                Buff.affect(enemy, Poison.class).set(3 + Math.round(damage * 0.2f));
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (!Dungeon.level.solid[cell]) GameScene.add(Blob.seed(cell, 15, ParalyticGas.class));
                }
                break;
            }
            case DEEP_FREEZE: {
                Buff.affect(enemy, Chill.class, 10f);
                Buff.prolong(enemy, Paralysis.class, 5f);
                break;
            }
            case RESTORATION: {
                if (!noHealing()) hero.heal(Math.round(2 + damage * 0.6f));
                PotionOfCleansing.cleanseButHunger(hero, 3f);
                break;
            }
            case SIPHON: {
                if (!noHealing()) {
                    int amount = Math.round(1 + damage * 0.3f);
                    hero.heal(amount);
                    Buff.affect(hero, Barrier.class).setShield(amount);
                }
                break;
            }
            case LEECH: {
                Buff.affect(enemy, Poison.class).set(3 + Math.round(damage * 0.2f));
                if (!noHealing()) {
                    hero.heal(Math.min(4 + Dungeon.scalingDepth() / 5, Math.round(1 + damage * 0.25f)));
                }
                break;
            }
            case HUNTERS_MARK: {
                Buff.prolong(enemy, Blindness.class, 4f);
                Buff.prolong(enemy, Vulnerable.class, 10f);
                Buff.append(hero, TalismanOfForesight.CharAwareness.class, 50f).charID = enemy.id();
                Dungeon.observe();
                Dungeon.hero.checkVisibleMobs();
                GameScene.updateFog();
                break;
            }
            case FLASH_OF_LIGHT: {
                for (int i : PathFinder.NEIGHBOURS9) {
                    int cell = enemy.pos + i;
                    if (Dungeon.level.solid[cell]) continue;
                    Char ch = Actor.findChar(cell);
                    if (ch != null && ch != hero) Buff.prolong(ch, Blindness.class, 5f);
                }
                PotionOfCleansing.cleanseButHunger(hero, 2f);
                break;
            }
            case PIN_DOWN: {
                Buff.prolong(enemy, Paralysis.class, 3f);
                new FlavourBuff() {
                    {
                        actPriority = VFX_PRIO;
                    }

                    @Override
                    public boolean act() {
                        if (target.buff(BowWeapon.BowFatigue.class) != null) {
                            target.buff(BowWeapon.BowFatigue.class).detach();
                        }
                        return super.act();
                    }
                }.attachTo(hero);
                break;
            }
        }
    }

    @Override
    public ArrayList<String> actions(Hero hero ) {
        ArrayList<String> actions = super.actions( hero );
        actions.add(AC_INJECT);
        return actions;
    }

    @Override
    public void execute( Hero hero, String action ) {

        super.execute( hero, action );

        if (action.equals(AC_INJECT)) {
            GameScene.selectItem(itemSelector);
        }
    }

    private static final String POTION	    = "potion";
    private static final String USES	    = "uses";
    private static final String OLD_QUIVER  = "old_quiver";
    private static final String PERM        = "perm_potions";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);

        bundle.put( POTION, potion );
        bundle.put( USES, uses );
        bundle.put( OLD_QUIVER, oldQuiver );
        bundle.put( PERM, permPotions );
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);

        potion = (Potion)bundle.get( POTION );
        uses = bundle.getInt( USES );
        oldQuiver = bundle.getBoolean( OLD_QUIVER );
        permPotions.clear();
        if (bundle.contains( PERM )) {
            for (com.watabou.utils.Bundlable b : bundle.getCollection( PERM )) {
                if (b instanceof Potion) permPotions.add((Potion) b);
            }
        }
    }

    @Override
    public ItemSprite.Glowing glowing() {
        if (potion != null) {
            return potion.potionGlowing();
        } else if (oldQuiver && !permPotions.isEmpty()) {
            return permPotions.get(permPotions.size()-1).potionGlowing();
        } else {
            return null;
        }
    }

    public int proc(Hero hero, Char enemy, int damage) {
        float dmg = damage;
        if (oldQuiver && !permPotions.isEmpty()) {
            PotionCombo combo = combo();
            if (combo == null && wildCombo()) combo = Random.element(PotionCombo.values());
            if (combo != null) {
                comboProc(hero, enemy, dmg, combo);
            } else {
                for (Potion p : new ArrayList<>(permPotions)) {
                    p.potionProc(hero, enemy, dmg);
                }
            }
            dmg *= (1.1f);
        }
        if (potion != null) {
            potion.potionProc(hero, enemy, dmg);
            uses--;
            dmg *= (1.1f);
        }

        if (uses <= 0) {
            potion = null;
            updateQuickslot();
        }

        return Math.round(dmg);
    }

    private String effectDesc(Potion p) {
        String desc = "";
            if (p instanceof ExoticPotion) {
                if (p instanceof PotionOfShielding) {
                    desc += Messages.get(this, "desc_shielding");
                }
                if (p instanceof PotionOfMagicalSight) {
                    desc += Messages.get(this, "desc_magicalsight");
                }
                if (p instanceof PotionOfSnapFreeze) {
                    desc += Messages.get(this, "desc_snapfreeze");
                }
                if (p instanceof PotionOfDragonsBreath) {
                    desc += Messages.get(this, "desc_dragonsbreath");
                }
                if (p instanceof PotionOfCorrosiveGas) {
                    desc += Messages.get(this, "desc_corrosivegas");
                }
                if (p instanceof PotionOfStamina) {
                    desc += Messages.get(this, "desc_stamina");
                }
                if (p instanceof PotionOfShroudingFog) {
                    desc += Messages.get(this, "desc_shroudingfog");
                }
                if (p instanceof PotionOfStormClouds) {
                    desc += Messages.get(this, "desc_stormclouds");
                }
                if (p instanceof PotionOfEarthenArmor) {
                    desc += Messages.get(this, "desc_earthenarmor");
                }
                if (p instanceof PotionOfCleansing) {
                    desc += Messages.get(this, "desc_cleansing");
                }
                if (p instanceof PotionOfDivineInspiration) {
                    desc += Messages.get(this, "desc_divineinspiration");
                }
            } else if (p instanceof Brew) {
                if (p instanceof AquaBrew) {
                    desc += Messages.get(this, "desc_aqua");
                }
                if (p instanceof BlizzardBrew) {
                    desc += Messages.get(this, "desc_blizzard");
                }
                if (p instanceof CausticBrew) {
                    desc += Messages.get(this, "desc_caustic");
                }
                if (p instanceof InfernalBrew) {
                    desc += Messages.get(this, "desc_infernal");
                }
                if (p instanceof ShockingBrew) {
                    desc += Messages.get(this, "desc_shocking");
                }
                if (p instanceof UnstableBrew) {
                    desc += Messages.get(this, "desc_unstable");
                }
            } else {
                if (p instanceof PotionOfHealing) {
                    desc += Messages.get(this, "desc_healing");
                }
                if (p instanceof PotionOfMindVision) {
                    desc += Messages.get(this, "desc_mindvision");
                }
                if (p instanceof PotionOfFrost) {
                    desc += Messages.get(this, "desc_frost");
                }
                if (p instanceof PotionOfLiquidFlame) {
                    desc += Messages.get(this, "desc_liquidflame");
                }
                if (p instanceof PotionOfToxicGas) {
                    desc += Messages.get(this, "desc_toxicgas");
                }
                if (p instanceof PotionOfHaste) {
                    desc += Messages.get(this, "desc_haste");
                }
                if (p instanceof PotionOfInvisibility) {
                    desc += Messages.get(this, "desc_invisibility");
                }
                if (p instanceof PotionOfLevitation) {
                    desc += Messages.get(this, "desc_levitation");
                }
                if (p instanceof PotionOfParalyticGas) {
                    desc += Messages.get(this, "desc_paralyticgas");
                }
                if (p instanceof PotionOfPurity) {
                    desc += Messages.get(this, "desc_purity");
                }
                if (p instanceof PotionOfExperience) {
                    desc += Messages.get(this, "desc_experience");
                }
            }
        return desc;
    }

    @Override
    public String desc() {
        String desc = super.desc();

        if (oldQuiver) {
            desc += "\n\n" + Messages.get(this, "old_quiver_desc");
            if (permPotions.isEmpty()) {
                desc += "\n\n" + Messages.get(this, "old_quiver_none");
            } else {
                for (Potion p : permPotions) {
                    desc += "\n\n" + Messages.get(this, "old_quiver_effect", p.name()) + "\n" + effectDesc(p);
                }
                PotionCombo combo = combo();
                if (combo != null) {
                    desc += "\n\n" + Messages.get(this, "combo_desc", comboName(combo),
                            Messages.get(this, "combo_" + combo.name() + "_desc"));
                } else if (wildCombo()) {
                    desc += "\n\n" + Messages.get(this, "combo_unstable");
                }
            }
        }

        if (potion != null) {
            desc += "\n\n" + Messages.get(this, "potion_desc", potion.name(), uses);
            desc += "\n";

            desc += effectDesc(potion);
        }
        return desc;
    }

    protected WndBag.ItemSelector itemSelector = new WndBag.ItemSelector() {

        @Override
        public String textPrompt() {
            return Messages.get(ArrowBag.class, "select_title");
        }

        @Override
        public Class<? extends Bag> preferredBag() {
            return PotionBandolier.class;
        }

        @Override
        public boolean itemSelectable(Item item) {
            return item.isIdentified()
                    && item instanceof Potion
                    && !(item instanceof Elixir)
                    && !((item instanceof ExoticPotion || item instanceof Brew)
                        && Dungeon.hero.subClass != HeroSubClass.BOWMASTER);
        }

        @Override
        public void onSelect(Item item) {
            if (item == null) return;

            item.detach(Dungeon.hero.belongings.backpack);
            if (item instanceof PotionOfStrength || item instanceof PotionOfMastery) {
                upgrade();
            } else if (oldQuiver) {
                addPermanent((Potion) item);
                GLog.p(Messages.get(ArrowBag.class, "old_quiver_added", item.name()));
                PotionCombo combo = combo();
                if (combo != null) {
                    GLog.p(Messages.get(ArrowBag.class, "combo_formed", comboName(combo)));
                } else if (wildCombo()) {
                    GLog.p(Messages.get(ArrowBag.class, "combo_formed_unstable"));
                }
            } else {
                potion = (Potion)item;
                uses = Math.max(1, Math.round(((Potion)item).talentFactor()*(15 + 3 * (level() + Dungeon.hero.pointsInTalent(Talent.BOTTLE_EXPANSION)))));
            }

            Dungeon.hero.sprite.operate(Dungeon.hero.pos);
            Sample.INSTANCE.play(Assets.Sounds.DRINK);

            updateQuickslot();
        }
    };

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean isIdentified() {
        return true;
    }

    @Override
    public int value() {
        return -1;
    }

    @Override
    public String status() {
        if (oldQuiver) return null;
        return Messages.format( TXT_STATUS, uses );
    }
}
