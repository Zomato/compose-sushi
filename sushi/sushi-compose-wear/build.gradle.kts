import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    id("publishing-convention")
}

ext {
    set("publishingName", "Sushi Compose Wear")
    set("publishingDescription", "Sushi Design System for Wear OS, built on Wear Compose Material 3")
}

kotlin {
    // Wear Compose is published for Android only
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    sourceSets {
        // Never depends on sushi-compose, which brings the phone's Material 3
        androidMain.dependencies {
            api(project(":sushi-compose-core"))
            implementation(libs.androidx.wear.compose.foundation)
            implementation(libs.androidx.wear.compose.material3)
            implementation(compose.preview)
        }
    }
}

android {
    namespace = "com.zomato.sushi.compose.wear"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.wear.minSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    debugImplementation(compose.uiTooling)
    lintChecks(libs.slack.lint.checks)
}
