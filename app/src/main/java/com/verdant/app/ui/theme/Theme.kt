package com.verdant.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.verdant.app.R

object VerdantColors {
    val Forest = Color(0xFF105746)
    val DeepForest = Color(0xFF073F33)
    val Evergreen = Color(0xFF1D6E57)
    val Green = Color(0xFF36966B)
    val Mint = Color(0xFFEFF7F0)
    val PaleMint = Color(0xFFF3F9F4)
    val Sage = Color(0xFFB1CFC0)
    val Ink = Color(0xFF13292D)
    val Muted = Color(0xFF5F7478)
    val Background = Color(0xFFFBFDFC)
    val Line = Color(0xFFEDF1EF)
    val Gold = Color(0xFFE5C17C)
}

@OptIn(ExperimentalTextApi::class)
private val Manrope = FontFamily(
    *listOf(400, 500, 600, 700, 800).map { weight ->
        Font(
            R.font.manrope,
            weight = FontWeight(weight),
            variationSettings = FontVariation.Settings(FontVariation.weight(weight)),
        )
    }.toTypedArray(),
)

private fun type(size: Int, height: Int, weight: FontWeight = FontWeight.Medium) = TextStyle(
    fontFamily = Manrope,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = height.sp,
    letterSpacing = (-0.2).sp,
)

val VerdantTypography = Typography(
    displayLarge = type(46, 52, FontWeight.ExtraBold),
    displayMedium = type(40, 48, FontWeight.ExtraBold),
    displaySmall = type(36, 44, FontWeight.ExtraBold),
    headlineLarge = type(30, 38, FontWeight.Bold),
    headlineMedium = type(26, 34, FontWeight.Bold),
    headlineSmall = type(23, 31, FontWeight.Bold),
    titleLarge = type(20, 28, FontWeight.Bold),
    titleMedium = type(17, 25, FontWeight.Bold),
    titleSmall = type(14, 22, FontWeight.Bold),
    bodyLarge = type(15, 24),
    bodyMedium = type(13, 21),
    bodySmall = type(11, 18),
    labelLarge = type(15, 23, FontWeight.Bold),
    labelMedium = type(12, 19, FontWeight.SemiBold),
    labelSmall = type(10, 16, FontWeight.SemiBold),
)

@Composable
fun VerdantTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = VerdantColors.Forest,
            onPrimary = Color.White,
            primaryContainer = VerdantColors.Mint,
            onPrimaryContainer = VerdantColors.Forest,
            secondary = VerdantColors.Green,
            secondaryContainer = VerdantColors.Mint,
            onSecondaryContainer = VerdantColors.Forest,
            background = VerdantColors.Background,
            onBackground = VerdantColors.Ink,
            surface = VerdantColors.Background,
            onSurface = VerdantColors.Ink,
            surfaceVariant = VerdantColors.Mint,
            onSurfaceVariant = VerdantColors.Muted,
            surfaceContainer = Color.White,
            surfaceContainerLow = VerdantColors.PaleMint,
            outline = VerdantColors.Muted,
            outlineVariant = VerdantColors.Line,
        ),
        typography = VerdantTypography,
        shapes = Shapes(
            small = RoundedCornerShape(12.dp),
            medium = RoundedCornerShape(20.dp),
            large = RoundedCornerShape(24.dp),
            extraLarge = RoundedCornerShape(28.dp),
        ),
        content = content,
    )
}
