plugins {
    alias(libs.plugins.compose.android.library)
}

android {
    namespace = "app.treesoftware.compose.foundations"
}

dependencies {
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.ui)
}
