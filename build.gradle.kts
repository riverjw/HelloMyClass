plugins {
    alias(libs.plugins.android.application) apply false
    // AGP 9 내장 Kotlin의 기본 KGP는 2.2.10이다. Kotlin Gradle 플러그인(compose)을 이 버전으로 선언하면
    // KGP가 같은 버전(libs.versions.kotlin)으로 맞춰진다. kotlin-android 플러그인은 쓰지 않는다.
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}
