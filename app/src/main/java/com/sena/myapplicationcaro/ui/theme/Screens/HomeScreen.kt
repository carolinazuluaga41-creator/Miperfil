package com.sena.myapplicationcaro.ui.theme.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sena.myapplicationcaro.ui.theme.Sections.AvatarSection
import com.sena.myapplicationcaro.ui.theme.Sections.BotonesSection
import com.sena.myapplicationcaro.ui.theme.Sections.InfoSection
import com.sena.myapplicationcaro.ui.theme.Sections.MensajeSection
import com.sena.myapplicationcaro.ui.theme.Sections.Saludo

@Composable
fun Home() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F7FF)
    ) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {

            Column(

                horizontalAlignment = Alignment.CenterHorizontally,

                modifier = Modifier
                    .width(330.dp)
                    .background(
                        Color.White,
                        RoundedCornerShape(24.dp)
                    )
                    .padding(24.dp)

            ) {

                Saludo()

                Spacer(modifier = Modifier.height(35.dp))

                AvatarSection()

                Spacer(modifier = Modifier.height(35.dp))

                InfoSection()

                Spacer(modifier = Modifier.height(25.dp))

                BotonesSection()

                Spacer(modifier = Modifier.height(25.dp))

                MensajeSection()

            }

        }

    }

}

