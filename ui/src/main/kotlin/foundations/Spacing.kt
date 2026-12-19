package io.github.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp

val LocalSpacing: ProvidableCompositionLocal<Spacing> =
    staticCompositionLocalOf { Spacing() }

@Immutable
class Spacing(
    val xs: Dp = SpacingTokens.Xs,
    val sm: Dp = SpacingTokens.Sm,
    val md: Dp = SpacingTokens.Md,
    val lg: Dp = SpacingTokens.Lg,
    val xl: Dp = SpacingTokens.Xl,
    val xxl: Dp = SpacingTokens.Xxl
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Spacing) return false
        return xs == other.xs &&
            sm == other.sm &&
            md == other.md &&
            lg == other.lg &&
            xl == other.xl &&
            xxl == other.xxl
    }

    override fun hashCode(): Int {
        var result = xs.hashCode()
        result = 31 * result + sm.hashCode()
        result = 31 * result + md.hashCode()
        result = 31 * result + lg.hashCode()
        result = 31 * result + xl.hashCode()
        result = 31 * result + xxl.hashCode()
        return result
    }
}
