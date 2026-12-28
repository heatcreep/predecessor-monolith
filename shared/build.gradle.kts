plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.aowen.predcompanion.shared"
    }

    listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:common"))
            implementation(project(":core:data"))
            implementation(project(":core:datastore"))
            implementation(project(":core:designsystem"))
            implementation(project(":core:navigation"))
            implementation(project(":core:resources"))
            implementation(project(":core:ui"))
            implementation(projects.feature.builds.api)
            implementation(projects.feature.builds.impl)
            implementation(projects.feature.collections.api)
            implementation(projects.feature.collections.impl)
            implementation(projects.feature.home.api)
            implementation(projects.feature.home.impl)
            implementation(projects.feature.profile.api)
            implementation(projects.feature.profile.impl)
            implementation(projects.feature.search.api)
            implementation(projects.feature.search.impl)
            implementation(libs.jetbrains.lifecycle.viewModel.compose)
            implementation(libs.jetbrains.navigation3.ui)
            implementation(libs.compose.multiplatform.material3.adaptive)
            implementation(libs.compose.multiplatform.material3.navigationSuite)
            api(libs.koin.core)
            implementation(libs.koin.compose.viewmodel)
        }
        iosTest.dependencies {
            implementation(libs.kotlinx.coroutines.test)
        }
        iosMain.dependencies {
            implementation(libs.crashkios.crashlytics)
            implementation(libs.coil.network.ktor3)
            implementation(libs.ktor.client.darwin)
        }
        getByName("androidHostTest").dependencies {
            implementation(projects.core.testing)
            implementation(libs.junit4)
            implementation(libs.mockk)
        }
    }
}
