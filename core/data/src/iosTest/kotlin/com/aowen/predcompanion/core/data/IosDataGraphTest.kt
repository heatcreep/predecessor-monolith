package com.aowen.predcompanion.core.data

import com.aowen.predcompanion.core.data.di.dataModule
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.data.repository.matches.MatchHistoryRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.database.dao.CurrentUserDao
import com.aowen.predcompanion.core.database.model.CurrentUserEntity
import com.aowen.predcompanion.core.datastore.Theme
import com.aowen.predcompanion.core.datastore.ThemePreferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.koin.dsl.koinApplication
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class IosDataGraphTest {

    @Test
    fun `the iOS graph builds and reaches its real database and preferences`() = runTest {
        val koin = koinApplication { modules(dataModule) }.koin

        assertNotNull(koin.get<HeroRepository>())
        assertNotNull(koin.get<MatchHistoryRepository>())

        val dao = koin.get<CurrentUserDao>()
        val user = CurrentUserEntity(id = "1", userName = "Player", players = emptyList())
        dao.upsertCurrentUser(user)
        assertEquals(user, dao.getCurrentUser().first())
        dao.deleteCurrentUser()

        val preferences = koin.get<ThemePreferences>()
        preferences.saveTheme(Theme.DARK)
        assertEquals(Theme.DARK, preferences.theme.first())

        // No iOS sign-in yet
        assertEquals(
            UserState.SignedOut,
            koin.get<UserRepository>().currentUserState.first { it != UserState.Loading },
        )
    }
}
