package com.aowen.predcompanion.core.ui.shared

import org.jetbrains.compose.resources.painterResource
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.ic_monolith
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun AnimatedPredLoader(
    modifier: Modifier = Modifier,
    iconSize: Dp = 96.dp,
) {
    val rotation = remember { Animatable(0f) }
    val shineProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            rotation.animateTo(
                targetValue = 180f,
                animationSpec = tween(
                    durationMillis = 1800,
                    easing = EaseInOutSine
                )
            )

            // Shine sweeps across during the pause
            shineProgress.snapTo(0f)
            shineProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = 600,
                    easing = LinearEasing
                )
            )

            delay(300.milliseconds)

            rotation.animateTo(
                targetValue = 360f,
                animationSpec = tween(
                    durationMillis = 1800,
                    easing = EaseInOutSine
                )
            )

            shineProgress.snapTo(0f)
            shineProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = 600,
                    easing = LinearEasing
                )
            )

            delay(300.milliseconds)

            rotation.snapTo(0f)
        }
    }

    val isBackFace by remember {
        derivedStateOf {
            val angle = rotation.value % 360f
            angle in 90f..270f
        }
    }

    Icon(
        painter = painterResource(Res.drawable.ic_monolith),
        tint = MaterialTheme.colorScheme.secondary,
        contentDescription = null,
        modifier = modifier
            .size(iconSize)
            .graphicsLayer {
                rotationY = rotation.value
                cameraDistance = 32f * density
                compositingStrategy = CompositingStrategy.Offscreen
            }
            .drawWithContent {
                drawContent()

                val progress = shineProgress.value
                val adjustedProgress = if (isBackFace) 1f - progress else progress

                if (progress > 0f && progress < 1f) {
                    val bandWidth = size.width * 0.12f
                    val totalTravel = size.width * 1.5f
                    val xCenter = -size.width * 0.25f + (totalTravel * adjustedProgress)

                    withTransform({
                        rotate(
                            degrees = if (isBackFace) -25f else 25f,
                            pivot = Offset(xCenter, size.height / 2f)
                        )
                    }) {
                        drawRect(
                            brush = Brush.horizontalGradient(
                                colorStops = arrayOf(
                                    0.0f to Color.Transparent,
                                    0.2f to Color.White.copy(alpha = 0.4f),
                                    0.5f to Color.White.copy(alpha = 1.0f),
                                    0.8f to Color.White.copy(alpha = 0.4f),
                                    1.0f to Color.Transparent,
                                ),
                                startX = xCenter - bandWidth,
                                endX = xCenter + bandWidth
                            ),
                            topLeft = Offset(xCenter - bandWidth, -size.height * 0.5f),
                            size = Size(bandWidth * 2f, size.height * 2f),
                            blendMode = BlendMode.SrcAtop
                        )
                    }
                }
            }
    )
}

@PreviewLightDark
@Composable
fun GreetingPreview() {
    MonolithTheme {
            AnimatedPredLoader()

    }
}