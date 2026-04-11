package com.app.antitheft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.app.antitheft.presentation.navigation.AppNavGraph
import com.app.antitheft.presentation.screens.main.screen.MainScreen
import com.app.antitheft.presentation.theme.AntiTheftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AntiTheftTheme{
                AppNavGraph()
            }
        }
    }
}