package com.aowen.predcompanion.core.designsystem

import com.aowen.predcompanion.core.datastore.Theme
import platform.UIKit.UIUserInterfaceStyle
import platform.UIKit.UIWindow
import kotlin.test.Test
import kotlin.test.assertEquals

class WindowAppearanceTest {

    private val window = UIWindow()

    @Test
    fun `a chosen theme is forced on the window`() {
        window.follow(Theme.DARK)
        assertEquals(UIUserInterfaceStyle.UIUserInterfaceStyleDark, window.overrideUserInterfaceStyle)

        window.follow(Theme.LIGHT)
        assertEquals(UIUserInterfaceStyle.UIUserInterfaceStyleLight, window.overrideUserInterfaceStyle)
    }

    @Test
    fun `the system theme hands the window back to the device`() {
        window.follow(Theme.DARK)
        window.follow(Theme.SYSTEM)

        assertEquals(
            UIUserInterfaceStyle.UIUserInterfaceStyleUnspecified,
            window.overrideUserInterfaceStyle,
        )
    }
}
