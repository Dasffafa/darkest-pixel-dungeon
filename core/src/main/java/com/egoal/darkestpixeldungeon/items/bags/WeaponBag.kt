package com.egoal.darkestpixeldungeon.items.bags

import com.egoal.darkestpixeldungeon.actors.hero.Belongings
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.items.weapon.melee.MeleeWeapon
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet

/** Debug-only bag that holds melee weapons. */
class WeaponBag : Bag() {

    init {
        image = ItemSpriteSheet.GLAIVE

        size = Belongings.BACKPACK_SIZE
    }

    override fun canHold(item: Item): Boolean = item is MeleeWeapon && super.canHold(item)

    override fun price(): Int = 0
}
