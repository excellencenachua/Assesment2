package com.exellencenachua0032.asessment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.exellencenachua0032.asessment2.ui.theme.Asessment2Theme
import com.exellencenachua0032.asessment2.navigation.KEY_ID_WISHLIST
import com.exellencenachua0032.asessment2.navigation.Screen
import com.exellencenachua0032.asessment2.screen.DetailScreen
import com.exellencenachua0032.asessment2.screen.MainScreen
import com.exellencenachua0032.asessment2.ui.theme.Asessment2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Asessment2Theme() {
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
                    }
                }
            }
        }
    }
}