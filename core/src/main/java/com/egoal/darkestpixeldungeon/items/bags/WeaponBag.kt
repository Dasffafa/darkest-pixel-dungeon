package com.egoal.darkestpixeldungeon.items.bags

import com.egoal.darkestpixeldungeon.actors.hero.Belongings
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.items.weapon.Weapon
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet

/** Debug-only bag that holds melee and missile weapons. */
class WeaponBag : Bag() {

    init {
        image = ItemSpriteSheet.GLAIVE

        size = Belongings.BACKPACK_SIZE
    }

    override fun canHold(item: Item): Boolean = item is Weapon && super.canHold(item)

    override fun price(): Int = 0
}
