package com.example.game.illustrations

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.ui.theme.CardIvory
import com.example.ui.theme.DeepPlumInk
import com.example.ui.theme.GoldShadow
import com.example.ui.theme.LeafTint
import com.example.ui.theme.LightWood
import com.example.ui.theme.SandCream
import com.example.ui.theme.SkyTint
import com.example.ui.theme.SoftButter
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SunbeamYellow
import com.example.ui.theme.TangerineOrange
import com.example.ui.theme.Terracotta
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCoral
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WoodBrown
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawBreakfastScene() {
    val w = size.width
    val h = size.height

    // Warm room wall & sunny window glow
    drawRect(color = WarmCream)
    drawRoundRect(
        color = SoftButter.copy(alpha = 0.7f),
        topLeft = Offset(w * 0.06f, h * 0.04f),
        size = Size(w * 0.88f, h * 0.24f),
        cornerRadius = CornerRadius(24f, 24f)
    )

    // Wooden dining table & turquoise-striped runner
    drawRoundRect(
        color = LightWood,
        topLeft = Offset(0f, h * 0.26f),
        size = Size(w, h * 0.74f),
        cornerRadius = CornerRadius(28f, 28f)
    )
    drawRoundRect(
        color = TurquoiseMist,
        topLeft = Offset(w * 0.06f, h * 0.30f),
        size = Size(w * 0.88f, h * 0.64f),
        cornerRadius = CornerRadius(24f, 24f)
    )

    // 1. Top-Left: Flatbread (Sangak) on warm plate
    val plate1Center = Offset(w * 0.28f, h * 0.49f)
    drawCircle(color = WoodBrown.copy(alpha = 0.14f), radius = w * 0.165f, center = plate1Center.copy(y = plate1Center.y + 8f))
    drawCircle(color = CardIvory, radius = w * 0.16f, center = plate1Center)
    drawCircle(color = WarmCoral.copy(alpha = 0.45f), radius = w * 0.135f, center = plate1Center, style = Stroke(4f))

    val breadPath = Path().apply {
        moveTo(w * 0.16f, h * 0.50f)
        quadraticTo(w * 0.22f, h * 0.38f, w * 0.39f, h * 0.43f)
        quadraticTo(w * 0.43f, h * 0.53f, w * 0.32f, h * 0.57f)
        quadraticTo(w * 0.19f, h * 0.58f, w * 0.16f, h * 0.50f)
        close()
    }
    drawPath(breadPath, color = Color(0xFFE7AD52))
    drawPath(breadPath, color = WoodBrown, style = Stroke(3.5f))
    // Baked dimples & sesame seeds
    listOf(
        Offset(w * 0.23f, h * 0.47f),
        Offset(w * 0.29f, h * 0.45f),
        Offset(w * 0.34f, h * 0.49f),
        Offset(w * 0.27f, h * 0.52f),
        Offset(w * 0.21f, h * 0.51f)
    ).forEach { dot ->
        drawCircle(color = WoodBrown.copy(alpha = 0.65f), radius = 4.5f, center = dot)
        drawCircle(color = CardIvory, radius = 2.2f, center = dot.copy(x = dot.x + 8f, y = dot.y - 4f))
    }

    // 2. Top-Right: Persian Kamar-Barik Tea Glass on Saucer
    val saucerCenter = Offset(w * 0.71f, h * 0.49f)
    drawOval(
        color = WoodBrown.copy(alpha = 0.15f),
        topLeft = Offset(saucerCenter.x - w * 0.14f, saucerCenter.y + h * 0.01f),
        size = Size(w * 0.28f, h * 0.09f)
    )
    drawOval(
        color = CardIvory,
        topLeft = Offset(saucerCenter.x - w * 0.14f, saucerCenter.y),
        size = Size(w * 0.28f, h * 0.08f)
    )
    drawOval(
        color = TurquoiseTeal,
        topLeft = Offset(saucerCenter.x - w * 0.11f, saucerCenter.y + h * 0.012f),
        size = Size(w * 0.22f, h * 0.055f),
        style = Stroke(3.5f)
    )
    val glassPath = Path().apply {
        moveTo(w * 0.65f, h * 0.34f)
        quadraticTo(w * 0.68f, h * 0.43f, w * 0.66f, h * 0.50f)
        lineTo(w * 0.76f, h * 0.50f)
        quadraticTo(w * 0.74f, h * 0.43f, w * 0.77f, h * 0.34f)
        close()
    }
    drawPath(glassPath, color = Color(0xFFD65A28))
    drawPath(glassPath, color = DeepPlumInk.copy(alpha = 0.7f), style = Stroke(3.5f, join = StrokeJoin.Round))
    // Tea highlight & steam
    drawLine(
        color = CardIvory.copy(alpha = 0.75f),
        start = Offset(w * 0.68f, h * 0.36f),
        end = Offset(w * 0.68f, h * 0.47f),
        strokeWidth = 4f,
        cap = StrokeCap.Round
    )
    val steam = Path().apply {
        moveTo(w * 0.71f, h * 0.31f)
        cubicTo(w * 0.68f, h * 0.28f, w * 0.74f, h * 0.25f, w * 0.70f, h * 0.22f)
    }
    drawPath(steam, color = TurquoiseTeal.copy(alpha = 0.55f), style = Stroke(4f, cap = StrokeCap.Round))

    // 3. Bottom-Left: Honey Jar
    drawRoundRect(
        color = WoodBrown.copy(alpha = 0.15f),
        topLeft = Offset(w * 0.18f, h * 0.71f),
        size = Size(w * 0.20f, h * 0.18f),
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = SunbeamYellow,
        topLeft = Offset(w * 0.18f, h * 0.69f),
        size = Size(w * 0.20f, h * 0.18f),
        cornerRadius = CornerRadius(22f, 22f)
    )
    drawRoundRect(
        color = WoodBrown,
        topLeft = Offset(w * 0.18f, h * 0.69f),
        size = Size(w * 0.20f, h * 0.18f),
        cornerRadius = CornerRadius(22f, 22f),
        style = Stroke(3.5f)
    )
    drawRoundRect(
        color = TangerineOrange,
        topLeft = Offset(w * 0.20f, h * 0.65f),
        size = Size(w * 0.16f, h * 0.05f),
        cornerRadius = CornerRadius(10f, 10f)
    )
    drawRoundRect(
        color = CardIvory,
        topLeft = Offset(w * 0.22f, h * 0.74f),
        size = Size(w * 0.12f, h * 0.08f),
        cornerRadius = CornerRadius(8f, 8f)
    )
    drawCircle(color = TangerineOrange, radius = w * 0.022f, center = Offset(w * 0.28f, h * 0.78f))

    // 4. Bottom-Right: Wooden Hammer (The Odd One Out!)
    rotate(degrees = -22f, pivot = Offset(w * 0.72f, h * 0.74f)) {
        // Handle
        drawRoundRect(
            color = WoodBrown,
            topLeft = Offset(w * 0.69f, h * 0.66f),
            size = Size(w * 0.06f, h * 0.23f),
            cornerRadius = CornerRadius(14f, 14f)
        )
        drawRoundRect(
            color = DeepPlumInk,
            topLeft = Offset(w * 0.69f, h * 0.66f),
            size = Size(w * 0.06f, h * 0.23f),
            cornerRadius = CornerRadius(14f, 14f),
            style = Stroke(3.5f)
        )
        // Metal hammer head
        drawRoundRect(
            color = Color(0xFF7B859E),
            topLeft = Offset(w * 0.60f, h * 0.61f),
            size = Size(w * 0.24f, h * 0.08f),
            cornerRadius = CornerRadius(12f, 12f)
        )
        drawRoundRect(
            color = DeepPlumInk,
            topLeft = Offset(w * 0.60f, h * 0.61f),
            size = Size(w * 0.24f, h * 0.08f),
            cornerRadius = CornerRadius(12f, 12f),
            style = Stroke(3.5f)
        )
    }
}

fun DrawScope.drawHiddenKeyRoomScene() {
    val w = size.width
    val h = size.height

    // Warm living room wall & floor
    drawRect(color = WarmCream)
    drawRect(color = SandCream, topLeft = Offset(0f, h * 0.62f), size = Size(w, h * 0.38f))
    drawLine(color = WarmBorder, start = Offset(0f, h * 0.62f), end = Offset(w, h * 0.62f), strokeWidth = 4f)

    // Patterned rug on the floor
    drawRoundRect(
        color = WarmCoral.copy(alpha = 0.85f),
        topLeft = Offset(w * 0.14f, h * 0.72f),
        size = Size(w * 0.72f, h * 0.20f),
        cornerRadius = CornerRadius(18f, 18f)
    )
    drawRoundRect(
        color = TurquoiseTeal,
        topLeft = Offset(w * 0.18f, h * 0.75f),
        size = Size(w * 0.64f, h * 0.14f),
        cornerRadius = CornerRadius(12f, 12f),
        style = Stroke(4f)
    )

    // Wall Clock (top-left)
    val clockCenter = Offset(w * 0.24f, h * 0.22f)
    drawCircle(color = WoodBrown, radius = w * 0.10f, center = clockCenter)
    drawCircle(color = CardIvory, radius = w * 0.08f, center = clockCenter)
    drawLine(color = DeepPlumInk, start = clockCenter, end = clockCenter.copy(y = clockCenter.y - w * 0.048f), strokeWidth = 4.5f, cap = StrokeCap.Round)
    drawLine(color = TangerineOrange, start = clockCenter, end = clockCenter.copy(x = clockCenter.x + w * 0.038f), strokeWidth = 4f, cap = StrokeCap.Round)

    // Floor Lamp (middle)
    drawLine(color = WoodBrown, start = Offset(w * 0.58f, h * 0.34f), end = Offset(w * 0.58f, h * 0.64f), strokeWidth = 8f, cap = StrokeCap.Round)
    drawRoundRect(color = WoodBrown, topLeft = Offset(w * 0.52f, h * 0.63f), size = Size(w * 0.12f, h * 0.03f), cornerRadius = CornerRadius(8f, 8f))
    val shade = Path().apply {
        moveTo(w * 0.50f, h * 0.34f)
        lineTo(w * 0.66f, h * 0.34f)
        lineTo(w * 0.63f, h * 0.20f)
        lineTo(w * 0.53f, h * 0.20f)
        close()
    }
    drawPath(shade, color = SunbeamYellow)
    drawPath(shade, color = WoodBrown, style = Stroke(3.5f, join = StrokeJoin.Round))

    // Cozy Armchair (left)
    drawRoundRect(
        color = TurquoiseTeal,
        topLeft = Offset(w * 0.12f, h * 0.44f),
        size = Size(w * 0.38f, h * 0.24f),
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = Color(0xFF148E86),
        topLeft = Offset(w * 0.10f, h * 0.54f),
        size = Size(w * 0.42f, h * 0.16f),
        cornerRadius = CornerRadius(20f, 20f)
    )
    drawRoundRect(
        color = SunbeamYellow,
        topLeft = Offset(w * 0.20f, h * 0.51f),
        size = Size(w * 0.18f, h * 0.09f),
        cornerRadius = CornerRadius(14f, 14f)
    )
    // Sofa legs
    drawRoundRect(color = WoodBrown, topLeft = Offset(w * 0.15f, h * 0.69f), size = Size(w * 0.03f, h * 0.05f), cornerRadius = CornerRadius(4f, 4f))
    drawRoundRect(color = WoodBrown, topLeft = Offset(w * 0.44f, h * 0.69f), size = Size(w * 0.03f, h * 0.05f), cornerRadius = CornerRadius(4f, 4f))

    // Hidden Golden Key (partially tucked behind right side of pot!)
    rotate(degrees = 18f, pivot = Offset(w * 0.84f, h * 0.74f)) {
        drawCircle(
            color = SunbeamYellow,
            radius = w * 0.036f,
            center = Offset(w * 0.87f, h * 0.74f),
            style = Stroke(width = 7f)
        )
        drawCircle(
            color = GoldShadow,
            radius = w * 0.036f,
            center = Offset(w * 0.87f, h * 0.74f),
            style = Stroke(width = 2.5f)
        )
        drawLine(
            color = SunbeamYellow,
            start = Offset(w * 0.835f, h * 0.74f),
            end = Offset(w * 0.75f, h * 0.74f),
            strokeWidth = 7f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = SunbeamYellow,
            start = Offset(w * 0.77f, h * 0.74f),
            end = Offset(w * 0.77f, h * 0.77f),
            strokeWidth = 5f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = SunbeamYellow,
            start = Offset(w * 0.79f, h * 0.74f),
            end = Offset(w * 0.79f, h * 0.768f),
            strokeWidth = 5f,
            cap = StrokeCap.Round
        )
    }

    // Terracotta Plant Pot & Leaves (slightly overlapping left end of key)
    val potPath = Path().apply {
        moveTo(w * 0.70f, h * 0.53f)
        lineTo(w * 0.86f, h * 0.53f)
        lineTo(w * 0.83f, h * 0.71f)
        lineTo(w * 0.73f, h * 0.71f)
        close()
    }
    drawPath(potPath, color = Terracotta)
    drawPath(potPath, color = DeepPlumInk.copy(alpha = 0.6f), style = Stroke(3f, join = StrokeJoin.Round))
    drawRoundRect(
        color = Terracotta,
        topLeft = Offset(w * 0.685f, h * 0.50f),
        size = Size(w * 0.19f, h * 0.045f),
        cornerRadius = CornerRadius(10f, 10f)
    )
    // Lush green plant leaves
    listOf(-28f to -0.05f, 0f to 0f, 28f to 0.05f).forEach { (angle, dx) ->
        rotate(degrees = angle, pivot = Offset(w * (0.78f + dx), h * 0.49f)) {
            drawOval(
                color = SoftGreen,
                topLeft = Offset(w * (0.745f + dx), h * 0.30f),
                size = Size(w * 0.07f, h * 0.21f)
            )
        }
    }
}

fun DrawScope.drawTeaMistakeScene() {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)
    drawRoundRect(
        color = SandCream,
        topLeft = Offset(0f, h * 0.74f),
        size = Size(w, h * 0.26f),
        cornerRadius = CornerRadius(20f, 20f)
    )

    // Tilted Teapot (top-left)
    rotate(degrees = 26f, pivot = Offset(w * 0.35f, h * 0.28f)) {
        // Handle
        drawCircle(
            color = TurquoiseTeal,
            radius = w * 0.075f,
            center = Offset(w * 0.24f, h * 0.28f),
            style = Stroke(10f)
        )
        // Body
        drawOval(
            color = TurquoiseTeal,
            topLeft = Offset(w * 0.25f, h * 0.18f),
            size = Size(w * 0.22f, h * 0.18f)
        )
        // Lid knob
        drawCircle(color = SunbeamYellow, radius = w * 0.025f, center = Offset(w * 0.36f, h * 0.165f))
        // Spout
        val spout = Path().apply {
            moveTo(w * 0.45f, h * 0.25f)
            lineTo(w * 0.55f, h * 0.21f)
            lineTo(w * 0.55f, h * 0.25f)
            lineTo(w * 0.45f, h * 0.30f)
            close()
        }
        drawPath(spout, color = TurquoiseTeal)
    }

    // Pouring tea stream straight onto the middle upside-down cup!
    drawLine(
        color = TangerineOrange,
        start = Offset(w * 0.525f, h * 0.32f),
        end = Offset(w * 0.525f, h * 0.62f),
        strokeWidth = 9f,
        cap = StrokeCap.Round
    )
    // Splash droplets bouncing off the inverted base
    drawCircle(color = TangerineOrange, radius = 5f, center = Offset(w * 0.47f, h * 0.59f))
    drawCircle(color = TangerineOrange, radius = 5f, center = Offset(w * 0.58f, h * 0.59f))

    // Left upright teacup (normal)
    drawNormalTeacup(centerX = w * 0.21f, baseY = h * 0.77f, w = w, h = h, filled = true)

    // Middle UPSIDE-DOWN teacup (the mistake!)
    val midX = w * 0.525f
    drawOval(
        color = CardIvory,
        topLeft = Offset(midX - w * 0.10f, h * 0.75f),
        size = Size(w * 0.20f, h * 0.05f)
    )
    drawOval(
        color = DeepPlumInk.copy(alpha = 0.4f),
        topLeft = Offset(midX - w * 0.10f, h * 0.75f),
        size = Size(w * 0.20f, h * 0.05f),
        style = Stroke(2.5f)
    )
    val invertedCup = Path().apply {
        moveTo(midX - w * 0.06f, h * 0.62f)
        lineTo(midX + w * 0.06f, h * 0.62f)
        lineTo(midX + w * 0.085f, h * 0.76f)
        lineTo(midX - w * 0.085f, h * 0.76f)
        close()
    }
    drawPath(invertedCup, color = WarmCoral)
    drawPath(invertedCup, color = DeepPlumInk.copy(alpha = 0.65f), style = Stroke(3.5f, join = StrokeJoin.Round))
    drawCircle(
        color = WarmCoral,
        radius = w * 0.032f,
        center = Offset(midX + w * 0.082f, h * 0.69f),
        style = Stroke(6.5f)
    )

    // Right upright teacup (normal)
    drawNormalTeacup(centerX = w * 0.82f, baseY = h * 0.77f, w = w, h = h, filled = true)
}

private fun DrawScope.drawNormalTeacup(
    centerX: Float,
    baseY: Float,
    w: Float,
    h: Float,
    filled: Boolean
) {
    drawOval(
        color = CardIvory,
        topLeft = Offset(centerX - w * 0.095f, baseY - h * 0.015f),
        size = Size(w * 0.19f, h * 0.048f)
    )
    drawOval(
        color = DeepPlumInk.copy(alpha = 0.4f),
        topLeft = Offset(centerX - w * 0.095f, baseY - h * 0.015f),
        size = Size(w * 0.19f, h * 0.048f),
        style = Stroke(2.5f)
    )
    val cup = Path().apply {
        moveTo(centerX - w * 0.075f, baseY - h * 0.13f)
        lineTo(centerX + w * 0.075f, baseY - h * 0.13f)
        lineTo(centerX + w * 0.055f, baseY)
        lineTo(centerX - w * 0.055f, baseY)
        close()
    }
    drawPath(cup, color = CardIvory)
    if (filled) {
        drawOval(
            color = TangerineOrange,
            topLeft = Offset(centerX - w * 0.065f, baseY - h * 0.138f),
            size = Size(w * 0.13f, h * 0.025f)
        )
    }
    drawPath(cup, color = DeepPlumInk.copy(alpha = 0.65f), style = Stroke(3.5f, join = StrokeJoin.Round))
    drawCircle(
        color = CardIvory,
        radius = w * 0.028f,
        center = Offset(centerX + w * 0.07f, baseY - h * 0.07f),
        style = Stroke(6f)
    )
}

fun DrawScope.drawWindowCountingScene() {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)

    val frameSize = minOf(w, h) * 0.68f
    val left = (w - frameSize) / 2f
    val top = (h - frameSize) / 2f - h * 0.03f

    // Outer wooden shadow & frame
    drawRoundRect(
        color = WoodBrown.copy(alpha = 0.18f),
        topLeft = Offset(left + 10f, top + 12f),
        size = Size(frameSize, frameSize),
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = LightWood,
        topLeft = Offset(left, top),
        size = Size(frameSize, frameSize),
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = WoodBrown,
        topLeft = Offset(left, top),
        size = Size(frameSize, frameSize),
        cornerRadius = CornerRadius(24f, 24f),
        style = Stroke(8f)
    )

    // 4 inner sky-tinted square panes
    val pad = frameSize * 0.09f
    val gap = frameSize * 0.07f
    val pane = (frameSize - pad * 2f - gap) / 2f

    for (row in 0..1) {
        for (col in 0..1) {
            val px = left + pad + col * (pane + gap)
            val py = top + pad + row * (pane + gap)
            drawRoundRect(
                color = SkyTint,
                topLeft = Offset(px, py),
                size = Size(pane, pane),
                cornerRadius = CornerRadius(12f, 12f)
            )
            drawRoundRect(
                color = TurquoiseTeal,
                topLeft = Offset(px, py),
                size = Size(pane, pane),
                cornerRadius = CornerRadius(12f, 12f),
                style = Stroke(5f)
            )
            // Glass shimmer
            drawLine(
                color = CardIvory.copy(alpha = 0.85f),
                start = Offset(px + pane * 0.2f, py + pane * 0.35f),
                end = Offset(px + pane * 0.42f, py + pane * 0.16f),
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )
        }
    }

    // Window sill
    drawRoundRect(
        color = WoodBrown,
        topLeft = Offset(left - 18f, top + frameSize - 6f),
        size = Size(frameSize + 36f, 22f),
        cornerRadius = CornerRadius(12f, 12f)
    )
}

fun DrawScope.drawTurquoiseTilesScene() {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)

    val tileCenters = listOf(
        Offset(w * 0.28f, h * 0.28f) to false,
        Offset(w * 0.72f, h * 0.28f) to false,
        Offset(w * 0.28f, h * 0.72f) to true, // Different center!
        Offset(w * 0.72f, h * 0.72f) to false
    )

    val tileSize = minOf(w, h) * 0.36f
    tileCenters.forEach { (center, isDifferent) ->
        drawPersianTile(
            center = center,
            tileSize = tileSize,
            circleCenter = isDifferent
        )
    }
}

private fun DrawScope.drawPersianTile(
    center: Offset,
    tileSize: Float,
    circleCenter: Boolean
) {
    val half = tileSize / 2f
    drawRoundRect(
        color = WoodBrown.copy(alpha = 0.14f),
        topLeft = Offset(center.x - half + 5f, center.y - half + 8f),
        size = Size(tileSize, tileSize),
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = TurquoiseMist,
        topLeft = Offset(center.x - half, center.y - half),
        size = Size(tileSize, tileSize),
        cornerRadius = CornerRadius(24f, 24f)
    )
    drawRoundRect(
        color = TurquoiseTeal,
        topLeft = Offset(center.x - half, center.y - half),
        size = Size(tileSize, tileSize),
        cornerRadius = CornerRadius(24f, 24f),
        style = Stroke(6f)
    )

    // 4 symmetrical coral petals
    val petalDist = tileSize * 0.25f
    val petalR = tileSize * 0.11f
    for (k in 0..3) {
        val rad = k * PI / 2.0
        val px = center.x + (cos(rad) * petalDist).toFloat()
        val py = center.y + (sin(rad) * petalDist).toFloat()
        drawCircle(color = WarmCoral, radius = petalR, center = Offset(px, py))
        drawCircle(color = CardIvory.copy(alpha = 0.6f), radius = petalR * 0.45f, center = Offset(px, py))
    }

    // Center motif: golden diamond vs golden circle
    if (circleCenter) {
        drawCircle(color = SunbeamYellow, radius = tileSize * 0.16f, center = center)
        drawCircle(color = TangerineOrange, radius = tileSize * 0.16f, center = center, style = Stroke(4f))
    } else {
        val r = tileSize * 0.18f
        val diamond = Path().apply {
            moveTo(center.x, center.y - r)
            lineTo(center.x + r, center.y)
            lineTo(center.x, center.y + r)
            lineTo(center.x - r, center.y)
            close()
        }
        drawPath(diamond, color = SunbeamYellow)
        drawPath(diamond, color = TangerineOrange, style = Stroke(4f, join = StrokeJoin.Round))
    }
}
