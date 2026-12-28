package com.aowen.predcompanion.feature.profile.impl

import androidx.compose.ui.tooling.preview.AndroidUiModes
import org.jetbrains.compose.resources.stringResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_player_profile_claim_instructions_claim_player
import com.aowen.predcompanion.core.resources.core_resources_player_profile_claim_instructions_complete_claim
import com.aowen.predcompanion.core.resources.core_resources_player_profile_claim_instructions_search_player
import com.aowen.predcompanion.core.resources.core_resources_player_profile_claim_instructions_visit_predgg
import com.aowen.predcompanion.core.resources.core_resources_player_profile_claim_player
import com.aowen.predcompanion.core.resources.core_resources_privacy_policy
import com.aowen.predcompanion.core.resources.core_resources_unaffiliated_disclaimer
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.model.ui.theme.Console
import com.aowen.predcompanion.core.ui.cards.playerprofile.HeroStatsTabState
import com.aowen.predcompanion.core.ui.cards.playerprofile.PlayerProfileLayout
import com.aowen.predcompanion.core.ui.components.FullScreenLoadingIndicator
import com.aowen.predcompanion.core.ui.model.MatchListItemUiModel
import com.aowen.predcompanion.feature.profile.impl.ui.ConsoleDropdownMenu
import com.aowen.predcompanion.feature.profile.impl.ui.ThemeDropdownMenu
import com.aowen.predcompanion.ui.components.FullScreenErrorWithRetry
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import com.aowen.predcompanion.core.datastore.Theme as ThemeDataStore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsBottomSheet(
    modifier: Modifier = Modifier,
    console: Console,
    theme: ThemeDataStore,
    appVersion: String,
    sheetState: SheetState,
    handleSaveConsole: (Console) -> Unit,
    handleSaveTheme: (ThemeDataStore) -> Unit,
    handleSignOut: () -> Unit,
    onDismissRequest: () -> Unit
) {
    val scope = rememberCoroutineScope()
    ModalBottomSheet(
        modifier = modifier,
        sheetState = sheetState,
        onDismissRequest = onDismissRequest,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
            IconButton(
                onClick = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (!sheetState.isVisible) onDismissRequest()
                    }
                },
                modifier = Modifier.size(28.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                )
            }
        }
        Spacer(modifier = Modifier.size(24.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ConsoleDropdownMenu(
                console = console,
                handleSaveConsole = handleSaveConsole
            )
            ThemeDropdownMenu(
                theme = theme,
                handleSaveTheme = handleSaveTheme
            )
            Text(
                text = "App Version: $appVersion",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary,
            )
            val privacyPolicy =
                stringResource(Res.string.core_resources_privacy_policy)
            Text(
                text = buildAnnotatedString {
                    withLink(
                        LinkAnnotation.Url(
                            url = "https://monolith-app.dev/privacy",
                            styles = TextLinkStyles(
                                style = SpanStyle(
                                    textDecoration = TextDecoration.Underline
                                )
                            )
                        )
                    ) {
                        append(privacyPolicy)
                    }
                }
            )
            Text(
                text = stringResource(Res.string.core_resources_unaffiliated_disclaimer),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Center,
            )
            ElevatedButton(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                onClick = handleSignOut
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Logout,
                    contentDescription = "Sign Out",
                    tint = MaterialTheme.colorScheme.secondary,
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(text = "Sign Out")
            }
            Spacer(modifier = Modifier.size(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    uiState: ProfileScreenState,
    matches: LazyPagingItems<MatchListItemUiModel>,
    heroStatsState: HeroStatsUiState,
    modifier: Modifier = Modifier,
    handleRetry: () -> Unit,
    navigateToMatchDetails: (String) -> Unit,
    navigateToHeroDetails: (String) -> Unit,
    navigateToItemDetails: (String) -> Unit,
) {

    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.background
    ) {
        when (val userState = uiState.user) {
            is UserUiState.Loading -> {
                FullScreenLoadingIndicator("Profile")
            }

            is UserUiState.Error -> {
                FullScreenErrorWithRetry(
                    errorMessage = userState.message
                ) {
                    handleRetry()
                }
            }

            is UserUiState.UserInfoLoaded -> {
                if (userState.userInfo != null && userState.userInfo.players.isNotEmpty()) {
                    PlayerProfileLayout(
                        profileCard = userState.userInfo.players.first(),
                        matches = matches,
                        heroStatsTabState = heroStatsState.toTabState(),
                        selectedTab = selectedTab,
                        onTabSelected = { selectedTab = it },
                        navigateToMatchDetails = navigateToMatchDetails,
                        navigateToHeroDetails = navigateToHeroDetails,
                        navigateToItemDetails = navigateToItemDetails,
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = stringResource(Res.string.core_resources_player_profile_claim_player),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary,
                        )
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val claimInstructionsBulletOne =
                                stringResource(Res.string.core_resources_player_profile_claim_instructions_visit_predgg)
                            val claimInstructionsBulletTwo =
                                stringResource(Res.string.core_resources_player_profile_claim_instructions_search_player)
                            val claimInstructionsBulletThree =
                                stringResource(Res.string.core_resources_player_profile_claim_instructions_claim_player)
                            val claimInstructionsBulletFour =
                                stringResource(Res.string.core_resources_player_profile_claim_instructions_complete_claim)
                            BulletItem {

                                append(claimInstructionsBulletOne)

                                withLink(
                                    LinkAnnotation.Url(
                                        url = "https://pred.gg",
                                        styles = TextLinkStyles(
                                            style = SpanStyle(
                                                textDecoration = TextDecoration.Underline
                                            )
                                        )
                                    )
                                ) {
                                    append("https://pred.gg")
                                }
                            }
                            BulletItem {
                                append(claimInstructionsBulletTwo)

                            }
                            BulletItem {
                                append(claimInstructionsBulletThree)
                            }
                            BulletItem {
                                append(claimInstructionsBulletFour)

                            }
                        }

                    }
                }
            }

            else -> { /* no-op */
            }
        }
    }
}

private fun HeroStatsUiState.toTabState(): HeroStatsTabState = when (this) {
    is HeroStatsUiState.Loading -> HeroStatsTabState.Loading
    is HeroStatsUiState.Loaded -> HeroStatsTabState.Loaded(stats)
    is HeroStatsUiState.Error -> HeroStatsTabState.Error(message)
}

@Composable
fun BulletItem(content: AnnotatedString.Builder.() -> Unit) {
    Row {
        Text(
            text = "•  ",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary,
        )
        Text(
            text = buildAnnotatedString { content() },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary,
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES
)
@Composable
fun ProfileCardPreview() {

    val fakePagingData = flowOf(PagingData.empty<MatchListItemUiModel>())
    val fakeMatches = fakePagingData.collectAsLazyPagingItems()
    MonolithTheme {
        ProfileScreen(
            uiState = ProfileScreenState(
                user = UserUiState.UserInfoLoaded(
                    userInfo = CurrentUserUiModel(
                        name = "heatcreep.tv",
                        players = emptyList()
                    )
                )
            ),
            matches = fakeMatches,
            handleRetry = { /*TODO*/ },
            heroStatsState = HeroStatsUiState.Loading,
            navigateToMatchDetails = { /*TODO*/ },
            navigateToHeroDetails = { /*TODO*/ },
            navigateToItemDetails = { /*TODO*/ },
        )
    }
}