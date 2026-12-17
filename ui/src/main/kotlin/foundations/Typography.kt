package io.github.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle

val LocalTypography: ProvidableCompositionLocal<Typography> =
    staticCompositionLocalOf { Typography() }

@Immutable
class Typography(
    val display: TextStyle = TypographyTokens.Display,
    val title: TextStyle = TypographyTokens.Title,
    val body: TextStyle = TypographyTokens.Body,
    val label: TextStyle = TypographyTokens.Label
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Typography) return false
        return display == other.display &&
            title == other.title &&
            body == other.body &&
            label == other.label
    }

    override fun hashCode(): Int {
        var result = display.hashCode()
        result = 31 * result + title.hashCode()
        result = 31 * result + body.hashCode()
        result = 31 * result + label.hashCode()
        return result
    }
}
