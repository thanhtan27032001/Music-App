package com.gaden.musicapp

import androidx.annotation.DrawableRes

sealed class Screen(
    val route: String,
    val title: String,
) {
    sealed class BottomScreen(
        val bTitle: String,
        val bRoute: String,
        @DrawableRes val icon: Int
    ) : Screen(title = bTitle, route = bRoute) {
        object Home: BottomScreen(
            "Home",
            "home",
            R.drawable.ic_outline_home_24
        )
        object Library: BottomScreen(
            "Library",
            "library",
            R.drawable.ic_outline_library_music_24
        )
        object Browse: BottomScreen(
            "Browse",
            "browse",
            R.drawable.ic_outline_search_24
        )
    }

    sealed class DrawerScreen(
        val dTitle: String,
        val dRoute: String,
        @DrawableRes val icon: Int
    ) : Screen(title = dTitle, route = dRoute) {
        object Account: DrawerScreen(
            "Account",
            "account",
            R.drawable.ic_outline_account_circle_24
        )
        object Subscription: DrawerScreen(
            "Subscription",
            "subscription",
            R.drawable.ic_outline_library_music_24
        )
        object AddAccount: DrawerScreen(
            "Add Account",
            "add_account",
            R.drawable.ic_outline_person_add_24
        )
    }
}

val screensInDrawer = listOf(
    Screen.DrawerScreen.Account,
    Screen.DrawerScreen.Subscription,
    Screen.DrawerScreen.AddAccount,
)

val screenInBottomBar = listOf(
    Screen.BottomScreen.Home,
    Screen.BottomScreen.Library,
    Screen.BottomScreen.Browse,
)