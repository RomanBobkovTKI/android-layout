package com.example.layout_android

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.zIndex

@Composable
fun DpDemoScreen() {

    val density = LocalDensity.current

    var paddingDp by remember { mutableStateOf(16f) }
    var paddingPx by remember { mutableStateOf(with(density) { 16.dp.toPx() }) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            Text("DP vs PX Demo")

            // ---------------- DP ----------------
            Text("DP")

            OutlinedTextField(
                value = paddingDp.toInt().toString(),
                onValueChange = {
                    val newDp = it.toFloatOrNull() ?: paddingDp
                    paddingDp = newDp
                    paddingPx = with(density) { newDp.dp.toPx() }
                },
                label = { Text("Padding in dp") }
            )

            Slider(
                value = paddingDp,
                onValueChange = {
                    paddingDp = it
                    paddingPx = with(density) { it.dp.toPx() }
                },
                valueRange = 0f..100f
            )

            // ---------------- PX ----------------
            Text("PX")

            OutlinedTextField(
                value = paddingPx.toInt().toString(),
                onValueChange = {
                    val newPx = it.toFloatOrNull() ?: paddingPx
                    paddingPx = newPx
                    paddingDp = with(density) { newPx.toDp().value }
                },
                label = { Text("Padding in px") }
            )

            Slider(
                value = paddingPx,
                onValueChange = {
                    paddingPx = it
                    paddingDp = with(density) { it.toDp().value }
                },
                valueRange = 0f..300f
            )
        }

        // overlay всегда работает в dp
        RedOverlay(paddingDp.dp)
    }
}

@Composable
fun RedOverlay(padding: Dp) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .zIndex(10f) // поверх UI
    ) {

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(padding)
                .background(Color.Red.copy(alpha = 0.3f))
        )

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(padding)
                .align(Alignment.CenterEnd)
                .background(Color.Red.copy(alpha = 0.3f))
        )
    }
}