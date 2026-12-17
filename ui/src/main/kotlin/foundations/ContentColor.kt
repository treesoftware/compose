package app.treesoftware.compose.ui.foundations

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

public val LocalContentColor: ProvidableCompositionLocal<Color> =
    staticCompositionLocalOf { Color.Unspecified }
