package com.egoal.darkestpixeldungeon.sprites

import com.egoal.darkestpixeldungeon.Assets
import com.egoal.darkestpixeldungeon.items.KindOfWeapon
import com.egoal.darkestpixeldungeon.items.quest.Pickaxe
import com.egoal.darkestpixeldungeon.items.weapon.melee.*
import com.egoal.darkestpixeldungeon.items.weapon.missiles.Boomerang

object DollSpriteSheets {
    const val BODY_ASSETS = Assets.HERO_BODY
    const val HEAD_ASSETS = Assets.HERO_HEAD
    const val ARMOR_ASSETS = Assets.HERO_ARMOR
    const val HELMET_ASSETS = Assets.HERO_HELMET
    const val WEAPON_ASSETS = Assets.HERO_WEAPONS

    object Body {
        const val BASE = 0
    }

    object Head {
        const val WARRIOR = 0
        const val MAGE = 1
        const val ROGUE = 2
        const val HUNTRESS = 3
        const val SORCERESS = 4
        const val EXILE = 5
    }

    object Armor {
        const val UNDERWARE_MALE = 0
        const val UNDERWARE_FEMALE = 1
        const val CLOTH_ARMOR = 2
        const val LEATHER_ARMOR = 3
        const val MAIL_ARMOR = 4
        const val SCALE_ARMOR = 5
        const val PLATE_ARMOR = 6

        // class armor (tier 6), one row per HeroClass.ordinal
        const val CLASS_ARMOR = 7
    }

    // weapons.png: NNYPD rows 0–23, DPD rows 24–55; -1 means not drawn
    // WeaponSprite ids: https://github.com/ravenwolf/No-Name-Yet-Pixel-Dungeon (GPLv3)
    const val WEAP_DAGGER = 0
    const val WEAP_ASSASSIN_BLADE = 1
    const val WEAP_GLADIUS = 5
    const val WEAP_SWORD = 6
    const val WEAP_KATANA = 7
    const val WEAP_SCIMITAR = 8
    const val WEAP_MAGE_STAFF = 10
    const val WEAP_MACE = 11
    const val WEAP_HAND_AXE = 12
    const val WEAP_BATTLE_AXE = 13
    const val WEAP_SPEAR = 15
    const val WEAP_GLAIVE = 16
    const val WEAP_HALBERD = 17
    const val WEAP_GREAT_AXE = 18
    const val WEAP_WARHAMMER = 19
    const val WEAP_GREATSWORD = 20
    const val WEAP_FLAIL = 21
    const val WEAP_DOUBLE_BLADE = 23

    const val WEAP_ROUND_SHIELD = 24
    const val WEAP_GREATSHIELD = 25
    const val WEAP_SPIKE_SHIELD = 26
    const val WEAP_MAGIC_BOW = 27
    const val WEAP_BATTLE_GLOVES = 28
    const val WEAP_KNUCKLES = 29
    const val WEAP_RED_HANDLE_DAGGER = 30
    const val WEAP_DIRK = 31
    const val WEAP_CEREMONIAL_SWORD = 32
    const val WEAP_BOETHIAHS_BLADE = 33
    const val WEAP_CRYSTALS_SWORDS = 34
    const val WEAP_RUNIC_BLADE = 35
    const val WEAP_DRIED_LEG = 36
    const val WEAP_SORCERESS_WAND = 37
    const val WEAP_SAI = 38
    const val WEAP_SHORT_STICKS = 39
    const val WEAP_NUNCHAKUS = 40
    const val WEAP_WHIP = 41
    const val WEAP_SICKLE = 42
    const val WEAP_KUSARIGAMA = 43
    const val WEAP_KUSARIGAMA_RANGED = 44
    const val WEAP_SCYTHE = 45
    const val WEAP_DAGGER_AXE = 48
    const val WEAP_FLAG = 49
    const val WEAP_LANCE = 50
    const val WEAP_LONGEST_SPEAR = 51
    const val WEAP_PITCHFORK = 52
    const val WEAP_PICKAXE = 53
    const val WEAP_BOOMERANG = 54
    const val WEAP_ENHANCED_BOOMERANG = 55

    sealed class WeaponVisual {
        object None : WeaponVisual()
        data class Legacy(val row: Int) : WeaponVisual()
        data class Custom(val name: String) : WeaponVisual()
    }

    /**
     * Maps a weapon to either a custom sheet under `actors/hero/weapons/<name>.png+.json`
     * or a fixed row in `weapons.png`.
     */
    fun weaponVisual(weapon: KindOfWeapon?): WeaponVisual {
        val custom = customWeaponName(weapon)
        if (custom != null) return WeaponVisual.Custom(custom)
        val row = weaponDrawId(weapon)
        return if (row >= 0) WeaponVisual.Legacy(row) else WeaponVisual.None
    }

    // Add custom weapon sheet names here (matching assets/actors/hero/weapons/<name>.png + .json)
    fun customWeaponName(weapon: KindOfWeapon?): String? = when (weapon) {
        else -> null
    }

    fun weaponDrawId(weapon: KindOfWeapon?): Int = when (weapon) {
        is Dagger, is ParryingDagger -> WEAP_DAGGER
        is AssassinsBlade -> WEAP_ASSASSIN_BLADE
        is ShortSword, is WornShortsword, is ButchersKnife -> WEAP_GLADIUS
        is Sword, is Longsword -> WEAP_SWORD
        is TengusKatana -> WEAP_KATANA
        is Scimitar, is Tulwar -> WEAP_SCIMITAR
        is MagesStaff, is CarvedStaff, is Quarterstaff -> WEAP_MAGE_STAFF
        is Mace -> WEAP_MACE
        is HandAxe -> WEAP_HAND_AXE
        is BattleAxe -> WEAP_BATTLE_AXE
        is Spear, is ShortSpear, is LongSpear -> WEAP_SPEAR
        is Glaive -> WEAP_GLAIVE
        is Halberd -> WEAP_HALBERD
        is Greataxe -> WEAP_GREAT_AXE
        is WarHammer -> WEAP_WARHAMMER
        is Claymore -> WEAP_GREATSWORD
        is Flail -> WEAP_FLAIL
        is PairSwords -> WEAP_DOUBLE_BLADE
        is RoundShield -> WEAP_ROUND_SHIELD
        is Greatshield -> WEAP_GREATSHIELD
        is SpikeShield -> WEAP_SPIKE_SHIELD
        is MagicBow -> WEAP_MAGIC_BOW
        is BattleGloves -> WEAP_BATTLE_GLOVES
        is Knuckles -> WEAP_KNUCKLES
        is RedHandleDagger -> WEAP_RED_HANDLE_DAGGER
        is Dirk -> WEAP_DIRK
        is CeremonialSword -> WEAP_CEREMONIAL_SWORD
        is BoethiahsBlade -> WEAP_BOETHIAHS_BLADE
        is CrystalsSwords -> WEAP_CRYSTALS_SWORDS
        is RunicBlade -> WEAP_RUNIC_BLADE
        is DriedLeg -> WEAP_DRIED_LEG
        is SorceressWand -> WEAP_SORCERESS_WAND
        is Sai -> WEAP_SAI
        is ShortSticks -> WEAP_SHORT_STICKS
        is Nunchakus -> WEAP_NUNCHAKUS
        is Whip -> WEAP_WHIP
        is Sickle -> WEAP_SICKLE
        is Kusarigama -> if (weapon.image == ItemSpriteSheet.KUSARIGAMA_RANGED) WEAP_KUSARIGAMA_RANGED else WEAP_KUSARIGAMA
        is Scythe -> WEAP_SCYTHE + (weapon.image - ItemSpriteSheet.SCYTHE).coerceIn(0, 2)
        is DaggerAxe -> WEAP_DAGGER_AXE
        is Flag -> WEAP_FLAG
        is Lance -> WEAP_LANCE
        is LongestSpear -> WEAP_LONGEST_SPEAR
        is Pitchfork -> WEAP_PITCHFORK
        is Pickaxe -> WEAP_PICKAXE
        is Boomerang -> if (weapon.image == ItemSpriteSheet.ENHANCED_BOOMERANG) WEAP_ENHANCED_BOOMERANG else WEAP_BOOMERANG
        is InvisibleBlade -> -1
        else -> -1
    }
}
