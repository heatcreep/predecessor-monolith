plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.aowen.predcompanion.core.navigation"
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.compose.multiplatform.runtime)
            api(libs.compose.multiplatform.foundation)
            api(libs.androidx.navigation3.runtime)
            api(libs.jetbrains.navigation3.ui)
            implementation(libs.jetbrains.lifecycle.viewModel.navigation3)
            api(libs.kotlinx.serialization.json)
        }
    }
}
