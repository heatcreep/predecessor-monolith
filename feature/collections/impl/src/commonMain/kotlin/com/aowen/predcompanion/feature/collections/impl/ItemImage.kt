package com.aowen.predcompanion.feature.collections.impl

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade

/** An item's icon, which holds its square with a placeholder until it has loaded. */
@Composable
fun ItemImage(imageSrc: String?) {
    var state: AsyncImagePainter.State by remember(imageSrc) {
        mutableStateOf(AsyncImagePainter.State.Empty)
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f),
        contentAlignment = Alignment.Center
    ) {
        if (state !is AsyncImagePainter.State.Success) {
            // A failed image keeps the shape but stops looking like it is still coming
            ImagePlaceholder(isLoading = state !is AsyncImagePainter.State.Error)
        }
        AsyncImage(
            model = ImageRequest.Builder(LocalPlatformContext.current)
                .data(imageSrc)
                .crossfade(true)
                .build(),
            contentDescription = "Item image",
            contentScale = ContentScale.FillWidth,
            onState = { state = it },
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun ImagePlaceholder(isLoading: Boolean) {
    val pulse by rememberInfiniteTransition().animateFloat(
        initialValue = 0.06f,
        targetValue = 0.18f,
        animationSpec = infiniteRepeatable(tween(durationMillis = 800), RepeatMode.Reverse)
    )
    val color = MaterialTheme.colorScheme.onPrimaryContainer
    Box(
        modifier = Modifier
            .fillMaxSize(0.6f)
            // Read while drawing, so the pulse does not recompose the card
            .graphicsLayer { alpha = if (isLoading) pulse else 0.06f }
            .background(color, CircleShape)
    )
}
