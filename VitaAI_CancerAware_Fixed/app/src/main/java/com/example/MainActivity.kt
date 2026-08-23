package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navigation.AppNavGraph
import com.example.repository.GoalManager
import com.example.ui.theme.AINutritionCoachTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Wire the single source of truth for the selected goal to disk-backed
        // storage before any screen can read/observe it.
        GoalManager.init(applicationContext)
        setContent {
            AINutritionCoachTheme {
                AppNavGraph()
            }
        }
    }
}

