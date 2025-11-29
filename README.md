# SimpleTracker (com.student.simpletracker)

SimpleTracker is a tiny Jetpack Compose app for students to store small items/notes locally.

## Features
- Add items with title (required) and optional note
- List of saved items (Room database)
- Delete items
- Navigation between List, Add, and Settings screens (Compose Navigation)
- Material 3 theme with dynamic color and dark mode support
- Simple validation and one unit test

## Run
1. Open the project in Android Studio (Empty Compose Activity template recommended).
2. Make sure `app/build.gradle` has the dependencies and sync Gradle.
3. Run on an emulator or device.

## Tests
Run `./gradlew test` to execute unit tests.

## Notes
- Settings screen is a stub; you can add DataStore for persistent preferences.
- Use GitHub for version control: meaningful commits and push the final repo publicly.
