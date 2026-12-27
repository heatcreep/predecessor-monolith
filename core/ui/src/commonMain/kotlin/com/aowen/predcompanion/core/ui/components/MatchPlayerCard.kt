package com.aowen.predcompanion.core.ui.components

import com.aowen.predcompanion.core.resources.core_ui_vp_change
import com.aowen.predcompanion.core.resources.core_ui_minions_killed
import com.aowen.predcompanion.core.resources.core_ui_cs_per_min
import com.aowen.predcompanion.core.ui.model.helpers.toSignedString
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.painterResource
import com.aowen.predcompanion.core.resources.Res
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.aowen.predcompanion.core.ui.common.PlayerIcon
import com.aowen.predcompanion.core.ui.model.MatchListItemUiModel
import com.aowen.predcompanion.ui.theme.DarkGreenHighlight35
import com.aowen.predcompanion.ui.theme.GreenHighlight
import com.aowen.predcompanion.ui.theme.NeroGrey
import com.aowen.predcompanion.ui.theme.RedHighlight

val ITEM_ICON_SIZE = 24.dp

@Composable
fun MatchPlayerCard(
    modifier: Modifier = Modifier,
    navigateToHeroDetails: (String) -> Unit,
    navigateToItemDetails: (String) -> Unit,
    matchListItem: MatchListItemUiModel,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = if (matchListItem.isWinner) GreenHighlight else RedHighlight,
                RoundedCornerShape(4.dp)
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(1f)
                .padding(start = 8.dp, bottom = 1.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(
                            if (matchListItem.isWinner) DarkGreenHighlight35 else RedHighlight,
                            MaterialTheme.colorScheme.primary
                        ),
                        endX = 250f
                    ),
                    shape = RoundedCornerShape(4.dp),
                )
                .padding(vertical = 8.dp, horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    matchListItem.gameModeStringRes?.let { gameMode ->
                        Text(
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary,
                            text = stringResource(gameMode)
                        )
                        Text(
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary,
                            text = if (matchListItem.isWinner) " - Victory" else " - Defeat",
                        )
                        matchListItem.vpChange?.let {
                            Spacer(modifier = Modifier.size(2.dp))
                            Text(
                                textAlign = TextAlign.Start,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                text = stringResource(
                                    Res.string.core_ui_vp_change,
                                    matchListItem.vpChange.amount.toSignedString()
                                )
                            )
                        }
                    }
                }
                Text(
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    text = matchListItem.timeSinceMatch
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        PlayerIcon(
                            modifier = Modifier.clickable {
                                navigateToHeroDetails(matchListItem.heroId)
                            },
                            heroImageUrl = matchListItem.heroImageUrl
                        ) {
                            matchListItem.heroRoleDrawableId?.let { roleDrawableId ->
                                Image(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primaryContainer)
                                        .border(
                                            width = 1.dp,
                                            color = MaterialTheme.colorScheme.secondary,
                                            shape = CircleShape
                                        )
                                        .align(Alignment.BottomEnd),
                                    contentScale = ContentScale.Crop,
                                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.secondary),
                                    painter = painterResource(roleDrawableId),
                                    contentDescription = null
                                )
                            }
                        }
                        Spacer(modifier = Modifier.size(8.dp))
                        // Augment and Eternal Column
                        Column {
                            ItemContainer(imageSrc = matchListItem.augmentImageSrc)
                            Spacer(modifier = Modifier.size(2.dp))
                            ItemContainer(imageSrc = matchListItem.eternalImageSrc)
                        }
                        Spacer(modifier = Modifier.size(2.dp))
                        // Crest and Trinket Column
                        Column {
                            ItemContainer(
                                imageSrc = matchListItem.crest?.imageSrc,
                                onClick = {
                                    if (matchListItem.crest != null) {
                                        navigateToItemDetails(matchListItem.crest.id)
                                    }
                                },
                            )
                            Spacer(modifier = Modifier.size(2.dp))
                            ItemContainer(
                                imageSrc = matchListItem.trinket?.imageSrc,
                                onClick = {
                                    if (matchListItem.trinket != null) {
                                        navigateToItemDetails(matchListItem.trinket.id)
                                    }
                                },
                            )
                        }
                        Spacer(modifier = Modifier.size(2.dp))

                        // Items Grid 3 x 2
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                            maxItemsInEachRow = 3,
                        ) {
                            matchListItem.items.forEach { item ->
                                ItemContainer(
                                    imageSrc = item?.imageSrc,
                                    onClick = {
                                        if (item?.imageSrc != null) {
                                            navigateToItemDetails(item.id)
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        KDAText(
                            averageKda = listOf(
                                matchListItem.kills,
                                matchListItem.deaths,
                                matchListItem.assists
                            )
                        )
                        Text(
                            text = "${matchListItem.kdaValue} KDA",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(
                                Res.string.core_ui_minions_killed,
                                matchListItem.minionsKilled
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.ExtraBold,
                        )
                        Text(
                            text = if (matchListItem.csPerMin.isEmpty()) "" else stringResource(
                                Res.string.core_ui_cs_per_min,
                                matchListItem.csPerMin
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                    }
                }
            }

        }
    }
}

@Composable
fun ItemContainer(
    modifier: Modifier = Modifier,
    imageSrc: String?,
    onClick: (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .size(ITEM_ICON_SIZE)
            .clip(RoundedCornerShape(4.dp))
            .background(NeroGrey)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
    ) {
        imageSrc?.let {
            AsyncImage(
                model = it,
                contentDescription = null,
                modifier = modifier.size(ITEM_ICON_SIZE)
            )
        }
    }
}
