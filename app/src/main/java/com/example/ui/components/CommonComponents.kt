package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.localization.AppStrings
import com.example.core.localization.formatNumber
import com.example.core.model.AppLanguage
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.LeafTint
import com.example.ui.theme.SandCream
import com.example.ui.theme.SoftButter
import com.example.ui.theme.SoftCoralTint
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SoftMutedInk
import com.example.ui.theme.SunbeamYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmSlateInk

@Composable
fun WarmPuzzleBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(WarmCream, SandCream.copy(alpha = 0.55f), WarmCream)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = SoftButter.copy(alpha = 0.55f),
                radius = size.width * 0.36f,
                center = Offset(size.width * 0.92f, size.height * 0.08f)
            )
            drawCircle(
                color = TurquoiseMist.copy(alpha = 0.6f),
                radius = size.width * 0.28f,
                center = Offset(size.width * 0.06f, size.height * 0.30f)
            )
            drawCircle(
                color = SoftCoralTint.copy(alpha = 0.5f),
                radius = size.width * 0.32f,
                center = Offset(size.width * 0.95f, size.height * 0.86f)
            )
        }
        content()
    }
}

@Composable
fun FoxMascotBadge(
    size: Dp = 84.dp,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = SoftButter,
        border = BorderStroke(3.dp, CardIvory),
        shadowElevation = 6.dp,
        modifier = modifier.size(size)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_fox_mascot),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(23.dp))
        )
    }
}

@Composable
fun CoinPill(
    coins: Int,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = CardIvory,
        border = BorderStroke(1.5.dp, SunbeamYellow),
        shadowElevation = 2.dp,
        modifier = modifier.testTag("coin_pill")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.MonetizationOn,
                contentDescription = null,
                tint = TangerineOrange,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = formatNumber(coins, language),
                style = MaterialTheme.typography.titleMedium,
                color = DeepPlumInk,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun StarsPill(
    stars: Int,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = CardIvory,
        border = BorderStroke(1.5.dp, WarmBorder),
        shadowElevation = 2.dp,
        modifier = modifier.testTag("stars_pill")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null,
                tint = SunbeamYellow,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = formatNumber(stars, language),
                style = MaterialTheme.typography.titleMedium,
                color = DeepPlumInk,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun LanguageChip(
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = CardIvory,
        border = BorderStroke(1.5.dp, TurquoiseTeal.copy(alpha = 0.55f)),
        shadowElevation = 2.dp,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("language_toggle_chip")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Translate,
                contentDescription = null,
                tint = TurquoiseTeal,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (language == AppLanguage.FA) "فارسی" else "English",
                style = MaterialTheme.typography.labelLarge,
                color = DeepPlumInk
            )
        }
    }
}

@Composable
fun StarRow(
    earnedStars: Int,
    totalStars: Int = 3,
    starSize: Dp = 22.dp,
    animatePop: Boolean = false,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        for (i in 1..totalStars) {
            val active = i <= earnedStars
            val scale by animateFloatAsState(
                targetValue = if (active && animatePop) 1.15f else 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                ),
                label = "starScale_$i"
            )
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null,
                tint = if (active) SunbeamYellow else WarmBorder,
                modifier = Modifier
                    .size(starSize)
                    .scale(scale)
            )
        }
    }
}

@Composable
fun AboutGameDialog(
    strings: AppStrings,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardIvory,
        shape = RoundedCornerShape(28.dp),
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                FoxMascotBadge(
                    size = 76.dp,
                    contentDescription = strings.appTitle
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = strings.appTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepPlumInk,
                    textAlign = TextAlign.Center
                )
            }
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.aboutDescription,
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmSlateInk,
                    textAlign = TextAlign.Center
                )

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SoftButter,
                    border = BorderStroke(1.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(TangerineOrange.copy(alpha = 0.16f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Code,
                                contentDescription = null,
                                tint = TangerineOrange
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = strings.developerTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = WarmSlateInk
                            )
                            Text(
                                text = strings.developerName,
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepPlumInk,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = LeafTint,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WifiOff,
                            contentDescription = null,
                            tint = SoftGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.offlineBadge,
                            style = MaterialTheme.typography.labelLarge,
                            color = DeepPlumInk
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TangerineOrange,
                    contentColor = CardIvory
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("about_close_button")
            ) {
                Text(strings.close)
            }
        }
    )
}
