package com.nallely.cafeapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import commonMain.kotlin.com.nallely.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "cafeapp",
    ) {
        App()
    }
}