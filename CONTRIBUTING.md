# Contributing to Compose Kit

Thanks for helping improve Compose Kit. Contributions should stay focused, work with Material 3 theming, and include a sample or test when behavior changes.

## Local setup

1. Install Android Studio, JDK 17+, and Android SDK 37.
2. Open this repository or run `./gradlew :sample:assembleDebug` (Windows: `gradlew.bat`).
3. To run Compose UI tests, start an API 36 emulator and run `./gradlew :compose-kit:connectedDebugAndroidTest`.

## Pull requests

- Explain the user problem and the proposed API.
- Keep public APIs small, documented, and theme-aware.
- Add or update instrumentation tests for interaction and semantics changes.
- Update the sample app and README when a component's usage changes.
- Run the sample build, tests, and `git diff --check` before opening the PR.
- Do not include generated build output, credentials, signing keys, or local SDK paths.

By contributing, you agree that your contribution is licensed under the repository's MIT License.
