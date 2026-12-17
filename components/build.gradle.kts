plugins {
    alias(libs.plugins.compose.android.library)
    alias(libs.plugins.compose.screenshots)
}

android {
    namespace = "app.treesoftware.compose.components"
}

dependencies {
    api(projects.foundations)
}
