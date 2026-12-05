package com.example.sanasana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sanasana.navigation.NavegacionPrincipal
import com.example.sanasana.ui.theme.SanaSanaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            SanaSanaTheme {
                NavegacionPrincipal()
            }
        }
    }
}