package com.example.oralscan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.oralscan.navigation.AppNavigation
import com.example.oralscan.ui.theme.OralScanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OralScanTheme {
                AppNavigation()
            }
        }
    }
}