package com.aowen.predcompanion.feature.collections.impl.eternals

import com.aowen.predcompanion.feature.collections.impl.resources.Res as CollectionsRes
import org.jetbrains.compose.resources.getSystemResourceEnvironment
import org.jetbrains.compose.resources.getDrawableResourceBytes
import android.graphics.BitmapFactory
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.magical_power
import com.aowen.predcompanion.core.resources.unknown
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.core.content.ContextCompat
import coil3.annotation.ExperimentalCoilApi
import coil3.asImage
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.ui.utils.LocalMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.LocalMarkupStyles
import com.aowen.predcompanion.core.ui.utils.rememberMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.rememberMarkupStyles
import com.aowen.predcompanion.feature.collections.impl.R
import com.aowen.predcompanion.feature.collections.impl.ui.model.EternalDetailsUiModel
import com.aowen.predcompanion.feature.collections.impl.ui.model.MinorBlessingUiModel

@OptIn(ExperimentalCoilApi::class)
@PreviewLightDark
@Composable
fun EternalDetailsScreenPreview() {

    val context = LocalContext.current
    val eternalImageUrl = "https://example.com/eternal.png"
    val blessingImageUrl = "https://example.com/blessing.png"

    val previewHandler = remember {

        AsyncImagePreviewHandler { request ->
            if (request.data == eternalImageUrl) {
                ContextCompat.getDrawable(context, R.drawable.pilow)!!.asImage()
            } else {
                val icon = if (request.data == blessingImageUrl) {
                    Res.drawable.magical_power
                } else {
                    Res.drawable.unknown
                }
                val bytes = getDrawableResourceBytes(getSystemResourceEnvironment(), icon)
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size).asImage()
            }
        }
    }
    MonolithTheme {
        CompositionLocalProvider(
            LocalAsyncImagePreviewHandler provides previewHandler,
            LocalMarkupStyles provides rememberMarkupStyles(),
            LocalMarkupImageAltText provides rememberMarkupImageAltText()
        ) {
            EternalDetailsScreen(
                eternalDetailsUiState = EternalDetailsUiState.Loaded(
                    content = EternalDetailsUiModel(
                        displayName = "Pilow",
                        imageSrc = eternalImageUrl,
                        eternalCategory = "Divine",
                        eternalDescription = "Radiant entities known for their unyielding preservation and transcendent aura, standing as bastions of absolute light against the encroachment of the void.",
                        eternalAbilityDescription = "Decrease your <EffectText>Size</> by <EffectText>10%</>. Upon casting an Ability, nearby Enemy Heroes within a <EffectText>600u</> radius are <CC_Text>Debuffed</>, causing them to deal <CC_Text>4%</> less <CC_Text>Damage</> for <CC_Text>3.5s</>, stacking up to <CC_Text>3</> times.",
                        firstMinorBlessing = listOf(
                            MinorBlessingUiModel(
                                displayName = "Bioluminescence",
                                imageSrc = blessingImageUrl,
                                description = "Enemies you damage take 3% bonus Damage and are Revealed for 4s."
                            ),
                            MinorBlessingUiModel(
                                displayName = "Harmonic Currents",
                                imageSrc = blessingImageUrl,
                                description = "Casting an Ability restores <EffectText>2%</> of your <HealthText>Missing Health</> and <ManaText>Missing Mana</>."
                            ),
                            MinorBlessingUiModel(
                                displayName = "Diffusion",
                                imageSrc = blessingImageUrl,
                                description = "Increases the Radius of Pilow's Debuff Pulse by 50% and the Duration by 1.5s."
                            ),
                        ),
                        secondMinorBlessing = listOf(
                            MinorBlessingUiModel(
                                displayName = "Bioluminescence",
                                imageSrc = blessingImageUrl,
                                description = "Enemies you damage take <HealthEffect>3% bonus Damage</> and are Revealed for 4s."
                            ),
                            MinorBlessingUiModel(
                                displayName = "Harmonic Currents",
                                imageSrc = blessingImageUrl,
                                description = "Casting an Ability restores <EffectText>2%</> of your Missing Health and Missing Mana."
                            ),
                            MinorBlessingUiModel(
                                displayName = "Diffusion",
                                imageSrc = blessingImageUrl,
                                description = "Increases the Radius of Pilow's Debuff Pulse by 50% and the Duration by 1.5s."
                            ),
                        ),
                        categoryColorString = "#907fd4"
                    )
                ),
                onRetry = {},
                navigateBack = {}
            )
        }
    }
}