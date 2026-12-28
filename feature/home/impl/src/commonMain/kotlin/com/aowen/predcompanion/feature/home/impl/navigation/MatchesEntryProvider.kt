package com.aowen.predcompanion.feature.home.impl.navigation

import androidx.compose.foundation.layout.WindowInsets
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.aowen.predcompanion.feature.collections.api.navigation.navigateToHeroDetails
import com.aowen.predcompanion.feature.home.api.navigation.MatchDetailsNavKey
import com.aowen.predcompanion.feature.home.api.navigation.navigateToPlayerDetails
import com.aowen.predcompanion.feature.home.impl.matches.matchdetails.MatchDetailsRoute
import com.aowen.predcompanion.feature.home.impl.matches.matchdetails.MatchDetailsViewModel
import com.aowen.predcompanion.feature.collections.api.navigation.navigateToItemDetails
import com.aowen.predcompanion.navigation.Navigator
import com.aowen.predcompanion.ui.components.MonolithTopAppBar

fun EntryProviderScope<NavKey>.matchesEntry(navigator: Navigator) {
    entry<MatchDetailsNavKey> { navKey ->
        val viewModel = koinViewModel<MatchDetailsViewModel> { parametersOf(navKey.matchId) }
        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                MonolithTopAppBar(
                    title = "Match Details",
                    titleStyle = MaterialTheme.typography.bodyLarge,
                    backAction = {
                        IconButton(onClick = navigator::goBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "navigate up"
                            )
                        }
                    }
                )
            },
        ) { innerPadding ->
            MatchDetailsRoute(
                modifier = Modifier.padding(innerPadding),
                navigateToHeroDetails = navigator::navigateToHeroDetails,
                navigateToPlayerDetails = navigator::navigateToPlayerDetails,
                navigateToItemDetails = navigator::navigateToItemDetails,
                viewModel = viewModel
            )
        }
    }
}