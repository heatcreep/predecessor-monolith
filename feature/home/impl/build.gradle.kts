plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose)
}

kotlin {
    android {
        namespace = "com.aowen.predcompanion.feature.home.impl"
        // Without this the Compose resources are left out of the Android package
        androidResources.enable = true
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.data)
            implementation(projects.core.designsystem)
            implementation(projects.core.ui)
            implementation(projects.feature.builds.api)
            implementation(projects.feature.collections.api)
            api(projects.feature.home.api)
            implementation(projects.feature.search.api)

            implementation(libs.compose.multiplatform.resources)
            implementation(libs.compose.multiplatform.ui.tooling.preview)
            implementation(libs.jetbrains.lifecycle.runtimeCompose)
            implementation(libs.jetbrains.lifecycle.viewModel.compose)
            implementation(libs.androidx.paging.compose)
            api(libs.koin.core)
            implementation(libs.koin.compose.viewmodel)
        }
        getByName("androidHostTest").dependencies {
            implementation(projects.core.testing)
            implementation(libs.junit4)
            implementation(libs.mockk)
            implementation(libs.turbine)
        }
    }
}

compose.resources {
    packageOfResClass = "com.aowen.predcompanion.feature.home.impl.resources"
}
