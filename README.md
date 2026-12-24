# Compose Kit

[![Android CI](https://github.com/electricGeneral38/compose-kit/actions/workflows/android.yml/badge.svg?branch=main)](https://github.com/electricGeneral38/compose-kit/actions/workflows/android.yml)
[![Latest release](https://img.shields.io/github/v/release/electricGeneral38/compose-kit?include_prereleases)](https://github.com/electricGeneral38/compose-kit/releases)
[![License](https://img.shields.io/github/license/electricGeneral38/compose-kit)](LICENSE)
[![GitHub stars](https://img.shields.io/github/stars/electricGeneral38/compose-kit?style=social)](https://github.com/electricGeneral38/compose-kit/stargazers)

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

The library is not published to Maven Central yet. For now, clone the repository and include the `compose-kit` module in your Android project (or use the sample app to explore it). The [v0.1.0-alpha.1 GitHub release](https://github.com/electricGeneral38/compose-kit/releases/tag/v0.1.0-alpha.1) also includes a preview AAR. Publishing prerequisites and the manual release process are in [PUBLISHING.md](PUBLISHING.md).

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

## Component examples

```kotlin
@Composable
fun LoadingProfileCard() {
    ShimmerEffect(Modifier.fillMaxWidth().height(96.dp))
}
```

```kotlin
@Composable
fun VerificationCode() {
    var code by rememberSaveable { mutableStateOf("") }
    OtpInputField(value = code, onValueChange = { code = it }, length = 6)
}
```

```kotlin
ExpandableCard(title = "Account details") {
    Text("Your profile and preferences")
}
```

```kotlin
GradientButton(text = "Continue", onClick = { submitForm() })
GradientButton(text = "Saving…", onClick = {}, loading = true)
```

```kotlin
EmptyStateView(
    title = "No saved items",
    description = "Add an item to see it here.",
    actionLabel = "Browse",
    onAction = { openCatalog() },
)
```

These are composable snippets; add the corresponding Compose imports and keep callbacks/state in your screen or state holder.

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

The current CI workflow also builds the release AAR and generates Maven publication metadata so packaging problems are caught before a release.

## Contributing

Issues and pull requests are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md), the [bug report](https://github.com/electricGeneral38/compose-kit/issues/new?template=bug_report.yml) and [feature request](https://github.com/electricGeneral38/compose-kit/issues/new?template=feature_request.yml) forms. Keep components focused, avoid unnecessary dependencies, and document public API behavior. By contributing, you agree that your contributions are distributed under the repository's MIT License.

Please follow the [Code of Conduct](CODE_OF_CONDUCT.md). For security concerns, see [SECURITY.md](SECURITY.md). Release history is tracked in [CHANGELOG.md](CHANGELOG.md).

## License

MIT. See [LICENSE](LICENSE).
