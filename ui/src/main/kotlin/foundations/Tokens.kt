// Generated from tokens/ by scripts/generate_tokens.py. Do not edit.

package io.github.treesoftware.compose.ui.foundations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val LightColors: Colors = Colors(
    canvas = Color(0xFFE3F3EA),
    card = Color(0xFFFFFFFF),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF15201A),
    surface = Color(0xFFF5F7F6),
    onSurface = Color(0xFF15201A),
    surfacePressed = Color(0xFFE9EDEB),
    border = Color(0xFFDCE1DE),
    borderStrong = Color(0xFF78827D),
    textMuted = Color(0xFF55605A),
    textDisabled = Color(0xFF9AA39E),
    primary = Color(0xFF147A43),
    primaryPressed = Color(0xFF0F5F34),
    primarySubtle = Color(0xFFE3F3EA),
    onPrimary = Color(0xFFFFFFFF),
    primaryText = Color(0xFF147A43),
    focusRing = Color(0xFF147A43),
    error = Color(0xFFB3261E),
    errorPressed = Color(0xFF8C1D18),
    onError = Color(0xFFFFFFFF),
    errorText = Color(0xFFB3261E),
    errorSubtle = Color(0xFFFCEBEA),
    warningText = Color(0xFF855000),
    warningSubtle = Color(0xFFFFF3DC)
)

val DarkColors: Colors = Colors(
    canvas = Color(0xFF101412),
    card = Color(0xFF262D29),
    background = Color(0xFF101412),
    onBackground = Color(0xFFEDF1EF),
    surface = Color(0xFF181D1A),
    onSurface = Color(0xFFEDF1EF),
    surfacePressed = Color(0xFF262D29),
    border = Color(0xFF2F3733),
    borderStrong = Color(0xFF7C8681),
    textMuted = Color(0xFFA6B0AB),
    textDisabled = Color(0xFF5F6964),
    primary = Color(0xFF2EA767),
    primaryPressed = Color(0xFF4CC583),
    primarySubtle = Color(0xFF14301F),
    onPrimary = Color(0xFF06200F),
    primaryText = Color(0xFF4CC583),
    focusRing = Color(0xFF4CC583),
    error = Color(0xFFF2877F),
    errorPressed = Color(0xFFF7ADA6),
    onError = Color(0xFF3B0905),
    errorText = Color(0xFFF2877F),
    errorSubtle = Color(0xFF3A1A18),
    warningText = Color(0xFFE8B45A),
    warningSubtle = Color(0xFF33270F)
)

val LightReliefs: Reliefs = Reliefs(
    card = Relief(
        outer = listOf(
            Shadow(radius = 14.dp, color = Color(0xFFFFFFFF), offset = DpOffset(-5.dp, -5.dp), alpha = 0.9f),
            Shadow(radius = 20.dp, color = Color(0xFF0F5F34), offset = DpOffset(7.dp, 8.dp), alpha = 0.16f)
        ),
        inner = emptyList()
    ),
    float = Relief(
        outer = listOf(
            Shadow(radius = 28.dp, color = Color(0xFF0F5F34), offset = DpOffset(0.dp, 8.dp), alpha = 0.16f)
        ),
        inner = emptyList()
    ),
    modal = Relief(
        outer = listOf(
            Shadow(radius = 56.dp, color = Color(0xFF0F5F34), offset = DpOffset(0.dp, 20.dp), alpha = 0.22f)
        ),
        inner = emptyList()
    ),
    button = Relief(
        outer = listOf(
            Shadow(radius = 6.dp, color = Color(0xFF101412), offset = DpOffset(0.dp, 2.dp), alpha = 0.16f)
        ),
        inner = listOf(
            Shadow(radius = 1.dp, color = Color(0xFFFFFFFF), offset = DpOffset(0.dp, 1.dp), alpha = 0.28f),
            Shadow(radius = 2.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, -2.dp), alpha = 0.12f)
        )
    ),
    pressed = Relief(
        outer = emptyList(),
        inner = listOf(
            Shadow(radius = 5.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, 2.dp), alpha = 0.28f),
            Shadow(radius = 1.dp, color = Color(0xFFFFFFFF), offset = DpOffset(0.dp, -1.dp), alpha = 0.14f)
        )
    ),
    field = Relief(
        outer = emptyList(),
        inner = listOf(
            Shadow(radius = 6.dp, color = Color(0xFF0F5F34), offset = DpOffset(2.dp, 3.dp), alpha = 0.14f),
            Shadow(radius = 5.dp, color = Color(0xFFFFFFFF), offset = DpOffset(-2.dp, -2.dp), alpha = 0.9f)
        )
    )
)

val DarkReliefs: Reliefs = Reliefs(
    card = Relief(
        outer = listOf(
            Shadow(radius = 12.dp, color = Color(0xFFFFFFFF), offset = DpOffset(-4.dp, -4.dp), alpha = 0.04f),
            Shadow(radius = 20.dp, color = Color(0xFF000000), offset = DpOffset(7.dp, 8.dp), alpha = 0.5f)
        ),
        inner = emptyList()
    ),
    float = Relief(
        outer = listOf(
            Shadow(radius = 28.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, 8.dp), alpha = 0.45f)
        ),
        inner = emptyList()
    ),
    modal = Relief(
        outer = listOf(
            Shadow(radius = 56.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, 20.dp), alpha = 0.55f)
        ),
        inner = emptyList()
    ),
    button = Relief(
        outer = listOf(
            Shadow(radius = 6.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, 2.dp), alpha = 0.4f)
        ),
        inner = listOf(
            Shadow(radius = 1.dp, color = Color(0xFFFFFFFF), offset = DpOffset(0.dp, 1.dp), alpha = 0.2f),
            Shadow(radius = 2.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, -2.dp), alpha = 0.18f)
        )
    ),
    pressed = Relief(
        outer = emptyList(),
        inner = listOf(
            Shadow(radius = 5.dp, color = Color(0xFF000000), offset = DpOffset(0.dp, 2.dp), alpha = 0.35f),
            Shadow(radius = 1.dp, color = Color(0xFFFFFFFF), offset = DpOffset(0.dp, -1.dp), alpha = 0.1f)
        )
    ),
    field = Relief(
        outer = emptyList(),
        inner = listOf(
            Shadow(radius = 6.dp, color = Color(0xFF000000), offset = DpOffset(2.dp, 3.dp), alpha = 0.5f),
            Shadow(radius = 5.dp, color = Color(0xFFFFFFFF), offset = DpOffset(-2.dp, -2.dp), alpha = 0.04f)
        )
    )
)

internal object TypographyTokens {
    val Display = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(600),
        fontSize = 32.sp,
        lineHeight = 40.sp
    )
    val Heading = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(600),
        fontSize = 24.sp,
        lineHeight = 32.sp
    )
    val Title = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(600),
        fontSize = 18.sp,
        lineHeight = 24.sp
    )
    val Body = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(400),
        fontSize = 16.sp,
        lineHeight = 24.sp
    )
    val Label = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(500),
        fontSize = 16.sp,
        lineHeight = 24.sp
    )
    val Caption = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(400),
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
}

internal object SpacingTokens {
    val Xs = 4.dp
    val Sm = 8.dp
    val Md = 12.dp
    val Lg = 16.dp
    val Xl = 24.dp
    val Xxl = 32.dp
}

internal object BorderTokens {
    val Thin = 1.dp
    val Focus = 2.dp
}

internal object RadiusTokens {
    val Small = 8.dp
    val Medium = 14.dp
    val Large = 20.dp
}

internal object SizeTokens {
    val ControlMinHeight = 48.dp
    val MinTouchTarget = 48.dp
    val Icon = 24.dp
    val IconSmall = 20.dp
    val Avatar = 48.dp
    val MaxContentWidth = 600.dp
}
