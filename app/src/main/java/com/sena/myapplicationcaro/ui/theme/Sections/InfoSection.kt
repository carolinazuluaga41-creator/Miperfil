package com.sena.myapplicationcaro.ui.theme.Sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InfoSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF9FAFF), RoundedCornerShape(16.dp))
            .padding(18.dp)
    ) {
        InfoItem("Nombre:", "Carolina Zuluaga")
        Spacer(modifier = Modifier.height(15.dp))

        InfoItem("Correo:", "Carolinazuluaga40@gmail.com")
        Spacer(modifier = Modifier.height(15.dp))

        InfoItem("Curso:", "Desarrollo Android")
        Spacer(modifier = Modifier.height(15.dp))

        InfoItem("Estado:", "Activo")
    }
}

@Composable
fun InfoItem(titulo: String, valor: String) {
    Text(
        text = titulo,
        color = Color.Gray
    )

    Text(
        text = valor,
        fontWeight = FontWeight.Bold,
        color = if (valor == "Activo") Color(0xFF00A651) else Color.Black
    )
}