package com.kjw.hellomyclass

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kjw.hellomyclass.ui.theme.HelloMyClassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 학생 사진 보호: 스크린샷·화면 녹화·최근 앱 미리보기 차단
        window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
        enableEdgeToEdge()
        setContent { HelloMyClassTheme { ThemeCheckScreen() } }
    }
}

// 테마가 제대로 들어갔는지 눈으로 확인하는 임시 화면. 첫 실행 화면을 만들면 지운다.
@Composable
private fun ThemeCheckScreen() {
    Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding() // 상태 표시줄·내비게이션 바에 가리지 않게 띄운다
                // 화면 좌우 여백 24dp, 첫 질문 위 46dp
                .padding(horizontal = 24.dp, vertical = 46.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = stringResource(R.string.welcome_label),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(text = stringResource(R.string.app_name), style = MaterialTheme.typography.headlineLarge)
            Text(
                text = stringResource(R.string.welcome_privacy),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.welcome_start))
            }
        }
    }
}

// Android Studio의 Split 화면에서 미리 본다. 테마로 감싸야 우리 색으로 보인다.
@Preview(showBackground = true)
@Composable
private fun ThemeCheckPreview() {
    HelloMyClassTheme { ThemeCheckScreen() }
}
