package dev.composekit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

/** A compact gradient action button with explicit disabled and progress states. */
@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary),
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    require(colors.size >= 2) { "Provide at least two gradient colors" }
    val shape = RoundedCornerShape(14.dp)
    val interactive = enabled && !loading

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .clip(shape)
            .background(Brush.horizontalGradient(colors.map { if (interactive) it else it.copy(alpha = 0.45f) }))
            .clickable(enabled = interactive, role = Role.Button, onClick = onClick)
            .semantics { if (loading) contentDescription = "$text, loading" }
            .padding(horizontal = 20.dp, vertical = 12.dp),
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color.White,
                strokeWidth = 2.dp,
                trackColor = Color.White.copy(alpha = 0.25f),
            )
        } else {
            Text(text, color = Color.White, style = MaterialTheme.typography.labelLarge)
        }
    }
}
