package com.aowen.predcompanion.feature.collections.impl.herodetails

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.model.data.HeroStatistics
import com.aowen.predcompanion.core.model.data.toTwoDecimalString
import com.aowen.predcompanion.ui.theme.BlueHighlight
import com.aowen.predcompanion.ui.theme.GreenHighlight
import com.aowen.predcompanion.ui.theme.RedHighlight

/** The hero's win, ban and pick rates side by side, as pred.gg shows them. */
@Composable
fun HeroRateCards(
    statistics: HeroStatistics,
    modifier: Modifier = Modifier,
) {
    val change = statistics.change
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (statistics.patch != null && statistics.previousPatch != null) {
            Text(
                text = "Patch ${statistics.previousPatch} → ${statistics.patch}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            RateCard("WIN RATE", statistics.winRate, change?.winRate, BlueHighlight, Modifier.weight(1f))
            RateCard("BAN RATE", statistics.banRate, change?.banRate, RedHighlight, Modifier.weight(1f))
            RateCard("PICK RATE", statistics.pickRate, change?.pickRate, GreenHighlight, Modifier.weight(1f))
        }
    }
}

/** Green for a rise since the previous patch and red for a fall. */
@Composable
private fun ChangeText(change: Float) {
    val points = change * 100
    // A change too small to show in two decimals is neither
    val (text, color) = when {
        points >= 0.005f -> "+${points.toTwoDecimalString()}%" to GreenHighlight
        points <= -0.005f -> "${points.toTwoDecimalString()}%" to RedHighlight
        else -> "0.00%" to MaterialTheme.colorScheme.secondary
    }
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = color
    )
}

/** [rate] and [change] are fractions of one. */
@Composable
private fun RateCard(
    label: String,
    rate: Float,
    change: Float?,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(8.dp)
    Row(
        modifier = modifier
            .fillMaxHeight()
            .clip(shape)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
    ) {
        Box(Modifier.width(4.dp).fillMaxHeight().background(accent))
        Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f)
            )
            Text(
                text = "${(rate * 100).toTwoDecimalString()}%",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1
            )
            change?.let { ChangeText(it) }
            Text(
                text = "RANKED",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)
            )
        }
    }
}
