package dev.composekit.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme

/**
 * Draws a lightweight animated skeleton placeholder.
 *
 * Keep the placeholder's size close to the content it represents to reduce layout shifts.
 * The shimmer is decorative; callers should provide meaningful loading semantics on the
 * surrounding screen when that is important for accessibility.
 *
 * @param modifier Controls the placeholder's size and placement.
 * @param shape Shape used to clip the animated gradient.
 * @param baseColor Background color visible outside the highlight band.
 * @param highlightColor Color of the moving highlight band.
 * @param durationMillis Duration of one complete sweep in milliseconds.
 */
@Composable
fun ShimmerEffect(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(12.dp),
    baseColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    highlightColor: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
    durationMillis: Int = 1_100,
) {
    require(durationMillis > 0) { "durationMillis must be greater than zero" }

    val transition = rememberInfiniteTransition(label = "shimmer")
    val progress by transition.animateFloat(
        initialValue = -1f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmer-progress",
    )

    // The gradient spans beyond the bounds so the highlight enters and exits smoothly.
    val brush = Brush.linearGradient(
        colors = listOf(baseColor, highlightColor, baseColor),
        start = Offset(progress * 1_000f, 0f),
        end = Offset((progress + 1f) * 1_000f, 1_000f),
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(brush)
            .testTag("compose-kit-shimmer"),
    )
}

@Preview(showBackground = true)
@Composable
private fun ShimmerEffectPreview() {
    MaterialTheme {
        ShimmerEffect(modifier = Modifier.fillMaxSize())
    }
}
