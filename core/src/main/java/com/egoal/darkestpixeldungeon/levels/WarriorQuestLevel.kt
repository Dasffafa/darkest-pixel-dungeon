package com.egoal.darkestpixeldungeon.levels

import com.egoal.darkestpixeldungeon.Assets
import com.egoal.darkestpixeldungeon.actors.Actor
import com.egoal.darkestpixeldungeon.actors.mobs.Skeleton
import com.egoal.darkestpixeldungeon.actors.mobs.Wraith
import com.egoal.darkestpixeldungeon.levels.diggers.Rect
import com.egoal.darkestpixeldungeon.levels.tiled.TiledMapLoader
import com.egoal.darkestpixeldungeon.messages.Messages
import com.watabou.noosa.Group
import com.watabou.utils.Bundle

class WarriorQuestLevel : Level() {
    private var enteredArena = false
    private var loadedMap: TiledMapLoader.LoadedTiledMap? = null

    init {
        color1 = 0x5c4030
        color2 = 0x8b634b
    }

    override fun setupSize() {
        width = 25
        height = 43
        length = width * height
    }

    override fun tilesTex(): String = Assets.TILES_WARRIOR_QUEST

    override fun waterTex(): String = Assets.WATER_NOTHING

    override fun trackMusic(): String =
        if (enteredArena && !bossDefeated) Assets.TRACK_BOSS_LOOP else Assets.TRACK_CHAPTER_3

    override fun build(iterations: Int): Boolean {
        loadedMap = TiledMapLoader.loadInto(this, MAP_FILE)

        if (entrance <= 0) entrance = xy2cell(12, 40)
        if (exit <= 0) exit = xy2cell(12, 41)

        return true
    }

    override fun decorate() {
        // Map layout and 45-degree bevel visuals are authored in warrior_quest.tmx
    }

    override fun createMobs() {
        // Front tunnel encounter patrols from Tiled Markers (with fallback spots)
        val mobMarkers = loadedMap?.findObjectsByType("mob").orEmpty()
        if (mobMarkers.isNotEmpty() && loadedMap != null) {
            val map = loadedMap!!
            for (marker in mobMarkers) {
                val pos = marker.cell(map.width, map.tileWidth, map.tileHeight)
                if (Actor.findChar(pos) != null) continue
                val mob = when (marker.properties["mob"]?.lowercase()) {
                    "wraith" -> Wraith()
                    else -> Skeleton()
                }
                mob.pos = pos
                mobs.add(mob)
            }
            return
        }

        val tunnelSpots = listOf(
            xy2cell(11, 19),
            xy2cell(14, 20)
        )
        for ((idx, pos) in tunnelSpots.withIndex()) {
            if (Actor.findChar(pos) != null) continue
            val mob = if (idx == 0) Skeleton() else Wraith()
            mob.pos = pos
            mobs.add(mob)
        }
    }

    override fun respawner(): Actor? = null

    override fun nMobs(): Int = 0

    override fun createItems() {
        // No random items spawned in the quest mine
    }

    override fun press(cell: Int, ch: com.egoal.darkestpixeldungeon.actors.Char?) {
        // Prevent falling off the outdoor mountain path cliffs into an invalid depth
        if (pit[cell] && ch is com.egoal.darkestpixeldungeon.actors.hero.Hero) {
            return
        }
        super.press(cell, ch)
    }

    override fun tileName(tile: Int): String = when (tile) {
        Terrain.WALL_DECO -> Messages.get(this, "tile_lamp_name")
        Terrain.PEDESTAL -> Messages.get(this, "tile_altar_name")
        Terrain.BARRICADE -> Messages.get(this, "tile_cart_name")
        else -> super.tileName(tile)
    }

    override fun tileDesc(tile: Int): String = when (tile) {
        Terrain.WALL_DECO -> Messages.get(this, "tile_lamp_desc")
        Terrain.PEDESTAL -> Messages.get(this, "tile_altar_desc")
        Terrain.BARRICADE -> Messages.get(this, "tile_cart_desc")
        else -> super.tileDesc(tile)
    }

    override fun addVisuals(): Group {
        val visuals = super.addVisuals()
        // Outdoor mountain path (y > 22) vs indoor mine embers can be differentiated visually later
        return visuals
    }

    override fun storeInBundle(bundle: Bundle) {
        super.storeInBundle(bundle)
        bundle.put(ENTERED_ARENA, enteredArena)
    }

    override fun restoreFromBundle(bundle: Bundle) {
        super.restoreFromBundle(bundle)
        enteredArena = bundle.getBoolean(ENTERED_ARENA)
    }

    companion object {
        private const val MAP_FILE = "data/warrior_quest.tmx"
        private const val ENTERED_ARENA = "entered_arena"

        val ARENA_BOUNDS = Rect(3, 3, 21, 16)
    }
}
