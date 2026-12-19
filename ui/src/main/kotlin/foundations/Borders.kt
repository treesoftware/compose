package io.github.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp

val LocalBorders: ProvidableCompositionLocal<Borders> =
    staticCompositionLocalOf { Borders() }

@Immutable
class Borders(val thin: Dp = BorderTokens.Thin, val focus: Dp = BorderTokens.Focus) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Borders) return false
        return thin == other.thin &&
            focus == other.focus
    }

    override fun hashCode(): Int {
        var result = thin.hashCode()
        result = 31 * result + focus.hashCode()
        return result
    }
}
