"""Renders the tokens as Kotlin for the Jetpack Compose library in ui/."""

from .model import TextStyle, Tokens, pascal

OUTPUT = "ui/src/main/kotlin/foundations/Tokens.kt"

HEADER = """\
// Generated from tokens/ by scripts/generate_tokens.py. Do not edit.

package io.github.treesoftware.compose.ui.foundations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp"""


def render(tokens: Tokens) -> str:
    colors = [color_scheme(scheme, values) for scheme, values in tokens.colors.items()]
    typography = token_object("TypographyTokens", tokens.typography, text_style)
    spacing = token_object("SpacingTokens", tokens.spacing, lambda value: f"{value}.dp")
    return "\n\n".join([HEADER, *colors, typography, spacing]) + "\n"


def color_scheme(scheme: str, values: dict[str, str]) -> str:
    fields = ",\n".join(f"    {name} = Color(0xFF{hex_value})" for name, hex_value in values.items())
    return f"val {pascal(scheme)}Colors: Colors = Colors(\n{fields}\n)"


def token_object(name: str, tokens: dict, value) -> str:
    fields = "\n".join(f"    val {pascal(token)} = {value(raw)}" for token, raw in tokens.items())
    return f"internal object {name} {{\n{fields}\n}}"


def text_style(style: TextStyle) -> str:
    return (
        "TextStyle(\n"
        "        fontFamily = FontFamily.Default,\n"
        f"        fontWeight = FontWeight({style.font_weight}),\n"
        f"        fontSize = {style.font_size}.sp,\n"
        f"        lineHeight = {style.line_height}.sp\n"
        "    )"
    )
