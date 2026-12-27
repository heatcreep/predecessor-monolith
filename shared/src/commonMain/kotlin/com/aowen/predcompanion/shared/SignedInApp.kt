package com.aowen.predcompanion.shared

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.aowen.predcompanion.core.navigation.rememberNavigationState
import com.aowen.predcompanion.core.navigation.toEntries
import com.aowen.predcompanion.ui.components.FullScreenErrorWithRetry
import com.aowen.predcompanion.core.ui.components.FullScreenLoadingIndicator
import com.aowen.predcompanion.feature.builds.api.navigation.BuildsListNavKey
import com.aowen.predcompanion.feature.builds.navigation.buildsEntry
import com.aowen.predcompanion.feature.collections.api.navigation.CollectionsNavKey
import com.aowen.predcompanion.feature.collections.impl.navigation.collectionsEntry
import com.aowen.predcompanion.feature.home.api.navigation.HomeNavKey
import com.aowen.predcompanion.feature.home.impl.navigation.homeEntry
import com.aowen.predcompanion.feature.home.impl.navigation.matchesEntry
import com.aowen.predcompanion.feature.search.impl.navigation.searchEntry
import com.aowen.predcompanion.navigation.Navigator
import com.aowen.predcompanion.core.ui.utils.LocalMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.LocalMarkupStyles
import com.aowen.predcompanion.core.ui.utils.rememberMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.rememberMarkupStyles
import org.koin.compose.viewmodel.koinViewModel

/** The signed-in app: loads the game data, then shows the screens. */
@Composable
internal fun SignedInApp(userName: String, onSignOut: () -> Unit) {
    val appData = koinViewModel<AppDataViewModel>()
    val appDataState by appData.appDataState.collectAsState()

    LaunchedEffect(Unit) {
        if (appDataState !is AppDataState.Ready) appData.loadAppData()
    }

    when (val state = appDataState) {
        is AppDataState.Loading -> FullScreenLoadingIndicator(loadingText = state.message)
        is AppDataState.Error -> FullScreenErrorWithRetry(
            errorMessage = state.message,
            onRetry = appData::loadAppData,
        )
        AppDataState.Ready -> CompositionLocalProvider(
            LocalMarkupStyles provides rememberMarkupStyles(),
            LocalMarkupImageAltText provides rememberMarkupImageAltText(),
        ) {
            Screens(userName, onSignOut)
        }
    }
}

@Composable
private fun Screens(userName: String, onSignOut: () -> Unit) {
    val tabs = remember {
        listOf(
            Triple(HomeNavKey, Icons.Filled.Home, "Home"),
            Triple(CollectionsNavKey, Icons.Filled.Star, "Collections"),
            Triple(BuildsListNavKey, Icons.AutoMirrored.Filled.MenuBook, "Builds"),
            Triple(AccountNavKey, Icons.Filled.Person, "Account"),
        )
    }
    val navigationState = rememberNavigationState(
        startKey = HomeNavKey,
        topLevelKeys = tabs.map { it.first }.toSet(),
        navKeys = sharedNavKeys,
    )
    val navigator = remember(navigationState) { Navigator(navigationState) }
    val entries = entryProvider<NavKey>(
        fallback = { key -> NavEntry(key) { NotOnIosYet(onBack = navigator::goBack) } }
    ) {
        homeEntry(navigator)
        matchesEntry(navigator)
        collectionsEntry(navigator)
        buildsEntry(navigator)
        searchEntry(navigator)
        entry<AccountNavKey> { Account(userName, onSignOut) }
    }

    Scaffold(
        bottomBar = {
            if (navigationState.currentKey in navigationState.topLevelKeys) {
                NavigationBar(contentColor = PCNavigationDefaults.navigationContentColor()) {
                    tabs.forEach { (key, icon, label) ->
                        NavigationBarItem(
                            selected = key == navigationState.currentTopLevelKey,
                            onClick = { navigator.navigate(key) },
                            icon = { Icon(icon, contentDescription = null) },
                            label = { Text(label) },
                            colors = PCNavigationDefaults.navigationBarItemColors(),
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavDisplay(
            modifier = Modifier.padding(padding),
            entries = navigationState.toEntries(entries),
            onBack = { navigator.goBack() },
        )
    }
}

@Composable
private fun Account(userName: String, onSignOut: () -> Unit) {
    Placeholder(text = "Signed in as $userName", action = "Sign out", onAction = onSignOut)
}

@Composable
private fun NotOnIosYet(onBack: () -> Unit) {
    Placeholder(text = "This screen isn't on iOS yet", action = "Go back", onAction = onBack)
}

@Composable
private fun Placeholder(text: String, action: String, onAction: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.secondary,
        )
        TextButton(onClick = onAction) {
            Text(action, color = MaterialTheme.colorScheme.secondary)
        }
    }
}
