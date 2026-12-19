package io.github.treesoftware.compose.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.captureRoboImage
import io.github.treesoftware.compose.ui.foundations.Colors
import io.github.treesoftware.compose.ui.foundations.DarkColors
import io.github.treesoftware.compose.ui.foundations.DarkReliefs
import io.github.treesoftware.compose.ui.foundations.LightColors
import io.github.treesoftware.compose.ui.foundations.LightReliefs
import io.github.treesoftware.compose.ui.foundations.Relief
import io.github.treesoftware.compose.ui.foundations.Reliefs
import io.github.treesoftware.compose.ui.foundations.Theme
import io.github.treesoftware.compose.ui.foundations.relief
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w320dp-h720dp")
class ReliefScreenshotTest {
    @Test
    fun reliefsLight() {
        captureRoboImage("screenshots/reliefsLight.png") { Reliefs(LightColors, LightReliefs) }
    }

    @Test
    fun reliefsDark() {
        captureRoboImage("screenshots/reliefsDark.png") { Reliefs(DarkColors, DarkReliefs) }
    }
}

@Composable
private fun Reliefs(colors: Colors, reliefs: Reliefs) {
    Theme(colors = colors, reliefs = reliefs) {
        Column(
            modifier = Modifier.background(colors.canvas).padding(32.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            Sample(reliefs.card, colors.card)
            Sample(reliefs.float, colors.card)
            Sample(reliefs.modal, colors.card)
            Sample(reliefs.button, colors.primary)
            Sample(reliefs.pressed, colors.primaryPressed)
            Sample(reliefs.field, colors.surface)
        }
    }
}

@Composable
private fun Sample(relief: Relief, color: Color) {
    val shape = Theme.shapes.large
    Box(Modifier.size(200.dp, 56.dp).relief(relief, color, shape))
}
