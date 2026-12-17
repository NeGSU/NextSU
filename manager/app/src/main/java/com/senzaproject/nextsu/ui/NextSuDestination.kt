package com.senzaproject.nextsu.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.ui.graphics.vector.ImageVector
import com.senzaproject.nextsu.R

enum class NextSuDestination(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector,
) {
    Home("home", R.string.nav_home, Icons.Filled.Home),
    SuperUser("superuser", R.string.nav_superuser, Icons.Filled.Shield),
    Modules("modules", R.string.nav_modules, Icons.Filled.Extension),
    Settings("settings", R.string.nav_settings, Icons.Filled.Settings),
}
