package com.kjw.hellomyclass.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

// 26.12.22 KJW 여러 곳에서 사용하는 모서리 다섯 개 
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp), // 스낵바
    small = RoundedCornerShape(14.dp), // 메뉴, 사진 썸네일
    medium = RoundedCornerShape(18.dp), // 입력칸, 반 심볼
    large = RoundedCornerShape(23.dp), // 반 카드
    extraLarge = RoundedCornerShape(28.dp), // 바텀시트 위쪽
)

// 26.12.22 KJW 라이트 모드만 쓰고, 기기 배경화면에서 색을 뽑는 dynamic color는 쓰지 않는다
@Composable
fun HelloMyClassTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
