package com.aowen.predcompanion.core.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Goes last in scrolling content. The content runs to the bottom edge of the screen, and this lets
 * its end scroll clear of the system's bottom area. It is empty where a navigation bar sits there.
 */
@Composable
fun BottomInsetSpacer() {
    Spacer(Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars))
}
