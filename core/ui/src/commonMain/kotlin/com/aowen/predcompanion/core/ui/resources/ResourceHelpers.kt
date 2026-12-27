package com.aowen.predcompanion.core.ui.resources

import androidx.compose.ui.graphics.Color

/**
 * Resolve a rank color key to a Compose Color.
 * The rank color keys match: "Bronze", "Silver", "Gold", "Platinum", "Diamond", "Paragon", "LightKhaki"
 */
fun rankColorFromKey(colorKey: String): Color {
    return when (colorKey) {
        "Bronze" -> Color(0xFFA9897A)
        "Silver" -> Color(0xFFACABA5)
        "Gold" -> Color(0xFFA9A77A)
        "Platinum" -> Color(0xFF13BBC0)
        "Diamond" -> Color(0xFF7A84A9)
        "Paragon" -> Color(0xFFB36E6C)
        "LightKhaki" -> Color(0xFFE6DEC6)
        else -> Color(0xFFE6DEC6)
    }
}
