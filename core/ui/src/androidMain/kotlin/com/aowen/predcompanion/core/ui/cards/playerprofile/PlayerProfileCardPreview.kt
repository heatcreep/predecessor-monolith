package com.aowen.predcompanion.core.ui.cards.playerprofile

import org.jetbrains.compose.resources.getSystemResourceEnvironment
import org.jetbrains.compose.resources.getDrawableResourceBytes
import android.graphics.BitmapFactory
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.gold
import com.aowen.predcompanion.core.resources.narbash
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
import com.aowen.predcompanion.core.ui.model.PlayerProfileCardUiModel

@OptIn(ExperimentalCoilApi::class)
@PreviewLightDark
@Composable
fun PlayerProfileCardPreview() {
    val context = LocalContext.current
    val heroIconUrl = "https://example.com/hero.png"
    val rankIconUrl = "https://example.com/rank.png"
    val previewHandler = remember {
        AsyncImagePreviewHandler { request ->
            val drawableRes = when (request.data) {
                heroIconUrl -> Res.drawable.narbash
                rankIconUrl -> Res.drawable.gold
                else -> Res.drawable.unknown
            }
            val bytes = getDrawableResourceBytes(getSystemResourceEnvironment(), drawableRes)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size).asImage()
        }
    }

    MonolithTheme {
        CompositionLocalProvider(LocalAsyncImagePreviewHandler provides previewHandler) {
            PlayerProfileCard(
                playerProfileCardUiModel = PlayerProfileCardUiModel(
                    favoriteHeroIconUrl = heroIconUrl,
                    playerName = "heatcreep.tv",
                    rankIconUrl = rankIconUrl,
                    winPercentage = "49.7%",
                    region = "NA",
                    rankPoints = "648",
                    rankTitle = "Gold III"
                )
            )
        }
    }
}
