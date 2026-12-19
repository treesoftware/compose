"""Renders the tokens as Kotlin for the Jetpack Compose library in ui/."""

from .model import ShadowLayer, TextStyle, Tokens, pascal

OUTPUT = "ui/src/main/kotlin/foundations/Tokens.kt"

HEADER = """\
// Generated from tokens/ by scripts/generate_tokens.py. Do not edit.

package io.github.treesoftware.compose.ui.foundations

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp"""


def render(tokens: Tokens) -> str:
    colors = [color_scheme(scheme, values) for scheme, values in tokens.colors.items()]
    typography = token_object("TypographyTokens", tokens.typography, text_style)
    reliefs = [relief_scheme(scheme, values) for scheme, values in tokens.shadows.items()]
    dp_objects = [
        token_object(name, values, lambda value: f"{value}.dp")
        for name, values in (
            ("SpacingTokens", tokens.spacing),
            ("BorderTokens", tokens.borders),
            ("RadiusTokens", tokens.radius),
            ("SizeTokens", tokens.sizes),
        )
    ]
    return "\n\n".join([HEADER, *colors, *reliefs, typography, *dp_objects]) + "\n"


def color_scheme(scheme: str, values: dict[str, str]) -> str:
    fields = ",\n".join(f"    {name} = Color(0xFF{hex_value})" for name, hex_value in values.items())
    return f"val {pascal(scheme)}Colors: Colors = Colors(\n{fields}\n)"


def relief_scheme(scheme: str, reliefs: dict[str, list[ShadowLayer]]) -> str:
    fields = ",\n".join(f"    {name} = {relief(layers)}" for name, layers in reliefs.items())
    return f"val {pascal(scheme)}Reliefs: Reliefs = Reliefs(\n{fields}\n)"


def relief(layers: list[ShadowLayer]) -> str:
    outer = [shadow(layer) for layer in layers if not layer.inset]
    inner = [shadow(layer) for layer in layers if layer.inset]
    return f"Relief(\n        outer = {shadow_list(outer)},\n        inner = {shadow_list(inner)}\n    )"


def shadow_list(shadows: list[str]) -> str:
    if not shadows:
        return "emptyList()"
    return "listOf(\n" + ",\n".join(f"            {item}" for item in shadows) + "\n        )"


def shadow(layer: ShadowLayer) -> str:
    return (
        f"Shadow(radius = {layer.blur}.dp, color = Color(0xFF{layer.color}), "
        f"offset = DpOffset({layer.x}.dp, {layer.y}.dp), alpha = {layer.alpha}f)"
    )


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
