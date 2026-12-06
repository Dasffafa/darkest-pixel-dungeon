package com.egoal.darkestpixeldungeon.items.unclassified

import com.egoal.darkestpixeldungeon.actors.hero.Hero
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.levels.branches.Branch
import com.egoal.darkestpixeldungeon.levels.branches.Branches
import com.egoal.darkestpixeldungeon.messages.M
import com.egoal.darkestpixeldungeon.scenes.InterlevelScene
import com.egoal.darkestpixeldungeon.sprites.ItemSprite
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet
import com.egoal.darkestpixeldungeon.windows.WndOptions
import com.watabou.noosa.Game
import java.util.ArrayList

class DebugBranchTeleporter : Item() {
    init {
        image = ItemSpriteSheet.BEACON
        unique = true
        bones = false
        defaultAction = AC_TELEPORT
    }

    override val isUpgradable: Boolean get() = false
    override val isIdentified: Boolean get() = true

    override fun actions(hero: Hero): ArrayList<String> =
        super.actions(hero).apply { add(AC_TELEPORT) }

    override fun execute(hero: Hero, action: String) {
        super.execute(hero, action)
        if (action == AC_TELEPORT) {
            showBranchSelector()
        }
    }

    private fun showBranchSelector() {
        val branches = Branches.all()
        val options = branches.map { branch ->
            if (branch.minDepth == branch.maxDepth) {
                "${branch.localizedName()} (${branch.minDepth})"
            } else {
                "${branch.localizedName()} (${branch.minDepth}..${branch.maxDepth})"
            }
        }.toTypedArray()

        WndOptions.Show(
            ItemSprite(this),
            name(),
            M.L(this, "prompt_branch"),
            *options
        ) { index ->
            val chosen = branches.getOrNull(index) ?: return@Show
            if (chosen.minDepth == chosen.maxDepth) {
                teleportTo(chosen.id, chosen.minDepth)
            } else {
                showDepthSelector(chosen)
            }
        }
    }

    private fun showDepthSelector(branch: Branch) {
        val total = branch.maxDepth - branch.minDepth + 1
        if (total <= 8) {
            val depths = (branch.minDepth..branch.maxDepth).toList()
            val options = depths.map { M.L(this, "depth_option", it) }.toTypedArray()
            WndOptions.Show(
                ItemSprite(this),
                branch.localizedName(),
                M.L(this, "prompt_depth"),
                *options
            ) { index ->
                depths.getOrNull(index)?.let { teleportTo(branch.id, it) }
            }
            return
        }

        val ranges = mutableListOf<IntRange>()
        var cur = branch.minDepth
        while (cur <= branch.maxDepth) {
            val end = minOf(cur + 5, branch.maxDepth)
            ranges.add(cur..end)
            cur = end + 1
        }
        val rangeOptions = ranges.map { "${it.first} - ${it.last}" }.toTypedArray()
        WndOptions.Show(
            ItemSprite(this),
            branch.localizedName(),
            M.L(this, "prompt_range"),
            *rangeOptions
        ) { rangeIndex ->
            val range = ranges.getOrNull(rangeIndex) ?: return@Show
            val depths = range.toList()
            val depthOptions = depths.map { M.L(this, "depth_option", it) }.toTypedArray()
            WndOptions.Show(
                ItemSprite(this),
                branch.localizedName(),
                M.L(this, "prompt_depth"),
                *depthOptions
            ) { depthIndex ->
                depths.getOrNull(depthIndex)?.let { teleportTo(branch.id, it) }
            }
        }
    }

    private fun teleportTo(branchId: String, depth: Int) {
        InterlevelScene.mode = InterlevelScene.Mode.BRANCH
        InterlevelScene.targetBranchId = branchId
        InterlevelScene.targetDepth = depth
        InterlevelScene.targetPos = -1
        Game.switchScene(InterlevelScene::class.java)
    }

    companion object {
        private const val AC_TELEPORT = "TELEPORT"
    }
}
