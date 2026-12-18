import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ktlint)
    alias(libs.plugins.roborazzi)
    alias(libs.plugins.maven.publish)
}

apply(from = "tokens.gradle.kts")

android {
    namespace = "io.github.treesoftware.compose.ui"
    compileSdk {
        version = release(37) { minorApiLevel = 1 }
    }

    defaultConfig {
        minSdk = 26
    }

    buildFeatures {
        compose = true
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

kotlin {
    coreLibrariesVersion = "2.2.0"
    compilerOptions {
        apiVersion.set(KotlinVersion.KOTLIN_2_2)
        languageVersion.set(KotlinVersion.KOTLIN_2_2)
    }
}

ktlint {
    version.set(libs.versions.ktlint)
}

roborazzi {
    outputDir.set(layout.projectDirectory.dir("screenshots"))
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()
    coordinates("io.github.treesoftware", "compose", "0.1.0-alpha")

    pom {
        name.set("Tree Compose")
        description.set("A design system for Jetpack Compose on Android.")
        inceptionYear.set("2026")
        url.set("https://github.com/treesoftware/compose")
        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/license/mit")
            }
        }
        developers {
            developer {
                id.set("treesoftware")
                name.set("Tree Software")
                url.set("https://github.com/treesoftware")
            }
        }
        scm {
            url.set("https://github.com/treesoftware/compose")
            connection.set("scm:git:https://github.com/treesoftware/compose.git")
            developerConnection.set("scm:git:ssh://git@github.com/treesoftware/compose.git")
        }
    }
}

dependencies {
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.ui)

    testImplementation(platform(libs.androidx.compose.bom))
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.androidx.test.junit)
    testImplementation(libs.androidx.compose.ui.test.junit4)
    testImplementation(libs.roborazzi)
    testImplementation(libs.roborazzi.compose)
    testImplementation(libs.roborazzi.junit.rule)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    ktlintRuleset(libs.compose.rules.ktlint)
}
