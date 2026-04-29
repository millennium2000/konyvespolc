package com.example.bookshelfscanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.bookshelfscanner.ui.BookshelfScannerApp
import com.example.bookshelfscanner.ui.theme.BookshelfScannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BookshelfScannerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BookshelfScannerApp()
                }
            }
        }
    }
}
