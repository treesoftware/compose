#!/usr/bin/env python3
"""Generates each platform's design tokens from the JSON files in tokens/.

The outputs are committed: run this script after changing the JSON.
To add a platform, write a module in design_tokens/ with OUTPUT and render(tokens),
and add it to PLATFORMS.
"""

import argparse
from pathlib import Path

from design_tokens import compose
from design_tokens.model import load

ROOT = Path(__file__).resolve().parent.parent
PLATFORMS = {
    "compose": compose,
}


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("platforms", nargs="*", metavar="platform", help=f"one of {list(PLATFORMS)}; defaults to all")
    selected = parser.parse_args().platforms or list(PLATFORMS)
    unknown = set(selected) - PLATFORMS.keys()
    if unknown:
        parser.error(f"unknown platforms {sorted(unknown)}: choose from {list(PLATFORMS)}")

    tokens = load(ROOT / "tokens")
    for name in selected:
        platform = PLATFORMS[name]
        output = ROOT / platform.OUTPUT
        output.write_text(platform.render(tokens), encoding="utf-8")
        print(f"{name}: wrote {platform.OUTPUT}")


if __name__ == "__main__":
    main()
