package com.aowen.predcompanion.shared

import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItemColors
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldValue
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
import androidx.compose.material3.adaptive.navigationsuite.rememberNavigationSuiteScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.aowen.predcompanion.core.navigation.rememberNavigationState
import com.aowen.predcompanion.core.navigation.toEntries
import com.aowen.predcompanion.core.ui.components.FullScreenLoadingIndicator
import com.aowen.predcompanion.core.ui.utils.LocalMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.LocalMarkupStyles
import com.aowen.predcompanion.core.ui.utils.rememberMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.rememberMarkupStyles
import com.aowen.predcompanion.feature.builds.navigation.buildsEntry
import com.aowen.predcompanion.feature.collections.impl.navigation.collectionsEntry
import com.aowen.predcompanion.feature.home.api.navigation.HomeNavKey
import com.aowen.predcompanion.feature.home.impl.navigation.homeEntry
import com.aowen.predcompanion.feature.home.impl.navigation.matchesEntry
import com.aowen.predcompanion.feature.profile.impl.navigation.profileEntry
import com.aowen.predcompanion.feature.search.impl.navigation.searchEntry
import com.aowen.predcompanion.navigation.Navigator
import com.aowen.predcompanion.ui.components.FullScreenErrorWithRetry
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/** The signed-in app: loads the game data, then shows the screens. */
@Composable
internal fun SignedInApp() {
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
            Screens()
        }
    }
}

@Composable
private fun Screens() {
    val navigationState = rememberNavigationState(
        startKey = HomeNavKey,
        topLevelKeys = TOP_LEVEL_NAV_ITEMS.keys,
        navKeys = sharedNavKeys,
    )
    val navigator = remember(navigationState) { Navigator(navigationState) }
    val entries = entryProvider<NavKey> {
        homeEntry(navigator)
        matchesEntry(navigator)
        collectionsEntry(navigator)
        buildsEntry(navigator)
        searchEntry(navigator)
        profileEntry(navigator)
    }

    PCNavigationSuiteScaffold(
        navigationSuiteItems = {
            TOP_LEVEL_NAV_ITEMS.forEach { (key, item) ->
                item(
                    selected = key == navigationState.currentTopLevelKey,
                    onClick = { navigator.navigate(key) },
                    icon = { Icon(item.unselectedIcon, contentDescription = null) },
                    selectedIcon = { Icon(item.selectedIcon, contentDescription = null) },
                    label = { Text(stringResource(item.iconTextId)) },
                )
            }
        },
        isVisible = navigationState.currentKey in navigationState.topLevelKeys,
    ) {
        Scaffold(
            // Not the bottom: screens run to the edge and end with a BottomInsetSpacer
            contentWindowInsets = ScaffoldDefaults.contentWindowInsets
                .only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
        ) { padding ->
            NavDisplay(
                modifier = Modifier.padding(padding),
                entries = navigationState.toEntries(entries),
                onBack = { navigator.goBack() },
                transitionSpec = {
                    // Slide in from right when navigating forward
                    slideInHorizontally(initialOffsetX = { it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { -it })
                },
                popTransitionSpec = {
                    // Slide in from left when navigating back
                    slideInHorizontally(initialOffsetX = { -it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { it })
                },
                predictivePopTransitionSpec = {
                    slideInHorizontally(initialOffsetX = { -it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { it })
                },
            )
        }
    }
}

@Composable
private fun PCNavigationSuiteScaffold(
    modifier: Modifier = Modifier,
    navigationSuiteItems: PredCompanionNavigationSuiteScope.() -> Unit,
    isVisible: Boolean,
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),
    content: @Composable () -> Unit,
) {
    val layoutType = NavigationSuiteScaffoldDefaults
        .calculateFromAdaptiveInfo(windowAdaptiveInfo)

    val state = rememberNavigationSuiteScaffoldState(
        initialValue = if (isVisible) NavigationSuiteScaffoldValue.Visible
        else NavigationSuiteScaffoldValue.Hidden
    )

    LaunchedEffect(isVisible) {
        if (isVisible) state.show() else state.hide()
    }
    val navigationSuiteItemColors = NavigationSuiteItemColors(
        navigationBarItemColors = PCNavigationDefaults.navigationBarItemColors(),
        navigationRailItemColors = NavigationRailItemDefaults.colors(
            selectedIconColor = PCNavigationDefaults.navigationSelectedContentColor(),
            unselectedIconColor = PCNavigationDefaults.navigationUnselectedContentColor(),
            selectedTextColor = PCNavigationDefaults.navigationSelectedContentColor(),
            unselectedTextColor = PCNavigationDefaults.navigationUnselectedContentColor(),
            indicatorColor = PCNavigationDefaults.navigationIndicatorColor()
        ),
        navigationDrawerItemColors = NavigationDrawerItemDefaults.colors(
            selectedIconColor = PCNavigationDefaults.navigationSelectedContentColor(),
            unselectedIconColor = PCNavigationDefaults.navigationUnselectedContentColor(),
            selectedTextColor = PCNavigationDefaults.navigationSelectedContentColor(),
            unselectedTextColor = PCNavigationDefaults.navigationUnselectedContentColor(),
        )
    )
    NavigationSuiteScaffold(
        state = state,
        modifier = modifier,
        navigationSuiteItems = {
            PredCompanionNavigationSuiteScope(
                navigationSuiteScope = this,
                navigationSuiteItemColors = navigationSuiteItemColors
            ).run(navigationSuiteItems)
        },
        layoutType = layoutType,
        containerColor = Color.Transparent,
        navigationSuiteColors = NavigationSuiteDefaults.colors(
            navigationBarContentColor = PCNavigationDefaults.navigationContentColor(),
            navigationRailContainerColor = Color.Transparent,
        ),
    ) {
        content()
    }
}

/**
 * A wrapper around [NavigationSuiteScope] to declare navigation items.
 */
private class PredCompanionNavigationSuiteScope(
    private val navigationSuiteScope: NavigationSuiteScope,
    private val navigationSuiteItemColors: NavigationSuiteItemColors,
) {
    fun item(
        selected: Boolean,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        icon: @Composable () -> Unit,
        selectedIcon: @Composable () -> Unit = icon,
        label: @Composable (() -> Unit)? = null,
    ) = navigationSuiteScope.item(
        selected = selected,
        onClick = onClick,
        icon = {
            if (selected) {
                selectedIcon()
            } else {
                icon()
            }
        },
        label = label,
        colors = navigationSuiteItemColors,
        modifier = modifier,
    )
}
