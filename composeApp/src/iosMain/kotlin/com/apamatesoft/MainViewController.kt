package com.apamatesoft

import androidx.compose.ui.window.ComposeUIViewController
import com.apamatesoft.infrastructure.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App() 
}