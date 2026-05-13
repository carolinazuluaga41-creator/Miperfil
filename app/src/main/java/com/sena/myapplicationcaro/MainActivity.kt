package com.sena.myapplicationcaro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.sena.myapplicationcaro.ui.theme.MyApplicationCaroTheme
import com.sena.myapplicationcaro.ui.theme.Screens.Home

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MyApplicationCaroTheme {

                Home()

            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome() {

    Home()

}