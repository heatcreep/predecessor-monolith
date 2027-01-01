package com.aowen.predcompanion.core.data.repository.heroes

import com.aowen.predcompanion.core.data.helpers.patches
import com.aowen.predcompanion.core.model.data.GamePatch
import com.aowen.predcompanion.core.data.model.asHeroDetails
import com.aowen.predcompanion.core.model.data.HeroDetails
import com.aowen.predcompanion.core.model.data.HeroStatistics
import com.aowen.predcompanion.core.model.data.RateChange
import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import com.aowen.predcompanion.core.network.Resource
import com.aowen.predcompanion.core.network.apollo.HeroesQuery
import com.aowen.predcompanion.core.network.safeGraphQlCall
import kotlin.time.Clock
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class OmedaCityHeroRepository(
    private val predGGNetwork: PredGGNetworkDataSource,
    private val clock: Clock = Clock.System,
) : HeroRepository {

    private val _allHeroes: MutableStateFlow<Map<String, HeroDetails>> = MutableStateFlow(emptyMap())
    override val allHeroes: StateFlow<Map<String, HeroDetails>> = _allHeroes

    private var patch: GamePatch? = null
    private var previousPatch: GamePatch? = null

    override suspend fun fetchAllHeroes() {
        val patches = releasedPatches()
        patch = patches.lastOrNull()
        previousPatch = patches.getOrNull(patches.lastIndex - 1)
        val result = safeGraphQlCall<HeroesQuery.Data, List<HeroDetails>>(
            apiCall = { predGGNetwork.getAllHeroes(patch?.versionIds, previousPatch?.versionIds) },
            transform = { data -> data.heroes.map {
                it.heroFragment.asHeroDetails().copy(
                    generalStatistic = it.generalStatistic?.result?.let { result ->
                        heroStatistic(result.matchesPlayed, result.matchesWon, result.matchesBanned)
                    },
                    previousStatistic = it.previousStatistic?.result?.let { result ->
                        heroStatistic(result.matchesPlayed, result.matchesWon, result.matchesBanned)
                    },
                )
            } }
        )
        if (result is Resource.Success) {
            _allHeroes.update { result.data.associateBy { it.id } }
        }
    }

    /** Empty if the versions cannot be read, which counts every version. Heroes still have to load. */
    private suspend fun releasedPatches(): List<GamePatch> = try {
        predGGNetwork.getGameVersions().patches(clock.now())
    } catch (e: CancellationException) {
        throw e
    } catch (_: Exception) {
        emptyList()
    }

    override fun getHeroName(heroId: String): String =
        allHeroes.value[heroId]?.name ?: ""

    override fun getHeroByName(heroName: String): HeroDetails? =
        allHeroes.value.values.firstOrNull {
            it.displayName == heroName
        }

    override fun getHeroImageSrcById(heroId: String): String =
        allHeroes.value[heroId]?.imageUrl ?: ""

    override suspend fun fetchAllHeroStatistics(timeFrame: String?): Resource<List<HeroStatistics>> =
        Resource.Success(statistics())

    override suspend fun fetchHeroStatisticsById(heroId: String): Resource<HeroStatistics?> =
        Resource.Success(statistics().find { it.heroId == heroId })

    private fun statistics(): List<HeroStatistics> {
        val heroes = allHeroes.value.values
        val previous = heroes.mapNotNull { hero ->
            hero.previousStatistic?.let { hero.id to hero.copy(generalStatistic = it) }
        }.toMap()
        return heroes.toHeroStatistics(previous).map {
            it.copy(patch = patch?.name, previousPatch = previousPatch?.name)
        }
    }

    private fun heroStatistic(played: Int, won: Int, banned: Int) =
        HeroDetails.HeroGeneralStatistic(
            matchesPlayed = played,
            matchesBanned = banned,
            winRate = if (played > 0) (won.toFloat() / played).coerceIn(0f..1f) else 0f,
        )

}

/** Ranked matches are five against five. */
private const val HEROES_PER_MATCH = 10

/** With no role filter the API counts each ban once for every role. */
private const val ROLES = 5

internal fun Collection<HeroDetails>.toHeroStatistics(
    previous: Map<String, HeroDetails> = emptyMap(),
): List<HeroStatistics> {
    val before = if (previous.isEmpty()) emptyMap() else previous.values.toRates().associateBy { it.heroId }
    return toRates().map { now ->
        val then = before[now.heroId]?.takeIf { previous.getValue(now.heroId).timesPlayed > 0 }
        now.copy(
            change = then?.let {
                RateChange(
                    winRate = now.winRate - it.winRate,
                    pickRate = now.pickRate - it.pickRate,
                    banRate = now.banRate - it.banRate,
                )
            }
        )
    }
}

private val HeroDetails.timesPlayed: Int
    get() = generalStatistic?.matchesPlayed ?: 0

private fun Collection<HeroDetails>.toRates(): List<HeroStatistics> {
    // The API has no pick or ban rate, so the number of matches comes from every hero's picks
    val matches = sumOf { it.generalStatistic?.matchesPlayed ?: 0 }.toFloat() / HEROES_PER_MATCH
    return map {
        HeroStatistics(
            heroId = it.id,
            heroImageSrc = it.imageUrl,
            name = it.name,
            heroName = it.displayName,
            winRate = it.generalStatistic?.winRate ?: 0f,
            pickRate = if (matches > 0) (it.generalStatistic?.matchesPlayed ?: 0) / matches else 0f,
            banRate = if (matches > 0) (it.generalStatistic?.matchesBanned ?: 0).toFloat() / ROLES / matches else 0f,
        )
    }
}
