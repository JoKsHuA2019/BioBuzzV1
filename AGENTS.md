# Repository Guidelines

## BioBuzz Workflow

**If there is anything unclear, ask me first.**

**if you have any questions, ask me first and don't implement anything**

Use Android Studio Run for the BioBuzzV1 APK with FTC Dashboard. Keep changes inside BioBuzzV1. Treat last year's Decode project as read-only. Flag meaningful milestones and wait for the user's go-ahead before pushing to GitHub.

## Project Structure

- Put robot code in `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`. The `pedro/` package contains Pedro Pathing configuration and tuning. Its `procedures/` directory holds hardware tuners and motion checks.
- Keep all shooter tuning OpModes and related test files in `teamcode/shootertuning/`.
- Store team resources in `TeamCode/src/main/res/`. Use `raw/` for assets and `xml/` for webcam calibrations.
- `FtcRobotController/` contains the FTC controller library and SDK examples. Copy examples from `external/samples/` into `TeamCode` before adapting them.
- Shared Android settings live in `build.common.gradle`. Manage SDK and Pedro Pathing dependencies in `build.dependencies.gradle`.

## Build and Development

Open the repository root in Android Studio and sync Gradle. Run these commands from the root.

| Command | Purpose |
| --- | --- |
| `./gradlew :TeamCode:assembleDebug` | Build the Robot Controller debug APK. |
| `./gradlew :TeamCode:lintDebug` | Check the debug variant with Android Lint. |
| `./gradlew :TeamCode:installDebug` | Install the APK on a connected controller. |
| `./gradlew :TeamCode:testDebugUnitTest` | Run local debug unit tests when present. |

## Coding Style

**Write the simplest efficient code a teammate can understand at a glance.** Keep each tuning OpMode focused on one task. Avoid unnecessary classes, options, and repeated logic.

Use Java 8, four spaces, and opening braces on the declaration line. Use PascalCase for classes, lowerCamelCase for methods and variables, and UPPER_SNAKE_CASE for constants.

Choose descriptive names with units, such as `headingErrorRadians`. Refactor unclear code first. Comment only when essential to explain a workaround or algorithm that cannot be simplified.

## Testing

The repository defines no automated test framework or coverage threshold. For new local tests, mirror the production package under `TeamCode/src/test/java/` and use names such as `HeadingTest.java`.

For `pedro/procedures/Tests.java`, configure the follower in `Constants.create()` and register the tuning OpMode in `Tuning.java`. Run hardware checks from the Driver Station and record the results.

## Commits and Pull Requests

Follow the short, action-oriented subjects in Git history, such as `Bump AutoTune version`. Review `.github/CONTRIBUTING.md` and target the team repository for robot-specific changes. Describe the behavior change, link relevant issues, and report build results, hardware tested, and any checks skipped.
