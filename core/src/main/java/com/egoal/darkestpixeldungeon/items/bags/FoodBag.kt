package com.egoal.darkestpixeldungeon.items.bags

import com.egoal.darkestpixeldungeon.actors.hero.Belongings
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.items.food.Food
import com.egoal.darkestpixeldungeon.items.food.Wine
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet

/** Debug-only bag that holds food and wine. */
class FoodBag : Bag() {

    init {
        image = ItemSpriteSheet.RATION

        size = Belongings.BACKPACK_SIZE
    }

    override fun canHold(item: Item): Boolean = (item is Food || item is Wine) && super.canHold(item)

    override fun price(): Int = 0
}
