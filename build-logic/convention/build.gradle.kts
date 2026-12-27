import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.aowen.predcompanion.buidlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = libs.plugins.predcompanion.android.application.asProvider().get().pluginId
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidApplicationCompose") {
            id = libs.plugins.predcompanion.android.application.compose.get().pluginId
            implementationClass = "AndroidApplicationComposeConventionPlugin"
        }
        register("androidApplicationFirebase") {
            id = libs.plugins.predcompanion.android.application.firebase.get().pluginId
            implementationClass = "AndroidApplicationFirebaseConventionPlugin"
        }
        register("androidLibrary") {
            id = libs.plugins.predcompanion.android.library.get().pluginId
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("kmpFeatureApi") {
            id = libs.plugins.predcompanion.kmp.feature.api.get().pluginId
            implementationClass = "KmpFeatureApiConventionPlugin"
        }
        register("kmpLibrary") {
            id = libs.plugins.predcompanion.kmp.library.get().pluginId
            implementationClass = "KmpLibraryConventionPlugin"
        }
        register("koin") {
            id = libs.plugins.predcompanion.koin.get().pluginId
            implementationClass = "KoinConventionPlugin"
        }
        register("root") {
            id = libs.plugins.predcompanion.root.get().pluginId
            implementationClass = "RootPlugin"
        }
    }
}
