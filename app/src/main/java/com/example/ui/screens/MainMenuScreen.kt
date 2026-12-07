package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.localization.AppStrings
import com.example.core.localization.formatNumber
import com.example.core.model.PlayerProgress
import com.example.game.logic.LevelCatalog
import com.example.ui.components.AboutGameDialog
import com.example.ui.components.CoinPill
import com.example.ui.components.FoxMascotBadge
import com.example.ui.components.LanguageChip
import com.example.ui.components.StarsPill
import com.example.ui.components.WarmPuzzleBackground
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.LeafTint
import com.example.ui.theme.SandCream
import com.example.ui.theme.SoftButter
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SunbeamYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmSlateInk

@Composable
fun MainMenuScreen(
    progress: PlayerProgress,
    strings: AppStrings,
    isDailyCompletedToday: Boolean,
    onPlayClick: (Int) -> Unit,
    onDailyChallengeClick: () -> Unit,
    onLevelsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onToggleLanguage: () -> Unit
) {
    val language = progress.settings.language
    var showAboutDialog by remember { mutableStateOf(false) }

    val nextPlayableLevelId = remember(progress.levels) {
        LevelCatalog.levels.firstOrNull { meta ->
            val st = progress.levels[meta.id]
            (st?.unlocked == true || meta.id == 1) && st?.completed != true
        }?.id ?: LevelCatalog.levels.lastOrNull {
            progress.levels[it.id]?.unlocked == true
        }?.id ?: 1
    }
    val hasProgress = progress.completedCount > 0

    WarmPuzzleBackground(modifier = Modifier.testTag("main_menu_root")) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            // Top bar: Coins, Stars & Language toggle
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CoinPill(coins = progress.coins, language = language)
                    StarsPill(stars = progress.totalStars, language = language)
                }
                LanguageChip(language = language, onClick = onToggleLanguage)
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Hero Mascot + Mind Twist Brand Card
            Surface(
                shape = RoundedCornerShape(30.dp),
                color = CardIvory,
                border = BorderStroke(2.dp, WarmBorder),
                shadowElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        FoxMascotBadge(
                            size = 98.dp,
                            contentDescription = strings.appTitle
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.appTitle,
                                style = MaterialTheme.typography.headlineLarge,
                                color = DeepPlumInk,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = strings.appSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmSlateInk
                            )
                        }
                    }

                    // Progress indicator pill
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SandCream.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = strings.progressLabel,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DeepPlumInk
                                )
                                Text(
                                    text = "${formatNumber(progress.completedCount, language)} / ${formatNumber(LevelCatalog.levels.size, language)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TangerineOrange,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            LinearProgressIndicator(
                                progress = {
                                    (progress.completedCount.toFloat() / LevelCatalog.levels.size.toFloat())
                                        .coerceIn(0f, 1f)
                                },
                                color = SoftGreen,
                                trackColor = CardIvory,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(9.dp)
                                    .clip(RoundedCornerShape(50))
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Primary Start / Continue Game CTA
            Button(
                onClick = { onPlayClick(nextPlayableLevelId) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = TangerineOrange,
                    contentColor = CardIvory
                ),
                shape = RoundedCornerShape(24.dp),
                contentPadding = PaddingValues(vertical = 18.dp, horizontal = 24.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 5.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("start_game_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = if (hasProgress) strings.continueGame else strings.startGame,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Daily Challenge Card (Playable!)
            Surface(
                onClick = onDailyChallengeClick,
                shape = RoundedCornerShape(24.dp),
                color = if (isDailyCompletedToday) LeafTint else TurquoiseMist,
                border = BorderStroke(
                    width = 1.8.dp,
                    color = if (isDailyCompletedToday) SoftGreen.copy(alpha = 0.5f) else TurquoiseTeal.copy(alpha = 0.55f)
                ),
                shadowElevation = 3.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("daily_challenge_card")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.padding(16.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(if (isDailyCompletedToday) SoftGreen else TurquoiseTeal)
                    ) {
                        Icon(
                            imageVector = if (isDailyCompletedToday) {
                                Icons.Rounded.CheckCircle
                            } else {
                                Icons.Rounded.AutoAwesome
                            },
                            contentDescription = null,
                            tint = CardIvory,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.dailyChallengeTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepPlumInk,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (isDailyCompletedToday) {
                                strings.dailyChallengeDone
                            } else {
                                strings.dailyChallengeReady
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmSlateInk
                        )
                    }

                    if (!isDailyCompletedToday) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = SunbeamYellow
                        ) {
                            Text(
                                text = strings.dailyRewardBadge,
                                style = MaterialTheme.typography.labelLarge,
                                color = DeepPlumInk,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Secondary Action Buttons: Levels, Settings, About
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = onLevelsClick,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.5.dp, WarmBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = CardIvory,
                        contentColor = DeepPlumInk
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp, horizontal = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("levels_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.GridView,
                        contentDescription = null,
                        tint = TangerineOrange,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.selectLevels,
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                OutlinedButton(
                    onClick = onSettingsClick,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.5.dp, WarmBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = CardIvory,
                        contentColor = DeepPlumInk
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp, horizontal = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("settings_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = null,
                        tint = TurquoiseTeal,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.settings,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                onClick = { showAboutDialog = true },
                shape = RoundedCornerShape(18.dp),
                color = SoftButter.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, WarmBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("about_button")
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = TangerineOrange,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${strings.aboutGame} • ${strings.developerName}",
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepPlumInk
                    )
                }
            }
        }
    }

    if (showAboutDialog) {
        AboutGameDialog(
            strings = strings,
            onDismiss = { showAboutDialog = false }
        )
    }
}
