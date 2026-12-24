# Compose Kit

Small, practical Material 3 building blocks for Jetpack Compose. Compose Kit focuses on polished loading, input, and content-state patterns that are easy to theme and adapt.

> **Status:** Early development. APIs may change before the first stable release. The source is available under the MIT License.

![Compose Kit showcase](docs/images/compose-kit-showcase.png)

## Components

| Component | Purpose |
| --- | --- |
| `ShimmerEffect` | Theme-aware animated loading placeholder |
| `OtpInputField` | Accessible one-time-code input with visual cells |
| `ExpandableCard` | Animated, expandable card with a Material 3 surface |
| `GradientButton` | Gradient action button with loading and disabled states |
| `EmptyStateView` | Reusable empty or no-results state with optional action |

## Project structure

```text
compose-kit/
├── compose-kit/       # Reusable Android library
├── sample/            # Runnable showcase app
├── .github/workflows/ # CI checks
└── README.md
```

## Use locally

The library is not published to Maven Central yet. For now, clone the repository and include the `compose-kit` module in your Android project (or use the sample app to explore it). A published coordinate will be added after the API and release pipeline are stable.

```kotlin
// settings.gradle.kts in a consuming project
include(":compose-kit")
project(":compose-kit").projectDir = file("../compose-kit/compose-kit")
```

Then add the module dependency:

```kotlin
dependencies {
    implementation(project(":compose-kit"))
}
```

## Quick example

```kotlin
@Composable
fun LoadingProfile() {
    ShimmerEffect(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp),
        shape = RoundedCornerShape(16.dp),
    )
}
```

## Run the sample

Open the repository in Android Studio and run the `sample` configuration on an emulator or device. It demonstrates all five components, including loading, expanded, empty, and input states. The screenshot above is captured from the running sample app.

## Quality and accessibility

- Components use Material 3 colors and expose modifiers for layout customization.
- Loading and disabled states are explicit; OTP input supports a label and numeric keyboard.
- Please test with TalkBack, dark theme, and large font/display settings before shipping in production.
- Pull requests should include a short rationale, a sample update where relevant, and tests for behavior changes.

## Development

```bash
./gradlew :compose-kit:testDebugUnitTest :sample:assembleDebug
```

On Windows PowerShell, use `gradlew.bat` instead of `./gradlew`. To run UI tests, start an API 36 emulator and run:

```bash
./gradlew :compose-kit:connectedDebugAndroidTest
```

The library and showcase compile against API 37. CI builds the sample and compiles instrumentation-test sources; run the instrumentation suite locally on an API 36 emulator.

## Contributing

Issues and pull requests are welcome. Keep components focused, avoid unnecessary dependencies, and document public API behavior. By contributing, you agree that your contributions are distributed under the repository's MIT License.

## License

MIT. See [LICENSE](LICENSE).
