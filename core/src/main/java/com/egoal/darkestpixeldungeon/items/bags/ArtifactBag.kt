package com.egoal.darkestpixeldungeon.items.bags

import com.egoal.darkestpixeldungeon.actors.hero.Belongings
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.items.artifacts.Artifact
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet

/** Debug-only bag that holds artifacts. */
class ArtifactBag : Bag() {

    init {
        image = ItemSpriteSheet.ARTIFACT_HORN4

        size = Belongings.BACKPACK_SIZE
    }

    override fun canHold(item: Item): Boolean = item is Artifact && super.canHold(item)

    override fun price(): Int = 0
}
