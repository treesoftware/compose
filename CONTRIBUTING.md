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

4. Write commit messages and the pull request title as [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/). `feat` and `fix` commits become the entries in [CHANGELOG.md](CHANGELOG.md), so do not edit that file by hand.
5. Open a pull request describing what changed and why.

## Design tokens

The JSON files in `tokens/` are the source of truth for colors, typography and spacing. To change a value, edit the JSON, run `./gradlew generateTokens` and commit the updated `ui/src/main/kotlin/foundations/Tokens.kt`. Never edit that file by hand: the next run overwrites it.

A new token also has to be exposed in the matching class in `ui/src/main/kotlin/foundations/`.

## Screenshots

Screenshot baselines live in `ui/screenshots/`. When a visual change is intended, regenerate them with `./gradlew recordRoborazziDebug` and commit the updated images.

## Releases

[release-please](https://github.com/googleapis/release-please) keeps a release pull request open with the next version and its changelog, based on the commits merged to `main`. Merging it creates the tag and the GitHub release, and publishes the library to Maven Central. A published version cannot be changed or removed.

While the library is in alpha, every release increases the alpha number: `0.1.0-alpha.1`, `0.1.0-alpha.2` and so on.
