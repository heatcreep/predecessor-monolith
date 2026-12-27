package com.aowen.predcompanion.core.ui.filters.preview

import org.jetbrains.compose.resources.DrawableResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.critical_chance
import com.aowen.predcompanion.core.resources.physical_power
import com.aowen.predcompanion.core.resources.simple_carry
import com.aowen.predcompanion.core.resources.simple_jungle
import com.aowen.predcompanion.core.resources.simple_mid
import com.aowen.predcompanion.core.resources.simple_offlane
import com.aowen.predcompanion.core.resources.simple_support
import com.aowen.predcompanion.core.resources.tenacity
import androidx.compose.ui.tooling.preview.PreviewParameterProvider

data class ChipFilterPreviewState(
    val text: String,
    val selected: Boolean = false,
    val iconRes: DrawableResource
)

class ChipFilterPreviewProvider : PreviewParameterProvider<List<ChipFilterPreviewState>> {
    override val values: Sequence<List<ChipFilterPreviewState>> = sequenceOf(
        listOf(
            ChipFilterPreviewState("Offlane", selected = true, iconRes = Res.drawable.simple_offlane),
            ChipFilterPreviewState("Jungle", selected = false, iconRes = Res.drawable.simple_jungle),
            ChipFilterPreviewState("Midlane", selected = false, iconRes = Res.drawable.simple_mid),
            ChipFilterPreviewState(
                "Support",
                selected = false,
                iconRes = Res.drawable.simple_support
            ),
            ChipFilterPreviewState("Carry", selected = false, iconRes = Res.drawable.simple_carry),
        ),
        listOf(
            ChipFilterPreviewState(
                "Carry",
                selected = false,
                iconRes = Res.drawable.simple_carry
            ),
            ChipFilterPreviewState("Midlane", selected = false, iconRes = Res.drawable.simple_mid),
            ChipFilterPreviewState(
                "Support",
                selected = false,
                iconRes = Res.drawable.simple_support
            ),
            ChipFilterPreviewState("Tank", selected = true, iconRes = Res.drawable.tenacity),
            ChipFilterPreviewState(
                "Fighter",
                selected = false,
                iconRes = Res.drawable.physical_power
            ),
            ChipFilterPreviewState(
                "Assassin",
                selected = false,
                iconRes = Res.drawable.critical_chance
            )
        )
    )
}
