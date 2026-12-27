package com.aowen.predcompanion.core.datastore

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class ThemePreferencesTest {

    private val store = InMemoryPreferences()
    private val preferences = ThemePreferencesImpl(store)

    @Test
    fun `follows the system theme by default`() = runTest {
        assertEquals(Theme.SYSTEM, preferences.theme.first())
    }

    @Test
    fun `saves the theme in the existing format`() = runTest {
        preferences.saveTheme(Theme.DARK)

        assertEquals(Theme.DARK, preferences.theme.first())
        assertEquals(mapOf<String, Any>("theme" to "DARK"), store.stored())
    }
}
