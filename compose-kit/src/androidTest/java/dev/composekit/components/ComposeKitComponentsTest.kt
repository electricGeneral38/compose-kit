package dev.composekit.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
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

    @Test
    fun otpInputFiltersToDigitsAndConfiguredLength() {
        var code = ""
        composeRule.setContent {
            MaterialTheme {
                OtpInputField(value = code, onValueChange = { code = it }, length = 4)
            }
        }

        composeRule.onNodeWithContentDescription("Verification code").performTextInput("12a345")
        composeRule.runOnIdle { assertEquals("1234", code) }
    }

    @Test
    fun expandableCardRevealsItsContent() {
        composeRule.setContent {
            MaterialTheme {
                ExpandableCard(title = "Account details") {
                    androidx.compose.material3.Text("Expanded content")
                }
            }
        }

        composeRule.onNodeWithText("Account details").performClick()
        composeRule.onNodeWithText("Expanded content").assertIsDisplayed()
    }

    @Test
    fun loadingButtonExposesLoadingDescription() {
        composeRule.setContent {
            MaterialTheme {
                GradientButton(text = "Continue", onClick = {}, loading = true)
            }
        }

        composeRule.onNodeWithContentDescription("Continue, loading").assertExists()
    }

    @Test
    fun disabledButtonIsNotEnabled() {
        composeRule.setContent {
            MaterialTheme {
                GradientButton(text = "Unavailable", onClick = {}, enabled = false)
            }
        }

        composeRule.onNodeWithText("Unavailable").assertIsNotEnabled()
    }

    @Test
    fun emptyStateActionRunsCallback() {
        var clicked = false
        composeRule.setContent {
            MaterialTheme {
                EmptyStateView(
                    title = "No items",
                    description = "Try again later.",
                    actionLabel = "Retry",
                    onAction = { clicked = true },
                )
            }
        }

        composeRule.onNodeWithText("Retry").performClick()
        composeRule.runOnIdle { assertTrue(clicked) }
    }
}
