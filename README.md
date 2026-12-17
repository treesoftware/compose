# compose

A design system for Jetpack Compose on Android, built from scratch.

`compose` is built directly on Compose `foundation` and `ui`, with no dependency on Material. It ships as a single library, `ui`.

> **Status:** early development. The API will change and nothing is published to Maven Central yet.

## Usage

```kotlin
Theme(colors = myColors) {
    Surface {
        Text(text = "Hello, compose")
    }
}
```

Read the current theme values anywhere inside it with `Theme.colors`, `Theme.typography` and `Theme.spacing`.

## Project structure

| Directory | Contents |
|---|---|
| `ui/` | Published library. |
| `ui/src/main/kotlin/components/` | UI components. |
| `ui/src/main/kotlin/foundations/` | `Theme`, `Colors`, `Typography` and `Spacing`. |
| `samples/` | Android app showing the components. Not published. |

## Development

Requires JDK 21 and the Android SDK.

```sh
./gradlew assemble               # build everything
./gradlew ktlintCheck            # lint
./gradlew ktlintFormat           # format
./gradlew verifyRoborazziDebug   # compare screenshots against the baselines
./gradlew recordRoborazziDebug   # update the screenshot baselines
```

See [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request.

## License

[MIT](LICENSE)
