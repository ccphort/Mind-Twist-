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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.localization.AppStrings
import com.example.core.localization.formatNumber
import com.example.core.model.PlayerProgress
import com.example.core.model.PuzzleMode
import com.example.game.logic.LevelCatalog
import com.example.ui.components.CoinPill
import com.example.ui.components.StarRow
import com.example.ui.components.StarsPill
import com.example.ui.components.WarmPuzzleBackground
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.LeafTint
import com.example.ui.theme.SandCream
import com.example.ui.theme.SoftButter
import com.example.ui.theme.SoftCoralTint
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SoftMutedInk
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCoral
import com.example.ui.theme.WarmSlateInk
import kotlinx.coroutines.launch

@Composable
fun LevelSelectScreen(
    progress: PlayerProgress,
    strings: AppStrings,
    onBack: () -> Unit,
    onSelectLevel: (Int) -> Unit
) {
    val language = progress.settings.language
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    WarmPuzzleBackground {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            modifier = Modifier.testTag("level_select_root")
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .safeDrawingPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .widthIn(max = 600.dp)
                    .align(Alignment.TopCenter)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = CardIvory,
                            border = BorderStroke(1.5.dp, WarmBorder)
                        ) {
                            IconButton(
                                onClick = onBack,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("levels_back_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = strings.backLabel,
                                    tint = DeepPlumInk
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = strings.levelSelectTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            color = DeepPlumInk,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CoinPill(coins = progress.coins, language = language)
                        StarsPill(stars = progress.totalStars, language = language)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Overall chapter summary
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = CardIvory,
                    border = BorderStroke(1.5.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = strings.progressLabel,
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepPlumInk
                            )
                            Text(
                                text = "${formatNumber(progress.completedCount, language)} / ${formatNumber(LevelCatalog.levels.size, language)}",
                                style = MaterialTheme.typography.titleMedium,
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
                            trackColor = SandCream,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(LevelCatalog.levels, key = { it.id }) { level ->
                        val state = progress.levels[level.id]
                        val unlocked = state?.unlocked == true || level.id == 1
                        val completed = state?.completed == true
                        val stars = state?.stars ?: 0
                        val badgeColor = modeBadgeColor(level.mode)

                        Surface(
                            onClick = {
                                if (unlocked) {
                                    onSelectLevel(level.id)
                                } else {
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar(strings.levelLockedToast)
                                    }
                                }
                            },
                            shape = RoundedCornerShape(24.dp),
                            color = if (unlocked) CardIvory else SandCream.copy(alpha = 0.72f),
                            border = BorderStroke(
                                width = 1.6.dp,
                                color = when {
                                    completed -> SoftGreen.copy(alpha = 0.55f)
                                    unlocked -> WarmBorder
                                    else -> WarmBorder.copy(alpha = 0.6f)
                                }
                            ),
                            shadowElevation = if (unlocked) 3.dp else 0.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("level_card_${level.id}")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                modifier = Modifier.padding(16.dp)
                            ) {
                                // Level number circle
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(if (unlocked) badgeColor else WarmBorder)
                                ) {
                                    if (unlocked) {
                                        Text(
                                            text = formatNumber(level.id, language),
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = CardIvory,
                                            fontWeight = FontWeight.Bold
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Rounded.Lock,
                                            contentDescription = strings.levelLockedLabel,
                                            tint = WarmSlateInk
                                        )
                                    }
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = if (unlocked) badgeColor.copy(alpha = 0.14f) else SandCream
                                        ) {
                                            Text(
                                                text = strings.modeLabel(level.mode),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (unlocked) DeepPlumInk else SoftMutedInk,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        if (completed) {
                                            Surface(
                                                shape = RoundedCornerShape(50),
                                                color = LeafTint
                                            ) {
                                                Text(
                                                    text = strings.levelCompletedLabel,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = SoftGreen,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = level.title(language),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = if (unlocked) DeepPlumInk else WarmSlateInk,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    if (completed) {
                                        StarRow(earnedStars = stars, starSize = 18.dp)
                                    } else {
                                        Text(
                                            text = if (unlocked) strings.levelAvailableLabel else strings.levelLockedLabel,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (unlocked) TangerineOrange else SoftMutedInk
                                        )
                                    }
                                }

                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                !unlocked -> SandCream
                                                completed -> TurquoiseMist
                                                else -> SoftButter
                                            }
                                        )
                                ) {
                                    Icon(
                                        imageVector = when {
                                            !unlocked -> Icons.Rounded.Lock
                                            completed -> Icons.Rounded.Replay
                                            else -> Icons.Rounded.PlayArrow
                                        },
                                        contentDescription = if (completed) strings.replayButton else strings.playButton,
                                        tint = when {
                                            !unlocked -> SoftMutedInk
                                            completed -> TurquoiseTeal
                                            else -> TangerineOrange
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun modeBadgeColor(mode: PuzzleMode): Color = when (mode) {
    PuzzleMode.ODD_ONE_OUT, PuzzleMode.TRICK_QUESTION -> TangerineOrange
    PuzzleMode.HIDDEN_OBJECT, PuzzleMode.MISSING_PIECE -> TurquoiseTeal
    PuzzleMode.FIND_MISTAKE, PuzzleMode.IMPOSSIBLE_OBJECT -> WarmCoral
    PuzzleMode.COUNTING, PuzzleMode.VISUAL_LOGIC -> SoftGreen
    PuzzleMode.PATTERN_DIFF, PuzzleMode.MIXED_CHALLENGE -> Color(0xFFE09F1F)
}
