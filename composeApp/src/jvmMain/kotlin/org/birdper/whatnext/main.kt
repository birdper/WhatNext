package org.birdper.whatnext

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.decompose.extensions.compose.lifecycle.LifecycleController
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import org.birdper.whatnext.data.db.getDatabaseBuilder
import org.birdper.whatnext.data.db.getRoomDatabase
import org.birdper.whatnext.ui.root.RootComponent
import org.birdper.whatnext.ui.root.RootContent

fun main() {
    val lifecycle = LifecycleRegistry()

    val database = getRoomDatabase(getDatabaseBuilder())

    // Always create the root component outside Compose on the UI thread
    val root = runOnUiThread {
        RootComponent(
            database = database,
            componentContext = DefaultComponentContext(lifecycle = lifecycle),
        )
    }

    application {
        val windowState = rememberWindowState()

        LifecycleController(lifecycle, windowState)

        Window(
            onCloseRequest = ::exitApplication,
            title = "WhatNext",
            state = windowState,
        ) {
            RootContent(root)
        }
    }
}