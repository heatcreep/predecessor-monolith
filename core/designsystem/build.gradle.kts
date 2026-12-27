plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    android {
        namespace = "com.aowen.predcompanion.core.designsystem"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:datastore"))
            api(libs.compose.multiplatform.runtime)
            api(libs.compose.multiplatform.foundation)
            api(libs.compose.multiplatform.material3)
            api(libs.compose.multiplatform.material.icons.extended)
            api(libs.coil.compose)
        }
        androidMain.dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(project.dependencies.platform(libs.androidx.compose.bom))
            api(libs.androidx.compose.material3.adaptive)
            api(libs.androidx.compose.material3.adaptive.navigation)
            api(libs.androidx.compose.material3.navigationSuite)
            api(libs.androidx.compose.ui.tooling)
            api(libs.androidx.compose.ui.tooling.preview)
            api(libs.coil.network.okhttp)
        }
    }
}
