# XandO

XandO is a two-player Tic-Tac-Toe Android application written in Java.

## Features

- Classic 3x3 board for Player 1 (X) and Player 2 (O)
- Turn indicator showing the active player
- Automatic win and draw detection across all rows, columns, and diagonals
- Reset button to start a new round at any time

## Prerequisites

- JDK 17 (Temurin or equivalent)
- Android SDK with platform-tools, Android API 34 (`platforms;android-34`), and build-tools 34.0.0
- `ANDROID_HOME` (or `ANDROID_SDK_ROOT`) pointing to your Android SDK installation

## Building and Testing

All Gradle commands run from the `Prixygentle-xando-37c614478f0a` project directory:

```bash
cd Prixygentle-xando-37c614478f0a

# Run local JVM unit tests
./gradlew testDebugUnitTest

# Build the debug APK
./gradlew assembleDebug

# Run Android lint checks
./gradlew lintDebug
```

The debug APK is output to `Prixygentle-xando-37c614478f0a/app/build/outputs/apk/debug/app-debug.apk` and can be installed on an Android device (API 21+) or emulator.

## Tech Stack

- Language: Java 17
- Build system: Gradle 8.9, Android Gradle Plugin 8.7.3
- SDK targets: compileSdk 34, targetSdk 34, minSdk 21
- Libraries: AndroidX AppCompat, Project Lombok, JUnit 4

## Author

Egbuna Oluebube Princess
