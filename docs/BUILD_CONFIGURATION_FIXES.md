# Build configuration fixes applied

This pass modifies the uploaded project rather than rebuilding it from a template.

## Changes
- Gradle wrapper distribution set to Gradle 7.6.4.
- GitHub Actions Gradle setup versions standardized to 7.6.4 where a version was specified.
- Forge Maven repository ensured in `build.gradle`.
- Forge 1.12.2 development resource output compatibility line added if missing.
- Item/block language keys in `assets/venom/lang/*.lang` normalized to the legacy `.name` form.

## Please verify locally
- The wrapper properties file is present, but the ZIP may not include the wrapper launcher scripts/JAR (`gradlew`, `gradlew.bat`, `gradle-wrapper.jar`). If missing, generate them with a Gradle 7.6.4 installation and commit them.
- Run `./gradlew --version`, `./gradlew build`, then launch the client from your IDE or the project's configured run task.
- This automated edit does not guarantee a successful ForgeGradle build; use the first compiler/build error to guide any follow-up changes.
