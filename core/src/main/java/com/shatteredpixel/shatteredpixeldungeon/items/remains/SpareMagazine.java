package com.shatteredpixel.shatteredpixeldungeon.items.remains;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.BulletItem;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class SpareMagazine extends RemainsItem {
    {
        image = ItemSpriteSheet.SPARE_MAG;
    }

    //MERGE: ammo is free outside Limited Ammo, so there the magazine grants a short ranged damage boost; with the challenge on it gives bullets
    @Override
    protected void doEffect(Hero hero) {
        if (Dungeon.isChallenged(Challenges.LIMITED_AMMO)) {
            BulletItem bulletItem = new BulletItem();
            bulletItem.quantity(Random.IntRange(10, 20));
            bulletItem.doPickUp(hero);
        } else {
            Buff.affect(hero, RangedBoost.class).set(RangedBoost.ATTACKS);
        }
    }

    @Override
    public String desc() {
        return Challenges.limitedAmmoForDisplay() ? Messages.get(this, "desc_ammo") : super.desc();
    }

    //+10% ranged weapon damage (missile weapons, bullets, arrows) for the next few ranged attacks
    public static class RangedBoost extends Buff {
        public static final int ATTACKS = 3;
        public static final float DAMAGE_MULTI = 1.1f;

        {
            type = buffType.POSITIVE;
            announced = true;
        }

        private int attacksLeft = 0;

        public void set(int attacks) {
            attacksLeft = attacks;
        }

        //called once for each ranged attack the hero makes, hit or miss
        public void shot() {
            attacksLeft--;
            if (attacksLeft <= 0) {
                detach();
            }
        }

        private static final String ATTACKS_LEFT = "attacksLeft";

        @Override
        public void storeInBundle(Bundle bundle) {
            super.storeInBundle(bundle);
            bundle.put(ATTACKS_LEFT, attacksLeft);
        }

        @Override
        public void restoreFromBundle(Bundle bundle) {
            super.restoreFromBundle(bundle);
            attacksLeft = bundle.getInt(ATTACKS_LEFT);
        }

        @Override
        public int icon() {
            return BuffIndicator.WEAPON;
        }

        @Override
        public String iconTextDisplay() {
            return String.valueOf(attacksLeft);
        }

        @Override
        public String toString() {
            return Messages.get(this, "name");
        }

        @Override
        public String desc() {
            return Messages.get(this, "desc", attacksLeft);
        }
    }
}
