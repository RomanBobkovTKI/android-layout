package com.example.layout_android

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BackgroundDemoScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2)) // 👈 фон всего экрана
            .padding(16.dp)
    ) {

        Text("Background demo", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // 🟦 ПЛИТКИ (карточки)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            DemoTile(
                title = "Tile 1",
                color = Color(0xFFBBDEFB)
            )

            DemoTile(
                title = "Tile 2",
                color = Color(0xFFC8E6C9)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🟥 КНОПКА С ФОНОМ
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFCDD2)
            )
        ) {
            Text("Button with background")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🟨 ПРОСТОЙ БЛОК С ФОНОМ И ПРОЗРАЧНОСТЬЮ
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color(0xFF000000).copy(alpha = 0.1f))
        ) {
            Text("Semi-transparent background", modifier = Modifier.padding(16.dp))
        }
    }
}

@Composable
fun DemoTile(title: String, color: Color) {

    Column {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(100.dp)
                    .background(Color.Red)
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(100.dp)
                    .background(Color.Blue)
            )
        }
    }
}