package com.aowen.predcompanion.core.datastore

import com.aowen.predcompanion.core.model.ui.theme.Console
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class UserPreferencesManagerTest {

    private val store = InMemoryPreferences()
    private val preferences = UserPreferencesManagerImpl(store)

    @Test
    fun `defaults to PC without skipped onboarding`() = runTest {
        assertEquals(Console.PC, preferences.console.first())
        assertFalse(preferences.hasSkippedOnboarding.first())
    }

    @Test
    fun `saves choices in the existing format`() = runTest {
        preferences.saveConsole(Console.PS5)
        preferences.setSkippedOnboarding()

        assertEquals(Console.PS5, preferences.console.first())
        assertTrue(preferences.hasSkippedOnboarding.first())
        assertEquals(
            mapOf<String, Any>("console" to "PS5", "skipped_onboarding" to "true"),
            store.stored(),
        )
    }
}
