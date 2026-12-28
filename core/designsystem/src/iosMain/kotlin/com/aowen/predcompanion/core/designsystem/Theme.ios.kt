package com.aowen.predcompanion.core.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.uikit.LocalUIViewController
import com.aowen.predcompanion.core.datastore.Theme
import platform.UIKit.UIUserInterfaceStyle
import platform.UIKit.UIWindow

@Composable
internal actual fun dynamicColorScheme(isDark: Boolean): ColorScheme? = null

@Composable
internal actual fun SystemBarsAppearance(theme: Theme, isDark: Boolean) {
    val viewController = LocalUIViewController.current
    SideEffect {
        viewController.view.window?.follow(theme)
    }
}

/**
 * The status bar takes its style from the window, as do the keyboard and system sheets. The system
 * theme must not be forced, or a change of the device setting would no longer be seen.
 */
internal fun UIWindow.follow(theme: Theme) {
    overrideUserInterfaceStyle = when (theme) {
        Theme.SYSTEM -> UIUserInterfaceStyle.UIUserInterfaceStyleUnspecified
        Theme.DARK -> UIUserInterfaceStyle.UIUserInterfaceStyleDark
        Theme.LIGHT -> UIUserInterfaceStyle.UIUserInterfaceStyleLight
    }
}
