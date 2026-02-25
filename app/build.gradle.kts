plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.cinema_sukhorukova_shift_2026"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.cinema_sukhorukova_shift_2026"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
// -------------------- Core Android --------------------
// Базовые Android утилиты и жизненный цикл
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.coroutines.android)

// -------------------- Compose UI --------------------
// Основной UI-фреймворк
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.text)
    implementation(libs.androidx.compose.ui.tooling.preview)

// Debug инструменты Compose
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

// -------------------- Navigation --------------------
// Навигация между экранами
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.navigation.runtime.ktx)

// -------------------- Lifecycle & ViewModel --------------------
// ViewModel + Compose интеграция
    implementation(libs.androidx.lifecycle.viewmodel.compose)

// -------------------- Dependency Injection (Koin) --------------------
// Внедрение зависимостей
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)
    implementation(libs.koin.compose)

// -------------------- Networking --------------------
// Сетевые запросы + логирование
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp.core)
    implementation(libs.okhttp.logging)

// -------------------- Image Loading --------------------
// Загрузка изображений
    implementation(libs.coil.compose)

// -------------------- JSON --------------------
// Работа с JSON
    implementation(libs.gson)

// -------------------- Testing --------------------
// Unit тесты
    testImplementation(libs.junit)

// UI тесты
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

}