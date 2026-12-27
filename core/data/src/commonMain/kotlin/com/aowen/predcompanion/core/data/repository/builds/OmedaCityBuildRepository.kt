package com.aowen.predcompanion.core.data.repository.builds

import com.aowen.predcompanion.core.model.data.HeroBuild
import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import com.aowen.predcompanion.core.network.Resource
import kotlin.time.Duration.Companion.days
import kotlin.time.Clock
import com.aowen.predcompanion.core.network.BuildsRequest
import com.aowen.predcompanion.core.network.BuildSort
import com.aowen.predcompanion.core.network.apollo.fragment.GuideFragment
import com.aowen.predcompanion.core.network.apollo.type.AbilityKey
import com.aowen.predcompanion.core.network.safeGraphQlCall
import com.aowen.predcompanion.core.model.data.toOneDecimalString

class OmedaCityBuildRepository(
    private val predGGNetwork: PredGGNetworkDataSource,
    private val clock: Clock = Clock.System,
) : BuildRepository {

    private val pageSize = 20

    private var currentVersionIds: List<String>? = null

    /** The latest patch plus any hotfixes released on top of it. */
    private suspend fun currentVersionIds(): List<String>? =
        currentVersionIds ?: predGGNetwork.getGameVersions()
            .filter { !it.isRolledBack && it.releaseDate != null && it.releaseDate!! <= clock.now() }
            .sortedBy { it.releaseDate }
            .let { released -> released.drop(released.indexOfLast { !it.isHotfix }.coerceAtLeast(0)) }
            .map { it.id }
            .takeIf { it.isNotEmpty() }
            ?.also { currentVersionIds = it }

    override suspend fun fetchAllBuilds(
        name: String?,
        role: String?,
        order: String?,
        heroId: String?,
        skillOrder: Int?,
        currentVersion: Int?,
        page: Int?,
        limit : Int?,
    ): Resource<List<HeroBuild>> =
        safeGraphQlCall(
            apiCall = {
                val sort = order?.lowercase()
                predGGNetwork.getBuilds(
                    BuildsRequest(
                        heroId = heroId,
                        searchKey = name?.takeIf { it.isNotBlank() },
                        role = role,
                        hasSkillOrder = if (skillOrder != null) true else null,
                        versionIds = if (currentVersion != null) currentVersionIds() else null,
                        sort = if (sort == "latest") BuildSort.Newest else BuildSort.Score,
                        scoredSince = if (sort == "trending") clock.now() - 30.days else null,
                        limit = limit ?: pageSize,
                        offset = ((page ?: 1) - 1) * (limit ?: pageSize)
                    )
                )
            },
            transform = { data ->
                data.guidesPaginated.results.map { it.guideFragment.asHeroBuild() }
            }
        )

    override suspend fun fetchBuildById(buildId: String): Resource<HeroBuild> =
        safeGraphQlCall(
            apiCall = { predGGNetwork.getBuildById(buildId) },
            transform = { data ->
                data.guide?.guideFragment?.asHeroBuild()
                    ?: throw IllegalStateException("Build with id $buildId not found")
            }
        )
}

private fun GuideFragment.asHeroBuild(): HeroBuild {
    val primaryModule = modules.firstOrNull { it.primary } ?: modules.firstOrNull()
    val score = averageScore?.coerceIn(0.0, 100.0)?.div(100f)?.times(5f)?.toFloat()
    return HeroBuild(
        id = id,
        title = title,
        author = author.name,
        role = role.name.lowercase(),
        heroId = hero.id.toLongOrNull() ?: 999L,
        buildItemIds = primaryModule?.items?.mapNotNull { it.id.toIntOrNull() } ?: emptyList(),
        fiveStarScore = (score ?: 0.0).toDouble().toOneDecimalString(),
        modules = modules.map { module ->
            HeroBuild.ItemModule(
                id = module.id,
                title = module.title ?: "",
                itemIds = module.items?.mapNotNull { item -> item.id.toIntOrNull() } ?: emptyList(),
            )
        },
        createdAt = createdAt.toString(),
        updatedAt = updatedAt.toString(),
        version = version.name,
        skillOrder = skillOrderOf(
            (listOfNotNull(primaryModule) + modules).map { it.abilityOrder }
        ),
    )
}

/** The rows of the skill grid, from the first of [abilityOrders] that has one. */
internal fun skillOrderOf(abilityOrders: List<List<AbilityKey>?>): List<Int>? =
    abilityOrders.firstOrNull { !it.isNullOrEmpty() }?.map {
        when (it) {
            AbilityKey.PRIMARY -> 1
            AbilityKey.SECONDARY -> 2
            AbilityKey.ULTIMATE -> 3
            AbilityKey.ALTERNATE -> 4
            else -> 0
        }
    }
