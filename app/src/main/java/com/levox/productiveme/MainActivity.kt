package com.levox.productiveme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.tooling.preview.Preview
import com.levox.productiveme.ui.screens.ScreenContainer
import com.levox.productiveme.ui.theme.ProductiveMeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductiveMeTheme {
                ScreenContainer()
            }
        }
    }
}
