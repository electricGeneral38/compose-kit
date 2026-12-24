package dev.composekit.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.password
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

/** A single accessible text input rendered as evenly spaced OTP cells. */
@Composable
fun OtpInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
    masked: Boolean = false,
    enabled: Boolean = true,
    label: String = "Verification code",
) {
    require(length in 1..10) { "length must be between 1 and 10" }
    val focusRequester = remember { FocusRequester() }
    val filtered = value.filter(Char::isDigit).take(length)
    val cellShape = RoundedCornerShape(10.dp)

    Box(modifier = modifier) {
        // One real field preserves normal cursor, selection, and numeric IME behavior.
        BasicTextField(
            value = filtered,
            onValueChange = { onValueChange(it.filter(Char::isDigit).take(length)) },
            enabled = enabled,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            visualTransformation = if (masked) PasswordVisualTransformation() else VisualTransformation.None,
            modifier = Modifier
                .width(1.dp)
                .height(1.dp)
                .alpha(0.01f)
                .focusRequester(focusRequester)
                .semantics {
                    contentDescription = label
                    if (masked) password()
                },
        )

        Row(
            modifier = Modifier.fillMaxWidth().clickable(enabled = enabled) { focusRequester.requestFocus() },
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(length) { index ->
                val char = filtered.getOrNull(index)
                val cellColor = if (enabled && index == filtered.length) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .border(1.dp, cellColor, cellShape),
                ) {
                    if (char != null) {
                        Text(
                            text = if (masked) "•" else char.toString(),
                            style = MaterialTheme.typography.titleLarge,
                            color = if (enabled) MaterialTheme.colorScheme.onSurface else Color.Gray,
                        )
                    }
                }
            }
        }
    }
}
