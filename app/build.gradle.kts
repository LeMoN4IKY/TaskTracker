plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.devtools.ksp)
}

android {
    namespace = "com.example.tasktracker"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.tasktracker"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.navigation.compose)
    // Твои библиотеки Room 3
    implementation(libs.androidx.room3.common)
    implementation(libs.androidx.room3.runtime)

    // 🚨 ЖИРНАЯ СТРОКА, КОТОРУЮ Я ТЕБЕ ДОБАВИЛ ДЛЯ КОМПИЛЯЦИИ:
    // Она берёт компилятор из Room 3 и заставляет KSP генерировать скрытый код базы!
    ksp(libs.androidx.room3.compiler) // 👈 ДОБАВЬ ЭТУ СТРОЧКУ СЮДА!

        // для вьюмоделей
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    // для иконок
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}