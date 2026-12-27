package com.kjw.hellomyclass

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.kjw.hellomyclass.feature.onboarding.OrgScreen
import com.kjw.hellomyclass.navigation.Org
import com.kjw.hellomyclass.navigation.Setup

// 뒤로 가기 기록과 "화면 키 → 화면" 연결. 화면끼리는 서로 모르고, 기록을 바꾸는 곳은 여기 하나다.
@Composable
fun HelloMyClassNavDisplay(start: NavKey) {
    val backStack = rememberNavBackStack(start)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
        entryProvider = entryProvider {
            entry<Org> { OrgScreen(onKindergarten = { backStack.add(Setup) }) }
            entry<Setup> { Todo("선생님 등록 화면 자리") }
        },
    )
}

// 아직 만들지 않은 화면 자리. 개발 중에만 보는 임시 글자라 strings.xml에 넣지 않는다.
@Composable
private fun Todo(text: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text(text) }
}
