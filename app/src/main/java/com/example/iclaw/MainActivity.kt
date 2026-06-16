package com.example.iclaw

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.iclaw.navigation.AppNavGraph
import com.example.iclaw.ui.theme.IClawTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable full Edge-to-Edge display
        enableEdgeToEdge()
        
        setContent {
            IClawTheme {
                AppNavGraph()
            }
        }
    }
}
