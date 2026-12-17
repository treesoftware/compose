# Contributing

Thanks for your interest in `compose`.

## Before you start

Open an issue before starting large changes, so the design can be agreed on first.

## Making a change

1. Fork the repository and create a branch from `main`.
2. Make your change and add or update screenshot tests for any visual change.
3. Run the checks locally:

   ```sh
   ./gradlew ktlintCheck verifyRoborazziDebug assemble
   ```

4. Add an entry under `[Unreleased]` in [CHANGELOG.md](CHANGELOG.md).
5. Open a pull request describing what changed and why.

## Design tokens

The JSON files in `tokens/` are the source of truth for colors, typography and spacing. To change a value, edit the JSON, run `./gradlew generateTokens` and commit the updated `ui/src/main/kotlin/foundations/Tokens.kt`. Never edit that file by hand: the next run overwrites it.

A new token also has to be exposed in the matching class in `ui/src/main/kotlin/foundations/`.

## Screenshots

Screenshot baselines live in `ui/screenshots/`. When a visual change is intended, regenerate them with `./gradlew recordRoborazziDebug` and commit the updated images.
