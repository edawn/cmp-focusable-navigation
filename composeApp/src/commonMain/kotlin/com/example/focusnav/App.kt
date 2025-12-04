package com.example.focusnav

import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun App() {
    FlowRow() {
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine,
        )
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine,
        )
        Checkbox(checked = false, onCheckedChange = {})
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine,
        )
        Checkbox(checked = false, onCheckedChange = {})
        TextButton(onClick = {}) { Text("Button") }
        Checkbox(checked = false, onCheckedChange = {})
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine,
        )
        TextButton(onClick = {}) { Text("Button") }
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine
        )
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine
        )
        Box(
            modifier = Modifier.clickable(onClick = {}),
        ) {
            Text("clickable Box")
        }
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine,
        )
        Box(
            modifier = Modifier.focusable(),
        ) {
            Text("focusable Box")
        }
        BasicTextField(
            state = rememberTextFieldState("TextField"),
            lineLimits = TextFieldLineLimits.SingleLine,
        )
    }

}