package com.egoal.darkestpixeldungeon.levels.tiled

import com.badlogic.gdx.Gdx
import com.egoal.darkestpixeldungeon.levels.Level
import com.egoal.darkestpixeldungeon.levels.Terrain
import com.egoal.darkestpixeldungeon.levels.diggers.Rect
import com.egoal.darkestpixeldungeon.levels.features.Luminary
import org.w3c.dom.Element
import org.w3c.dom.Node
import javax.xml.parsers.DocumentBuilderFactory

/**
 * Lightweight Tiled (.tmx + external .tsx) loader for Darkest Pixel Dungeon.
 *
 * Layer conventions:
 * - "Terrain" / "Logic": optional explicit Terrain ID override layer (uses tile "terrain" property or localId).
 * - "Overhang*" / "Upper*" / "Roof*" / "Ceiling*" / "CustomWalls*": rendered in Level.customWalls (above actors).
 * - All other tile layers ("Ground*", "Walls*", "Props*", etc.): rendered in Level.customTiles (below actors)
 *   and automatically derive Level.map[] from tileset tile properties/class when not overridden by "Terrain".
 * - Object groups ("Markers" / "Objects"): supports "entrance", "exit", "luminary", "mob", and "arena" bounds.
 */
object TiledMapLoader {
    private const val FLIP_X_FLAG = 0x80000000L
    private const val FLIP_Y_FLAG = 0x40000000L
    private const val FLIP_D_FLAG = 0x20000000L
    private const val GID_MASK = 0x1FFFFFFFL

    data class TileMeta(
        val tileClass: String = "",
        val properties: Map<String, String> = emptyMap()
    )

    data class TilesetData(
        val firstGid: Int,
        val columns: Int,
        val tileWidth: Int,
        val tileHeight: Int,
        val imagePath: String,
        val tiles: Map<Int, TileMeta>
    )

    data class MapObject(
        val name: String,
        val type: String,
        val x: Float,
        val y: Float,
        val width: Float,
        val height: Float,
        val properties: Map<String, String>
    ) {
        fun cell(mapWidth: Int, tileW: Int, tileH: Int): Int {
            val gx = (x / tileW).toInt()
            val gy = (y / tileH).toInt()
            return gy * mapWidth + gx
        }

        fun rect(tileW: Int, tileH: Int): Rect {
            val x1 = (x / tileW).toInt()
            val y1 = (y / tileH).toInt()
            val x2 = ((x + width) / tileW).toInt() - 1
            val y2 = ((y + height) / tileH).toInt() - 1
            return Rect(x1, y1, maxOf(x1, x2), maxOf(y1, y2))
        }
    }

    data class LoadedTiledMap(
        val width: Int,
        val height: Int,
        val tileWidth: Int,
        val tileHeight: Int,
        val objects: List<MapObject>
    ) {
        fun findObject(name: String): MapObject? = objects.firstOrNull { it.name == name }
        fun findObjectsByType(type: String): List<MapObject> = objects.filter { it.type == type }
    }

    fun loadInto(level: Level, tmxPath: String): LoadedTiledMap {
        val doc = parseXml(tmxPath)
        val mapEl = doc.documentElement
        val mapW = mapEl.getAttribute("width").toInt()
        val mapH = mapEl.getAttribute("height").toInt()
        val tileW = mapEl.getAttribute("tilewidth").toIntOrNull() ?: 16
        val tileH = mapEl.getAttribute("tileheight").toIntOrNull() ?: 16

        level.resizeMap(mapW, mapH)
        level.tiledLayers.clear()

        val tmxDir = parentDir(tmxPath)
        val tilesets = ArrayList<TilesetData>()
        val objects = ArrayList<MapObject>()
        val explicitTerrain = BooleanArray(level.length())

        val children = mapEl.childNodes
        for (i in 0 until children.length) {
            val node = children.item(i)
            if (node.nodeType != Node.ELEMENT_NODE) continue
            val el = node as Element
            when (el.tagName) {
                "tileset" -> tilesets.add(parseTileset(el, tmxDir))
                "layer" -> processTileLayer(level, el, mapW, mapH, tilesets, explicitTerrain)
                "objectgroup" -> parseObjectGroup(el, objects)
            }
        }
        tilesets.sortByDescending { it.firstGid }

        // Apply marker objects (entrance, exit, luminaries)
        for (obj in objects) {
            val cell = obj.cell(mapW, tileW, tileH)
            if (cell !in 0 until level.length()) continue
            when (obj.type.lowercase()) {
                "entrance" -> {
                    level.entrance = cell
                    if (level.map[cell] == Terrain.WALL || level.map[cell] == Terrain.EMPTY) {
                        level.map[cell] = Terrain.ENTRANCE
                    }
                }
                "exit" -> {
                    level.exit = cell
                    if (level.map[cell] == Terrain.WALL || level.map[cell] == Terrain.EMPTY) {
                        level.map[cell] = Terrain.EXIT
                    }
                }
                "luminary" -> {
                    if (level.luminaries.none { it.pos == cell }) {
                        level.luminaries.add(Luminary(cell))
                    }
                }
            }
        }

        return LoadedTiledMap(mapW, mapH, tileW, tileH, objects)
    }

    private fun processTileLayer(
        level: Level,
        layerEl: Element,
        mapW: Int,
        mapH: Int,
        tilesets: List<TilesetData>,
        explicitTerrain: BooleanArray
    ) {
        val name = layerEl.getAttribute("name")
        val lowerName = name.lowercase()
        val isTerrainLayer = lowerName == "terrain" || lowerName == "logic"
        val isLosBlockLayer = lowerName == "losblock" || lowerName == "lightblock" || lowerName == "sightblock"
        val isOverhangLayer = lowerName.startsWith("overhang") ||
            lowerName.startsWith("upper") ||
            lowerName.startsWith("roof") ||
            lowerName.startsWith("ceiling") ||
            lowerName.startsWith("customwalls")
        val visible = layerEl.getAttribute("visible") != "0"

        val dataEl = firstChildElement(layerEl, "data") ?: return
        val gids = parseCsvGids(dataEl.textContent)
        val sortedTilesets = tilesets.sortedByDescending { it.firstGid }

        val losArray = if (isLosBlockLayer) {
            level.customLosBlocking ?: BooleanArray(level.length()).also { level.customLosBlocking = it }
        } else {
            null
        }

        val limit = minOf(gids.size, mapW * mapH)
        val localIds = IntArray(mapW * mapH) { -1 }
        val flipXArr = BooleanArray(mapW * mapH)
        val flipYArr = BooleanArray(mapW * mapH)
        var layerTileset: TilesetData? = null

        for (idx in 0 until limit) {
            val rawGid = gids[idx]
            if (rawGid == 0L) continue

            val flipX = (rawGid and FLIP_X_FLAG) != 0L
            val flipY = (rawGid and FLIP_Y_FLAG) != 0L
            val gid = (rawGid and GID_MASK).toInt()
            if (gid <= 0) continue

            if (isLosBlockLayer) {
                losArray?.set(idx, true)
                continue
            }

            val ts = sortedTilesets.firstOrNull { gid >= it.firstGid } ?: continue
            val localId = gid - ts.firstGid
            val meta = ts.tiles[localId]

            if (isTerrainLayer) {
                val terrainId = resolveTerrainId(meta, localId)
                level.map[idx] = terrainId
                explicitTerrain[idx] = true
                when (terrainId) {
                    Terrain.ENTRANCE -> level.entrance = idx
                    Terrain.LOCKED_EXIT, Terrain.UNLOCKED_EXIT, Terrain.EXIT -> level.exit = idx
                }
                continue
            }

            if (!explicitTerrain[idx]) {
                deriveTerrainFromMeta(meta)?.let { derived ->
                    level.map[idx] = derived
                }
            }

            if (!visible || ts.imagePath.isEmpty() || ts.columns <= 0) continue

            if (layerTileset == null) layerTileset = ts
            localIds[idx] = localId
            flipXArr[idx] = flipX
            flipYArr[idx] = flipY
        }

        if (!isTerrainLayer && !isLosBlockLayer && visible && layerTileset != null) {
            level.tiledLayers.add(
                TiledLayerData(
                    texturePath = layerTileset.imagePath,
                    tileWidth = layerTileset.tileWidth,
                    tileHeight = layerTileset.tileHeight,
                    mapWidth = mapW,
                    mapHeight = mapH,
                    localIds = localIds,
                    flipX = flipXArr,
                    flipY = flipYArr,
                    overhang = isOverhangLayer
                )
            )
        }
    }

    private fun resolveTerrainId(meta: TileMeta?, localId: Int): Int {
        val prop = meta?.properties?.get("terrain")
        if (prop != null) {
            parseTerrainToken(prop)?.let { return it }
        }
        return localId
    }

    private fun deriveTerrainFromMeta(meta: TileMeta?): Int? {
        if (meta == null) return null
        meta.properties["terrain"]?.let { token ->
            parseTerrainToken(token)?.let { return it }
        }
        val cat = (meta.properties["category"] ?: meta.tileClass).lowercase()
        val locked = meta.properties["locked"] == "true"
        val passable = meta.properties["passable"]?.toBooleanStrictOrNull()
        return when (cat) {
            "chasm" -> Terrain.CHASM
            "door" -> if (locked) Terrain.LOCKED_DOOR else Terrain.DOOR
            "gate" -> if (locked) Terrain.LOCKED_EXIT else Terrain.UNLOCKED_EXIT
            "wall", "wall_bevel", "wall_rim", "pillar" -> Terrain.WALL
            "platform" -> Terrain.EMPTY_SP
            "floor", "floor_bevel", "arch" -> Terrain.EMPTY
            "prop" -> if (passable == false) Terrain.BARRICADE else null
            else -> when (passable) {
                true -> Terrain.EMPTY
                false -> Terrain.WALL
                null -> null
            }
        }
    }

    private fun parseTerrainToken(token: String): Int? {
        token.toIntOrNull()?.let { return it }
        return when (token.uppercase()) {
            "CHASM" -> Terrain.CHASM
            "EMPTY" -> Terrain.EMPTY
            "GRASS" -> Terrain.GRASS
            "EMPTY_WELL" -> Terrain.EMPTY_WELL
            "WALL" -> Terrain.WALL
            "DOOR" -> Terrain.DOOR
            "OPEN_DOOR" -> Terrain.OPEN_DOOR
            "ENTRANCE" -> Terrain.ENTRANCE
            "EXIT" -> Terrain.EXIT
            "EMBERS" -> Terrain.EMBERS
            "LOCKED_DOOR" -> Terrain.LOCKED_DOOR
            "PEDESTAL" -> Terrain.PEDESTAL
            "WALL_DECO" -> Terrain.WALL_DECO
            "BARRICADE" -> Terrain.BARRICADE
            "EMPTY_SP" -> Terrain.EMPTY_SP
            "HIGH_GRASS" -> Terrain.HIGH_GRASS
            "LOCKED_EXIT" -> Terrain.LOCKED_EXIT
            "UNLOCKED_EXIT" -> Terrain.UNLOCKED_EXIT
            "WATER" -> Terrain.WATER
            "BOOKSHELF" -> Terrain.BOOKSHELF
            else -> null
        }
    }

    private fun parseTileset(tsEl: Element, tmxDir: String): TilesetData {
        val firstGid = tsEl.getAttribute("firstgid").toIntOrNull() ?: 1
        val source = tsEl.getAttribute("source")
        val resolvedEl: Element
        val baseDir: String
        if (source.isNotEmpty()) {
            val tsxPath = resolveRelativePath(tmxDir, source)
            resolvedEl = parseXml(tsxPath).documentElement
            baseDir = parentDir(tsxPath)
        } else {
            resolvedEl = tsEl
            baseDir = tmxDir
        }

        val tileW = resolvedEl.getAttribute("tilewidth").toIntOrNull() ?: 16
        val tileH = resolvedEl.getAttribute("tileheight").toIntOrNull() ?: 16
        var columns = resolvedEl.getAttribute("columns").toIntOrNull() ?: 0

        val imageEl = firstChildElement(resolvedEl, "image")
        val imageSource = imageEl?.getAttribute("source") ?: ""
        val imagePath = if (imageSource.isNotEmpty()) resolveRelativePath(baseDir, imageSource) else ""
        if (columns <= 0 && imageEl != null) {
            val imgW = imageEl.getAttribute("width").toIntOrNull() ?: 0
            if (imgW > 0 && tileW > 0) columns = imgW / tileW
        }

        val tiles = HashMap<Int, TileMeta>()
        val children = resolvedEl.childNodes
        for (i in 0 until children.length) {
            val node = children.item(i)
            if (node.nodeType != Node.ELEMENT_NODE) continue
            val el = node as Element
            if (el.tagName != "tile") continue
            val id = el.getAttribute("id").toIntOrNull() ?: continue
            val cls = el.getAttribute("class").ifEmpty { el.getAttribute("type") }
            val props = parseProperties(el)
            tiles[id] = TileMeta(cls, props)
        }

        return TilesetData(firstGid, columns, tileW, tileH, imagePath, tiles)
    }

    private fun parseObjectGroup(groupEl: Element, out: MutableList<MapObject>) {
        val children = groupEl.childNodes
        for (i in 0 until children.length) {
            val node = children.item(i)
            if (node.nodeType != Node.ELEMENT_NODE) continue
            val el = node as Element
            if (el.tagName != "object") continue
            out.add(
                MapObject(
                    name = el.getAttribute("name"),
                    type = el.getAttribute("type").ifEmpty { el.getAttribute("class") },
                    x = el.getAttribute("x").toFloatOrNull() ?: 0f,
                    y = el.getAttribute("y").toFloatOrNull() ?: 0f,
                    width = el.getAttribute("width").toFloatOrNull() ?: 0f,
                    height = el.getAttribute("height").toFloatOrNull() ?: 0f,
                    properties = parseProperties(el)
                )
            )
        }
    }

    private fun parseProperties(parent: Element): Map<String, String> {
        val propsEl = firstChildElement(parent, "properties") ?: return emptyMap()
        val result = HashMap<String, String>()
        val children = propsEl.childNodes
        for (i in 0 until children.length) {
            val node = children.item(i)
            if (node.nodeType != Node.ELEMENT_NODE) continue
            val el = node as Element
            if (el.tagName != "property") continue
            val k = el.getAttribute("name")
            if (k.isNotEmpty()) {
                result[k] = el.getAttribute("value").ifEmpty { el.textContent }
            }
        }
        return result
    }

    private fun parseCsvGids(csv: String): LongArray {
        val tokens = csv.split(',', '\n', '\r', ' ', '\t').filter { it.isNotEmpty() }
        val arr = LongArray(tokens.size)
        for (i in tokens.indices) {
            arr[i] = tokens[i].toLongOrNull() ?: 0L
        }
        return arr
    }

    private fun parseXml(internalPath: String) =
        Gdx.files.internal(internalPath).read().use { stream ->
            DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(stream)
        }

    private fun firstChildElement(parent: Element, tagName: String): Element? {
        val children = parent.childNodes
        for (i in 0 until children.length) {
            val node = children.item(i)
            if (node.nodeType == Node.ELEMENT_NODE && (node as Element).tagName == tagName) {
                return node
            }
        }
        return null
    }

    private fun parentDir(path: String): String {
        val idx = path.lastIndexOf('/')
        return if (idx <= 0) "" else path.substring(0, idx)
    }

    private fun resolveRelativePath(baseDir: String, relative: String): String {
        val parts = ArrayList<String>()
        if (baseDir.isNotEmpty()) {
            for (p in baseDir.split('/')) {
                if (p.isNotEmpty() && p != ".") parts.add(p)
            }
        }
        for (p in relative.split('/')) {
            when (p) {
                "", "." -> Unit
                ".." -> if (parts.isNotEmpty()) parts.removeAt(parts.size - 1)
                else -> parts.add(p)
            }
        }
        return parts.joinToString("/")
    }
}
