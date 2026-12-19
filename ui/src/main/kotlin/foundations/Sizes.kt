package io.github.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp

val LocalSizes: ProvidableCompositionLocal<Sizes> =
    staticCompositionLocalOf { Sizes() }

@Immutable
class Sizes(
    val controlMinHeight: Dp = SizeTokens.ControlMinHeight,
    val minTouchTarget: Dp = SizeTokens.MinTouchTarget,
    val icon: Dp = SizeTokens.Icon,
    val iconSmall: Dp = SizeTokens.IconSmall,
    val avatar: Dp = SizeTokens.Avatar,
    val maxContentWidth: Dp = SizeTokens.MaxContentWidth
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Sizes) return false
        return controlMinHeight == other.controlMinHeight &&
            minTouchTarget == other.minTouchTarget &&
            icon == other.icon &&
            iconSmall == other.iconSmall &&
            avatar == other.avatar &&
            maxContentWidth == other.maxContentWidth
    }

    override fun hashCode(): Int {
        var result = controlMinHeight.hashCode()
        result = 31 * result + minTouchTarget.hashCode()
        result = 31 * result + icon.hashCode()
        result = 31 * result + iconSmall.hashCode()
        result = 31 * result + avatar.hashCode()
        result = 31 * result + maxContentWidth.hashCode()
        return result
    }
}
