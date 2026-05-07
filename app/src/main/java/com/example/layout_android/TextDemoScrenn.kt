package com.example.layout_android

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

@Composable
fun TextDemoScreen() {

    val context = LocalContext.current
    val prefs = context.getSharedPreferences("demo_prefs", Context.MODE_PRIVATE)

    // загрузка сохранённого значения
    var textSize by remember {
        mutableStateOf(prefs.getFloat("text_size", 16f))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        Text("Text size: ${textSize.toInt()} sp")

        Slider(
            value = textSize,
            onValueChange = {
                textSize = it
                prefs.edit().putFloat("text_size", it).apply()
            },
            valueRange = 10f..40f
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = textSize.toInt().toString(),
            onValueChange = {
                textSize = it.toFloatOrNull() ?: textSize
                prefs.edit().putFloat("text_size", textSize).apply()
            },
            label = { Text("Enter text size (sp)") }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "DEMO TEXT",
            fontSize = textSize.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}