# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- `foundations`: `Reliefs` with `LightReliefs` and `DarkReliefs`, `Borders`, `Shapes`, `Sizes` and `LocalTextStyle`, all provided by `Theme`.
- `Colors`: `canvas`, `card`, `surfacePressed`, `borderStrong`, `textMuted`, `textDisabled`, `primaryPressed`, `primarySubtle`, `primaryText`, `focusRing`, `errorPressed`, `errorText`, `errorSubtle`, `warningText` and `warningSubtle`.
- `Typography.heading`, `Typography.caption` and `Spacing.xxl`.
- Design tokens for borders, radius, sizes and shadows in `tokens/`.

### Changed

- **Breaking:** the `Colors` constructor takes the new colors as required parameters, so custom `Colors` instances must pass them.
- **Breaking:** `Spacing.md`, `lg` and `xl` are now 12, 16 and 24 dp instead of 16, 24 and 32 dp.
- `LightColors` and `DarkColors` use the new Tree palette.

## [0.1.1-alpha] - 2026-12-17

### Fixed

- The library now depends on Compose 1.12.1 (BOM 2026.09.00) instead of the 2026.12.00 BOM, so it no longer upgrades the consumer's Compose version ([#12](https://github.com/treesoftware/compose/issues/12)).
- The library now requires `compileSdk` 37 instead of 37.1, so projects on Android Studio's default `compileSdk` can use it ([#13](https://github.com/treesoftware/compose/issues/13)).

## [0.1.0-alpha] - 2026-12-17

### Added

- `foundations`: `Colors`, `LightColors`, `DarkColors`, `Typography`, `Spacing`, `LocalContentColor` and `Theme`.
- `components`: `Text` and `Surface`.
- Design tokens in `tokens/` as the source of truth for colors, typography and spacing.

[Unreleased]: https://github.com/treesoftware/compose/compare/v0.1.1-alpha...HEAD
[0.1.1-alpha]: https://github.com/treesoftware/compose/compare/v0.1.0-alpha...v0.1.1-alpha
[0.1.0-alpha]: https://github.com/treesoftware/compose/releases/tag/v0.1.0-alpha
