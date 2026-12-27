plugins {
    alias(libs.plugins.predcompanion.android.library)
}

android {
    namespace = "com.aowen.predcompanion.core.testing"
}

dependencies {
    api(libs.kotlinx.coroutines.test)
    api(projects.core.common)
    api(projects.core.data)
    api(projects.core.model)

    implementation(libs.androidx.paging.runtime)
    implementation(libs.androidx.test.rules)
}