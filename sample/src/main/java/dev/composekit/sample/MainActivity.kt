package dev.composekit.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.composekit.components.EmptyStateView
import dev.composekit.components.ExpandableCard
import dev.composekit.components.GradientButton
import dev.composekit.components.OtpInputField
import dev.composekit.components.ShimmerEffect

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ShowcaseScreen() }
    }
}

@androidx.compose.runtime.Composable
private fun ShowcaseScreen() {
    var otp by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

    MaterialTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Text("Compose Kit", style = MaterialTheme.typography.headlineMedium)
                Text("Small Material 3 building blocks", color = MaterialTheme.colorScheme.onSurfaceVariant)

                SectionTitle("Loading")
                ShimmerEffect(modifier = Modifier.fillMaxWidth().height(72.dp))

                SectionTitle("One-time code")
                OtpInputField(value = otp, onValueChange = { otp = it }, length = 4)

                SectionTitle("Expandable content")
                ExpandableCard(title = "What is Compose Kit?", initiallyExpanded = true) {
                    Text("A focused collection of reusable Jetpack Compose UI patterns.")
                }

                SectionTitle("Primary action")
                GradientButton(
                    text = if (loading) "Working…" else "Try loading state",
                    loading = loading,
                    onClick = { loading = !loading },
                    modifier = Modifier.fillMaxWidth(),
                )

                SectionTitle("No results")
                EmptyStateView(
                    title = "Nothing here yet",
                    description = "Try another search or add your first item.",
                    actionLabel = "Add item",
                    onAction = {},
                )
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun SectionTitle(title: String) {
    Text(title, style = MaterialTheme.typography.titleMedium)
}
