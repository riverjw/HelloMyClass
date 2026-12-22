package com.kjw.hellomyclass.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

private val Green = Color(0xFF527568)
private val GreenDark = Color(0xFF3F6256)
private val GreenSoft = Color(0xFFE2ECE7)
private val Cream = Color(0xFFFAF7F1)
private val Card = Color(0xFFFFFDFA)
private val Ink = Color(0xFF2D332F)
private val InkSoft = Color(0xFF646A65)
private val Line = Color(0xFFE5E0D6)
private val LineStrong = Color(0xFF7F9188)
private val Coral = Color(0xFFA5544A)
private val CoralSoft = Color(0xFFF3E4E1)
private val CoralDark = Color(0xFF8A473E)
private val Yellow = Color(0xFFF2CC83)
private val OnYellow = Color(0xFF574D36)
private val InversePrimary = Color(0xFFA9CDBE)

internal val LightColors = lightColorScheme(
    primary = Green,
    onPrimary = Color.White,
    primaryContainer = GreenSoft,
    onPrimaryContainer = GreenDark,
    // 선택 칩·보조 버튼처럼 M3가 secondary를 쓰는 곳도 같은 초록 계열로
    secondary = Green,
    onSecondary = Color.White,
    secondaryContainer = GreenSoft,
    onSecondaryContainer = GreenDark,
    tertiaryContainer = Yellow,
    onTertiaryContainer = OnYellow,
    background = Cream,
    onBackground = Ink,
    surface = Cream,
    onSurface = Ink,
    surfaceVariant = GreenSoft,
    onSurfaceVariant = InkSoft,
    // 카드·입력칸·시트·메뉴는 모두 card 색
    surfaceContainerLowest = Card,
    surfaceContainerLow = Card,
    surfaceContainer = Card,
    surfaceContainerHigh = Card,
    surfaceContainerHighest = Card,
    outline = LineStrong,
    outlineVariant = Line,
    error = Coral,
    onError = Color.White,
    errorContainer = CoralSoft,
    onErrorContainer = CoralDark,
    // 스낵바: ink 바탕, 흰 글자, 액션("되돌리기")은 inverse-primary
    inverseSurface = Ink,
    inverseOnSurface = Color.White,
    inversePrimary = InversePrimary,
)