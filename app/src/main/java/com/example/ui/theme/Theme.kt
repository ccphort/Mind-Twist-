package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.core.model.AppLanguage

private val MindTwistWarmColorScheme = lightColorScheme(
    primary = TangerineOrange,
    onPrimary = CardIvory,
    primaryContainer = SoftButter,
    onPrimaryContainer = DeepPlumInk,
    secondary = TurquoiseTeal,
    onSecondary = CardIvory,
    secondaryContainer = TurquoiseMist,
    onSecondaryContainer = DeepPlumInk,
    tertiary = SoftGreen,
    onTertiary = CardIvory,
    tertiaryContainer = LeafTint,
    onTertiaryContainer = DeepPlumInk,
    background = WarmCream,
    onBackground = DeepPlumInk,
    surface = CardIvory,
    onSurface = DeepPlumInk,
    surfaceVariant = SandCream,
    onSurfaceVariant = WarmSlateInk,
    outline = WarmBorder,
    error = WarmCoral,
    onError = CardIvory
)

private val MindTwistShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(30.dp)
)

@Composable
fun MindTwistTheme(
    language: AppLanguage = AppLanguage.FA,
    content: @Composable () -> Unit
) {
    val layoutDirection = if (language == AppLanguage.FA) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        MaterialTheme(
            colorScheme = MindTwistWarmColorScheme,
            typography = mindTwistTypography(language),
            shapes = MindTwistShapes,
            content = content
        )
    }
}
