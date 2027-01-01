package com.aowen.predcompanion.core.data.repository.user

import com.aowen.predcompanion.core.data.repository.auth.AuthRepository
import com.aowen.predcompanion.core.database.dao.CurrentUserDao
import com.aowen.predcompanion.core.database.model.CurrentUserEntity
import com.aowen.predcompanion.core.network.apollo.AuthedUserQuery
import com.aowen.predcompanion.core.network.BuildsRequest
import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import com.aowen.predcompanion.core.network.apollo.fragment.PlayerFragment
import com.aowen.predcompanion.core.network.apollo.fragment.UserFragment
import com.apollographql.apollo.api.ApolloResponse
import com.benasher44.uuid.uuid4
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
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
        override suspend fun getAllHeroes(versionIds: List<String>?, previousVersionIds: List<String>?) = error("offline")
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

    /** Answers the profile request with [user]; everything else behaves as if offline. */
    private class UserNetwork(private val user: UserFragment?) :
        PredGGNetworkDataSource by OfflineNetwork {
        override suspend fun getUser() =
            ApolloResponse.Builder(AuthedUserQuery(), uuid4())
                .data(AuthedUserQuery.Data(user?.let { AuthedUserQuery.CurrentUser("User", it) }))
                .build()
    }

    @Test
    fun `syncing while signed out stays signed out`() = runTest {
        val repository = OfflineFirstUserRepository(UserNetwork(null), FakeDao(null), FakeAuthRepository(false))
        repository.settledState()

        repository.sync()

        assertEquals(UserState.SignedOut, repository.currentUserState.first())
    }

    @Test
    fun `a session with no user to show returns to sign in`() = runTest {
        val repository = OfflineFirstUserRepository(UserNetwork(null), FakeDao(null), FakeAuthRepository(true))

        assertEquals(UserState.SignedOut, repository.settledState())
    }

    @Test
    fun `a failed first profile request returns to sign in`() = runTest {
        val repository = OfflineFirstUserRepository(OfflineNetwork, FakeDao(null), FakeAuthRepository(true))

        assertEquals(UserState.SignedOut, repository.settledState())
    }

    @Test
    fun `a failed refresh keeps the cached user`() = runTest {
        val repository = OfflineFirstUserRepository(OfflineNetwork, FakeDao(cached), FakeAuthRepository(true))
        repository.settledState()

        repository.sync()

        assertEquals("Player", (repository.settledState() as UserState.SignedIn).currentUser.name)
    }

    @Test
    fun `a claimed player without a rating can sign in`() = runTest {
        val unrated = PlayerFragment(
            id = "p1",
            name = "Fresh",
            favRole = null,
            ratings = emptyList(),
            generalStatistic = null,
            heroStatistics = PlayerFragment.HeroStatistics(emptyList()),
        )
        val user = UserFragment("1", "Player", listOf(UserFragment.Player("Player", unrated)))
        val repository = OfflineFirstUserRepository(UserNetwork(user), FakeDao(null), FakeAuthRepository(true))

        val state = repository.settledState() as UserState.SignedIn

        assertEquals("Fresh", state.currentUser.players.single()?.name)
    }

    @Test
    fun `a cached user is refreshed on launch`() = runTest {
        val fresh = UserFragment("1", "Renamed", emptyList())
        val repository = OfflineFirstUserRepository(UserNetwork(fresh), FakeDao(cached), FakeAuthRepository(true))

        // The repository works on a real dispatcher, so the timeout must too
        withContext(Dispatchers.Default) {
            withTimeout(5_000) {
                repository.currentUserState.first { it is UserState.SignedIn && it.currentUser.name == "Renamed" }
            }
        }
    }
}
