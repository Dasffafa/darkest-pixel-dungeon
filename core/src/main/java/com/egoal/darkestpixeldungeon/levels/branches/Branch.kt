package com.egoal.darkestpixeldungeon.levels.branches

import com.egoal.darkestpixeldungeon.levels.Level
import com.egoal.darkestpixeldungeon.messages.Messages

class Branch(
    val id: String,
    val minDepth: Int,
    val maxDepth: Int,
    val bossDepths: Set<Int> = emptySet(),
    private val levelProvider: (Int) -> Level?
) {
    fun localizedName(): String {
        val msg = Messages.get(Branch::class.java, id)
        return if (msg.startsWith("!!!")) id else msg
    }

    fun isValidDepth(depth: Int): Boolean = depth in minDepth..maxDepth

    fun createLevel(depth: Int): Level? {
        if (!isValidDepth(depth)) return null
        return levelProvider(depth)
    }
}
