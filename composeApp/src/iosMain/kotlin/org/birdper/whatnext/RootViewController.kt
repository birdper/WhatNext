package org.birdper.whatnext

import androidx.compose.ui.window.ComposeUIViewController
import org.birdper.whatnext.ui.root.RootComponent
import org.birdper.whatnext.ui.root.RootContent
import platform.UIKit.UIViewController

fun rootViewController(root: RootComponent): UIViewController =
    ComposeUIViewController {
        RootContent(root)
    }