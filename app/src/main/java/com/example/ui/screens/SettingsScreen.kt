package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.localization.AppStrings
import com.example.core.model.AppLanguage
import com.example.core.model.GameSettings
import com.example.ui.components.FoxMascotBadge
import com.example.ui.components.WarmPuzzleBackground
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.LeafTint
import com.example.ui.theme.SoftButter
import com.example.ui.theme.SoftCoralTint
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCoral
import com.example.ui.theme.WarmSlateInk
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    settings: GameSettings,
    strings: AppStrings,
    onBack: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onToggleSound: (Boolean) -> Unit,
    onToggleHaptics: (Boolean) -> Unit,
    onResetProgress: () -> Unit
) {
    var showResetConfirm by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    WarmPuzzleBackground {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            modifier = Modifier.testTag("settings_root")
        ) { innerPadding ->
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .safeDrawingPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .widthIn(max = 600.dp)
                    .align(Alignment.TopCenter)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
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
                                .testTag("settings_back_button")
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
                        text = strings.settings,
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepPlumInk,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Language Selection Card (FA RTL / EN LTR)
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = CardIvory,
                    border = BorderStroke(1.5.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = null,
                                tint = TurquoiseTeal
                            )
                            Column {
                                Text(
                                    text = strings.languageTitle,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DeepPlumInk,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = strings.languageSubtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = WarmSlateInk
                                )
                            }
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            LanguageChoiceButton(
                                label = "فارسی (RTL)",
                                selected = settings.language == AppLanguage.FA,
                                onClick = { onSelectLanguage(AppLanguage.FA) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("language_fa_button")
                            )
                            LanguageChoiceButton(
                                label = "English (LTR)",
                                selected = settings.language == AppLanguage.EN,
                                onClick = { onSelectLanguage(AppLanguage.EN) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("language_en_button")
                            )
                        }
                    }
                }

                // Sound & Haptics Switches
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = CardIvory,
                    border = BorderStroke(1.5.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.VolumeUp,
                                    contentDescription = null,
                                    tint = TangerineOrange
                                )
                                Column {
                                    Text(
                                        text = strings.soundTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = DeepPlumInk
                                    )
                                    Text(
                                        text = strings.soundSubtitle,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = WarmSlateInk
                                    )
                                }
                            }
                            Switch(
                                checked = settings.soundEnabled,
                                onCheckedChange = onToggleSound,
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = CardIvory,
                                    checkedTrackColor = SoftGreen
                                ),
                                modifier = Modifier.testTag("sound_switch")
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Vibration,
                                    contentDescription = null,
                                    tint = TurquoiseTeal
                                )
                                Column {
                                    Text(
                                        text = strings.hapticsTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = DeepPlumInk
                                    )
                                    Text(
                                        text = strings.hapticsSubtitle,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = WarmSlateInk
                                    )
                                }
                            }
                            Switch(
                                checked = settings.hapticsEnabled,
                                onCheckedChange = onToggleHaptics,
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = CardIvory,
                                    checkedTrackColor = SoftGreen
                                ),
                                modifier = Modifier.testTag("haptics_switch")
                            )
                        }
                    }
                }

                // About Developer Card (Mohammad Ghasemi)
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = SoftButter,
                    border = BorderStroke(1.5.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FoxMascotBadge(
                                size = 58.dp,
                                contentDescription = strings.appTitle
                            )
                            Column {
                                Text(
                                    text = strings.aboutGame,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DeepPlumInk,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Code,
                                        contentDescription = null,
                                        tint = TangerineOrange,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${strings.developerTitle}: ${strings.developerName}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DeepPlumInk
                                    )
                                }
                            }
                        }

                        Text(
                            text = strings.aboutDescription,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmSlateInk
                        )

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = LeafTint
                        ) {
                            Text(
                                text = strings.offlineBadge,
                                style = MaterialTheme.typography.labelLarge,
                                color = SoftGreen,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Reset Progress
                Surface(
                    onClick = { showResetConfirm = true },
                    shape = RoundedCornerShape(22.dp),
                    color = SoftCoralTint,
                    border = BorderStroke(1.5.dp, WarmCoral.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("reset_progress_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = null,
                            tint = WarmCoral
                        )
                        Column {
                            Text(
                                text = strings.resetProgressTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepPlumInk,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.resetProgressSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmSlateInk
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            containerColor = CardIvory,
            shape = RoundedCornerShape(26.dp),
            title = {
                Text(
                    text = strings.resetConfirmTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepPlumInk,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = strings.resetConfirmBody,
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmSlateInk
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showResetConfirm = false
                        onResetProgress()
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar(strings.progressResetToast)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WarmCoral,
                        contentColor = CardIvory
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("confirm_reset_button")
                ) {
                    Text(strings.confirm)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showResetConfirm = false },
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(strings.cancel, color = WarmSlateInk)
                }
            }
        )
    }
}

@Composable
private fun LanguageChoiceButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) TurquoiseTeal else TurquoiseMist,
            contentColor = if (selected) CardIvory else DeepPlumInk
        ),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 10.dp),
        modifier = modifier.minimumInteractiveComponentSize()
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}
