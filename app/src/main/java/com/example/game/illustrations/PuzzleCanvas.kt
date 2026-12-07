package com.example.game.illustrations

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.core.model.AppLanguage
import com.example.core.model.InteractionKind
import com.example.core.model.PuzzleLevel
import com.example.game.logic.LevelCatalog
import com.example.game.logic.PuzzleEvaluator
import com.example.ui.theme.CardIvory
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCoral
import kotlin.math.roundToInt

@Composable
fun PuzzleIllustrationCanvas(
    level: PuzzleLevel,
    language: AppLanguage,
    solved: Boolean,
    wrongShakeNonce: Int,
    lastWrongHotspotId: String?,
    onHotspotTapped: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val shakeOffset = remember { Animatable(0f) }

    LaunchedEffect(wrongShakeNonce) {
        if (wrongShakeNonce > 0) {
            for (target in listOf(-14f, 14f, -10f, 10f, -5f, 0f)) {
                shakeOffset.animateTo(target, animationSpec = tween(durationMillis = 42))
            }
        }
    }

    Surface(
        shape = RoundedCornerShape(28.dp),
        color = CardIvory,
        border = BorderStroke(2.dp, if (solved) SoftGreen else WarmBorder),
        shadowElevation = 6.dp,
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1.06f)
            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(26.dp))
                .pointerInput(level.id, solved) {
                    detectTapGestures { offset ->
                        if (solved || level.interactionKind != InteractionKind.SCENE_HOTSPOTS) return@detectTapGestures
                        val nx = (offset.x / size.width.toFloat()).coerceIn(0f, 1f)
                        val ny = (offset.y / size.height.toFloat()).coerceIn(0f, 1f)
                        PuzzleEvaluator.findHitHotspotId(level, nx, ny)?.let(onHotspotTapped)
                    }
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                when (level.id) {
                    1 -> drawBreakfastScene()
                    2 -> drawHiddenKeyRoomScene()
                    3 -> drawTeaMistakeScene()
                    4 -> drawWindowCountingScene()
                    5 -> drawTurquoiseTilesScene()
                    6 -> drawCandlesScene()
                    7 -> drawImpossibleShelfScene()
                    8 -> drawMissingRugScene(language)
                    9 -> drawFruitMathScene(language)
                    10 -> drawTreasureDoorsScene(language)
                    LevelCatalog.DAILY_LEVEL_ID -> drawWaterPipesScene(language)
                }

                // Visual highlight ring on solved hotspot or brief coral ring on wrong hotspot
                if (solved && level.interactionKind == InteractionKind.SCENE_HOTSPOTS) {
                    level.hotspots.firstOrNull { it.id == level.correctId }?.let { h ->
                        val cx = ((h.left + h.right) / 2f) * size.width
                        val cy = ((h.top + h.bottom) / 2f) * size.height
                        val rw = (h.right - h.left) * size.width * 0.56f
                        val rh = (h.bottom - h.top) * size.height * 0.56f
                        drawOval(
                            color = SoftGreen,
                            topLeft = Offset(cx - rw, cy - rh),
                            size = Size(rw * 2f, rh * 2f),
                            style = Stroke(width = 8f)
                        )
                    }
                } else if (lastWrongHotspotId != null && wrongShakeNonce > 0) {
                    level.hotspots.firstOrNull { it.id == lastWrongHotspotId }?.let { h ->
                        val cx = ((h.left + h.right) / 2f) * size.width
                        val cy = ((h.top + h.bottom) / 2f) * size.height
                        val rw = (h.right - h.left) * size.width * 0.5f
                        val rh = (h.bottom - h.top) * size.height * 0.5f
                        drawOval(
                            color = WarmCoral.copy(alpha = 0.6f),
                            topLeft = Offset(cx - rw, cy - rh),
                            size = Size(rw * 2f, rh * 2f),
                            style = Stroke(width = 6f)
                        )
                    }
                }
            }
        }
    }
}
