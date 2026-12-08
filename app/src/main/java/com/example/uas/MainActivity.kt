package com.example.uas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.uas.ui.screens.DashboardScreen
import com.example.uas.ui.screens.WelcomeScreen
import com.example.uas.ui.theme.UASTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UASTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MedicineTrackerApp()
                }
            }
        }
    }
}

enum class Screen {
    WELCOME,
    DASHBOARD
}

@Composable
fun MedicineTrackerApp() {
    var currentScreen by remember { mutableStateOf(Screen.WELCOME) }

    when (currentScreen) {
        Screen.WELCOME -> {
            WelcomeScreen(
                onNavigateToDashboard = {
                    currentScreen = Screen.DASHBOARD
                }
            )
        }

        Screen.DASHBOARD -> {
            DashboardScreen()
        }
    }
}
