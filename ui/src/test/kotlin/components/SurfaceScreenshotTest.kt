package app.treesoftware.compose.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.treesoftware.compose.ui.foundations.LightColors
import app.treesoftware.compose.ui.foundations.Theme
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SurfaceScreenshotTest {
    @Test
    fun textOnSurface() {
        captureRoboImage("screenshots/textOnSurface.png") {
            Theme(colors = LightColors) {
                Surface {
                    Text(text = "Hello, compose", modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}
