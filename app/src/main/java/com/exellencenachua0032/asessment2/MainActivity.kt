package com.exellencenachua0032.asessment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.exellencanchua0032.asessment2.ui.theme.Mobpro1Theme
import com.exellencenachua0032.asessment2.navigation.KEY_ID_WISHLIST
import com.exellencenachua0032.asessment2.navigation.Screen
import com.exellencenachua0032.asessment2.screen.DetailScreen
import com.exellencenachua0032.asessment2.screen.MainScreen
import com.exellencenachua0032.asessment2.screen.SettingsScreen
import com.exellencenachua0032.asessment2.util.SettingsDataStore

const val THEME_MODE_SYSTEM = 0
const val THEME_MODE_LIGHT = 1
const val THEME_MODE_DARK = 2

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WishlistApp()
        }
    }
}

@Composable
fun WishlistApp() {
    val context = LocalContext.current
    val settingsDataStore = remember { SettingsDataStore(context) }
    var themeMode by remember { mutableStateOf(THEME_MODE_SYSTEM) }

    LaunchedEffect(Unit) {
        settingsDataStore.getThemePreference.collect { theme ->
            themeMode = theme
        }
    }

    val useDarkTheme = when (themeMode) {
        THEME_MODE_LIGHT -> false
        THEME_MODE_DARK -> true
        else -> isSystemInDarkTheme()
    }

    Mobpro1Theme(darkTheme = useDarkTheme) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route
            ) {
                composable(Screen.Home.route) {
                    MainScreen(navController)
                }
                composable(Screen.FormBaru.route) {
                    DetailScreen(navController, null)
                }
                composable(
                    route = Screen.FormUbah.route,
                    arguments = listOf(
                        navArgument(KEY_ID_WISHLIST) { type = NavType.LongType }
                    )
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getLong(KEY_ID_WISHLIST)
                    DetailScreen(navController, id)
                }
                composable(Screen.Settings.route) {
                    SettingsScreen(navController)
                }
            }
        }
    }
}