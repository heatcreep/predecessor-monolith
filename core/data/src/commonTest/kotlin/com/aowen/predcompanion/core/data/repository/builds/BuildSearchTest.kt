package com.aowen.predcompanion.core.data.repository.builds

import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class BuildSearchTest {

    private class RecordingNetwork : PredGGNetworkDataSource {
        var requestedSearchKey: String? = "not requested"

        override suspend fun getBuilds(
            heroId: String?,
            searchKey: String?,
            limit: Int,
            offset: Int
        ): Nothing {
            requestedSearchKey = searchKey
            error("offline")
        }

        override suspend fun getUser() = error("offline")
        override suspend fun getAllItems() = error("offline")
        override suspend fun getAllHeroes() = error("offline")
        override suspend fun getAllEternals() = error("offline")
        override suspend fun searchPlayers(search: String) = error("offline")
        override suspend fun getPlayer(playerId: String) = error("offline")
        override suspend fun getMatchById(matchId: String) = error("offline")
        override suspend fun getBuildById(buildId: String) = error("offline")
    }

    private val network = RecordingNetwork()
    private val repository = OmedaCityBuildRepository(network)

    @Test
    fun `searching builds by name asks the API to filter by it`() = runTest {
        repository.fetchAllBuilds(name = "narbash")

        assertEquals("narbash", network.requestedSearchKey)
    }

    @Test
    fun `a blank name does not filter`() = runTest {
        repository.fetchAllBuilds(name = " ")

        assertEquals(null, network.requestedSearchKey)
    }
}
