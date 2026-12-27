plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose)
}

kotlin {
    compilerOptions {
        optIn.add("kotlin.time.ExperimentalTime")
    }

    android {
        namespace = "com.aowen.predcompanion.core.ui"
    }

    sourceSets {
        commonMain.dependencies {
            api(projects.core.designsystem)
            api(projects.core.model)
            api(projects.core.resources)
            implementation(projects.core.data)
            implementation(project(":core:datastore"))
            implementation(libs.koin.core)
            implementation(libs.coil.compose)
            implementation(libs.androidx.paging.compose)
            implementation(libs.compose.multiplatform.ui.tooling.preview)
        }
        getByName("androidHostTest").dependencies {
            implementation(projects.core.testing)
        }
    }
}
