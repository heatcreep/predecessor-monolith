package com.aowen.predcompanion.feature.search.impl.components

import androidx.compose.foundation.layout.Box
import com.aowen.predcompanion.core.ui.shared.SearchResultCard
import com.aowen.predcompanion.core.ui.shared.SearchResultImageSize
import com.aowen.predcompanion.core.ui.shared.RemoveSearchButton
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.aowen.predcompanion.core.model.data.PlayerInfo

@Composable
fun PlayerResultCard(
    playerDetails: PlayerInfo.PlayerDetails,
    modifier: Modifier = Modifier,
    navigateToPlayerDetails: (String) -> Unit,
    handleClearSingleSearch: (() -> Unit)? = null
) {

    SearchResultCard(
        modifier = modifier,
        onClick = { navigateToPlayerDetails(playerDetails.playerId) }
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(SearchResultImageSize),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    modifier = Modifier.size(40.dp),
                    model = playerDetails.rankImage,
                    contentDescription = playerDetails.rankTitle
                )
            }
            Column {
                Text(
                    text = playerDetails.playerName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                playerDetails.region?.let { region ->
                    Text(
                        text = region,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
        handleClearSingleSearch?.let { RemoveSearchButton(it) }
    }
}