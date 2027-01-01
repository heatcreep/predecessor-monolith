package com.aowen.predcompanion.core.network.apollo

import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import com.aowen.predcompanion.core.network.apollo.type.TimeFrameInput
import com.aowen.predcompanion.core.network.apollo.type.SortDirection
import com.aowen.predcompanion.core.network.apollo.type.Role
import com.aowen.predcompanion.core.network.apollo.type.PatchType
import com.aowen.predcompanion.core.network.apollo.type.GuideOrderInput
import com.aowen.predcompanion.core.network.apollo.type.GuideOrderField
import com.aowen.predcompanion.core.network.apollo.type.GuideFilterInput
import com.aowen.predcompanion.core.network.GameVersion
import com.aowen.predcompanion.core.network.BuildsRequest
import com.aowen.predcompanion.core.network.BuildSort
import com.aowen.predcompanion.core.network.apollo.type.MatchKey
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.ApolloResponse
import com.apollographql.apollo.api.Optional

class ApolloKotlinPredGGNetwork(
    private val apolloClient: ApolloClient
) : PredGGNetworkDataSource {

    // USER -->
    override suspend fun getUser(): ApolloResponse<AuthedUserQuery.Data> =
        apolloClient.query(AuthedUserQuery()).execute()

    // ITEMS
    override suspend fun getAllItems(): ApolloResponse<ItemsQuery.Data> =
        apolloClient.query(ItemsQuery()).execute()

    // HEROES
    override suspend fun getAllHeroes(
        versionIds: List<String>?,
        previousVersionIds: List<String>?,
    ): ApolloResponse<HeroesQuery.Data> =
        apolloClient.query(
            HeroesQuery(
                versions = Optional.presentIfNotNull(versionIds),
                previousVersions = Optional.presentIfNotNull(previousVersionIds),
                hasPrevious = previousVersionIds != null,
            )
        ).execute()

    // ETERNALS
    override suspend fun getAllEternals(): ApolloResponse<AllPerksQuery.Data> =
        apolloClient.query(AllPerksQuery()).execute()

    // PLAYERS
    override suspend fun searchPlayers(search: String): ApolloResponse<SearchPlayersQuery.Data> =
        apolloClient.query(SearchPlayersQuery(search)).execute()

    override suspend fun getPlayer(playerId: String): ApolloResponse<PlayerQuery.Data> =
        apolloClient.query(PlayerQuery(playerId)).execute()

    // MATCHES
    override suspend fun getMatchById(matchId: String): ApolloResponse<MatchByIdQuery.Data> =
        apolloClient.query(MatchByIdQuery(MatchKey(id = Optional.present(matchId)))).execute()

    // BUILDS
    override suspend fun getBuilds(request: BuildsRequest): ApolloResponse<BuildsQuery.Data> =
        apolloClient.query(
            BuildsQuery(
                filter = Optional.present(request.toFilter()),
                order = Optional.present(request.toOrder()),
                limit = Optional.present(request.limit),
                offset = Optional.present(request.offset)
            )
        ).execute()

    override suspend fun getGameVersions(): List<GameVersion> =
        apolloClient.query(VersionsQuery()).execute().dataOrThrow().versions.map {
            GameVersion(
                id = it.id,
                releaseDate = it.releaseDate,
                isHotfix = it.patchType == PatchType.HOTFIX,
                isRolledBack = it.rollbackDate != null,
                name = it.name,
            )
        }

    private fun BuildsRequest.toFilter() = GuideFilterInput(
        hero = Optional.presentIfNotNull(heroId),
        searchKey = Optional.presentIfNotNull(searchKey),
        role = Optional.presentIfNotNull(
            Role.knownEntries.firstOrNull { it.name.equals(role, ignoreCase = true) }
        ),
        hasAbilityOrder = Optional.presentIfNotNull(hasSkillOrder),
        versions = Optional.presentIfNotNull(versionIds),
    )

    private fun BuildsRequest.toOrder() = GuideOrderInput(
        field = when (sort) {
            BuildSort.Score -> GuideOrderField.SCORE
            BuildSort.Newest -> GuideOrderField.CREATED_AT
        },
        order = SortDirection.DESC,
        scoreTimeframe = Optional.presentIfNotNull(
            scoredSince?.let { TimeFrameInput(startTime = Optional.present(it)) }
        ),
    )

    override suspend fun getBuildById(buildId: String): ApolloResponse<GuideByIdQuery.Data> =
        apolloClient.query(GuideByIdQuery(buildId)).execute()
}
