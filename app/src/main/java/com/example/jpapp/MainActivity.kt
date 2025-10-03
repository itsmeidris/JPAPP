package com.example.jpapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.jpapp.ui.screens.HomeScreen
import com.example.jpapp.ui.theme.JPAPPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JPAPPTheme {
                HomeScreen()
            }
        }
    }
}
