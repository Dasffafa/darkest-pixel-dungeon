package com.egoal.darkestpixeldungeon.levels.branches

import com.egoal.darkestpixeldungeon.levels.*

object Branches {
    const val MAIN = "main"
    const val WARRIOR_QUEST = "warrior_quest"
    const val TEST = "test"

    private val registry = LinkedHashMap<String, Branch>()

    init {
        registerDefaults()
    }

    private fun registerDefaults() {
        registry.clear()

        register(
            Branch(
                id = MAIN,
                minDepth = 0,
                maxDepth = 26,
                bossDepths = setOf(5, 10, 15, 20, 25)
            ) { depth ->
                when (depth) {
                    0 -> VillageLevel()
                    1, 2, 3, 4 -> SewerLevel()
                    5 -> SewerBossLevel()
                    6, 7, 8, 9 -> PrisonLevel()
                    10 -> PrisonBossLevel()
                    11, 12, 13, 14 -> CavesLevel()
                    15 -> CavesBossLevel()
                    16, 17, 18, 19 -> CityLevel()
                    20 -> CityBossLevel()
                    21 -> LastShopLevel()
                    22, 23, 24 -> HallsLevel()
                    25 -> HallsBossLevel()
                    26 -> LastLevel()
                    else -> DeadEndLevel()
                }
            }
        )

        register(
            Branch(
                id = WARRIOR_QUEST,
                minDepth = 1,
                maxDepth = 1,
                bossDepths = setOf(1)
            ) { depth ->
                when (depth) {
                    1 -> WarriorQuestLevel()
                    else -> null
                }
            }
        )

        register(
            Branch(
                id = TEST,
                minDepth = 1,
                maxDepth = 1
            ) { depth ->
                when (depth) {
                    1 -> TestLevel()
                    else -> null
                }
            }
        )
    }

    fun register(branch: Branch) {
        registry[branch.id] = branch
    }

    fun get(id: String): Branch? = registry[id]

    fun exists(id: String): Boolean = registry.containsKey(id)

    fun all(): List<Branch> = registry.values.toList()
}
