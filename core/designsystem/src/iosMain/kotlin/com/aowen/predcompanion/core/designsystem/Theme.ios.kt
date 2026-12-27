package com.aowen.predcompanion.core.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

@Composable
internal actual fun dynamicColorScheme(isDark: Boolean): ColorScheme? = null

// TODO: set the iOS status bar style when the theme overrides the device setting
@Composable
internal actual fun SystemBarsAppearance(isDark: Boolean) = Unit
