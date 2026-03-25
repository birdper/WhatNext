package org.birdper.whatnext

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arkivanov.decompose.defaultComponentContext
import org.birdper.whatnext.ui.root.RootComponent
import org.birdper.whatnext.ui.root.RootContent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val database = (application as WhatNextApp).database

        val root = RootComponent(
            database = database,
            componentContext = defaultComponentContext(),
        )

        setContent {
            RootContent(root)
        }
    }
}
