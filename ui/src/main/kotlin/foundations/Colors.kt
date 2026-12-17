package app.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

public val LocalColors: ProvidableCompositionLocal<Colors> =
    staticCompositionLocalOf { error("Colors not provided: wrap the content in Theme") }

@Immutable
public class Colors(
    public val primary: Color,
    public val onPrimary: Color,
    public val background: Color,
    public val onBackground: Color,
    public val surface: Color,
    public val onSurface: Color,
    public val border: Color,
    public val error: Color,
    public val onError: Color
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Colors) return false
        return primary == other.primary &&
            onPrimary == other.onPrimary &&
            background == other.background &&
            onBackground == other.onBackground &&
            surface == other.surface &&
            onSurface == other.onSurface &&
            border == other.border &&
            error == other.error &&
            onError == other.onError
    }

    override fun hashCode(): Int {
        var result = primary.hashCode()
        result = 31 * result + onPrimary.hashCode()
        result = 31 * result + background.hashCode()
        result = 31 * result + onBackground.hashCode()
        result = 31 * result + surface.hashCode()
        result = 31 * result + onSurface.hashCode()
        result = 31 * result + border.hashCode()
        result = 31 * result + error.hashCode()
        result = 31 * result + onError.hashCode()
        return result
    }
}
