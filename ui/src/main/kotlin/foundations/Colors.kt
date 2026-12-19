package io.github.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalColors: ProvidableCompositionLocal<Colors> =
    staticCompositionLocalOf { error("Colors not provided: wrap the content in Theme") }

@Immutable
class Colors(
    val canvas: Color,
    val card: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfacePressed: Color,
    val border: Color,
    val borderStrong: Color,
    val textMuted: Color,
    val textDisabled: Color,
    val primary: Color,
    val primaryPressed: Color,
    val primarySubtle: Color,
    val onPrimary: Color,
    val primaryText: Color,
    val focusRing: Color,
    val error: Color,
    val errorPressed: Color,
    val onError: Color,
    val errorText: Color,
    val errorSubtle: Color,
    val warningText: Color,
    val warningSubtle: Color
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Colors) return false
        return canvas == other.canvas &&
            card == other.card &&
            background == other.background &&
            onBackground == other.onBackground &&
            surface == other.surface &&
            onSurface == other.onSurface &&
            surfacePressed == other.surfacePressed &&
            border == other.border &&
            borderStrong == other.borderStrong &&
            textMuted == other.textMuted &&
            textDisabled == other.textDisabled &&
            primary == other.primary &&
            primaryPressed == other.primaryPressed &&
            primarySubtle == other.primarySubtle &&
            onPrimary == other.onPrimary &&
            primaryText == other.primaryText &&
            focusRing == other.focusRing &&
            error == other.error &&
            errorPressed == other.errorPressed &&
            onError == other.onError &&
            errorText == other.errorText &&
            errorSubtle == other.errorSubtle &&
            warningText == other.warningText &&
            warningSubtle == other.warningSubtle
    }

    override fun hashCode(): Int {
        var result = canvas.hashCode()
        result = 31 * result + card.hashCode()
        result = 31 * result + background.hashCode()
        result = 31 * result + onBackground.hashCode()
        result = 31 * result + surface.hashCode()
        result = 31 * result + onSurface.hashCode()
        result = 31 * result + surfacePressed.hashCode()
        result = 31 * result + border.hashCode()
        result = 31 * result + borderStrong.hashCode()
        result = 31 * result + textMuted.hashCode()
        result = 31 * result + textDisabled.hashCode()
        result = 31 * result + primary.hashCode()
        result = 31 * result + primaryPressed.hashCode()
        result = 31 * result + primarySubtle.hashCode()
        result = 31 * result + onPrimary.hashCode()
        result = 31 * result + primaryText.hashCode()
        result = 31 * result + focusRing.hashCode()
        result = 31 * result + error.hashCode()
        result = 31 * result + errorPressed.hashCode()
        result = 31 * result + onError.hashCode()
        result = 31 * result + errorText.hashCode()
        result = 31 * result + errorSubtle.hashCode()
        result = 31 * result + warningText.hashCode()
        result = 31 * result + warningSubtle.hashCode()
        return result
    }
}
