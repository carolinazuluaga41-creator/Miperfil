package com.sena.myapplicationcaro.ui.theme.Sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MensajeSection() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF3F7FF), RoundedCornerShape(14.dp))
            .padding(18.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "ⓘ",
                fontSize = 22.sp,
                color = Color(0xFF005BFF)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Práctica de layouts en Compose",
                fontSize = 15.sp,
                color = Color(0xFF081333)
            )
        }
    }
}