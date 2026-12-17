plugins {
    alias(libs.plugins.compose.android.application)
}

android {
    namespace = "app.treesoftware.compose.samples"

    defaultConfig {
        applicationId = "app.treesoftware.compose.samples"
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(projects.components)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
