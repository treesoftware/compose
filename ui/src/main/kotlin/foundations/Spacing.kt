package app.treesoftware.compose.ui.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

public val LocalSpacing: ProvidableCompositionLocal<Spacing> =
    staticCompositionLocalOf { Spacing() }

@Immutable
public class Spacing(
    public val xs: Dp = 4.dp,
    public val sm: Dp = 8.dp,
    public val md: Dp = 16.dp,
    public val lg: Dp = 24.dp,
    public val xl: Dp = 32.dp
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Spacing) return false
        return xs == other.xs && sm == other.sm && md == other.md && lg == other.lg && xl == other.xl
    }

    override fun hashCode(): Int {
        var result = xs.hashCode()
        result = 31 * result + sm.hashCode()
        result = 31 * result + md.hashCode()
        result = 31 * result + lg.hashCode()
        result = 31 * result + xl.hashCode()
        return result
    }
}
