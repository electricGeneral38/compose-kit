# Publishing

The library is prepared for Maven Central through the community-maintained Vanniktech Gradle Maven Publish plugin. This project does not contain publishing credentials or signing keys.

## Before publishing

1. Create a Sonatype Central Portal account and verify the `io.github.electricgeneral38` namespace.
2. Create a Central Portal user token.
3. Create and publish a GPG public key; keep the private key out of this repository.
4. Add the following GitHub Actions repository secrets before using the manual publishing workflow:
   - `MAVEN_CENTRAL_USERNAME`
   - `MAVEN_CENTRAL_PASSWORD`
   - `SIGNING_IN_MEMORY_KEY` (ASCII-armored private key)
   - `SIGNING_IN_MEMORY_KEY_ID`
   - `SIGNING_IN_MEMORY_KEY_PASSWORD`

For local publishing, store the same values in the user's `~/.gradle/gradle.properties`, not in this repository:

```properties
mavenCentralUsername=YOUR_CENTRAL_TOKEN_USERNAME
mavenCentralPassword=YOUR_CENTRAL_TOKEN_PASSWORD
signingInMemoryKey=YOUR_ASCII_ARMORED_PRIVATE_KEY
signingInMemoryKeyId=YOUR_GPG_KEY_ID
signingInMemoryKeyPassword=YOUR_GPG_KEY_PASSWORD
```

Then run:

```bash
./gradlew :compose-kit:publishToMavenCentral
```

This uploads a signed deployment for review in the Central Portal. Review its validation results and publish it there. The current coordinates are `io.github.electricgeneral38:compose-kit:0.1.0-alpha.1`; increment the version before a subsequent publication because Central releases are immutable.

## References

- [Central Portal Gradle publishing overview](https://central.sonatype.org/publish/publish-portal-gradle/)
- [Vanniktech plugin publishing configuration](https://vanniktech.github.io/gradle-maven-publish-plugin/central/)
