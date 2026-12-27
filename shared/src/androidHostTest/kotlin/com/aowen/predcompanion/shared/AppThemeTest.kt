package com.aowen.predcompanion.shared

import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.datastore.Theme
import org.junit.Assert.assertEquals
import org.junit.Test

class AppThemeTest {

    @Test
    fun `the sign-in screen is always dark, to stand out from its background`() {
        Theme.entries.forEach { saved ->
            assertEquals(Theme.DARK, appTheme(UserState.SignedOut, saved))
        }
    }

    @Test
    fun `otherwise the saved theme applies`() {
        assertEquals(Theme.LIGHT, appTheme(UserState.Loading, Theme.LIGHT))
        assertEquals(Theme.SYSTEM, appTheme(UserState.Loading, Theme.SYSTEM))
    }
}
