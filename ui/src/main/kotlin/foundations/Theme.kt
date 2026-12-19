package io.github.treesoftware.compose.ui.foundations

import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember

private const val SELECTION_BACKGROUND_ALPHA = 0.4f

@Composable
fun Theme(
    colors: Colors,
    reliefs: Reliefs = LightReliefs,
    typography: Typography = Typography(),
    spacing: Spacing = Spacing(),
    borders: Borders = Borders(),
    shapes: Shapes = Shapes(),
    sizes: Sizes = Sizes(),
    content: @Composable () -> Unit
) {
    // Without Material nothing else provides selection colors, so text fields would use the
    // platform defaults instead of the theme.
    val selectionColors = remember(colors) {
        TextSelectionColors(
            handleColor = colors.primary,
            backgroundColor = colors.primary.copy(alpha = SELECTION_BACKGROUND_ALPHA)
        )
    }

    CompositionLocalProvider(
        LocalColors provides colors,
        LocalReliefs provides reliefs,
        LocalTypography provides typography,
        LocalSpacing provides spacing,
        LocalBorders provides borders,
        LocalShapes provides shapes,
        LocalSizes provides sizes,
        LocalContentColor provides colors.onBackground,
        LocalTextStyle provides typography.body,
        LocalTextSelectionColors provides selectionColors,
        content = content
    )
}

object Theme {
    val colors: Colors
        @Composable @ReadOnlyComposable
        get() = LocalColors.current

    val reliefs: Reliefs
        @Composable @ReadOnlyComposable
        get() = LocalReliefs.current

    val typography: Typography
        @Composable @ReadOnlyComposable
        get() = LocalTypography.current

    val spacing: Spacing
        @Composable @ReadOnlyComposable
        get() = LocalSpacing.current

    val borders: Borders
        @Composable @ReadOnlyComposable
        get() = LocalBorders.current

    val shapes: Shapes
        @Composable @ReadOnlyComposable
        get() = LocalShapes.current

    val sizes: Sizes
        @Composable @ReadOnlyComposable
        get() = LocalSizes.current
}
