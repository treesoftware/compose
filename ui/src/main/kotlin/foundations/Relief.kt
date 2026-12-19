package io.github.treesoftware.compose.ui.foundations

import androidx.compose.foundation.background
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow

val LocalReliefs: ProvidableCompositionLocal<Reliefs> =
    staticCompositionLocalOf { Reliefs() }

@Immutable
class Relief(val outer: List<Shadow>, val inner: List<Shadow>) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Relief) return false
        return outer == other.outer && inner == other.inner
    }

    override fun hashCode(): Int = 31 * outer.hashCode() + inner.hashCode()

    companion object {
        val None: Relief = Relief(outer = emptyList(), inner = emptyList())
    }
}

@Immutable
class Reliefs(
    val card: Relief = Relief.None,
    val float: Relief = Relief.None,
    val modal: Relief = Relief.None,
    val button: Relief = Relief.None,
    val pressed: Relief = Relief.None,
    val field: Relief = Relief.None
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Reliefs) return false
        return card == other.card &&
            float == other.float &&
            modal == other.modal &&
            button == other.button &&
            pressed == other.pressed &&
            field == other.field
    }

    override fun hashCode(): Int {
        var result = card.hashCode()
        result = 31 * result + float.hashCode()
        result = 31 * result + modal.hashCode()
        result = 31 * result + button.hashCode()
        result = 31 * result + pressed.hashCode()
        result = 31 * result + field.hashCode()
        return result
    }
}

fun Modifier.relief(relief: Relief, color: Color, shape: Shape): Modifier = relief.outer.asReversed()
    .fold(this) { modifier, shadow -> modifier.dropShadow(shape, shadow) }
    .background(color, shape)
    .let { filled ->
        relief.inner.asReversed().fold(filled) { modifier, shadow -> modifier.innerShadow(shape, shadow) }
    }
