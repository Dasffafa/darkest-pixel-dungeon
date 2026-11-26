package com.egoal.darkestpixeldungeon.items.bags

import com.egoal.darkestpixeldungeon.actors.hero.Belongings
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.items.weapon.missiles.MissileWeapon
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet

/** Debug-only bag that holds missile/throwing weapons. */
class MissileBag : Bag() {

    init {
        image = ItemSpriteSheet.INCENDIARY_DART

        size = Belongings.BACKPACK_SIZE
    }

    override fun canHold(item: Item): Boolean = item is MissileWeapon && super.canHold(item)

    override fun price(): Int = 0
}
