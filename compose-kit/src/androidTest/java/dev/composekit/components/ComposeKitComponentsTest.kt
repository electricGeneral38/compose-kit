package dev.composekit.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

/** Basic interaction and rendering checks for the public components. */
class ComposeKitComponentsTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun shimmerPlaceholderIsComposed() {
        composeRule.setContent {
            MaterialTheme {
                ShimmerEffect(modifier = Modifier.size(80.dp))
            }
        }

        composeRule.onNodeWithTag("compose-kit-shimmer").assertExists()
    }

    @Test
    fun emptyStateShowsItsMessage() {
        composeRule.setContent {
            MaterialTheme {
                EmptyStateView(title = "No items", description = "Add one to get started.")
            }
        }

        composeRule.onNodeWithText("No items").assertIsDisplayed()
    }

    @Test
    fun gradientButtonRunsAction() {
        var clicked = false
        composeRule.setContent {
            MaterialTheme {
                GradientButton(text = "Continue", onClick = { clicked = true })
            }
        }

        composeRule.onNodeWithText("Continue").performClick()
        composeRule.runOnIdle { assertTrue(clicked) }
    }
}
