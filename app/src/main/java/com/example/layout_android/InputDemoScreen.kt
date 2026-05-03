package com.example.layout_android

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable

@Composable
fun InputDemoScreen() {

    var text by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var enabled by remember { mutableStateOf(true) }

    val isValid = text.length >= 5

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text("Input Playground", style = MaterialTheme.typography.titleLarge)

        // 🔘 Toggle enabled
        Row {
            Text("Enabled: ")
            Switch(
                checked = enabled,
                onCheckedChange = { enabled = it }
            )
        }

        Divider()

        // 🟢 NORMAL INPUT
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            enabled = enabled,
            label = { Text("Normal input") },
            modifier = Modifier.fillMaxWidth()
        )

        // ⚠️ ERROR INPUT (validation)
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            enabled = enabled,
            isError = !isValid && text.isNotEmpty(),
            label = { Text("Validation (min 5 chars)") },
            supportingText = {
                Text(
                    if (isValid || text.isEmpty()) "OK"
                    else "Too short"
                )
            },
            modifier = Modifier.fillMaxWidth()
        )

        // 🔒 DISABLED INPUT
        OutlinedTextField(
            value = "Disabled input",
            onValueChange = {},
            enabled = false,
            label = { Text("Disabled") },
            modifier = Modifier.fillMaxWidth()
        )

        // 👁 READ ONLY INPUT
        OutlinedTextField(
            value = "Read only value",
            onValueChange = {},
            readOnly = true,
            label = { Text("Read only") },
            modifier = Modifier.fillMaxWidth()
        )

        // 🔐 PASSWORD INPUT
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            enabled = enabled,
            label = { Text("Password") },
            visualTransformation =
                if (passwordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
            trailingIcon = {
                Text(
                    text = if (passwordVisible) "Hide" else "Show",
                    modifier = Modifier.clickable {
                        passwordVisible = !passwordVisible
                    }
                )
            },
            modifier = Modifier.fillMaxWidth()
        )

        Divider()

        // 📊 INFO
        Text("Text length: ${text.length}")
    }
}