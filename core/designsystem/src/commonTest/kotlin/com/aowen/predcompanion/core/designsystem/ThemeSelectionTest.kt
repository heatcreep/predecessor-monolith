package com.aowen.predcompanion.core.designsystem

import com.aowen.predcompanion.core.datastore.Theme
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ThemeSelectionTest {

    @Test
    fun `the system theme follows the device`() {
        assertTrue(Theme.SYSTEM.isDark(systemDark = true))
        assertFalse(Theme.SYSTEM.isDark(systemDark = false))
    }

    @Test
    fun `a chosen theme overrides the device`() {
        assertTrue(Theme.DARK.isDark(systemDark = false))
        assertFalse(Theme.LIGHT.isDark(systemDark = true))
    }
}
