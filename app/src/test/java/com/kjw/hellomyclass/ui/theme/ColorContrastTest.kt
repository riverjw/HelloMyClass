package com.kjw.hellomyclass.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertTrue
import org.junit.Test

// WCAG 2.x: 글자는 바탕과 4.5:1 이상, 테두리처럼 글자가 아닌 것은 3:1 이상
class ColorContrastTest {

    private val colors = LightColors

    @Test
    fun textOnBackground() = assertContrast(colors.onBackground, colors.background, 4.5)

    @Test
    fun secondaryTextOnBackground() = assertContrast(colors.onSurfaceVariant, colors.background, 4.5)

    @Test
    fun primaryTextOnBackground() = assertContrast(colors.primary, colors.background, 4.5)

    @Test
    fun textOnPrimary() = assertContrast(colors.onPrimary, colors.primary, 4.5)

    @Test
    fun textOnError() = assertContrast(colors.onError, colors.error, 4.5)

    @Test
    fun textOnPrimaryContainer() = assertContrast(colors.onPrimaryContainer, colors.primaryContainer, 4.5)

    @Test
    fun textOnErrorContainer() = assertContrast(colors.onErrorContainer, colors.errorContainer, 4.5)

    @Test
    fun textOnTertiaryContainer() = assertContrast(colors.onTertiaryContainer, colors.tertiaryContainer, 4.5)

    @Test
    fun snackbarActionOnInverseSurface() = assertContrast(colors.inversePrimary, colors.inverseSurface, 4.5)

    @Test
    fun outlineOnBackground() = assertContrast(colors.outline, colors.background, 3.0)

    private fun assertContrast(foreground: Color, background: Color, minimum: Double) {
        val ratio = contrast(foreground, background)
        assertTrue("대비 %.2f:1 — %.1f:1 이상이어야 한다".format(ratio, minimum), ratio >= minimum)
    }

    // WCAG 2.x 대비 = (밝은 쪽 휘도 + 0.05) / (어두운 쪽 휘도 + 0.05). 1(같은 색)부터 21(검정과 흰색)까지
    private fun contrast(a: Color, b: Color): Double {
        val la = a.luminance() + 0.05
        val lb = b.luminance() + 0.05
        return maxOf(la, lb) / minOf(la, lb)
    }
}
