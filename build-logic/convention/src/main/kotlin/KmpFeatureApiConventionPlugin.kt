import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies

class KmpFeatureApiConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "predcompanion.kmp.library")
            apply(plugin = "org.jetbrains.kotlin.plugin.serialization")

            dependencies {
                "commonMainApi"(project(":core:navigation"))
            }
        }
    }
}
