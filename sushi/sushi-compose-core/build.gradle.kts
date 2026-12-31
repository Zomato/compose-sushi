import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    id("publishing-convention")
}

ext {
    set("publishingName", "Sushi Compose Core")
    set("publishingDescription", "Theme, colours, text styles, text markup and icons shared by every Sushi Compose library")
}

compose.resources {
    generateResClass = always
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    jvm("desktop")

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }

    js(IR) {
        browser()
    }

    iosArm64()
    iosSimulatorArm64()

    sourceSets {

        // Holds the font files for all targets except Android, which gets them from sushi-core
        val nonAndroidMain by creating {
            dependsOn(commonMain.get())
        }

        val iosMain by creating {
            dependsOn(nonAndroidMain)
            dependencies {
                implementation(libs.kotlinx.coroutines.core)
            }
        }

        val desktopMain by getting {
            dependsOn(nonAndroidMain)
        }

        val jsMain by getting {
            dependsOn(nonAndroidMain)
        }

        val wasmJsMain by getting {
            dependsOn(nonAndroidMain)
        }

        val iosArm64Main by getting {
            dependsOn(iosMain)
        }

        val iosSimulatorArm64Main by getting {
            dependsOn(iosMain)
        }

        // No Material library and no Lottie here: each component library brings its own
        commonMain.dependencies {
            api(project(":sushi-core"))
            api(compose.runtime)
            api(compose.foundation)
            api(compose.ui)
            implementation(compose.components.resources)
            implementation(libs.kotlinx.collections.immutable)
        }
    }
}

android {
    namespace = "com.zomato.sushi.compose.core"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    lintChecks(libs.slack.lint.checks)
}
