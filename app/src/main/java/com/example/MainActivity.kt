package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.core.localization.stringsFor
import com.example.game.logic.LevelCatalog
import com.example.ui.navigation.Routes
import com.example.ui.screens.GameplayScreen
import com.example.ui.screens.LevelSelectScreen
import com.example.ui.screens.MainMenuScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.MindTwistTheme
import com.example.ui.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            MindTwistApp()
        }
    }
}

@Composable
fun MindTwistApp(appViewModel: AppViewModel = viewModel()) {
    val progress by appViewModel.progress.collectAsStateWithLifecycle()
    val gameplay by appViewModel.gameplay.collectAsStateWithLifecycle()
    val language = progress.settings.language
    val strings = stringsFor(language)
    val navController = rememberNavController()
    val isDailyDoneToday = progress.dailyCompletedDay == appViewModel.currentDayKey()

    MindTwistTheme(language = language) {
        NavHost(
            navController = navController,
            startDestination = Routes.SPLASH
        ) {
            composable(Routes.SPLASH) {
                SplashScreen(
                    strings = strings,
                    onFinished = {
                        navController.navigate(Routes.MENU) {
                            popUpTo(Routes.SPLASH) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Routes.MENU) {
                MainMenuScreen(
                    progress = progress,
                    strings = strings,
                    isDailyCompletedToday = isDailyDoneToday,
                    onPlayClick = { levelId ->
                        appViewModel.startLevel(levelId)
                        navController.navigate(Routes.game(levelId)) {
                            launchSingleTop = true
                        }
                    },
                    onDailyChallengeClick = {
                        appViewModel.startDailyChallenge()
                        navController.navigate(Routes.game(LevelCatalog.DAILY_LEVEL_ID)) {
                            launchSingleTop = true
                        }
                    },
                    onLevelsClick = {
                        navController.navigate(Routes.LEVELS) {
                            launchSingleTop = true
                        }
                    },
                    onSettingsClick = {
                        navController.navigate(Routes.SETTINGS) {
                            launchSingleTop = true
                        }
                    },
                    onToggleLanguage = { appViewModel.toggleLanguage() }
                )
            }

            composable(Routes.LEVELS) {
                LevelSelectScreen(
                    progress = progress,
                    strings = strings,
                    onBack = { navController.popBackStack() },
                    onSelectLevel = { levelId ->
                        appViewModel.startLevel(levelId)
                        navController.navigate(Routes.game(levelId)) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = Routes.GAME,
                arguments = listOf(navArgument("levelId") { type = NavType.IntType })
            ) { backStackEntry ->
                val levelId = backStackEntry.arguments?.getInt("levelId") ?: 1
                LaunchedEffect(levelId) {
                    if (gameplay.currentLevelId != levelId) {
                        appViewModel.startLevel(levelId)
                    }
                }
                GameplayScreen(
                    gameplay = gameplay,
                    progress = progress,
                    strings = strings,
                    onBack = { navController.popBackStack() },
                    onRestart = { appViewModel.restartCurrentLevel() },
                    onOpenHint = { appViewModel.openHintDialog() },
                    onCloseHint = { appViewModel.closeHintDialog() },
                    onUnlockHint = { appViewModel.unlockCurrentHint() },
                    onHotspotTapped = { appViewModel.onHotspotTapped(it) },
                    onChoiceSelected = { appViewModel.onChoiceSelected(it) },
                    onNextLevel = { nextId ->
                        appViewModel.startLevel(nextId)
                        navController.navigate(Routes.game(nextId)) {
                            popUpTo(Routes.GAME) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onGoToLevels = {
                        val popped = navController.popBackStack(Routes.LEVELS, inclusive = false)
                        if (!popped) {
                            navController.navigate(Routes.LEVELS) {
                                popUpTo(Routes.MENU) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    }
                )
            }

            composable(Routes.SETTINGS) {
                SettingsScreen(
                    settings = progress.settings,
                    strings = strings,
                    onBack = { navController.popBackStack() },
                    onSelectLanguage = { appViewModel.setLanguage(it) },
                    onToggleSound = { appViewModel.setSoundEnabled(it) },
                    onToggleHaptics = { appViewModel.setHapticsEnabled(it) },
                    onResetProgress = { appViewModel.resetProgress() }
                )
            }
        }
    }
}
