plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    android {
        namespace = "com.example.petbuddy"
        compileSdk = 34

        defaultConfig {
            applicationId = "com.example.petbuddy"
            minSdk = 24
            targetSdk = 34
            versionCode = 1
            versionName = "1.0"
        }

        buildFeatures {
            compose = true
        }

        composeOptions {
            kotlinCompilerExtensionVersion = "1.5.14"
        }

        // ✅ FIX JVM TARGET MISMATCH
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
        }

        kotlinOptions {
            jvmTarget = "17"
        }
    }

}

dependencies {

    // ✅ Compose BOM (ONLY ONCE)
    implementation(platform(libs.androidx.compose.bom))

    // ✅ Compose Material3
    implementation(libs.androidx.compose.material3)

    // ✅ Navigation Compose
    implementation(libs.androidx.navigation.compose)

    // ✅ Activity Compose
    implementation(libs.androidx.activity.compose)
}
