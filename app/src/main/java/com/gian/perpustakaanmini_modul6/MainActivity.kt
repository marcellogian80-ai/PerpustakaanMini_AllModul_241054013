package com.gian.perpustakaanmini_modul6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gian.perpustakaanmini_modul6.navigation.LibraryApp
import com.gian.perpustakaanmini_modul6.notifications.LibraryNotifier
import com.gian.perpustakaanmini_modul6.ui.theme.PerpustakaanMiniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Membuat Notification Channel saat MainActivity dimulai
        LibraryNotifier.createChannel(this)
        setContent {
            PerpustakaanMiniTheme {
                LibraryApp()
            }
        }
    }
}
