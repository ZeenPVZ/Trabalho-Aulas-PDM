package com.example.quartaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.quartaapp.presentation.navigation.ArticleNavigation
import com.example.quartaapp.ui.theme.QuartaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            QuartaAppTheme {
                ArticleNavigation()
            }
        }
    }
}
