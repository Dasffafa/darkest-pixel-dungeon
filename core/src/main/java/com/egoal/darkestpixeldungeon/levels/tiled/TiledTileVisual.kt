package com.egoal.darkestpixeldungeon.levels.tiled

import com.egoal.darkestpixeldungeon.ui.CustomTileVisual
import com.watabou.utils.Bundle

/**
 * Generic CustomTileVisual for Tiled (.tmx) tiles, supporting arbitrary tileset textures
 * and horizontal/vertical tile flipping.
 */
class TiledTileVisual() : CustomTileVisual() {
    var flipX: Boolean = false
    var flipY: Boolean = false

    constructor(
        texturePath: String,
        srcX: Int,
        srcY: Int,
        tileX: Int,
        tileY: Int,
        w: Int = 1,
        h: Int = 1,
        flipX: Boolean = false,
        flipY: Boolean = false
    ) : this() {
        this.tx = texturePath
        this.txX = srcX
        this.txY = srcY
        this.tileX = tileX
        this.tileY = tileY
        this.tileW = w
        this.tileH = h
        this.flipX = flipX
        this.flipY = flipY
    }

    override fun create(): CustomTileVisual {
        flipHorizontal = flipX
        flipVertical = flipY
        return super.create()
    }

    override fun storeInBundle(bundle: Bundle) {
        super.storeInBundle(bundle)
        bundle.put(KEY_TX, tx)
        bundle.put(KEY_TX_X, txX)
        bundle.put(KEY_TX_Y, txY)
        bundle.put(KEY_TILE_W, tileW)
        bundle.put(KEY_TILE_H, tileH)
        bundle.put(KEY_FLIP_X, flipX)
        bundle.put(KEY_FLIP_Y, flipY)
    }

    override fun restoreFromBundle(bundle: Bundle) {
        super.restoreFromBundle(bundle)
        tx = bundle.getString(KEY_TX)
        txX = bundle.getInt(KEY_TX_X)
        txY = bundle.getInt(KEY_TX_Y)
        tileW = bundle.getInt(KEY_TILE_W).coerceAtLeast(1)
        tileH = bundle.getInt(KEY_TILE_H).coerceAtLeast(1)
        flipX = bundle.getBoolean(KEY_FLIP_X)
        flipY = bundle.getBoolean(KEY_FLIP_Y)
    }

    companion object {
        private const val KEY_TX = "tx"
        private const val KEY_TX_X = "tx_x"
        private const val KEY_TX_Y = "tx_y"
        private const val KEY_TILE_W = "tile_w"
        private const val KEY_TILE_H = "tile_h"
        private const val KEY_FLIP_X = "flip_x"
        private const val KEY_FLIP_Y = "flip_y"
    }
}
