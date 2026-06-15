package com.example.musicappui

import androidx.annotation.DrawableRes

sealed class Screen(val title: String, val route: String) {

    sealed class BottomScreen(
        val bTitle: String,
        val bRoute: String,
        @DrawableRes val icon: Int): Screen(bTitle,bRoute) {
        object Home : BottomScreen(
            "Home",
            "home",
            R.drawable.outline_queue_music_24
        )

        object Library : BottomScreen(
            "Library",
            "library",
            R.drawable.outline_library_music_24
        )

        object Browse : BottomScreen(
            "Browse",
            "browse",
            R.drawable.baseline_apps_24
        )

    }


    sealed class DrawerScreen(
        val dTitle: String,
        val dRoute: String,
        @DrawableRes val icon: Int): Screen(dTitle, dRoute){

        object Account: DrawerScreen(
            "Account",
            "account",
            R.drawable.ic_purchace // come back HERE
        )

        object Subscription: DrawerScreen(
            "Subscription",
            "subscribe",
            R.drawable.ic_subscribe // come back HERE
        )

        object AddAccount: DrawerScreen(
            "Add Account",
            "add_account",
            R.drawable.outline_group_add_24 // come back HERE
        )

    }

}

val screensInBottom = listOf(
    Screen.BottomScreen.Home,
    Screen.BottomScreen.Browse,
    Screen.BottomScreen.Library
)
val screensInDrawer = listOf(
    Screen.DrawerScreen.Account,
    Screen.DrawerScreen.Subscription,
    Screen.DrawerScreen.AddAccount
)