import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.invoke
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

class KmpLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "org.jetbrains.kotlin.multiplatform")
            apply(plugin = "com.android.kotlin.multiplatform.library")

            extensions.configure<KotlinMultiplatformExtension> {
                targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
                    compileSdk = 36
                    minSdk = 23
                    withHostTest {}
                    compilerOptions.jvmTarget.set(JvmTarget.JVM_11)
                }
                iosArm64()
                iosSimulatorArm64()

                // Matches the language level of the Android-only modules that consume these
                compilerOptions.languageVersion.set(KotlinVersion.KOTLIN_2_2)

                sourceSets.commonTest.dependencies {
                    implementation(kotlin("test"))
                }
            }

            // Keeps `./gradlew testDebugUnitTest` (used by CI) covering multiplatform modules
            tasks.register("testDebugUnitTest") {
                dependsOn("testAndroidHostTest")
            }
        }
    }
}
