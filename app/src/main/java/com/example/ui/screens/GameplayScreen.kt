package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core.localization.AppStrings
import com.example.core.localization.formatNumber
import com.example.core.model.AppLanguage
import com.example.core.model.CompletionResult
import com.example.core.model.InteractionKind
import com.example.core.model.PlayerProgress
import com.example.core.model.PuzzleChoice
import com.example.core.model.PuzzleLevel
import com.example.game.illustrations.PuzzleIllustrationCanvas
import com.example.game.illustrations.drawRugCandidatePiece
import com.example.game.logic.LevelCatalog
import com.example.ui.components.CoinPill
import com.example.ui.components.FoxMascotBadge
import com.example.ui.components.StarRow
import com.example.ui.components.WarmPuzzleBackground
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.LeafTint
import com.example.ui.theme.SandCream
import com.example.ui.theme.SoftButter
import com.example.ui.theme.SoftCoralTint
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SunbeamYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCoral
import com.example.ui.theme.WarmSlateInk
import com.example.ui.viewmodel.GameplayUiState

@Composable
fun GameplayScreen(
    gameplay: GameplayUiState,
    progress: PlayerProgress,
    strings: AppStrings,
    onBack: () -> Unit,
    onRestart: () -> Unit,
    onOpenHint: () -> Unit,
    onCloseHint: () -> Unit,
    onUnlockHint: () -> Unit,
    onHotspotTapped: (String) -> Unit,
    onChoiceSelected: (String) -> Unit,
    onNextLevel: (Int) -> Unit,
    onGoToLevels: () -> Unit
) {
    val language = progress.settings.language
    val level = gameplay.level
    val haptics = LocalHapticFeedback.current
    val hintUnlocked = progress.levels[level.id]?.hintUnlocked == true

    val triggerHaptic = {
        if (progress.settings.hapticsEnabled) {
            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    WarmPuzzleBackground(modifier = Modifier.testTag("gameplay_root")) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 18.dp, vertical = 8.dp)
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            // Top bar: Back, Level badge, Coins, Hint
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = CardIvory,
                        border = BorderStroke(1.5.dp, WarmBorder)
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("gameplay_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = strings.backLabel,
                                tint = DeepPlumInk
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (gameplay.isDailyChallenge) TurquoiseMist else SoftButter,
                        border = BorderStroke(
                            1.5.dp,
                            if (gameplay.isDailyChallenge) TurquoiseTeal.copy(alpha = 0.5f) else WarmBorder
                        )
                    ) {
                        Text(
                            text = if (gameplay.isDailyChallenge) {
                                strings.dailyTitleBar
                            } else {
                                strings.levelNumberFormat.format(formatNumber(level.id, language))
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepPlumInk,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CoinPill(coins = progress.coins, language = language)

                    Surface(
                        onClick = onOpenHint,
                        shape = RoundedCornerShape(50),
                        color = SunbeamYellow,
                        border = BorderStroke(1.5.dp, CardIvory),
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("hint_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = strings.hintButton,
                                tint = DeepPlumInk,
                                modifier = Modifier.size(19.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = strings.hintButton,
                                style = MaterialTheme.typography.labelLarge,
                                color = DeepPlumInk,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Question Card
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = CardIvory,
                border = BorderStroke(1.5.dp, WarmBorder),
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = TurquoiseMist
                        ) {
                            Text(
                                text = strings.modeLabel(level.mode),
                                style = MaterialTheme.typography.labelSmall,
                                color = TurquoiseTeal,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = level.title(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmSlateInk
                        )
                    }

                    Text(
                        text = level.question(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = DeepPlumInk,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // 2D Illustrated Puzzle Scene
            PuzzleIllustrationCanvas(
                level = level,
                language = language,
                solved = gameplay.isSolved,
                wrongShakeNonce = gameplay.wrongShakeNonce,
                lastWrongHotspotId = gameplay.lastWrongHotspotId,
                onHotspotTapped = { id ->
                    triggerHaptic()
                    onHotspotTapped(id)
                },
                modifier = Modifier
                    .weight(1f, fill = true)
                    .heightIn(max = 260.dp)
                    .testTag("puzzle_canvas")
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Gentle Wrong Feedback Banner
            AnimatedVisibility(
                visible = gameplay.showWrongBanner && !gameplay.isSolved,
                enter = fadeIn() + slideInVertically { it / 2 },
                exit = fadeOut()
            ) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SoftCoralTint,
                    border = BorderStroke(1.5.dp, WarmCoral.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .testTag("wrong_feedback_banner")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ErrorOutline,
                            contentDescription = null,
                            tint = WarmCoral
                        )
                        Text(
                            text = strings.wrongTapFeedback,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepPlumInk,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Interaction Area: Choice Grid or Tap Hint Bar
            if (level.interactionKind == InteractionKind.MULTIPLE_CHOICE) {
                MultipleChoiceGrid(
                    level = level,
                    language = language,
                    enabled = !gameplay.isSolved,
                    onSelect = { choiceId ->
                        triggerHaptic()
                        onChoiceSelected(choiceId)
                    }
                )
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SandCream.copy(alpha = 0.7f),
                        border = BorderStroke(1.dp, WarmBorder),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TouchApp,
                                contentDescription = null,
                                tint = TangerineOrange,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = strings.tapHintInstruction,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmSlateInk
                            )
                        }
                    }

                    Surface(
                        onClick = onRestart,
                        shape = RoundedCornerShape(18.dp),
                        color = CardIvory,
                        border = BorderStroke(1.5.dp, WarmBorder),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("restart_level_button")
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Replay,
                                contentDescription = strings.replayButton,
                                tint = DeepPlumInk
                            )
                        }
                    }
                }
            }
        }
    }

    if (gameplay.showHintDialog) {
        HintDialog(
            level = level,
            language = language,
            strings = strings,
            hintUnlocked = hintUnlocked,
            notEnoughCoinsWarning = gameplay.notEnoughCoinsWarning,
            onDismiss = onCloseHint,
            onUnlock = onUnlockHint
        )
    }

    gameplay.completionResult?.let { result ->
        VictoryExplanationDialog(
            level = level,
            result = result,
            language = language,
            strings = strings,
            onNextLevel = {
                val nextId = level.id + 1
                if (!result.isDailyChallenge && nextId <= LevelCatalog.levels.size) {
                    onNextLevel(nextId)
                } else {
                    onGoToLevels()
                }
            },
            onBackToLevels = onGoToLevels
        )
    }
}

@Composable
private fun MultipleChoiceGrid(
    level: PuzzleLevel,
    language: AppLanguage,
    enabled: Boolean,
    onSelect: (String) -> Unit
) {
    val rows = level.choices.chunked(2)
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        rows.forEach { pair ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                pair.forEach { choice ->
                    ChoiceTile(
                        levelId = level.id,
                        choice = choice,
                        language = language,
                        enabled = enabled,
                        onClick = { onSelect(choice.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ChoiceTile(
    levelId: Int,
    choice: PuzzleChoice,
    language: AppLanguage,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(20.dp),
        color = CardIvory,
        border = BorderStroke(1.8.dp, TangerineOrange.copy(alpha = 0.48f)),
        shadowElevation = 3.dp,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("choice_${choice.id}")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            if (levelId == 8) {
                Canvas(modifier = Modifier.size(40.dp)) {
                    drawRugCandidatePiece(choice.id)
                }
                Spacer(modifier = Modifier.width(10.dp))
            }
            Text(
                text = choice.label(language),
                style = MaterialTheme.typography.titleMedium,
                color = DeepPlumInk,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun HintDialog(
    level: PuzzleLevel,
    language: AppLanguage,
    strings: AppStrings,
    hintUnlocked: Boolean,
    notEnoughCoinsWarning: Boolean,
    onDismiss: () -> Unit,
    onUnlock: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardIvory,
        shape = RoundedCornerShape(28.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = TangerineOrange
                )
                Text(
                    text = strings.hintTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepPlumInk,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (hintUnlocked) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SoftButter,
                        border = BorderStroke(1.dp, WarmBorder)
                    ) {
                        Text(
                            text = level.hint(language),
                            style = MaterialTheme.typography.bodyLarge,
                            color = DeepPlumInk,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                } else {
                    Text(
                        text = strings.unlockHintPrompt,
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmSlateInk
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = SoftButter
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MonetizationOn,
                                contentDescription = null,
                                tint = TangerineOrange,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${formatNumber(level.hintCost, language)} ${strings.coinsLabel}",
                                style = MaterialTheme.typography.labelLarge,
                                color = DeepPlumInk
                            )
                        }
                    }
                    if (notEnoughCoinsWarning) {
                        Text(
                            text = strings.notEnoughCoins,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmCoral,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (hintUnlocked) {
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TurquoiseTeal,
                        contentColor = CardIvory
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(strings.close)
                }
            } else {
                Button(
                    onClick = onUnlock,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TangerineOrange,
                        contentColor = CardIvory
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("unlock_hint_button")
                ) {
                    Text(strings.unlockHintButton)
                }
            }
        },
        dismissButton = {
            if (!hintUnlocked) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(strings.cancel, color = WarmSlateInk)
                }
            }
        }
    )
}

@Composable
private fun VictoryExplanationDialog(
    level: PuzzleLevel,
    result: CompletionResult,
    language: AppLanguage,
    strings: AppStrings,
    onNextLevel: () -> Unit,
    onBackToLevels: () -> Unit
) {
    val hasNext = !result.isDailyChallenge && level.id < LevelCatalog.levels.size

    AlertDialog(
        onDismissRequest = {},
        containerColor = CardIvory,
        shape = RoundedCornerShape(30.dp),
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FoxMascotBadge(
                    size = 76.dp,
                    contentDescription = strings.solvedTitle
                )
                Text(
                    text = strings.solvedTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = SoftGreen,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                StarRow(
                    earnedStars = result.starsEarned,
                    starSize = 32.dp,
                    animatePop = true
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = SoftButter,
                    border = BorderStroke(1.dp, SunbeamYellow)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MonetizationOn,
                            contentDescription = null,
                            tint = TangerineOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "+${formatNumber(result.coinsEarned, language)} ${strings.coinsLabel}",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepPlumInk,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        },
        text = {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = LeafTint,
                border = BorderStroke(1.dp, SoftGreen.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = SoftGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.explanationTitle,
                            style = MaterialTheme.typography.labelLarge,
                            color = SoftGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = level.explanation(language),
                        style = MaterialTheme.typography.bodyLarge,
                        color = DeepPlumInk
                    )
                }
            }
        },
        confirmButton = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = onNextLevel,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TangerineOrange,
                        contentColor = CardIvory
                    ),
                    shape = RoundedCornerShape(18.dp),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("victory_next_button")
                ) {
                    Text(
                        text = if (hasNext) strings.nextLevelButton else strings.finishChapterButton,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null
                    )
                }

                if (hasNext) {
                    OutlinedButton(
                        onClick = onBackToLevels,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.5.dp, WarmBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("victory_levels_button")
                    ) {
                        Text(strings.backToLevels, color = DeepPlumInk)
                    }
                }
            }
        }
    )
}
