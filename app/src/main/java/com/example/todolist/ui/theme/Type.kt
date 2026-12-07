package com.example.todolist.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import com.example.todolist.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// PT Sans (Google Fonts), Cyrillic, SIL Open Font License.
private val AppFont = FontFamily(
    Font(R.font.pt_sans_regular, FontWeight.Normal),
    Font(R.font.pt_sans_bold, FontWeight.Bold)
)
private val DefaultTypography = Typography()
val AppTypography = Typography(
    labelSmall = DefaultTypography.labelSmall.copy(fontFamily = AppFont),
    labelMedium = DefaultTypography.labelMedium.copy(fontFamily = AppFont),
    bodySmall = DefaultTypography.bodySmall.copy(fontFamily = AppFont),
    titleSmall = DefaultTypography.titleSmall.copy(fontFamily = AppFont),
    headlineSmall = DefaultTypography.headlineSmall.copy(fontFamily = AppFont),
    headlineLarge = DefaultTypography.headlineLarge.copy(fontFamily = AppFont),
    displaySmall = DefaultTypography.displaySmall.copy(fontFamily = AppFont),
    displayMedium = DefaultTypography.displayMedium.copy(fontFamily = AppFont),
    displayLarge = DefaultTypography.displayLarge.copy(fontFamily = AppFont),
    headlineMedium = TextStyle(fontFamily = AppFont, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 36.sp),
    titleLarge = TextStyle(fontFamily = AppFont, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
    titleMedium = TextStyle(fontFamily = AppFont, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 24.sp),
    bodyLarge = TextStyle(fontFamily = AppFont, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = AppFont, fontSize = 14.sp, lineHeight = 21.sp),
    labelLarge = TextStyle(fontFamily = AppFont, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, lineHeight = 18.sp, letterSpacing = 0.8.sp)
)
