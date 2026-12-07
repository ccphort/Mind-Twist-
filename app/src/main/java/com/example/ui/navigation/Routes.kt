package com.example.ui.navigation

object Routes {
    const val SPLASH = "splash"
    const val MENU = "menu"
    const val LEVELS = "levels"
    const val GAME = "game/{levelId}"
    const val SETTINGS = "settings"

    fun game(levelId: Int): String = "game/$levelId"
}
