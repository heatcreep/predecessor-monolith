package com.aowen.predcompanion.feature.search.impl

import com.aowen.predcompanion.core.model.data.RecentSearch
import com.aowen.predcompanion.core.ui.cards.builds.BuildListCard
import com.aowen.predcompanion.core.ui.shared.HeroResultCard
import com.aowen.predcompanion.core.ui.shared.ItemResultCard
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.model.data.PlayerInfo
import com.aowen.predcompanion.feature.search.impl.components.PlayerResultCard
import com.aowen.predcompanion.ui.components.PlayerLoadingCard

@Composable
fun RecentPlayersSection(
    uiState: SearchScreenUiState,
    handleOpenAlertDialog: () -> Unit = {},
    handleAddToRecentSearch: (PlayerInfo.PlayerDetails) -> Unit = {},
    handleClearSingleSearch: (RecentSearch) -> Unit = {},
    navigateToPlayerDetails: (String) -> Unit = {},
    navigateToHeroDetails: (String) -> Unit = {},
    navigateToItemDetails: (String) -> Unit = {},
    navigateToBuildDetails: (String) -> Unit = {}
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recent Searches",
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleMedium
            )
            if (uiState.recentSearchesList.isNotEmpty()) {
                TextButton(onClick = handleOpenAlertDialog) {
                    Text(
                        text = "Clear All",
                        color = MaterialTheme.colorScheme.secondary,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                }
            }

        }
        Spacer(modifier = Modifier.size(16.dp))
        AnimatedContent(
            targetState = uiState.isLoadingRecentSearches,
            label = "recentSearchLoading"
        ) { isLoadingRecentSearches ->
            if (isLoadingRecentSearches) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PlayerLoadingCard(
                        titleWidth = 100.dp,
                        subtitleWidth = 75.dp
                    )
                }
            } else {
                if (uiState.recentSearchesList.isNotEmpty()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        uiState.recentSearchesList.forEach { result ->
                            val remove = { handleClearSingleSearch(result.search) }
                            when (result) {
                                is RecentSearchResult.Player -> PlayerResultCard(
                                    playerDetails = result.details,
                                    handleClearSingleSearch = remove,
                                    navigateToPlayerDetails = {
                                        handleAddToRecentSearch(result.details)
                                        navigateToPlayerDetails(it)
                                    }
                                )

                                is RecentSearchResult.Hero -> HeroResultCard(
                                    heroDetails = result.hero,
                                    navigateToHeroDetails = navigateToHeroDetails,
                                    onRemove = remove
                                )

                                is RecentSearchResult.Item -> ItemResultCard(
                                    itemDetails = result.item,
                                    navigateToItemDetails = navigateToItemDetails,
                                    onRemove = remove
                                )

                                is RecentSearchResult.Build -> BuildListCard(
                                    build = result.build,
                                    navigateToBuildDetails = navigateToBuildDetails,
                                    onRemove = remove,
                                    outlined = true
                                )
                            }
                        }
                    }
                } else {
                    Text(
                        text = "No recent searches",
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}