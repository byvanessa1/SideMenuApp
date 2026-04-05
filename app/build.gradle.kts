import org.jetbrains.kotlin.commonizer.OptimisticNumberCommonizationEnabledKey.alias
import org.jetbrains.kotlin.commonizer.PlatformIntegerCommonizationEnabledKey.alias

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.sidemenuappnew"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.sidemenuappnew"
        minSdk = 34
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        //compilesdk i targetsdk podesis na 34 ako nece na 35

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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        // i ovo na verziju 17 ako je error na verziji 11 sad je samo trebas opet sync da se boot
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}