package com.asap.app.ui.main

import androidx.compose.ui.window.ComposeUIViewController
import com.asap.app.ui.screens.SharedVehicleListScreen
import platform.UIKit.UIViewController

fun createSharedVehicleListViewController(
    onVehicleClick: (String) -> Unit,
    onBackClick: () -> Unit
): UIViewController = ComposeUIViewController {
    SharedVehicleListScreen(
        onVehicleClick = onVehicleClick,
        onBackClick = onBackClick
    )
}
