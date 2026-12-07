package com.example.ui.theme

import com.example.core.model.AppLanguage
import com.example.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Bundled local fonts. No network request or downloadable font provider is used.
 * Vazirmatn is the single UI family so Persian text stays consistent in every
 * Material typography slot, including less commonly used styles.
 */
val VazirmatnFontFamily = FontFamily(
    Font(R.font.vazirmatn, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_semibold, FontWeight.SemiBold),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

fun mindTwistTypography(language: AppLanguage): Typography {
    val base = Typography()
    fun TextStyle.withVazirmatn() = copy(fontFamily = VazirmatnFontFamily)

    return Typography(
        displayLarge = base.displayLarge.withVazirmatn().copy(fontSize = 40.sp, lineHeight = 48.sp, letterSpacing = (-0.5).sp),
        displayMedium = base.displayMedium.withVazirmatn(),
        displaySmall = base.displaySmall.withVazirmatn(),
        headlineLarge = base.headlineLarge.withVazirmatn().copy(fontSize = 28.sp, lineHeight = 36.sp),
        headlineMedium = base.headlineMedium.withVazirmatn().copy(fontSize = 22.sp, lineHeight = 30.sp),
        headlineSmall = base.headlineSmall.withVazirmatn(),
        titleLarge = base.titleLarge.withVazirmatn().copy(fontSize = 18.sp, lineHeight = 26.sp),
        titleMedium = base.titleMedium.withVazirmatn().copy(fontSize = 16.sp, lineHeight = 22.sp),
        titleSmall = base.titleSmall.withVazirmatn(),
        bodyLarge = base.bodyLarge.withVazirmatn().copy(fontSize = 15.sp, lineHeight = 22.sp),
        bodyMedium = base.bodyMedium.withVazirmatn().copy(fontSize = 13.sp, lineHeight = 19.sp),
        bodySmall = base.bodySmall.withVazirmatn(),
        labelLarge = base.labelLarge.withVazirmatn().copy(fontSize = 14.sp, lineHeight = 20.sp),
        labelMedium = base.labelMedium.withVazirmatn(),
        labelSmall = base.labelSmall.withVazirmatn().copy(fontSize = 11.sp, lineHeight = 16.sp)
    )
}
