package app.treesoftware.compose.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import app.treesoftware.compose.ui.foundations.LocalColors
import app.treesoftware.compose.ui.foundations.LocalContentColor

@Composable
public fun Surface(
    modifier: Modifier = Modifier,
    color: Color = LocalColors.current.background,
    contentColor: Color = LocalColors.current.onBackground,
    shape: Shape = RectangleShape,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalContentColor provides contentColor) {
        Box(
            modifier = modifier.background(color, shape),
            propagateMinConstraints = true
        ) {
            content()
        }
    }
}
