package com.egoal.darkestpixeldungeon.items.bags

import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.items.unclassified.ShaderTesterItem
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet

class ShaderPlayerBag : Bag() {

    init {
        image = ItemSpriteSheet.POUCH
        size = 35
    }

    override fun canHold(item: Item): Boolean = item is ShaderTesterItem && super.canHold(item)

    override fun price(): Int = 0
}
