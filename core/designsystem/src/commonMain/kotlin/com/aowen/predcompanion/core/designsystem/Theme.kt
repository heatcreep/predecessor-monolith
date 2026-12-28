package com.aowen.predcompanion.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.aowen.monolith.ui.theme.Typography
import com.aowen.predcompanion.core.datastore.Theme
import com.aowen.predcompanion.ui.theme.DarkKhaki
import com.aowen.predcompanion.ui.theme.DiscordBlurple
import com.aowen.predcompanion.ui.theme.LightKhaki
import com.aowen.predcompanion.ui.theme.NeroBlack
import com.aowen.predcompanion.ui.theme.NeroGrey
import com.aowen.predcompanion.ui.theme.NeroLightGrey
import com.aowen.predcompanion.ui.theme.WarmWhite
import com.aowen.predcompanion.ui.theme.WarmWhite200

val DarkColorScheme = darkColorScheme(
    surface = NeroBlack,
    onSurface = LightKhaki,
    primary = NeroBlack,
    secondary = LightKhaki,
    tertiary = WarmWhite,
    primaryContainer = NeroGrey,
    onPrimaryContainer = LightKhaki,
    background = NeroBlack,
    onBackground = NeroGrey,
    secondaryContainer = DiscordBlurple,
    onSecondaryContainer = WarmWhite,
    tertiaryContainer = LightKhaki,
    onTertiary = NeroBlack,
    onTertiaryContainer = DarkKhaki,
    outlineVariant = LightKhaki.copy(alpha = 0.2f),
    inversePrimary = Color.LightGray,
)

val LightColorScheme = lightColorScheme(
    surface = WarmWhite200,
    onSurface = NeroBlack,
    primary = WarmWhite,
    secondary = NeroBlack,
    tertiary = NeroGrey,
    primaryContainer = WarmWhite,
    onPrimaryContainer = NeroBlack,
    background = WarmWhite200,
    secondaryContainer = DiscordBlurple,
    onSecondaryContainer = WarmWhite,
    onTertiary = WarmWhite,
    tertiaryContainer = NeroLightGrey,
    outlineVariant = NeroBlack.copy(0.2f),
    onTertiaryContainer = NeroGrey,

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun MonolithTheme(
    localTheme: Theme = Theme.SYSTEM,
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val isDark = localTheme.isDark(systemDark = darkTheme)

    val wallpaperScheme = if (localTheme == Theme.SYSTEM && dynamicColor) {
        dynamicColorScheme(isDark)
    } else {
        null
    }
    val colorScheme = wallpaperScheme ?: if (isDark) DarkColorScheme else LightColorScheme

    SystemBarsAppearance(localTheme, isDark)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

internal fun Theme.isDark(systemDark: Boolean): Boolean = when (this) {
    Theme.SYSTEM -> systemDark
    Theme.DARK -> true
    Theme.LIGHT -> false
}

/** Colors taken from the device wallpaper, or null where that is not supported. */
@Composable
internal expect fun dynamicColorScheme(isDark: Boolean): ColorScheme?

/** Keeps the status bar icons readable against the theme. */
@Composable
internal expect fun SystemBarsAppearance(theme: Theme, isDark: Boolean)
