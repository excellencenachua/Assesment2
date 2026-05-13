package com.exellencenachua0032.asessment2.navigation

const val KEY_ID_WISHLIST = "idWishlist"

sealed class Screen(val route: String) {
    data object Home : Screen("mainScreen")
    data object FormBaru : Screen("detailScreen")
    data object FormUbah : Screen("detailScreen/{$KEY_ID_WISHLIST}") {
        fun withId(id: Long): String = "detailScreen/$id"
    }
    data object Settings : Screen("settingsScreen")
}