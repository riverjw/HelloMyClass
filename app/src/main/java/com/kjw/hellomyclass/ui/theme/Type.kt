package com.kjw.hellomyclass.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

// 글꼴은 시스템 기본이라 fontFamily를 정하지 않는다.
internal val AppTypography = Typography(
    // 화면 제목: "어느 반을 살펴볼까요?"
    headlineLarge = TextStyle(
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 1.24.em,
        letterSpacing = (-0.045).em,
    ),
    // 앨범 제목: "원생 N명"
    headlineMedium = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 1.24.em,
        letterSpacing = (-0.045).em,
    ),
    // 시트 제목
    titleLarge = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 1.3.em,
        letterSpacing = (-0.035).em,
    ),
    // 빈 상태 제목
    titleMedium = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 1.3.em,
        letterSpacing = (-0.03).em,
    ),
    // 카드 제목
    titleSmall = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.Bold, lineHeight = 1.3.em),
    // 입력 글자
    bodyLarge = TextStyle(fontSize = 17.sp),
    // 본문 보조: 부제, 빈 상태 설명, 힌트 문구
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 1.6.em),
    // 안내: "로그인 없이 이 기기에만 저장돼요."
    bodySmall = TextStyle(fontSize = 12.sp),
    // 버튼
    labelLarge = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold),
    // 작은 제목(eyebrow): "처음 오셨네요"
    labelMedium = TextStyle(
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 1.4.em,
        letterSpacing = 0.08.em,
    ),
    // 입력칸 라벨
    labelSmall = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold),
)
