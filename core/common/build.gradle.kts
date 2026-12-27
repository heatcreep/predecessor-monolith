plugins {
    alias(libs.plugins.predcompanion.android.library)
}

android {
    namespace = "com.aowen.predcompanion.core.common"
}

dependencies {
    implementation(libs.kotlinx.serialization.json)
}
