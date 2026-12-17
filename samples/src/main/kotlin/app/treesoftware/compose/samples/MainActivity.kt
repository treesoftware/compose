package app.treesoftware.compose.samples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.treesoftware.compose.ui.components.Surface
import io.github.treesoftware.compose.ui.components.Text
import io.github.treesoftware.compose.ui.foundations.DarkColors
import io.github.treesoftware.compose.ui.foundations.LightColors
import io.github.treesoftware.compose.ui.foundations.Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SamplesTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Text(text = "Hello, compose", modifier = Modifier.safeDrawingPadding())
                }
            }
        }
    }
}

@Composable
fun SamplesTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    Theme(colors = if (darkTheme) DarkColors else LightColors, content = content)
}

@Preview(showBackground = true)
@Composable
private fun SamplesPreview() {
    SamplesTheme {
        Text(text = "Hello, compose")
    }
}
