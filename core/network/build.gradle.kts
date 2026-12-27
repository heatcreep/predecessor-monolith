import com.aowen.predcompanion.getEnvironmentVariable

plugins {
    alias(libs.plugins.predcompanion.kmp.library)
    alias(libs.plugins.apollo.graphql)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-opt-in=kotlin.time.ExperimentalTime")
    }

    android {
        namespace = "com.aowen.predcompanion.core.network"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:model"))
            implementation(project(":core:common"))
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.koin.core)
            api(libs.apollo.runtime)
        }
        commonTest.dependencies {
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}

val predGgToken = project.provider {
    project.getEnvironmentVariable("PRED_GG_TOKEN") ?: ""
}

apollo {
    service("predgg") {
        packageName.set("com.aowen.predcompanion.core.network.apollo")
        introspection {
            headers.put("Authorization", predGgToken.map { "Bearer $it" })
            endpointUrl.set("https://pred.gg/gql")
            schemaFile.set(file("src/commonMain/graphql/schema.graphqls"))
        }
        mapScalar("DateTime", "kotlin.time.Instant")
    }
}
