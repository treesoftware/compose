# Tree Compose

A design system for Jetpack Compose on Android, built from scratch.

`compose` is built directly on Compose `foundation` and `ui`, with no dependency on Material. It ships as a single library, `ui`, whose default look comes from the design tokens in `tokens/`.

> **Status:** early development. The API will change between alpha versions.

## Installation

Requires `minSdk` 26 or higher. The library is published to Maven Central:

<!-- x-release-please-start-version -->
```kotlin
dependencies {
    implementation("io.github.treesoftware:compose:0.1.0-alpha")
}
```
<!-- x-release-please-end -->

## Usage

```kotlin
Theme(colors = LightColors) {
    Surface {
        Text(text = "Hello, compose")
    }
}
```

Read the current theme values anywhere inside it with `Theme.colors`, `Theme.typography` and `Theme.spacing`.

## Project structure

| Directory | Contents |
|---|---|
| `tokens/` | Design tokens in JSON: the source of truth for colors, typography and spacing. |
| `ui/` | Published library. |
| `ui/src/main/kotlin/components/` | UI components. |
| `ui/src/main/kotlin/foundations/` | `Theme`, `Colors`, `Typography`, `Spacing` and `Tokens.kt`, generated from `tokens/`. |
| `samples/` | Android app showing the components. Not published. |

## Development

Requires JDK 21 and the Android SDK.

```sh
./gradlew assemble               # build everything
./gradlew generateTokens         # regenerate the Kotlin tokens from tokens/
./gradlew ktlintCheck            # lint
./gradlew ktlintFormat           # format
./gradlew verifyRoborazziDebug   # compare screenshots against the baselines
./gradlew recordRoborazziDebug   # update the screenshot baselines
```

See [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request.

## License

[MIT](LICENSE)
