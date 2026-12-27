package com.aowen.predcompanion.core.data.repository.user

import com.aowen.predcompanion.core.data.repository.auth.AuthRepository
import com.aowen.predcompanion.core.database.dao.CurrentUserDao
import com.aowen.predcompanion.core.database.model.CurrentUserEntity
import com.aowen.predcompanion.core.network.BuildsRequest
import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class UserRepositoryTest {

    private class FakeAuthRepository(signedIn: Boolean) : AuthRepository {
        override val isLoggedIn = MutableStateFlow(signedIn)
        override suspend fun freshAccessToken(): String? = null
        override suspend fun signOut() {
            isLoggedIn.value = false
        }
    }

    private class FakeDao(user: CurrentUserEntity?) : CurrentUserDao {
        val user = MutableStateFlow(user)
        override fun getCurrentUser() = this.user
        override suspend fun upsertCurrentUser(user: CurrentUserEntity) {
            this.user.value = user
        }
        override suspend fun deleteCurrentUser() {
            user.value = null
        }
    }

    // The cached-user paths under test never reach the network
    private object OfflineNetwork : PredGGNetworkDataSource {
        override suspend fun getUser() = error("offline")
        override suspend fun getAllItems() = error("offline")
        override suspend fun getAllHeroes() = error("offline")
        override suspend fun getAllEternals() = error("offline")
        override suspend fun searchPlayers(search: String) = error("offline")
        override suspend fun getPlayer(playerId: String) = error("offline")
        override suspend fun getMatchById(matchId: String) = error("offline")
        override suspend fun getBuilds(request: BuildsRequest) = error("unused")
        override suspend fun getGameVersions() = error("unused")
        override suspend fun getBuildById(buildId: String) = error("offline")
    }

    private val cached = CurrentUserEntity(id = "1", userName = "Player", players = emptyList())

    private suspend fun UserRepository.settledState() =
        currentUserState.first { it != UserState.Loading }

    @Test
    fun `a signed in user is served from the cache`() = runTest {
        val repository = OfflineFirstUserRepository(OfflineNetwork, FakeDao(cached), FakeAuthRepository(true))

        val state = repository.settledState() as UserState.SignedIn

        assertEquals("Player", state.currentUser.name)
    }

    @Test
    fun `reports signed out without a session`() = runTest {
        val repository = OfflineFirstUserRepository(OfflineNetwork, FakeDao(cached), FakeAuthRepository(false))

        assertEquals(UserState.SignedOut, repository.settledState())
    }

    @Test
    fun `clearing the user ends the session and removes the cache`() = runTest {
        val auth = FakeAuthRepository(true)
        val dao = FakeDao(cached)
        val repository = OfflineFirstUserRepository(OfflineNetwork, dao, auth)
        repository.settledState()

        repository.clearUser()

        assertEquals(false, auth.isLoggedIn.value)
        assertNull(dao.user.value)
    }
}
