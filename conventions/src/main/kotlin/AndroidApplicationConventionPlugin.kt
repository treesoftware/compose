import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.application")
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            extensions.configure<ApplicationExtension> {
                compileSdk {
                    version = release(COMPILE_SDK) { minorApiLevel = COMPILE_SDK_MINOR }
                }
                defaultConfig {
                    minSdk = MIN_SDK
                    targetSdk = COMPILE_SDK
                }
                buildFeatures.compose = true
            }

            dependencies {
                "implementation"(platform(libs.findLibrary("androidx-compose-bom").get()))
            }

            configureKtlint()
        }
    }
}
