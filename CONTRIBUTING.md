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

The JSON files in `tokens/` are the source of truth for colors, typography and spacing. To change a value, edit the JSON, run `python3 scripts/generate_tokens.py` and commit the updated `ui/src/main/kotlin/foundations/Tokens.kt`. Never edit that file by hand: the next run overwrites it.

A new token also has to be exposed in the matching class in `ui/src/main/kotlin/foundations/`.

## Screenshots

Screenshot baselines live in `ui/screenshots/`. When a visual change is intended, regenerate them with `./gradlew recordRoborazziDebug` and commit the updated images.

## Releases

For maintainers:

1. Open a pull request that sets the new version in `ui/build.gradle.kts` and `README.md`, and moves the `[Unreleased]` entries in `CHANGELOG.md` to that version, including the links at the end.
2. Merge it into `main`.
3. Create a GitHub release from `main` with a new tag, such as `v0.1.0-alpha.1`, and the changelog entries as its notes. Mark alpha versions as a pre-release.

Publishing the GitHub release publishes the library to Maven Central. A published version cannot be changed or removed.
