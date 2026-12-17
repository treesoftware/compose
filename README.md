# compose

A design system for Jetpack Compose on Android, built from scratch.

`compose` is built directly on Compose `foundation` and `ui`, with no dependency on Material. It is split into two libraries:

- **foundations**: colors, typography, spacing and the `Theme` that provides them.
- **components**: UI components that take their look from the foundations.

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
| `foundations/` | Published library: colors, typography, spacing and `Theme`. |
| `components/` | Published library: components built on the foundations. |
| `samples/` | Android app showing the components. Not published. |
| `conventions/` | Gradle convention plugins shared by every module. |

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
