package com.aowen.predcompanion.feature.collections.impl.herodetails

import androidx.compose.foundation.layout.WindowInsets
import com.aowen.predcompanion.core.model.data.toOneDecimalString
import com.aowen.predcompanion.core.ui.components.BottomInsetSpacer
import coil3.compose.LocalPlatformContext
import com.aowen.predcompanion.core.ui.shared.PredGGMarkupText
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.aowen.predcompanion.feature.collections.impl.resources.feature_collections_hero_details
import com.aowen.predcompanion.feature.collections.impl.resources.Res as CollectionsRes
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.DrawableResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.attack_range
import com.aowen.predcompanion.core.resources.attack_speed
import com.aowen.predcompanion.core.resources.cleave
import com.aowen.predcompanion.core.resources.health_regen
import com.aowen.predcompanion.core.resources.magical_armor
import com.aowen.predcompanion.core.resources.mana_regen
import com.aowen.predcompanion.core.resources.max_health
import com.aowen.predcompanion.core.resources.max_mana
import com.aowen.predcompanion.core.resources.movement_speed
import com.aowen.predcompanion.core.resources.physical_armor
import com.aowen.predcompanion.core.resources.physical_power
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.ElevatedAssistChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImagePainter
import coil3.compose.SubcomposeAsyncImage
import coil3.compose.SubcomposeAsyncImageContent
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.aowen.predcompanion.core.data.model.getAbilityKey
import com.aowen.predcompanion.core.data.model.getAbilityName
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.model.data.HeroClass
import com.aowen.predcompanion.core.model.data.HeroRole
import com.aowen.predcompanion.core.model.ui.theme.Console
import com.aowen.predcompanion.core.ui.cards.builds.BuildListCard
import com.aowen.predcompanion.core.ui.common.PlayerIcon
import com.aowen.predcompanion.core.ui.components.SpiderChart
import com.aowen.predcompanion.feature.collections.impl.herodetails.preview.heroBuildsLoadingState
import com.aowen.predcompanion.feature.collections.impl.herodetails.preview.heroBuildsState
import com.aowen.predcompanion.ui.components.FullScreenErrorWithRetry
import com.aowen.predcompanion.core.ui.components.FullScreenLoadingIndicator
import com.aowen.predcompanion.ui.components.MonolithTopAppBar
import com.aowen.predcompanion.ui.components.PlayerLoadingCard
import com.aowen.predcompanion.ui.theme.BadgeBlueGreen
import com.aowen.predcompanion.ui.theme.NeroBlack
import kotlinx.coroutines.launch

class SampleHeroDetailsScreenUiStateProvider :
    PreviewParameterProvider<HeroDetailsUiState> {
    override val values = sequenceOf(
            heroBuildsLoadingState,
            heroBuildsState,
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HeroDetailsScreen(
    uiState: HeroDetailsUiState,
    console: Console,
    navigateBack: () -> Unit,
    onReloadScreen: () -> Unit,
    navigateToBuildDetails: (String) -> Unit
) {

    val coroutineScope = rememberCoroutineScope()

    // Tab State
    val tabs = listOf("Overview", "Stats", "Abilities")
    val pageCount = tabs.size

    val pagerState = rememberPagerState(
        pageCount = { pageCount },
        initialPage = 0,
    )


    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            MonolithTopAppBar(
                title = stringResource(CollectionsRes.string.feature_collections_hero_details),
                titleStyle = MaterialTheme.typography.bodyLarge,
                backAction = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "navigate up"
                        )
                    }
                }
            )
        },
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            if (uiState.isLoading) {
                FullScreenLoadingIndicator("Hero Details")
            } else {
                when {
                    uiState.heroDetailsErrors != null -> {
                        val errorMessage = uiState.heroDetailsErrors.errorMessage
                        FullScreenErrorWithRetry(
                            errorMessage = errorMessage
                        ) {
                            onReloadScreen()
                        }
                    }

                    else -> {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            SecondaryTabRow(
                                selectedTabIndex = pagerState.currentPage,
                                indicator = {
                                    TabRowDefaults.SecondaryIndicator(
                                        Modifier.tabIndicatorOffset(
                                            pagerState.currentPage
                                        ),
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            ) {
                                tabs.forEachIndexed { index, tab ->
                                    Tab(
                                        text = { Text(text = tab) },
                                        unselectedContentColor = MaterialTheme.colorScheme.tertiary,
                                        selectedContentColor = MaterialTheme.colorScheme.secondary,
                                        selected = pagerState.currentPage == index,
                                        onClick = {
                                            coroutineScope.launch {
                                                pagerState.animateScrollToPage(index)
                                            }
                                        }
                                    )
                                }
                            }
                            HorizontalPager(
                                modifier = Modifier.fillMaxWidth(),
                                state = pagerState
                            ) { page ->
                                when (page) {
                                    0 -> HeroOverviewScreen(
                                        uiState = uiState,
                                        navigateToBuildDetails = navigateToBuildDetails
                                    )

                                    1 -> HeroStatsScreen(
                                        uiState = uiState
                                    )

                                    2 -> HeroAbilitiesScreen(
                                        uiState = uiState,
                                        console = console
                                    )
                                }
                            }

                        }

                    }
                }
            }
        }
    }
}


@Composable
fun HeroOverviewScreen(
    uiState: HeroDetailsUiState,
    modifier: Modifier = Modifier,
    navigateToBuildDetails: (String) -> Unit = {}
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.size(32.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                PlayerIcon(
                    heroImageUrl = uiState.hero.imageUrl,
                    heroIconSize = 64.dp
                )

                Spacer(modifier = Modifier.size(16.dp))
                Text(
                    text = uiState.hero.displayName,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.secondary
                )

            }
            Spacer(modifier = Modifier.size(16.dp))
            Row {
                HeroRoleChips(uiState.hero.roles)
                Spacer(modifier = Modifier.size(4.dp))
                HeroClassChips(uiState.hero.classes)
            }

            Spacer(modifier = Modifier.size(32.dp))
            SpiderChart(
                statPoints = uiState.hero.stats,
            )
            Spacer(modifier = Modifier.size(32.dp))
            HeroStatsRateBar(
                title = "Win Rate",
                rate = uiState.statistics.winRate
            )
            Spacer(modifier = Modifier.size(16.dp))
            HeroStatsRateBar(
                title = "Pick Rate",
                rate = uiState.statistics.pickRate
            )
            Spacer(modifier = Modifier.size(32.dp))
            Text(
                text = "Popular Builds",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.size(16.dp))
            AnimatedContent(targetState = uiState.isLoadingBuilds, label = "") { loadingBuilds ->
                if (loadingBuilds) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        PlayerLoadingCard(
                            avatarSize = 64.dp,
                            titleHeight = 16.dp,
                            subtitleHeight = 12.dp,
                            titleWidth = 100.dp,
                            subtitleWidth = 200.dp,
                        )
                    }
                } else {
                    if (uiState.heroDetailsErrors != null) {
                        Text(
                            text = uiState.heroDetailsErrors.errorMessage
                                ?: "Failed to fetch hero builds.",
                            color = MaterialTheme.colorScheme.secondary
                        )
                    } else if (uiState.heroBuilds.isEmpty()) {
                        Text(
                            text = "No builds found.",
                            color = MaterialTheme.colorScheme.secondary
                        )
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            uiState.heroBuilds.forEach { build ->
                                BuildListCard(
                                    build = build,
                                    navigateToBuildDetails = navigateToBuildDetails
                                )
                            }
                        }
                    }
                }
            }
            BottomInsetSpacer()
        }
    }
}

@Composable
fun HeroStatsRateBar(
    modifier: Modifier = Modifier,
    title: String,
    rate: Float
) {

    var progress by rememberSaveable { mutableFloatStateOf(0f) }
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = ProgressIndicatorDefaults.ProgressAnimationSpec,
        label = "animated $title progress"
    )
    Text(
        text = "$title ${rate.toInt()}%",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.secondary
    )
    Spacer(modifier = modifier.size(4.dp))
    LinearProgressIndicator(
        modifier = Modifier
            .height(16.dp)
            .fillMaxWidth(),
        progress = { animatedProgress },
        trackColor = MaterialTheme.colorScheme.primaryContainer,
        color = MaterialTheme.colorScheme.secondary,
        strokeCap = StrokeCap.Butt,
    )
    LaunchedEffect(rate) {
        progress = rate / 100
    }
}

@Composable
fun HeroStatsScreen(
    uiState: HeroDetailsUiState
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        var sliderValue by rememberSaveable { mutableFloatStateOf(0f) }

        Text(
            text = "Player Stats",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Level ${levelIndexAt(sliderValue) + 1}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.size(16.dp))
            Slider(
                modifier = Modifier.fillMaxWidth(1f),
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..MAX_LEVEL_INDEX.toFloat(),
                steps = LEVEL_SLIDER_STEPS,
                colors = SliderDefaults.colors(
                    thumbColor = MaterialTheme.colorScheme.secondary,
                    activeTrackColor = MaterialTheme.colorScheme.secondary,
                    inactiveTrackColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
                    activeTickColor = MaterialTheme.colorScheme.surface,
                    inactiveTickColor = MaterialTheme.colorScheme.secondary,
                ),
            )
        }

        // Max Health
        LevelStatRow(
            statName = "Max Health",
            painterId = Res.drawable.max_health,
            values = uiState.hero.baseStats.maxHealth,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Health Regen
        LevelStatRow(
            statName = "Health Regeneration",
            painterId = Res.drawable.health_regen,
            values = uiState.hero.baseStats.healthRegen,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Max Mana
        LevelStatRow(
            statName = "Max Mana",
            painterId = Res.drawable.max_mana,
            values = uiState.hero.baseStats.maxMana,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Mana Regen
        LevelStatRow(
            statName = "Mana Regeneration",
            painterId = Res.drawable.mana_regen,
            values = uiState.hero.baseStats.manaRegen,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Attack Speed
        LevelStatRow(
            statName = "Attack Speed",
            painterId = Res.drawable.attack_speed,
            values = uiState.hero.baseStats.attackSpeed,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Physical Armor
        LevelStatRow(
            statName = "Physical Armor",
            painterId = Res.drawable.physical_armor,
            values = uiState.hero.baseStats.physicalArmor,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Magical Armor
        LevelStatRow(
            statName = "Magical Armor",
            painterId = Res.drawable.magical_armor,
            values = uiState.hero.baseStats.magicalArmor,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Physical Power
        LevelStatRow(
            statName = "Physical Power",
            painterId = Res.drawable.physical_power,
            values = uiState.hero.baseStats.physicalPower,
            levelIndex = levelIndexAt(sliderValue)
        )
        // Movement Speed
        StatRow(
            statName = "Movement Speed",
            painterId = Res.drawable.movement_speed,
            statValue = uiState.hero.baseStats.movementSpeed.toOneDecimalString()
        )
        // Cleave
        StatRow(
            statName = "Cleave",
            painterId = Res.drawable.cleave,
            statValue = uiState.hero.baseStats.cleave.toOneDecimalString()
        )
        // Attack Range
        StatRow(
            statName = "Attack Range",
            painterId = Res.drawable.attack_range,
            statValue = uiState.hero.baseStats.attackRange.toOneDecimalString(),
            isLastRow = true
        )

        BottomInsetSpacer()
    }
}

/** A stat that changes with level. Heroes without it, such as one with no mana, get no row. */
@Composable
private fun LevelStatRow(
    statName: String,
    painterId: DrawableResource,
    values: List<Double>,
    levelIndex: Int,
) {
    statAtLevel(values, levelIndex)?.let {
        StatRow(statName = statName, painterId = painterId, statValue = it)
    }
}

@Composable
fun StatRow(
    statName: String,
    painterId: DrawableResource,
    statValue: String,
    isLastRow: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.secondary,
                painter = painterResource(painterId),
                contentDescription = null
            )
            Text(
                text = statName,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        Text(
            text = statValue,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.ExtraBold
        )
    }
    if (!isLastRow) {
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun HeroAbilitiesScreen(
    uiState: HeroDetailsUiState,
    console: Console
) {
    val context = LocalPlatformContext.current
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        uiState.hero.abilities.forEachIndexed { index, ability ->
            val abilityKey = getAbilityKey(index, console)
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val model = ImageRequest.Builder(context)
                        .data(ability.image)
                        .crossfade(true)
                        .build()
                    SubcomposeAsyncImage(
                        model = model,
                        contentDescription = null,
                    ) {
                        val state = painter.state
                        if (state is AsyncImagePainter.State.Success) {
                            SubcomposeAsyncImageContent(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape)
                                    .border(
                                        2.dp,
                                        MaterialTheme.colorScheme.secondary,
                                        CircleShape
                                    ),
                                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.secondary)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.size(16.dp))
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = ability.displayName,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "${getAbilityName(index)} ${if (abilityKey != null) "($abilityKey)" else ""}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        ability.menuDescription?.let {
                            val imgRegex = "<img[^>]*>".toRegex()
                            PredGGMarkupText(
                                text = it.replace(imgRegex, ""),
                                style = TextStyle(fontSize = 14.sp),
                                color = MaterialTheme.colorScheme.secondary,
                            )
                        }
                    }
                }
                if (index < uiState.hero.abilities.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 16.dp),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

        }
        BottomInsetSpacer()
    }
}

@Composable
fun HeroRoleChips(
    roles: List<HeroRole?>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        roles.forEach { role ->
            if (role != null) {
                ElevatedAssistChip(
                    enabled = false,
                    onClick = {},
                    colors = AssistChipDefaults.elevatedAssistChipColors().copy(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        disabledContainerColor = MaterialTheme.colorScheme.secondary,
                        disabledLabelColor = MaterialTheme.colorScheme.primary,
                    ),
                    label = {
                        Text(
                            text = role.name,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun HeroClassChips(
    heroClasses: List<HeroClass?>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp)

    ) {
        heroClasses.forEach { heroClass ->
            if (heroClass != null) {
                ElevatedAssistChip(
                    onClick = {},
                    enabled = false,
                    colors = AssistChipDefaults.elevatedAssistChipColors().copy(
                        containerColor = BadgeBlueGreen,
                        disabledContainerColor = BadgeBlueGreen,
                        disabledLabelColor = NeroBlack,
                        labelColor = NeroBlack
                    ),
                    label = {
                        Text(
                            text = heroClass.name,
                            style = MaterialTheme.typography.bodySmall,
                            color = NeroBlack
                        )
                    }
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
fun HeroOverviewScreenPreview(
    @PreviewParameter(SampleHeroDetailsScreenUiStateProvider::class) uiState: HeroDetailsUiState
) {
    MonolithTheme {
        Surface {
            HeroOverviewScreen(
                uiState = uiState
            )
        }
    }
}

@PreviewLightDark
@Composable
fun HeroStatsScreenPreview(
    @PreviewParameter(SampleHeroDetailsScreenUiStateProvider::class) uiState: HeroDetailsUiState
) {
    MonolithTheme {
        Surface {
            HeroStatsScreen(
                uiState = uiState
            )
        }
    }
}

@PreviewLightDark
@Composable
fun HeroAbilitiesScreenPreview(
    @PreviewParameter(SampleHeroDetailsScreenUiStateProvider::class) uiState: HeroDetailsUiState
) {
    MonolithTheme {
        Surface {
            HeroAbilitiesScreen(
                uiState = uiState,
                console = Console.PC
            )
        }
    }
}