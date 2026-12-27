plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose)
}

kotlin {
    android {
        namespace = "com.aowen.predcompanion.feature.profile.impl"
        androidResources.enable = true
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.common)
            implementation(projects.core.data)
            implementation(projects.core.datastore)
            implementation(projects.core.designsystem)
            implementation(projects.core.model)
            implementation(projects.core.navigation)
            implementation(projects.core.resources)
            implementation(projects.core.ui)
            implementation(projects.feature.collections.api)
            implementation(projects.feature.home.api)
            api(projects.feature.profile.api)
            implementation(projects.feature.search.api)

            implementation(libs.androidx.paging.compose)
            implementation(libs.coil.compose)
            implementation(libs.compose.multiplatform.resources)
            implementation(libs.compose.multiplatform.ui.tooling.preview)
            implementation(libs.jetbrains.lifecycle.runtimeCompose)
            implementation(libs.jetbrains.lifecycle.viewModel.compose)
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
