package com.aowen.predcompanion.core.ui.components

import com.aowen.predcompanion.core.resources.core_resources_match_type_aram
import org.jetbrains.compose.resources.getSystemResourceEnvironment
import org.jetbrains.compose.resources.getDrawableResourceBytes
import android.graphics.BitmapFactory
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.absolution
import com.aowen.predcompanion.core.resources.augmentation
import com.aowen.predcompanion.core.resources.narbash
import com.aowen.predcompanion.core.resources.sanctification
import com.aowen.predcompanion.core.resources.support
import com.aowen.predcompanion.core.resources.unknown
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import coil3.annotation.ExperimentalCoilApi
import coil3.asImage
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.ui.model.MatchListItemUiModel
import com.aowen.predcompanion.core.ui.model.VpChangeUiModel

@OptIn(ExperimentalCoilApi::class)
@PreviewLightDark
@Composable
fun MatchPlayerCardPreview() {
    val context = LocalContext.current
    val heroIconUrl = "https://example.com/hero.png"
    val crestIconUrl = "https://example.com/crest.png"
    val item1IconUrl = "https://example.com/item1.png"
    val item2IconUrl = "https://example.com/item2.png"
    val previewHandler = remember {
        AsyncImagePreviewHandler { request ->
            val drawableRes = when (request.data) {
                heroIconUrl -> Res.drawable.narbash
                crestIconUrl -> Res.drawable.sanctification
                item1IconUrl -> Res.drawable.absolution
                item2IconUrl -> Res.drawable.augmentation
                else -> Res.drawable.unknown
            }
            val bytes = getDrawableResourceBytes(getSystemResourceEnvironment(), drawableRes)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size).asImage()
        }
    }
    val matchListItem = MatchListItemUiModel(
        matchId = "preview-match-id",
        playerId = "preview-player-id",
        isWinner = true,
        gameModeStringRes = Res.string.core_resources_match_type_aram,
        isRanked = false,
        vpChange = VpChangeUiModel(amount = 26),
        timeSinceMatch = "1 hour ago",
        heroImageUrl = heroIconUrl,
        heroName = "Hero Name",
        crest = MatchListItemUiModel.ItemBoxUiModel(id = "crest-id", imageSrc = crestIconUrl),
        trinket = null,
        heroRoleDrawableId = Res.drawable.support,
        kills = "5",
        deaths = "3",
        assists = "12",
        items = listOf(
            MatchListItemUiModel.ItemBoxUiModel(id = "item1-id", imageSrc = item1IconUrl),
            MatchListItemUiModel.ItemBoxUiModel(id = "item2-id", imageSrc = item2IconUrl),
            null,
            null,
            null,
            null
        ),
        kdaValue = "1.67",
        minionsKilled = 37,
        csPerMin = "1.9",
        heroId = "16",
    )
    MonolithTheme {
        CompositionLocalProvider(LocalAsyncImagePreviewHandler provides previewHandler) {
            MatchPlayerCard(
                matchListItem = matchListItem,
                navigateToHeroDetails = {},
                navigateToItemDetails = {},
            )
        }
    }
}
