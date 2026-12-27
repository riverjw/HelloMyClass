package com.kjw.hellomyclass

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.kjw.hellomyclass.navigation.Org
import com.kjw.hellomyclass.ui.theme.HelloMyClassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 학생 사진 보호: 스크린샷·화면 녹화·최근 앱 미리보기 차단
        window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
        enableEdgeToEdge()
        setContent {
            HelloMyClassTheme {
                // 화면이 바뀌는 사이에도 창의 흰 바탕 대신 테마 배경색이 보이게
                Surface(Modifier.fillMaxSize()) {
                    HelloMyClassNavDisplay(start = Org)
                }
            }
        }
    }
}
