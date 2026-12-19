"""Reads and validates tokens/*.json into a platform-neutral model.

Every platform generator renders from this model, so validation lives here once.
"""

import json
import re
from dataclasses import dataclass
from pathlib import Path

HEX_COLOR = re.compile(r"#[0-9A-Fa-f]{6}")


@dataclass(frozen=True)
class TextStyle:
    font_weight: int
    font_size: float
    line_height: float


@dataclass(frozen=True)
class ShadowLayer:
    inset: bool
    x: float
    y: float
    blur: float
    color: str
    alpha: float


@dataclass(frozen=True)
class Tokens:
    # scheme -> color name -> "RRGGBB"
    colors: dict[str, dict[str, str]]
    typography: dict[str, TextStyle]
    spacing: dict[str, float]
    borders: dict[str, float]
    radius: dict[str, float]
    sizes: dict[str, float]
    shadows: dict[str, dict[str, list[ShadowLayer]]]


def load(tokens_dir: Path) -> Tokens:
    return Tokens(
        colors={
            scheme: {name: hex_color(value) for name, value in values.items()}
            for scheme, values in read(tokens_dir, "color").items()
        },
        typography={name: text_style(style) for name, style in read(tokens_dir, "typography").items()},
        spacing=read(tokens_dir, "spacing"),
        borders=read(tokens_dir, "border"),
        radius=read(tokens_dir, "radius"),
        sizes=read(tokens_dir, "size"),
        shadows={
            scheme: {name: [shadow_layer(layer) for layer in layers] for name, layers in reliefs.items()}
            for scheme, reliefs in read(tokens_dir, "shadow").items()
        },
    )


def pascal(name: str) -> str:
    return name[:1].upper() + name[1:]


def read(tokens_dir: Path, name: str) -> dict:
    return json.loads((tokens_dir / f"{name}.json").read_text(encoding="utf-8"))


def hex_color(value: str) -> str:
    if not HEX_COLOR.fullmatch(str(value)):
        raise ValueError(f"Invalid color '{value}': expected #RRGGBB")
    return value[1:].upper()


def text_style(style: dict) -> TextStyle:
    missing = [name for name in ("fontWeight", "fontSize", "lineHeight") if name not in style]
    if missing:
        raise ValueError(f"Missing {missing} in typography.json: {style}")
    return TextStyle(style["fontWeight"], style["fontSize"], style["lineHeight"])


def shadow_layer(layer: dict) -> ShadowLayer:
    missing = [name for name in ("x", "y", "blur", "color", "alpha") if name not in layer]
    if missing:
        raise ValueError(f"Missing {missing} in shadow.json: {layer}")
    return ShadowLayer(
        layer.get("inset", False), layer["x"], layer["y"], layer["blur"], hex_color(layer["color"]), layer["alpha"]
    )
