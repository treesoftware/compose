# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Fixed

- The library now targets Kotlin 2.2 (API, language and `kotlin-stdlib`), so projects on Android Studio's default Kotlin version can use it ([#11](https://github.com/treesoftware/compose/issues/11)).
- The library now depends on Compose 1.11.0 (BOM 2026.04.01) instead of the 2026.12.00 BOM, so it no longer upgrades the consumer's Compose version ([#12](https://github.com/treesoftware/compose/issues/12)).
- The library now requires `compileSdk` 37 instead of 37.1, so projects on Android Studio's default `compileSdk` can use it ([#13](https://github.com/treesoftware/compose/issues/13)).

## [0.1.0-alpha] - 2026-12-17

### Added

- `foundations`: `Colors`, `LightColors`, `DarkColors`, `Typography`, `Spacing`, `LocalContentColor` and `Theme`.
- `components`: `Text` and `Surface`.
- Design tokens in `tokens/` as the source of truth for colors, typography and spacing.

[Unreleased]: https://github.com/treesoftware/compose/compare/v0.1.0-alpha...HEAD
[0.1.0-alpha]: https://github.com/treesoftware/compose/releases/tag/v0.1.0-alpha
