package com.example.game.illustrations

import android.graphics.Paint
import android.graphics.Typeface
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
import androidx.compose.ui.graphics.nativeCanvas
import com.example.core.localization.formatNumber
import com.example.core.model.AppLanguage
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
import com.example.ui.theme.TurquoiseMist
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.WarmCoral
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WoodBrown
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawCandlesScene() {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)

    // Warm golden serving tray
    drawRoundRect(
        color = GoldShadow.copy(alpha = 0.25f),
        topLeft = Offset(w * 0.09f, h * 0.72f),
        size = Size(w * 0.82f, h * 0.14f),
        cornerRadius = CornerRadius(32f, 32f)
    )
    drawRoundRect(
        color = SunbeamYellow,
        topLeft = Offset(w * 0.08f, h * 0.70f),
        size = Size(w * 0.84f, h * 0.12f),
        cornerRadius = CornerRadius(30f, 30f)
    )
    drawRoundRect(
        color = WoodBrown,
        topLeft = Offset(w * 0.08f, h * 0.70f),
        size = Size(w * 0.84f, h * 0.12f),
        cornerRadius = CornerRadius(30f, 30f),
        style = Stroke(4f)
    )

    val specs = listOf(
        Triple(0.19f, 0.34f, true to TurquoiseTeal),
        Triple(0.34f, 0.38f, false to WarmCoral),
        Triple(0.50f, 0.30f, true to TangerineOrange),
        Triple(0.66f, 0.36f, false to SoftGreen),
        Triple(0.81f, 0.32f, true to WarmCoral)
    )

    specs.forEach { (cxRatio, heightRatio, statePair) ->
        val (lit, bodyColor) = statePair
        val cx = w * cxRatio
        val candleW = w * 0.095f
        val candleH = h * heightRatio
        val topY = h * 0.71f - candleH

        drawRoundRect(
            color = bodyColor,
            topLeft = Offset(cx - candleW / 2f, topY),
            size = Size(candleW, candleH),
            cornerRadius = CornerRadius(14f, 14f)
        )
        drawRoundRect(
            color = DeepPlumInk.copy(alpha = 0.55f),
            topLeft = Offset(cx - candleW / 2f, topY),
            size = Size(candleW, candleH),
            cornerRadius = CornerRadius(14f, 14f),
            style = Stroke(3.5f)
        )
        // Wick
        drawLine(
            color = DeepPlumInk,
            start = Offset(cx, topY),
            end = Offset(cx, topY - h * 0.035f),
            strokeWidth = 4f,
            cap = StrokeCap.Round
        )

        if (lit) {
            drawOval(
                color = SunbeamYellow.copy(alpha = 0.35f),
                topLeft = Offset(cx - w * 0.055f, topY - h * 0.15f),
                size = Size(w * 0.11f, h * 0.14f)
            )
            val flame = Path().apply {
                moveTo(cx, topY - h * 0.12f)
                quadraticTo(cx + w * 0.036f, topY - h * 0.055f, cx, topY - h * 0.035f)
                quadraticTo(cx - w * 0.036f, topY - h * 0.055f, cx, topY - h * 0.12f)
                close()
            }
            drawPath(flame, color = TangerineOrange)
            drawCircle(color = SunbeamYellow, radius = w * 0.015f, center = Offset(cx, topY - h * 0.062f))
        } else {
            val smoke = Path().apply {
                moveTo(cx, topY - h * 0.045f)
                cubicTo(cx - 16f, topY - h * 0.085f, cx + 16f, topY - h * 0.12f, cx - 4f, topY - h * 0.16f)
            }
            drawPath(smoke, color = Color(0xFF9E9BB0), style = Stroke(4f, cap = StrokeCap.Round))
        }
    }
}

fun DrawScope.drawImpossibleShelfScene() {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)

    // Two cozy wooden shelves
    drawRoundRect(color = LightWood, topLeft = Offset(w * 0.06f, h * 0.44f), size = Size(w * 0.88f, 16f), cornerRadius = CornerRadius(8f, 8f))
    drawRoundRect(color = LightWood, topLeft = Offset(w * 0.06f, h * 0.88f), size = Size(w * 0.88f, 16f), cornerRadius = CornerRadius(8f, 8f))

    // 1. Top-Left: Mug
    val mugLeft = w * 0.18f
    val mugTop = h * 0.21f
    drawCircle(color = TurquoiseTeal, radius = w * 0.042f, center = Offset(mugLeft + w * 0.16f, mugTop + h * 0.11f), style = Stroke(9f))
    drawRoundRect(color = TurquoiseTeal, topLeft = Offset(mugLeft, mugTop), size = Size(w * 0.16f, h * 0.23f), cornerRadius = CornerRadius(20f, 20f))
    drawRoundRect(color = DeepPlumInk.copy(alpha = 0.55f), topLeft = Offset(mugLeft, mugTop), size = Size(w * 0.16f, h * 0.23f), cornerRadius = CornerRadius(20f, 20f), style = Stroke(3.5f))

    // 2. Top-Right: Pencil
    rotate(degrees = -28f, pivot = Offset(w * 0.72f, h * 0.27f)) {
        drawRoundRect(color = SunbeamYellow, topLeft = Offset(w * 0.58f, h * 0.24f), size = Size(w * 0.24f, h * 0.06f), cornerRadius = CornerRadius(8f, 8f))
        drawRoundRect(color = WarmCoral, topLeft = Offset(w * 0.56f, h * 0.24f), size = Size(w * 0.04f, h * 0.06f), cornerRadius = CornerRadius(8f, 8f))
        val tip = Path().apply {
            moveTo(w * 0.82f, h * 0.24f)
            lineTo(w * 0.88f, h * 0.27f)
            lineTo(w * 0.82f, h * 0.30f)
            close()
        }
        drawPath(tip, color = SandCream)
    }

    // 3. Bottom-Left: Impossible Penrose Triangle!
    val cx = w * 0.28f
    val cy = h * 0.71f
    val r = minOf(w, h) * 0.17f
    val pTop = Offset(cx, cy - r)
    val pRight = Offset(cx + r * 0.92f, cy + r * 0.75f)
    val pLeft = Offset(cx - r * 0.92f, cy + r * 0.75f)
    val t = r * 0.28f

    // Beam A (Turquoise)
    val beamA = Path().apply {
        moveTo(pLeft.x, pLeft.y)
        lineTo(pTop.x, pTop.y)
        lineTo(pTop.x + t * 0.6f, pTop.y + t * 0.8f)
        lineTo(pLeft.x + t * 1.1f, pLeft.y - t * 0.2f)
        lineTo(pRight.x - t * 0.4f, pRight.y - t * 0.2f)
        lineTo(pRight.x - t * 0.85f, pRight.y + t * 0.2f)
        close()
    }
    drawPath(beamA, color = TurquoiseTeal)
    drawPath(beamA, color = DeepPlumInk, style = Stroke(3f, join = StrokeJoin.Round))

    // Beam B (Tangerine Orange)
    val beamB = Path().apply {
        moveTo(pTop.x, pTop.y)
        lineTo(pRight.x, pRight.y)
        lineTo(pRight.x - t * 0.85f, pRight.y + t * 0.2f)
        lineTo(pTop.x - t * 0.1f, pTop.y + t * 1.0f)
        lineTo(pLeft.x + t * 1.1f, pLeft.y - t * 0.2f)
        lineTo(pLeft.x + t * 0.45f, pLeft.y - t * 0.55f)
        close()
    }
    drawPath(beamB, color = TangerineOrange)
    drawPath(beamB, color = DeepPlumInk, style = Stroke(3f, join = StrokeJoin.Round))

    // Beam C (Sunbeam Yellow)
    val beamC = Path().apply {
        moveTo(pRight.x, pRight.y)
        lineTo(pLeft.x, pLeft.y)
        lineTo(pLeft.x + t * 0.55f, pLeft.y - t * 0.65f)
        lineTo(pRight.x - t * 1.15f, pRight.y - t * 0.55f)
        lineTo(pTop.x + t * 0.35f, pTop.y + t * 0.65f)
        lineTo(pTop.x + t * 0.78f, pTop.y + t * 0.45f)
        close()
    }
    drawPath(beamC, color = SunbeamYellow)
    drawPath(beamC, color = DeepPlumInk, style = Stroke(3f, join = StrokeJoin.Round))

    // 4. Bottom-Right: Folded Paper Airplane
    val planeOuter = Path().apply {
        moveTo(w * 0.58f, h * 0.74f)
        lineTo(w * 0.88f, h * 0.60f)
        lineTo(w * 0.78f, h * 0.84f)
        close()
    }
    drawPath(planeOuter, color = CardIvory)
    drawPath(planeOuter, color = DeepPlumInk.copy(alpha = 0.65f), style = Stroke(3.5f, join = StrokeJoin.Round))
    val planeFold = Path().apply {
        moveTo(w * 0.68f, h * 0.78f)
        lineTo(w * 0.88f, h * 0.60f)
        lineTo(w * 0.72f, h * 0.82f)
        close()
    }
    drawPath(planeFold, color = WarmCoral)
}

fun DrawScope.drawMissingRugScene(language: AppLanguage) {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)

    val rugW = minOf(w, h) * 0.76f
    val rugX = (w - rugW) / 2f
    val rugY = (h - rugW) / 2f

    // Full rug background
    drawRoundRect(
        color = WarmCoral,
        topLeft = Offset(rugX, rugY),
        size = Size(rugW, rugW),
        cornerRadius = CornerRadius(24f, 24f)
    )
    // Turquoise border frame
    val inset = rugW * 0.14f
    drawRoundRect(
        color = TurquoiseTeal,
        topLeft = Offset(rugX + inset, rugY + inset),
        size = Size(rugW - inset * 2f, rugW - inset * 2f),
        cornerRadius = CornerRadius(14f, 14f),
        style = Stroke(12f)
    )
    // Center medallion
    drawCircle(color = SunbeamYellow, radius = rugW * 0.17f, center = Offset(w / 2f, h / 2f))
    drawCircle(color = CardIvory, radius = rugW * 0.09f, center = Offset(w / 2f, h / 2f))

    // 3 Golden corner stars (top-left, top-right, bottom-left)
    val cornerOffset = rugW * 0.08f
    drawSimpleStar(Offset(rugX + cornerOffset, rugY + cornerOffset), rugW * 0.048f, SunbeamYellow)
    drawSimpleStar(Offset(rugX + rugW - cornerOffset, rugY + cornerOffset), rugW * 0.048f, SunbeamYellow)
    drawSimpleStar(Offset(rugX + cornerOffset, rugY + rugW - cornerOffset), rugW * 0.048f, SunbeamYellow)

    // Missing Bottom-Right quadrant cutout
    val cutSize = rugW * 0.44f
    val cutX = rugX + rugW - cutSize
    val cutY = rugY + rugW - cutSize
    drawRoundRect(
        color = WarmCream,
        topLeft = Offset(cutX, cutY),
        size = Size(cutSize + 2f, cutSize + 2f),
        cornerRadius = CornerRadius(14f, 14f)
    )
    drawRoundRect(
        color = WoodBrown,
        topLeft = Offset(cutX, cutY),
        size = Size(cutSize, cutSize),
        cornerRadius = CornerRadius(14f, 14f),
        style = Stroke(4f)
    )

    val qMark = if (language == AppLanguage.FA) "؟" else "?"
    drawContext.canvas.nativeCanvas.drawText(
        qMark,
        cutX + cutSize / 2f,
        cutY + cutSize * 0.62f,
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.parseColor("#FF8A2B")
            textSize = cutSize * 0.45f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }
    )
}

fun DrawScope.drawRugCandidatePiece(pieceId: String) {
    val w = size.width
    val h = size.height
    val base = minOf(w, h)

    // Coral base (wrong piece 3 uses SoftGreen!)
    val bgColor = if (pieceId == "piece_3") SoftGreen else WarmCoral
    drawRoundRect(
        color = bgColor,
        topLeft = Offset(0f, 0f),
        size = Size(w, h),
        cornerRadius = CornerRadius(18f, 18f)
    )

    // Inner border curve from top-left toward bottom-right corner
    val borderColor = if (pieceId == "piece_4") SunbeamYellow else TurquoiseTeal
    val path = Path().apply {
        moveTo(0f, h * 0.65f)
        lineTo(w * 0.65f, h * 0.65f)
        lineTo(w * 0.65f, 0f)
    }
    drawPath(path, color = borderColor, style = Stroke(width = base * 0.13f, cap = StrokeCap.Round, join = StrokeJoin.Round))

    // Corner decoration
    when (pieceId) {
        "piece_1" -> drawCircle(color = SunbeamYellow, radius = base * 0.10f, center = Offset(w * 0.80f, h * 0.80f))
        "piece_2" -> drawSimpleStar(Offset(w * 0.80f, h * 0.80f), base * 0.12f, SunbeamYellow)
        "piece_3" -> drawSimpleStar(Offset(w * 0.80f, h * 0.80f), base * 0.12f, SunbeamYellow)
        "piece_4" -> drawSimpleStar(Offset(w * 0.80f, h * 0.80f), base * 0.12f, TurquoiseTeal)
    }
}

fun DrawScope.drawFruitMathScene(language: AppLanguage) {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)
    drawRoundRect(
        color = CardIvory,
        topLeft = Offset(w * 0.06f, h * 0.06f),
        size = Size(w * 0.88f, h * 0.88f),
        cornerRadius = CornerRadius(26f, 26f)
    )
    drawRoundRect(
        color = SandCream,
        topLeft = Offset(w * 0.06f, h * 0.06f),
        size = Size(w * 0.88f, h * 0.88f),
        cornerRadius = CornerRadius(26f, 26f),
        style = Stroke(4f)
    )

    val r = minOf(w, h) * 0.075f
    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#26243A")
        textSize = minOf(w, h) * 0.11f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }

    // Row 1: Apple + Apple = 10
    val y1 = h * 0.21f
    drawApple(Offset(w * 0.22f, y1), r)
    drawPlus(Offset(w * 0.36f, y1), r * 0.45f)
    drawApple(Offset(w * 0.50f, y1), r)
    drawEquals(Offset(w * 0.64f, y1), r * 0.45f)
    drawContext.canvas.nativeCanvas.drawText(formatNumber(10, language), w * 0.79f, y1 + r * 0.38f, textPaint)

    // Row 2: Apple + Orange = 8
    val y2 = h * 0.44f
    drawApple(Offset(w * 0.22f, y2), r)
    drawPlus(Offset(w * 0.36f, y2), r * 0.45f)
    drawOrangeFruit(Offset(w * 0.50f, y2), r)
    drawEquals(Offset(w * 0.64f, y2), r * 0.45f)
    drawContext.canvas.nativeCanvas.drawText(formatNumber(8, language), w * 0.79f, y2 + r * 0.38f, textPaint)

    // Row 3: Orange + Pomegranate = 7
    val y3 = h * 0.67f
    drawOrangeFruit(Offset(w * 0.22f, y3), r)
    drawPlus(Offset(w * 0.36f, y3), r * 0.45f)
    drawPomegranate(Offset(w * 0.50f, y3), r)
    drawEquals(Offset(w * 0.64f, y3), r * 0.45f)
    drawContext.canvas.nativeCanvas.drawText(formatNumber(7, language), w * 0.79f, y3 + r * 0.38f, textPaint)

    // Row 4: Pomegranate = ?
    val y4 = h * 0.85f
    drawRoundRect(
        color = SoftButter,
        topLeft = Offset(w * 0.24f, y4 - r * 0.9f),
        size = Size(w * 0.52f, r * 1.8f),
        cornerRadius = CornerRadius(18f, 18f)
    )
    drawPomegranate(Offset(w * 0.36f, y4), r * 0.88f)
    drawEquals(Offset(w * 0.50f, y4), r * 0.4f)
    val q = if (language == AppLanguage.FA) "؟" else "?"
    drawContext.canvas.nativeCanvas.drawText(q, w * 0.64f, y4 + r * 0.35f, textPaint.apply {
        color = android.graphics.Color.parseColor("#FF8A2B")
    })
}

private fun DrawScope.drawApple(c: Offset, r: Float) {
    drawCircle(color = WarmCoral, radius = r, center = c)
    drawCircle(color = CardIvory.copy(alpha = 0.35f), radius = r * 0.28f, center = Offset(c.x - r * 0.35f, c.y - r * 0.35f))
    drawLine(color = WoodBrown, start = Offset(c.x, c.y - r * 0.85f), end = Offset(c.x + r * 0.15f, c.y - r * 1.25f), strokeWidth = 4f, cap = StrokeCap.Round)
    drawOval(color = SoftGreen, topLeft = Offset(c.x + r * 0.08f, c.y - r * 1.2f), size = Size(r * 0.55f, r * 0.32f))
}

private fun DrawScope.drawOrangeFruit(c: Offset, r: Float) {
    drawCircle(color = TangerineOrange, radius = r, center = c)
    drawCircle(color = SunbeamYellow.copy(alpha = 0.45f), radius = r * 0.26f, center = Offset(c.x - r * 0.32f, c.y - r * 0.32f))
    drawCircle(color = SoftGreen, radius = r * 0.2f, center = Offset(c.x, c.y - r * 0.95f))
}

private fun DrawScope.drawPomegranate(c: Offset, r: Float) {
    val crown = Path().apply {
        moveTo(c.x - r * 0.28f, c.y - r * 0.78f)
        lineTo(c.x - r * 0.35f, c.y - r * 1.18f)
        lineTo(c.x - r * 0.10f, c.y - r * 0.96f)
        lineTo(c.x, c.y - r * 1.22f)
        lineTo(c.x + r * 0.12f, c.y - r * 0.96f)
        lineTo(c.x + r * 0.35f, c.y - r * 1.18f)
        lineTo(c.x + r * 0.28f, c.y - r * 0.78f)
        close()
    }
    drawPath(crown, color = Color(0xFFC83E4D))
    drawCircle(color = Color(0xFFD93848), radius = r, center = c)
    drawCircle(color = Color(0xFFFF8E99).copy(alpha = 0.45f), radius = r * 0.28f, center = Offset(c.x - r * 0.32f, c.y - r * 0.28f))
}

private fun DrawScope.drawPlus(c: Offset, len: Float) {
    drawLine(color = DeepPlumInk, start = Offset(c.x - len, c.y), end = Offset(c.x + len, c.y), strokeWidth = 6f, cap = StrokeCap.Round)
    drawLine(color = DeepPlumInk, start = Offset(c.x, c.y - len), end = Offset(c.x, c.y + len), strokeWidth = 6f, cap = StrokeCap.Round)
}

private fun DrawScope.drawEquals(c: Offset, len: Float) {
    drawLine(color = DeepPlumInk, start = Offset(c.x - len, c.y - len * 0.35f), end = Offset(c.x + len, c.y - len * 0.35f), strokeWidth = 6f, cap = StrokeCap.Round)
    drawLine(color = DeepPlumInk, start = Offset(c.x - len, c.y + len * 0.35f), end = Offset(c.x + len, c.y + len * 0.35f), strokeWidth = 6f, cap = StrokeCap.Round)
}

fun DrawScope.drawTreasureDoorsScene(language: AppLanguage) {
    val w = size.width
    val h = size.height

    // Sunny courtyard sky & soft green meadow
    drawRect(color = SkyTint)
    drawRect(color = LeafTint, topLeft = Offset(0f, h * 0.72f), size = Size(w, h * 0.28f))

    // Wooden sign at top: "فرد / ODD"
    drawRoundRect(
        color = WoodBrown,
        topLeft = Offset(w * 0.30f, h * 0.06f),
        size = Size(w * 0.40f, h * 0.14f),
        cornerRadius = CornerRadius(16f, 16f)
    )
    drawRoundRect(
        color = SoftButter,
        topLeft = Offset(w * 0.32f, h * 0.075f),
        size = Size(w * 0.36f, h * 0.11f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawContext.canvas.nativeCanvas.drawText(
        if (language == AppLanguage.FA) "عدد فرد!" else "ODD NUMBER!",
        w * 0.50f,
        h * 0.145f,
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.parseColor("#26243A")
            textSize = h * 0.052f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }
    )

    // 4 Doors
    data class DoorSpec(val xCenter: Float, val color: Color, val num: Int, val symbol: String)
    val doors = listOf(
        DoorSpec(0.155f, SunbeamYellow, 7, "triangle"),
        DoorSpec(0.385f, WarmCoral, 4, "circle"),
        DoorSpec(0.615f, TurquoiseTeal, 9, "star"),
        DoorSpec(0.845f, SoftGreen, 6, "star")
    )

    val doorW = w * 0.185f
    val doorH = h * 0.42f
    val doorTop = h * 0.34f
    val numPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.WHITE
        textSize = doorW * 0.42f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }

    doors.forEach { d ->
        val dx = w * d.xCenter - doorW / 2f
        drawRoundRect(
            color = d.color,
            topLeft = Offset(dx, doorTop),
            size = Size(doorW, doorH),
            cornerRadius = CornerRadius(doorW / 2f, doorW / 2f)
        )
        drawRoundRect(
            color = DeepPlumInk.copy(alpha = 0.65f),
            topLeft = Offset(dx, doorTop),
            size = Size(doorW, doorH),
            cornerRadius = CornerRadius(doorW / 2f, doorW / 2f),
            style = Stroke(4f)
        )
        drawContext.canvas.nativeCanvas.drawText(
            formatNumber(d.num, language),
            w * d.xCenter,
            doorTop + doorH * 0.36f,
            numPaint
        )
        // Emblem on door
        val symCenter = Offset(w * d.xCenter, doorTop + doorH * 0.64f)
        when (d.symbol) {
            "star" -> drawSimpleStar(symCenter, doorW * 0.20f, CardIvory)
            "circle" -> drawCircle(color = CardIvory, radius = doorW * 0.18f, center = symCenter)
            else -> {
                val r = doorW * 0.18f
                val tri = Path().apply {
                    moveTo(symCenter.x, symCenter.y - r)
                    lineTo(symCenter.x + r, symCenter.y + r * 0.8f)
                    lineTo(symCenter.x - r, symCenter.y + r * 0.8f)
                    close()
                }
                drawPath(tri, color = CardIvory)
            }
        }
        // Doorknob
        drawCircle(color = WoodBrown, radius = 6f, center = Offset(dx + doorW * 0.82f, doorTop + doorH * 0.56f))
    }

    // Bush at bottom-left + hidden STAR-HEADED Golden Key peeking out!
    drawCircle(color = SoftGreen, radius = w * 0.09f, center = Offset(w * 0.18f, h * 0.86f))
    drawCircle(color = Color(0xFF2B9A5C), radius = w * 0.075f, center = Offset(w * 0.26f, h * 0.88f))
    // Hidden Star Key
    val keyCenter = Offset(w * 0.42f, h * 0.88f)
    drawLine(
        color = SunbeamYellow,
        start = keyCenter,
        end = Offset(w * 0.54f, h * 0.88f),
        strokeWidth = 8f,
        cap = StrokeCap.Round
    )
    drawLine(color = SunbeamYellow, start = Offset(w * 0.51f, h * 0.88f), end = Offset(w * 0.51f, h * 0.91f), strokeWidth = 6f)
    drawSimpleStar(keyCenter, w * 0.048f, SunbeamYellow)
    drawSimpleStar(keyCenter, w * 0.048f, DeepPlumInk, strokeOnly = true)
}

fun DrawScope.drawWaterPipesScene(language: AppLanguage) {
    val w = size.width
    val h = size.height

    drawRect(color = WarmCream)

    // Top water tank & tap
    drawRoundRect(
        color = TurquoiseTeal,
        topLeft = Offset(w * 0.36f, h * 0.05f),
        size = Size(w * 0.28f, h * 0.13f),
        cornerRadius = CornerRadius(18f, 18f)
    )
    drawRoundRect(
        color = DeepPlumInk,
        topLeft = Offset(w * 0.36f, h * 0.05f),
        size = Size(w * 0.28f, h * 0.13f),
        cornerRadius = CornerRadius(18f, 18f),
        style = Stroke(3.5f)
    )

    val xs = listOf(0.16f, 0.38f, 0.62f, 0.84f)
    val pipeColor = Color(0xFFD4A373)

    // Distribution manifold
    drawLine(color = pipeColor, start = Offset(w * 0.50f, h * 0.18f), end = Offset(w * 0.50f, h * 0.28f), strokeWidth = 18f)
    drawLine(color = pipeColor, start = Offset(w * xs.first(), h * 0.28f), end = Offset(w * xs.last(), h * 0.28f), strokeWidth = 16f, cap = StrokeCap.Round)

    val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#26243A")
        textSize = minOf(w, h) * 0.07f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }

    xs.forEachIndexed { idx, xRatio ->
        val cx = w * xRatio
        // Vertical pipe down to glass
        drawLine(
            color = pipeColor,
            start = Offset(cx, h * 0.28f),
            end = Offset(cx, h * 0.58f),
            strokeWidth = 14f,
            cap = StrokeCap.Round
        )

        // Pipe 1, 3, 4 are blocked! Pipe 2 (idx == 1) is open with blue water drop!
        if (idx != 1) {
            drawRoundRect(
                color = WarmCoral,
                topLeft = Offset(cx - 18f, h * 0.42f),
                size = Size(36f, 18f),
                cornerRadius = CornerRadius(6f, 6f)
            )
        } else {
            drawCircle(color = TurquoiseTeal, radius = 7f, center = Offset(cx, h * 0.56f))
        }

        // Glass at bottom
        val glassTop = h * 0.63f
        val glassH = h * 0.24f
        val glassW = w * 0.13f
        val glassPath = Path().apply {
            moveTo(cx - glassW / 2f, glassTop)
            lineTo(cx + glassW / 2f, glassTop)
            lineTo(cx + glassW * 0.38f, glassTop + glassH)
            lineTo(cx - glassW * 0.38f, glassTop + glassH)
            close()
        }
        drawPath(glassPath, color = SkyTint)
        drawPath(glassPath, color = DeepPlumInk, style = Stroke(3.5f, join = StrokeJoin.Round))
        drawContext.canvas.nativeCanvas.drawText(
            formatNumber(idx + 1, language),
            cx,
            glassTop + glassH * 0.62f,
            labelPaint
        )
    }
}

private fun DrawScope.drawSimpleStar(
    center: Offset,
    radius: Float,
    color: Color,
    strokeOnly: Boolean = false
) {
    val path = Path()
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) radius else radius * 0.46f
        val angle = -PI / 2.0 + i * (PI / 5.0)
        val x = center.x + (cos(angle) * r).toFloat()
        val y = center.y + (sin(angle) * r).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    if (strokeOnly) {
        drawPath(path, color = color, style = Stroke(2.5f, join = StrokeJoin.Round))
    } else {
        drawPath(path, color = color)
    }
}
