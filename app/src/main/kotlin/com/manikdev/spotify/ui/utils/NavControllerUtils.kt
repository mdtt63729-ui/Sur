// NavControllerUtils.kt

package com.manikdev.spotify.ui.utils

import androidx.navigation.NavController
import com.manikdev.spotify.ui.screens.Screens

fun NavController.backToMain() {
    val mainRoutes = Screens.MainScreens.map { it.route }

    while (previousBackStackEntry != null &&
        currentBackStackEntry?.destination?.route !in mainRoutes
    ) {
        popBackStack()
    }
}
