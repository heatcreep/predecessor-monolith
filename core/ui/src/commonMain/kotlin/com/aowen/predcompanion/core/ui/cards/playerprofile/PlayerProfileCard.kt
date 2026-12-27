package com.aowen.predcompanion.core.ui.cards.playerprofile

import org.jetbrains.compose.resources.stringResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_player_profile_region
import com.aowen.predcompanion.core.resources.core_resources_player_profile_win_percentage
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.aowen.predcompanion.core.ui.common.PlayerIcon
import com.aowen.predcompanion.core.ui.model.PlayerProfileCardUiModel

@Composable
fun PlayerProfileCard(
    playerProfileCardUiModel: PlayerProfileCardUiModel,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(start = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Rank Icon
            PlayerIcon(
                heroImageUrl = playerProfileCardUiModel.favoriteHeroIconUrl,
                heroIconSize = 48.dp,
            )
            Spacer(modifier = Modifier.size(8.dp))
            // Name
            Column() {

                Text(
                    text = playerProfileCardUiModel.playerName,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.secondary,
                )

                Row(
                    modifier = Modifier.height(IntrinsicSize.Max),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = stringResource(
                            Res.string.core_resources_player_profile_region,
                            playerProfileCardUiModel.region
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    VerticalDivider(
                        modifier = Modifier.fillMaxHeight(),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = stringResource(
                            Res.string.core_resources_player_profile_win_percentage,
                            playerProfileCardUiModel.winPercentage
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }

            }
        }
        Row(
            modifier = Modifier.width(140.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = playerProfileCardUiModel.rankIconUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth(),// give it a concrete bounded size instead of letting height float
                    contentScale = ContentScale.Crop,
                    alignment =
                        BiasAlignment(
                            horizontalBias = 0f,
                            verticalBias = -0.25f
                        ), // anchor the top of the source image, crop from the bottom instead
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // Rank Score
                    Text(
                        text = playerProfileCardUiModel.rankPoints,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    // Rank Title
                    Text(
                        text = playerProfileCardUiModel.rankTitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }
//        IconButton(onClick = { }) {
//            Icon(
//                imageVector = Icons.Filled.KeyboardArrowDown,
//                tint = MaterialTheme.colorScheme.secondary,
//                contentDescription = null
//            )
//        }
    }
}
