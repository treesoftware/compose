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
class Tokens:
    # scheme -> color name -> "RRGGBB"
    colors: dict[str, dict[str, str]]
    typography: dict[str, TextStyle]
    spacing: dict[str, float]


def load(tokens_dir: Path) -> Tokens:
    return Tokens(
        colors={
            scheme: {name: hex_color(value) for name, value in values.items()}
            for scheme, values in read(tokens_dir, "color").items()
        },
        typography={name: text_style(style) for name, style in read(tokens_dir, "typography").items()},
        spacing=read(tokens_dir, "spacing"),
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
