package com.aowen.predcompanion.feature.collections.impl.eternals

import androidx.compose.ui.graphics.Color

/** Reads "#RRGGBB"; anything else is transparent. */
internal fun parseHexColor(value: String): Color {
    val rgb = value.removePrefix("#").takeIf { it.length == 6 }?.toLongOrNull(16)
        ?: return Color.Transparent
    return Color(0xFF000000 or rgb)
}
