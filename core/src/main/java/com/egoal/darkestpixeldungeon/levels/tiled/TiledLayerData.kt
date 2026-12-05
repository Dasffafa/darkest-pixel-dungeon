package com.egoal.darkestpixeldungeon.levels.tiled

import com.watabou.utils.Bundlable
import com.watabou.utils.Bundle

/**
 * Serializable tile layer data parsed from a Tiled (.tmx) file.
 */
class TiledLayerData() : Bundlable {
    var texturePath: String = ""
    var tileWidth: Int = 16
    var tileHeight: Int = 16
    var mapWidth: Int = 0
    var mapHeight: Int = 0
    var localIds: IntArray = IntArray(0)
    var flipX: BooleanArray = BooleanArray(0)
    var flipY: BooleanArray = BooleanArray(0)
    var overhang: Boolean = false

    constructor(
        texturePath: String,
        tileWidth: Int,
        tileHeight: Int,
        mapWidth: Int,
        mapHeight: Int,
        localIds: IntArray,
        flipX: BooleanArray,
        flipY: BooleanArray,
        overhang: Boolean
    ) : this() {
        this.texturePath = texturePath
        this.tileWidth = tileWidth
        this.tileHeight = tileHeight
        this.mapWidth = mapWidth
        this.mapHeight = mapHeight
        this.localIds = localIds
        this.flipX = flipX
        this.flipY = flipY
        this.overhang = overhang
    }

    override fun storeInBundle(bundle: Bundle) {
        bundle.put(KEY_TEX, texturePath)
        bundle.put(KEY_TW, tileWidth)
        bundle.put(KEY_TH, tileHeight)
        bundle.put(KEY_MW, mapWidth)
        bundle.put(KEY_MH, mapHeight)
        bundle.put(KEY_IDS, localIds)
        bundle.put(KEY_FX, flipX)
        bundle.put(KEY_FY, flipY)
        bundle.put(KEY_OVERHANG, overhang)
    }

    override fun restoreFromBundle(bundle: Bundle) {
        texturePath = bundle.getString(KEY_TEX)
        tileWidth = bundle.getInt(KEY_TW).coerceAtLeast(1)
        tileHeight = bundle.getInt(KEY_TH).coerceAtLeast(1)
        mapWidth = bundle.getInt(KEY_MW)
        mapHeight = bundle.getInt(KEY_MH)
        localIds = bundle.getIntArray(KEY_IDS) ?: IntArray(0)
        flipX = bundle.getBooleanArray(KEY_FX) ?: BooleanArray(0)
        flipY = bundle.getBooleanArray(KEY_FY) ?: BooleanArray(0)
        overhang = bundle.getBoolean(KEY_OVERHANG)
    }

    companion object {
        private const val KEY_TEX = "tex"
        private const val KEY_TW = "tw"
        private const val KEY_TH = "th"
        private const val KEY_MW = "mw"
        private const val KEY_MH = "mh"
        private const val KEY_IDS = "ids"
        private const val KEY_FX = "fx"
        private const val KEY_FY = "fy"
        private const val KEY_OVERHANG = "overhang"
    }
}
