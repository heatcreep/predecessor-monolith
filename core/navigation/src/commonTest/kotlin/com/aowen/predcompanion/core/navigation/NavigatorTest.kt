package com.aowen.predcompanion.core.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.aowen.predcompanion.navigation.Navigator
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class NavigatorTest {

    private data object Home : NavKey
    private data object Profile : NavKey
    private data class Details(val id: String) : NavKey

    private val state = NavigationState(
        startKey = Home,
        topLevelStack = NavBackStack(Home),
        subStacks = mapOf(Home to NavBackStack<NavKey>(Home), Profile to NavBackStack<NavKey>(Profile)),
    )
    private val navigator = Navigator(state)

    @Test
    fun `a detail key is pushed on the current tab`() {
        navigator.navigate(Details("1"))

        assertEquals(Details("1"), state.currentKey)
        assertEquals(Home, state.currentTopLevelKey)
    }

    @Test
    fun `each tab keeps its own stack`() {
        navigator.navigate(Details("1"))
        navigator.navigate(Profile)
        assertEquals(Profile, state.currentKey)

        navigator.navigate(Home)

        assertEquals(Details("1"), state.currentKey)
    }

    @Test
    fun `selecting the current tab returns to its root`() {
        navigator.navigate(Details("1"))
        navigator.navigate(Details("2"))

        navigator.navigate(Home)

        assertEquals(Home, state.currentKey)
    }

    @Test
    fun `going back from a tab root returns to the previous tab`() {
        navigator.navigate(Profile)

        navigator.goBack()

        assertEquals(Home, state.currentTopLevelKey)
    }

    @Test
    fun `going back from the start key is an error`() {
        assertFailsWith<IllegalStateException> { navigator.goBack() }
    }
}
