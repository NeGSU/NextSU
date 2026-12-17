package com.senzaproject.nextsu.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.senzaproject.nextsu.ui.screen.HomeScreen
import com.senzaproject.nextsu.ui.screen.ModulesScreen
import com.senzaproject.nextsu.ui.screen.SettingsScreen
import com.senzaproject.nextsu.ui.screen.SuperUserScreen
import com.senzaproject.nextsu.ui.theme.NextSUTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NextSUTheme {
                NextSuApp()
            }
        }
    }
}

@Composable
private fun NextSuApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            val backStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = backStackEntry?.destination?.route

            NavigationBar {
                NextSuDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = null) },
                        label = { Text(stringResource(destination.labelRes)) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = NextSuDestination.Home.route,
            modifier = Modifier.padding(padding),
        ) {
            composable(NextSuDestination.Home.route) { HomeScreen() }
            composable(NextSuDestination.SuperUser.route) { SuperUserScreen() }
            composable(NextSuDestination.Modules.route) { ModulesScreen() }
            composable(NextSuDestination.Settings.route) { SettingsScreen() }
        }
    }
}
