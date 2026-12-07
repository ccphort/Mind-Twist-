package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core.localization.AppStrings
import com.example.ui.components.FoxMascotBadge
import com.example.ui.components.WarmPuzzleBackground
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.SandCream
import com.example.ui.theme.SoftButter
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmSlateInk
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    strings: AppStrings,
    onFinished: () -> Unit
) {
    var started by remember { mutableStateOf(false) }
    var navigated by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (started) 1f else 0.72f,
        animationSpec = spring(dampingRatio = 0.65f, stiffness = 220f),
        label = "splashScale"
    )
    val alpha by animateFloatAsState(
        targetValue = if (started) 1f else 0f,
        animationSpec = tween(durationMillis = 550),
        label = "splashAlpha"
    )

    val floatAnim by rememberInfiniteTransition(label = "foxFloat").animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "foxFloatOffset"
    )

    LaunchedEffect(Unit) {
        started = true
        delay(1500)
        if (!navigated) {
            navigated = true
            onFinished()
        }
    }

    WarmPuzzleBackground(
        modifier = Modifier
            .testTag("splash_root")
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                if (!navigated) {
                    navigated = true
                    onFinished()
                }
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(24.dp)
                .widthIn(max = 520.dp)
                .align(Alignment.Center)
                .alpha(alpha)
                .scale(scale)
        ) {
            FoxMascotBadge(
                size = 156.dp,
                contentDescription = strings.appTitle,
                modifier = Modifier.offset(y = floatAnim.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.appTitle,
                style = MaterialTheme.typography.displayLarge,
                color = DeepPlumInk,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = strings.splashTagline,
                style = MaterialTheme.typography.titleMedium,
                color = WarmSlateInk,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            LinearProgressIndicator(
                color = TangerineOrange,
                trackColor = SandCream,
                modifier = Modifier
                    .fillMaxWidth(0.56f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(50))
            )

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                shape = RoundedCornerShape(50),
                color = SoftButter,
                border = BorderStroke(1.dp, TurquoiseTeal.copy(alpha = 0.25f))
            ) {
                Text(
                    text = strings.tapToStart,
                    style = MaterialTheme.typography.labelLarge,
                    color = DeepPlumInk,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                )
            }
        }
    }
}
