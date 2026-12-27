package com.aowen.predcompanion.navigation

import org.jetbrains.compose.resources.StringResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_icon_builds
import com.aowen.predcompanion.core.resources.core_resources_icon_collections
import com.aowen.predcompanion.core.resources.core_resources_icon_home
import com.aowen.predcompanion.core.resources.core_resources_icon_profile
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Star
import androidx.compose.ui.graphics.vector.ImageVector
import com.aowen.predcompanion.feature.builds.api.navigation.BuildsListNavKey
import com.aowen.predcompanion.feature.collections.api.navigation.CollectionsNavKey
import com.aowen.predcompanion.feature.home.api.navigation.HomeNavKey
import com.aowen.predcompanion.feature.profile.api.navigation.ProfileNavKey

data class TopLevelNavItem(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val iconTextId: StringResource,
    val titleTextId: StringResource,
)

val HOME = TopLevelNavItem(
    selectedIcon = Icons.Filled.Home,
    unselectedIcon = Icons.Outlined.Home,
    iconTextId = Res.string.core_resources_icon_home,
    titleTextId = Res.string.core_resources_icon_home
)
val COLLECTIONS = TopLevelNavItem(
    selectedIcon = Icons.Filled.Star,
    unselectedIcon = Icons.Outlined.Star,
    iconTextId = Res.string.core_resources_icon_collections,
    titleTextId = Res.string.core_resources_icon_collections
)
val BUILDS = TopLevelNavItem(
    selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
    unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
    iconTextId = Res.string.core_resources_icon_builds,
    titleTextId = Res.string.core_resources_icon_builds
)
val PROFILE = TopLevelNavItem(
    selectedIcon = Icons.Filled.Person,
    unselectedIcon = Icons.Outlined.Person,
    iconTextId = Res.string.core_resources_icon_profile,
    titleTextId = Res.string.core_resources_icon_profile
)

val TOP_LEVEL_NAV_ITEMS = mapOf(
    HomeNavKey to HOME,
    CollectionsNavKey to COLLECTIONS,
    BuildsListNavKey to BUILDS,
    ProfileNavKey to PROFILE
)
