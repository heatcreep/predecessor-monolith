package com.aowen.predcompanion.shared

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable

/** Navigation bar colors, the same on Android and iOS. */
object PCNavigationDefaults {
    @Composable
    fun navigationContentColor() = MaterialTheme.colorScheme.secondary

    @Composable
    fun navigationSelectedContentColor() = MaterialTheme.colorScheme.primary

    @Composable
    fun navigationSelectedTextColor() = MaterialTheme.colorScheme.secondary

    @Composable
    fun navigationUnselectedContentColor() = MaterialTheme.colorScheme.tertiary

    @Composable
    fun navigationIndicatorColor() = MaterialTheme.colorScheme.secondary

    @Composable
    fun navigationBarItemColors() = NavigationBarItemDefaults.colors(
        selectedIconColor = navigationSelectedContentColor(),
        unselectedIconColor = navigationUnselectedContentColor(),
        selectedTextColor = navigationSelectedTextColor(),
        unselectedTextColor = navigationUnselectedContentColor(),
        indicatorColor = navigationIndicatorColor()
    )
}
