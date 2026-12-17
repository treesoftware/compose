package app.treesoftware.compose.ui.foundations

import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember

private const val SELECTION_BACKGROUND_ALPHA = 0.4f

@Composable
public fun Theme(
    colors: Colors,
    typography: Typography = Typography(),
    spacing: Spacing = Spacing(),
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
        LocalTypography provides typography,
        LocalSpacing provides spacing,
        LocalContentColor provides colors.onBackground,
        LocalTextSelectionColors provides selectionColors,
        content = content
    )
}

public object Theme {
    public val colors: Colors
        @Composable @ReadOnlyComposable
        get() = LocalColors.current

    public val typography: Typography
        @Composable @ReadOnlyComposable
        get() = LocalTypography.current

    public val spacing: Spacing
        @Composable @ReadOnlyComposable
        get() = LocalSpacing.current
}
