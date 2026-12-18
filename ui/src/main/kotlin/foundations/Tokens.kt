// Generated from tokens/ by scripts/generate_tokens.py. Do not edit.

package io.github.treesoftware.compose.ui.foundations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val LightColors: Colors = Colors(
    primary = Color(0xFF2E7D32),
    onPrimary = Color(0xFFFFFFFF),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF111111),
    surface = Color(0xFFF5F5F5),
    onSurface = Color(0xFF111111),
    border = Color(0xFFDDDDDD),
    error = Color(0xFFC62828),
    onError = Color(0xFFFFFFFF)
)

val DarkColors: Colors = Colors(
    primary = Color(0xFF81C784),
    onPrimary = Color(0xFF0B2A0D),
    background = Color(0xFF111111),
    onBackground = Color(0xFFEEEEEE),
    surface = Color(0xFF1C1C1C),
    onSurface = Color(0xFFEEEEEE),
    border = Color(0xFF333333),
    error = Color(0xFFEF9A9A),
    onError = Color(0xFF3B0A0A)
)

internal object TypographyTokens {
    val Display = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(700),
        fontSize = 32.sp,
        lineHeight = 40.sp
    )
    val Title = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight(600),
        fontSize = 20.sp,
        lineHeight = 28.sp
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
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
}

internal object SpacingTokens {
    val Xs = 4.dp
    val Sm = 8.dp
    val Md = 16.dp
    val Lg = 24.dp
    val Xl = 32.dp
}
