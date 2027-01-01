package com.aowen.predcompanion.core.data.repository.builds

import com.aowen.predcompanion.core.network.BuildSort
import com.aowen.predcompanion.core.network.BuildsRequest
import com.aowen.predcompanion.core.network.GameVersion
import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.time.Clock
import kotlin.time.Instant

class BuildFilterTest {

    private class RecordingNetwork : PredGGNetworkDataSource {
        var request: BuildsRequest? = null
        var versions = listOf<GameVersion>()

        override suspend fun getBuilds(request: BuildsRequest): Nothing {
            this.request = request
            error("offline")
        }

        override suspend fun getGameVersions() = versions

        override suspend fun getUser() = error("offline")
        override suspend fun getAllItems() = error("offline")
        override suspend fun getAllHeroes(versionIds: List<String>?, previousVersionIds: List<String>?) = error("offline")
        override suspend fun getAllEternals() = error("offline")
        override suspend fun searchPlayers(search: String) = error("offline")
        override suspend fun getPlayer(playerId: String) = error("offline")
        override suspend fun getMatchById(matchId: String) = error("offline")
        override suspend fun getBuildById(buildId: String) = error("offline")
    }

    private val now = Instant.parse("2026-12-27T00:00:00Z")
    private val network = RecordingNetwork()
    private val repository = OmedaCityBuildRepository(network, object : Clock {
        override fun now() = now
    })

    private fun version(id: String, released: String, hotfix: Boolean = false, rolledBack: Boolean = false) =
        GameVersion(id, Instant.parse("${released}T00:00:00Z"), hotfix, rolledBack)

    @Test
    fun `searching builds by name asks the API to filter by it`() = runTest {
        repository.fetchAllBuilds(name = "narbash")

        assertEquals("narbash", network.request?.searchKey)
    }

    @Test
    fun `a blank name does not filter`() = runTest {
        repository.fetchAllBuilds(name = " ")

        assertNull(network.request?.searchKey)
    }

    @Test
    fun `the role and skill order filters are sent`() = runTest {
        repository.fetchAllBuilds(role = "jungle", skillOrder = 1)

        assertEquals("jungle", network.request?.role)
        assertEquals(true, network.request?.hasSkillOrder)
    }

    @Test
    fun `popular ranks by score across all time`() = runTest {
        repository.fetchAllBuilds(order = "popular")

        assertEquals(BuildSort.Score, network.request?.sort)
        assertNull(network.request?.scoredSince)
    }

    @Test
    fun `trending ranks by the last 30 days of scores`() = runTest {
        repository.fetchAllBuilds(order = "trending")

        assertEquals(BuildSort.Score, network.request?.sort)
        assertEquals(Instant.parse("2026-11-27T00:00:00Z"), network.request?.scoredSince)
    }

    @Test
    fun `latest ranks by creation date`() = runTest {
        repository.fetchAllBuilds(order = "latest")

        assertEquals(BuildSort.Newest, network.request?.sort)
    }

    @Test
    fun `current version covers the latest patch and its hotfixes`() = runTest {
        network.versions = listOf(
            version("old", "2026-11-01"),
            version("patch", "2026-12-01"),
            version("hotfix", "2026-12-05", hotfix = true),
            version("pulled", "2026-12-10", rolledBack = true),
            version("upcoming", "2027-01-10"),
        )

        repository.fetchAllBuilds(currentVersion = 1)

        assertEquals(listOf("patch", "hotfix"), network.request?.versionIds)
    }

    @Test
    fun `any version is allowed unless current version is asked for`() = runTest {
        repository.fetchAllBuilds()

        assertNull(network.request?.versionIds)
    }
}
