package com.egoal.darkestpixeldungeon.effects

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.GL20
import com.egoal.darkestpixeldungeon.Assets
import com.egoal.darkestpixeldungeon.Dungeon
import com.egoal.darkestpixeldungeon.DungeonTilemap
import com.egoal.darkestpixeldungeon.levels.lighting.LightSource
import com.watabou.gltextures.SmartTexture
import com.watabou.gltextures.TextureCache
import com.watabou.noosa.Game
import com.watabou.noosa.NoosaScript
import com.watabou.noosa.Visual
import com.watabou.noosa.audio.Sample
import com.watabou.utils.PointF
import com.watabou.utils.Random
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import java.nio.ShortBuffer
import kotlin.math.PI
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt

open class Beam private constructor(
    start: PointF,
    end: PointF,
    private val style: Style,
    private val duration: Float
) : Visual(0f, 0f, 0f, 0f) {

    data class Style(
        val outerColor: Int,
        val midColor: Int,
        val coreColor: Int,
        val baseWidth: Float,
        val lightColor: Int,
        val jitterAmp: Float = 0f,
        val sound: String? = Assets.SND_RAY,
        val outerAlpha: Float = 0.78f,
        val midAlpha: Float = 0.96f
    )

    private var timeLeft = duration
    private var jitterTimer = 0f

    private val startPt = PointF(start)
    private val endPt = PointF(end)
    private val dirX: Float
    private val dirY: Float
    private val perpX: Float
    private val perpY: Float
    private val length: Float

    private val isJagged = style.jitterAmp > 0f
    private val segments: Int
    private val jitterOffsets: FloatArray

    private val minX: Float
    private val minY: Float
    private val maxX: Float
    private val maxY: Float

    private val vertices: FloatBuffer
    private val indices: ShortBuffer
    private val texture: SmartTexture = if (isJagged) {
        TextureCache.createSolid(0xFFFFFFFF.toInt())
    } else {
        TextureCache.createRadialGlow(32)
    }

    init {
        val dx = end.x - start.x
        val dy = end.y - start.y
        length = max(1f, sqrt(dx * dx + dy * dy))
        dirX = dx / length
        dirY = dy / length
        perpX = -dirY
        perpY = dirX

        segments = if (isJagged) max(6, min(36, ceil(length / 8f).toInt())) else 3
        jitterOffsets = if (isJagged) FloatArray(segments + 1) else FloatArray(0)
        if (isJagged) regenerateJitter()

        val vertexCount = (segments + 1) * 2
        vertices = ByteBuffer.allocateDirect(vertexCount * 4 * (java.lang.Float.SIZE / 8))
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer()

        val indexCount = segments * 6
        indices = ByteBuffer.allocateDirect(indexCount * (java.lang.Short.SIZE / 8))
            .order(ByteOrder.nativeOrder())
            .asShortBuffer()

        for (i in 0 until segments) {
            val v0 = (i * 2).toShort()
            val v1 = (i * 2 + 1).toShort()
            val v2 = ((i + 1) * 2).toShort()
            val v3 = ((i + 1) * 2 + 1).toShort()
            indices.put(v0)
            indices.put(v1)
            indices.put(v2)
            indices.put(v1)
            indices.put(v3)
            indices.put(v2)
        }
        indices.position(0)

        val widthScale = if (isJagged) JAGGED_OUTER_WIDTH_SCALE else HALO_WIDTH_SCALE
        val margin = style.baseWidth * widthScale + style.jitterAmp
        minX = min(start.x, end.x) - margin
        minY = min(start.y, end.y) - margin
        maxX = max(start.x, end.x) + margin
        maxY = max(start.y, end.y) + margin

        style.sound?.let { Sample.INSTANCE.play(it) }
        emitTransientLights()
    }

    private fun emitTransientLights() {
        val level = Dungeon.level
        val samples = max(2, min(8, ceil(length / (DungeonTilemap.SIZE * 2.5f)).toInt() + 1))
        val lightDur = max(0.25f, duration * 0.9f)
        for (i in 0 until samples) {
            val t = i.toFloat() / (samples - 1)
            val wx = startPt.x + (endPt.x - startPt.x) * t
            val wy = startPt.y + (endPt.y - startPt.y) * t
            val tileX = (wx / DungeonTilemap.SIZE).toInt()
            val tileY = (wy / DungeonTilemap.SIZE).toInt()
            if (tileX in 0 until level.width() && tileY in 0 until level.height()) {
                level.addTransientLight(
                    LightSource.fromColor(
                        cell = tileX + tileY * level.width(),
                        rgb = style.lightColor,
                        radius = 4.0f,
                        intensity = 1.15f,
                        duration = lightDur
                    )
                )
            }
        }
    }

    private fun regenerateJitter() {
        jitterOffsets[0] = 0f
        jitterOffsets[segments] = 0f
        for (i in 1 until segments) {
            val t = i.toFloat() / segments
            val envelope = sin(PI * t).toFloat()
            jitterOffsets[i] = Random.Float(-1f, 1f) * style.jitterAmp * envelope
        }
    }

    override fun update() {
        super.update()

        if (isJagged) {
            jitterTimer += Game.elapsed
            if (jitterTimer >= JITTER_INTERVAL) {
                jitterTimer -= JITTER_INTERVAL
                regenerateJitter()
            }
        }

        timeLeft -= Game.elapsed
        if (timeLeft <= 0f) {
            killAndErase()
        }
    }

    override fun isVisible(): Boolean {
        val c = camera()
        if (c == null || !visible) return false

        return maxX >= c.scroll.x && minX <= c.scroll.x + c.width &&
                maxY >= c.scroll.y && minY <= c.scroll.y + c.height
    }

    override fun draw() {
        super.draw()
        val progress = max(0f, timeLeft / duration)
        if (progress <= 0f) return

        val script = NoosaScript.get()
        texture.bind()
        script.uModel.valueM4(matrix)
        script.camera(camera())

        // Separate blending prevents alpha saturation/graying when multiple additive layers overlap
        Gdx.gl.glBlendFuncSeparate(
            GL20.GL_SRC_ALPHA, GL20.GL_ONE,
            GL20.GL_ONE, GL20.GL_ONE_MINUS_SRC_ALPHA
        )

        val elapsed = duration - timeLeft
        val pulse = 0.92f + 0.08f * sin(elapsed * PULSE_SPEED)
        val alphaProgress = sqrt(progress)

        if (isJagged) {
            drawJaggedLayer(script, style.outerColor, 0.55f * alphaProgress, style.baseWidth * JAGGED_OUTER_WIDTH_SCALE * progress)
            drawJaggedLayer(script, style.midColor, 0.85f * alphaProgress, style.baseWidth * 1.45f * progress)
            drawJaggedLayer(script, style.coreColor, 1.00f * alphaProgress, style.baseWidth * 0.55f * progress)
        } else {
            val alphaScale = alphaProgress * pulse
            val widthScale = (0.35f + 0.65f * progress) * pulse

            // Wide soft colored halo around the beam and its endpoints while active.
            drawLaserLayer(script, style.lightColor, 0.42f * alphaScale, style.baseWidth * HALO_WIDTH_SCALE * widthScale)
            drawLaserLayer(script, style.outerColor, style.outerAlpha * alphaScale, style.baseWidth * OUTER_WIDTH_SCALE * widthScale)
            drawLaserLayer(script, style.midColor, style.midAlpha * alphaScale, style.baseWidth * 1.55f * widthScale)
            drawLaserLayer(script, style.coreColor, 1.00f * alphaProgress, style.baseWidth * 0.65f * widthScale)
        }

        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA)
    }

    private fun drawLaserLayer(
        script: NoosaScript,
        color: Int,
        alpha: Float,
        halfWidth: Float
    ) {
        if (halfWidth <= 0.02f || alpha <= 0.01f) return

        val capX = dirX * halfWidth
        val capY = dirY * halfWidth
        val offX = perpX * halfWidth
        val offY = perpY * halfWidth

        vertices.position(0)
        putSection(startPt.x - capX, startPt.y - capY, offX, offY, 0f)
        putSection(startPt.x, startPt.y, offX, offY, 0.5f)
        putSection(endPt.x, endPt.y, offX, offY, 0.5f)
        putSection(endPt.x + capX, endPt.y + capY, offX, offY, 1f)
        drawBoundVertices(script, color, alpha)
    }

    private fun drawJaggedLayer(
        script: NoosaScript,
        color: Int,
        alpha: Float,
        maxHalfWidth: Float
    ) {
        if (maxHalfWidth <= 0.02f || alpha <= 0.01f) return

        vertices.position(0)
        for (i in 0..segments) {
            val t = i.toFloat() / segments
            val taper = 0.25f + 0.75f * sin(PI * t).toFloat()
            val halfW = maxHalfWidth * taper

            val cx = startPt.x + dirX * (length * t) + perpX * jitterOffsets[i]
            val cy = startPt.y + dirY * (length * t) + perpY * jitterOffsets[i]

            putSection(cx, cy, perpX * halfW, perpY * halfW, 0.5f, 0.5f)
        }
        drawBoundVertices(script, color, alpha)
    }

    private fun drawBoundVertices(script: NoosaScript, color: Int, alpha: Float) {
        vertices.position(0)
        val r = ((color shr 16) and 0xFF) / 255f
        val g = ((color shr 8) and 0xFF) / 255f
        val b = (color and 0xFF) / 255f
        script.lighting(r, g, b, alpha, 0f, 0f, 0f, 0f)
        script.drawElements(vertices, indices, segments * 6)
    }

    private fun putSection(cx: Float, cy: Float, offX: Float, offY: Float, u: Float, vBottom: Float = 1f) {
        vertices.put(cx + offX)
        vertices.put(cy + offY)
        vertices.put(u)
        vertices.put(if (vBottom == 1f) 0f else vBottom)

        vertices.put(cx - offX)
        vertices.put(cy - offY)
        vertices.put(u)
        vertices.put(vBottom)
    }

    class DeathRay(s: PointF, e: PointF) : Beam(
        s, e,
        Style(
            outerColor = 0x7711CC,
            midColor = 0xBB33EE,
            coreColor = 0xFFFFFF,
            baseWidth = 3.5f,
            lightColor = 0x9933DD,
            outerAlpha = 0.90f,
            midAlpha = 1.00f
        ),
        0.5f
    )

    class LightRay(s: PointF, e: PointF) : Beam(
        s, e,
        Style(
            outerColor = 0x44BBFF,
            midColor = 0xAAEEFF,
            coreColor = 0xFFFFFF,
            baseWidth = 3.5f,
            lightColor = 0x88DDFF
        ),
        1.0f
    )

    class HealthRay(s: PointF, e: PointF) : Beam(
        s, e,
        Style(
            outerColor = 0x22DD66,
            midColor = 0x88FFAA,
            coreColor = 0xFFFFFF,
            baseWidth = 3.0f,
            lightColor = 0x44FF88
        ),
        0.75f
    )

    class ThickDeathRay(s: PointF, e: PointF) : Beam(
        s, e,
        Style(
            outerColor = 0x9911EE,
            midColor = 0xDD55FF,
            coreColor = 0xFFFFFF,
            baseWidth = 6.5f,
            lightColor = 0xBB44FF
        ),
        0.5f
    )

    class DarkRay(s: PointF, e: PointF) : Beam(
        s, e,
        Style(
            outerColor = 0x551188,
            midColor = 0x9933CC,
            coreColor = 0xEECCFF,
            baseWidth = 4.5f,
            lightColor = 0x7722AA
        ),
        2.0f
    )

    class LightningRay(s: PointF, e: PointF) : Beam(
        s, e,
        Style(
            outerColor = 0x3388FF,
            midColor = 0x88DDFF,
            coreColor = 0xFFFFFF,
            baseWidth = 2.4f,
            lightColor = 0x66BBFF,
            jitterAmp = 3.5f,
            sound = null
        ),
        0.35f
    )

    companion object {
        private const val HALO_WIDTH_SCALE = 4.5f
        private const val OUTER_WIDTH_SCALE = 2.8f
        private const val JAGGED_OUTER_WIDTH_SCALE = 2.6f
        private const val JITTER_INTERVAL = 1f / 22f
        private const val PULSE_SPEED = 45f
    }
}
