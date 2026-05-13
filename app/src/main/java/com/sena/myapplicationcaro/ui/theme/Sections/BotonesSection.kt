package com.sena.myapplicationcaro.ui.theme.Sections

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BotonesSection() {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            onClick = {},
            modifier = Modifier.weight(1f)
        ) {
            Text(text = "Editar")
        }

        Spacer(modifier = Modifier.width(20.dp))

        Button(
            onClick = {},
            modifier = Modifier.weight(1f)
        ) {
            Text(text = "Guardar")
        }
    }
}
