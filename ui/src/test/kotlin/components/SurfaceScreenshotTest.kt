package app.treesoftware.compose.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.treesoftware.compose.ui.foundations.Colors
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
            Theme(colors = TestColors) {
                Surface {
                    Text(text = "Hello, compose", modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}

private val TestColors = Colors(
    primary = Color(0xFF2E7D32),
    onPrimary = Color.White,
    background = Color.White,
    onBackground = Color(0xFF111111),
    surface = Color(0xFFF5F5F5),
    onSurface = Color(0xFF111111),
    border = Color(0xFFDDDDDD),
    error = Color(0xFFC62828),
    onError = Color.White
)
