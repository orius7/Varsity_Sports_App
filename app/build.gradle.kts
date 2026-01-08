import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

val localProperties = Properties()
localProperties.load(rootProject.file("local.properties").inputStream())

val baseUrl = localProperties["BASE_URL"] as String

android {
    namespace = "com.example.capstone"
    compileSdk = 35

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "com.example.capstone"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "BASE_URL", "\"$baseUrl\"")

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
    // Use a BOM to align versions of Compose libraries
    implementation(platform(libs.androidx.compose.bom.v20250301))
    implementation(libs.ui)
    implementation(libs.ui.tooling.preview)
    implementation(libs.androidx.foundation)
    implementation(libs.material3)
    implementation (libs.androidx.compose.ui.ui)
    implementation (libs.androidx.ui.text)
    implementation(libs.androidx.compose.material3.material3)
    implementation(libs.material.icons.extended)
    implementation(libs.androidx.activity.compose.v1101)
    implementation (libs.androidx.material)

    // Add Media3 dependencies for ExoPlayer and UI support
    implementation(libs.androidx.media3.exoplayer.v160)
    implementation(libs.androidx.media3.exoplayer.hls)
    implementation(libs.androidx.media3.ui.v160)
    implementation(libs.androidx.media3.exoplayer.dash)

    // Include core Android libraries
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx.v287)
    implementation(libs.androidx.navigation.fragment.ktx.v289)
    implementation(libs.androidx.navigation.ui.ktx.v289)
    implementation(libs.ui.graphics)
    implementation(libs.material.icons.extended)
    implementation(libs.coil.compose)

    // Testing dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom.v20230100))
    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)

    // Retrofit (BACKEND)
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    // Coroutines (BACKEND)
    implementation (libs.kotlinx.coroutines.core)
    implementation (libs.kotlinx.coroutines.android)

    implementation(libs.okhttp.urlconnection)
    implementation (libs.converter.scalars)
}
