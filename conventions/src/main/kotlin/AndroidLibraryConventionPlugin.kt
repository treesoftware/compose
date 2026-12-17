import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.library")
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            extensions.configure<LibraryExtension> {
                compileSdk {
                    version = release(COMPILE_SDK) { minorApiLevel = COMPILE_SDK_MINOR }
                }
                defaultConfig.minSdk = MIN_SDK
                buildFeatures.compose = true
                testOptions.unitTests.isIncludeAndroidResources = true
            }

            extensions.configure<KotlinAndroidProjectExtension> {
                explicitApi()
            }

            dependencies {
                "implementation"(platform(libs.findLibrary("androidx-compose-bom").get()))
                "testImplementation"(platform(libs.findLibrary("androidx-compose-bom").get()))
            }

            configureKtlint()
        }
    }
}
