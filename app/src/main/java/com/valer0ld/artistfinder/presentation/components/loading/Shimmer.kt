package com.valer0ld.artistfinder.presentation.components.loading

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.shimmer(onDark: Boolean = true): Modifier {
    val transition = rememberInfiniteTransition(label = "shimmer")

    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_progress"
    )

    val baseColor = (if (onDark) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.outlineVariant).copy(0.1f)
    val highlightColor = (if (onDark) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.outline).copy(0.3f)

    return this.drawWithCache {
        val brush = Brush.linearGradient(
            colors = listOf(
                baseColor,
                highlightColor,
                baseColor
            ),
            start = Offset(
                x = -size.width + progress * size.width * 2,
                y = 0f
            ),
            end = Offset(
                x = progress * size.width * 2,
                y = size.height
            )
        )

        onDrawBehind {
            drawRoundRect(
                brush = brush,
                cornerRadius = CornerRadius(12.dp.toPx())
            )
        }
    }
}