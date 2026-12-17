plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.android.gradle.plugin)
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.compose.compiler.gradle.plugin)
    implementation(libs.ktlint.gradle.plugin)
    implementation(libs.roborazzi.gradle.plugin)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = "compose.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidApplication") {
            id = "compose.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("screenshots") {
            id = "compose.screenshots"
            implementationClass = "ScreenshotsConventionPlugin"
        }
    }
}
