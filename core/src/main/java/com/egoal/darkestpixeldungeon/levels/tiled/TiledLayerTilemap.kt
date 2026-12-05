package com.egoal.darkestpixeldungeon.levels.tiled

import com.watabou.noosa.TextureFilm
import com.watabou.noosa.Tilemap

/**
 * Renders one Tiled tile layer as a single unified Tilemap mesh with per-tile Flip X/Y support.
 */
class TiledLayerTilemap(private val layer: TiledLayerData) : Tilemap(
    layer.texturePath,
    TextureFilm(layer.texturePath, layer.tileWidth, layer.tileHeight)
) {
    init {
        if (layer.mapWidth > 0 && layer.localIds.isNotEmpty()) {
            map(layer.localIds, layer.mapWidth)
        }
    }

    override fun needsRender(pos: Int): Boolean = pos in data.indices && data[pos] >= 0

    override fun updateVertices() {
        super.updateVertices()
        val fx = layer.flipX
        val fy = layer.flipY
        for (pos in 0 until size) {
            val bufPos = bufferPositions[pos].toInt()
            if (bufPos == -1) continue
            val isFx = pos in fx.indices && fx[pos]
            val isFy = pos in fy.indices && fy[pos]
            if (!isFx && !isFy) continue

            val uv = tileset.get(data[pos]) ?: continue
            val uL = if (isFx) uv.right else uv.left
            val uR = if (isFx) uv.left else uv.right
            val vT = if (isFy) uv.bottom else uv.top
            val vB = if (isFy) uv.top else uv.bottom

            val base = bufPos * 16
            quads.put(base + 2, uL)
            quads.put(base + 3, vT)
            quads.put(base + 6, uR)
            quads.put(base + 7, vT)
            quads.put(base + 10, uR)
            quads.put(base + 11, vB)
            quads.put(base + 14, uL)
            quads.put(base + 15, vB)
        }
    }
}
