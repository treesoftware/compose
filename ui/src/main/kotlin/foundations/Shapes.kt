package io.github.treesoftware.compose.ui.foundations

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape

val LocalShapes: ProvidableCompositionLocal<Shapes> =
    staticCompositionLocalOf { Shapes() }

@Immutable
class Shapes(
    val small: Shape = RoundedCornerShape(RadiusTokens.Small),
    val medium: Shape = RoundedCornerShape(RadiusTokens.Medium),
    val large: Shape = RoundedCornerShape(RadiusTokens.Large)
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Shapes) return false
        return small == other.small &&
            medium == other.medium &&
            large == other.large
    }

    override fun hashCode(): Int {
        var result = small.hashCode()
        result = 31 * result + medium.hashCode()
        result = 31 * result + large.hashCode()
        return result
    }
}
