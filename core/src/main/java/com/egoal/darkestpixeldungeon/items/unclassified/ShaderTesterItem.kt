package com.egoal.darkestpixeldungeon.items.unclassified

import com.egoal.darkestpixeldungeon.actors.Actor
import com.egoal.darkestpixeldungeon.actors.hero.Hero
import com.egoal.darkestpixeldungeon.effects.shaders.CutDeathEffect
import com.egoal.darkestpixeldungeon.effects.shaders.DeathShaderType
import com.egoal.darkestpixeldungeon.effects.shaders.GoldStatueEffect
import com.egoal.darkestpixeldungeon.effects.shaders.HslSpriteEffect
import com.egoal.darkestpixeldungeon.effects.shaders.RadishDeathEffect
import com.egoal.darkestpixeldungeon.effects.shaders.SpriteShaderEffect
import com.egoal.darkestpixeldungeon.items.Item
import com.egoal.darkestpixeldungeon.messages.M
import com.egoal.darkestpixeldungeon.scenes.CellSelector
import com.egoal.darkestpixeldungeon.scenes.GameScene
import com.egoal.darkestpixeldungeon.sprites.CharSprite
import com.egoal.darkestpixeldungeon.sprites.ItemSprite
import com.egoal.darkestpixeldungeon.sprites.ItemSpriteSheet
import com.egoal.darkestpixeldungeon.utils.GLog
import com.watabou.noosa.NoosaScript
import com.watabou.utils.Bundle

class ShaderTesterItem @JvmOverloads constructor(
    private var presetId: String = PRESETS.first().id
) : Item() {

    init {
        image = ItemSpriteSheet.WAND_PRISMATIC_LIGHT
        defaultAction = AC_PLAY
        usesTargeting = true
        unique = true
        stackable = false
        identify()
    }

    private val preset: Preset
        get() = PRESET_MAP[presetId] ?: PRESETS.first()

    override fun name(): String = preset.title

    override fun desc(): String = M.L(this, "desc", preset.title)

    override fun glowing(): ItemSprite.Glowing = ItemSprite.Glowing(preset.color, 0.8f)

    override fun actions(hero: Hero): ArrayList<String> = super.actions(hero).apply {
        add(AC_PLAY)
    }

    override fun execute(hero: Hero, action: String) {
        super.execute(hero, action)
        if (action == AC_PLAY) {
            curUser = hero
            GameScene.selectCell(object : CellSelector.Listener {
                override fun onSelect(cell: Int?) {
                    if (cell == null) return
                    val target = Actor.findChar(cell)
                    if (target == null || !target.hasSprite) {
                        GLog.w(M.L(ShaderTesterItem::class.java, "no_target"))
                        return
                    }
                    playOnSprite(target.sprite)
                }

                override fun prompt(): String = M.L(ShaderTesterItem::class.java, "prompt")
            })
        }
    }

    private fun playOnSprite(sprite: CharSprite) {
        val current = sprite.shaderEffect
        val original = if (current is PreviewShaderEffect) current.originalEffect else current
        val baseX = if (current is PreviewShaderEffect) current.savedX else sprite.x
        val baseY = if (current is PreviewShaderEffect) current.savedY else sprite.y

        sprite.clearShaderEffect()
        sprite.x = baseX
        sprite.y = baseY

        val effect = preset.createEffect()
        sprite.shaderEffect = PreviewShaderEffect(
            inner = effect,
            duration = preset.duration,
            originalEffect = original,
            savedX = baseX,
            savedY = baseY
        )
    }

    override fun price(): Int = 0

    override fun storeInBundle(bundle: Bundle) {
        super.storeInBundle(bundle)
        bundle.put(KEY_PRESET, presetId)
    }

    override fun restoreFromBundle(bundle: Bundle) {
        super.restoreFromBundle(bundle)
        val id = bundle.getString(KEY_PRESET)
        if (id.isNotEmpty() && PRESET_MAP.containsKey(id)) {
            presetId = id
        }
    }

    private class PreviewShaderEffect(
        private val inner: SpriteShaderEffect,
        private val duration: Float,
        val originalEffect: SpriteShaderEffect?,
        val savedX: Float,
        val savedY: Float
    ) : SpriteShaderEffect {
        private var elapsedTime = 0f

        override fun update(sprite: CharSprite, elapsed: Float) {
            elapsedTime += elapsed
            inner.update(sprite, elapsed)
            if (elapsedTime >= duration) {
                sprite.shaderEffect = originalEffect
                sprite.x = savedX
                sprite.y = savedY
                val ch = sprite.ch
                if (ch != null && ch.isAlive) {
                    sprite.place(ch.pos)
                }
                sprite.idle()
            }
        }

        override fun prepare(sprite: CharSprite): NoosaScript = inner.prepare(sprite)
    }

    data class Preset(
        val id: String,
        val title: String,
        val color: Int,
        val duration: Float,
        val createEffect: () -> SpriteShaderEffect
    )

    companion object {
        const val AC_PLAY = "PLAY"
        private const val KEY_PRESET = "preset_id"

        val PRESETS: List<Preset> = listOf(
            Preset("cut_death", "CutDeath (斩裂)", 0xFF5555, CutDeathEffect.DEFAULT_DURATION + 0.1f) {
                CutDeathEffect()
            },
            Preset("gold_statue", "GoldStatue (点金)", 0xFFD740, 0.85f) {
                GoldStatueEffect(0.7f)
            },
            Preset("shader_cut", "Shaders: Cut (斜切)", 0xFF8866, RadishDeathEffect.defaultDuration(DeathShaderType.CUT) + 0.1f) {
                RadishDeathEffect(DeathShaderType.CUT)
            },
            Preset("shader_burn", "Shaders: Burn (焚毁)", 0xFF6622, RadishDeathEffect.defaultDuration(DeathShaderType.BURN) + 0.1f) {
                RadishDeathEffect(DeathShaderType.BURN)
            },
            Preset("shader_ellipse", "Shaders: Ellipse (圆蚀)", 0xBB66FF, RadishDeathEffect.defaultDuration(DeathShaderType.ELLIPSE) + 0.1f) {
                RadishDeathEffect(DeathShaderType.ELLIPSE)
            },
            Preset("shader_acid", "Shaders: Acid (酸蚀)", 0x55EE55, RadishDeathEffect.defaultDuration(DeathShaderType.ACID) + 0.1f) {
                RadishDeathEffect(DeathShaderType.ACID)
            },
            Preset("shader_wipe", "Shaders: Wipe (擦除)", 0x88CCFF, RadishDeathEffect.defaultDuration(DeathShaderType.WIPE) + 0.1f) {
                RadishDeathEffect(DeathShaderType.WIPE)
            },
            Preset("shader_alpha", "Shaders: Alpha (渐隐)", 0xCCCCCC, RadishDeathEffect.defaultDuration(DeathShaderType.ALPHA) + 0.1f) {
                RadishDeathEffect(DeathShaderType.ALPHA)
            },
            Preset("shader_singularity", "Shaders: Singularity (奇点)", 0xAA44FF, RadishDeathEffect.defaultDuration(DeathShaderType.SINGULARITY) + 0.1f) {
                RadishDeathEffect(DeathShaderType.SINGULARITY)
            },
            Preset("shader_noise", "Shaders: Noise (噪点消融)", 0xAAAA88, RadishDeathEffect.defaultDuration(DeathShaderType.NOISE) + 0.1f) {
                RadishDeathEffect(DeathShaderType.NOISE)
            },
            Preset("shader_light_dissolve", "Shaders: LightDissolve (光解)", 0xFFFFAA, RadishDeathEffect.defaultDuration(DeathShaderType.LIGHT_DISSOLVE) + 0.1f) {
                RadishDeathEffect(DeathShaderType.LIGHT_DISSOLVE)
            },
            Preset("shader_light_evaporate", "Shaders: LightEvaporate (光尘升华)", 0xFFFFFF, RadishDeathEffect.defaultDuration(DeathShaderType.LIGHT_EVAPORATE) + 0.1f) {
                RadishDeathEffect(DeathShaderType.LIGHT_EVAPORATE)
            },
            Preset("hsl_frost", "HSL: Frost (冰冻蓝)", 0x66CCFF, 1.5f) {
                HslSpriteEffect(hue = 0.55f, saturation = 0.35f, lightness = 0.15f)
            },
            Preset("hsl_poison", "HSL: Poison (剧毒绿)", 0x44DD44, 1.5f) {
                HslSpriteEffect(hue = 0.30f, saturation = 0.45f, lightness = 0.05f)
            },
            Preset("hsl_burn", "HSL: Burn (灼烧红)", 0xFF4422, 1.5f) {
                HslSpriteEffect(hue = -0.05f, saturation = 0.55f, lightness = 0.10f)
            },
            Preset("hsl_shadow", "HSL: Shadow (暗影紫)", 0x8833CC, 1.5f) {
                HslSpriteEffect(hue = 0.78f, saturation = 0.35f, lightness = -0.20f)
            },
            Preset("hsl_gold", "HSL: Gold (流金)", 0xFFCC33, 1.5f) {
                HslSpriteEffect(hue = 0.12f, saturation = 0.60f, lightness = 0.15f)
            }
        )

        private val PRESET_MAP: Map<String, Preset> = PRESETS.associateBy { it.id }
    }
}
