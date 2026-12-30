# eve_TasbeehApp

Developed by Dr. Zeeshan Bhatti

## Overview
`eve_TasbeehApp` (package: `com.bsit.eve_tasbeehapp`) is an in-progress Android Studio Java classroom example for a Tasbeeh counter with preset limit buttons.

## Learning Objectives
- Binding multiple `Button` controls and a `TextView` counter display.
- Writing conditional logic inside `View.OnClickListener` callbacks.
- Structuring a multi-button counter interface in `ConstraintLayout`.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `TextView`, `Button`
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.10.1), `constraintlayout` (2.2.1)
- **Design:** Material Components (`com.google.android.material:material` 1.12.0)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.1
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- **UI Controls:** `btnCount`, `btnReset`, `btn33`, `btn100`, `btnNoLimit`, and `txtCount`.
- **Reset (`btnReset`):** Resets `count` to `0` and updates `txtCount`.
- **In-Progress Limit Logic:** `btnCount` checks `limit == 33` and `limit == 100`; `btn100` increments `count` directly; `btn33` has an empty listener and `btnNoLimit` has no listener yet.

## Project Structure
```text
eve_TasbeehApp/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/bsit/eve_tasbeehapp/
│       │   └── MainActivity.java
│       └── res/
│           ├── layout/activity_main.xml
│           └── values/strings.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.1 (exact version Not specified in project files)
- **JDK:** Java 11 (`sourceCompatibility` / `targetCompatibility` = `JavaVersion.VERSION_11`)
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24, compileSdk 36, targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `eve_TasbeehApp` folder.
4. Wait for Gradle Sync to complete.
5. Select an emulator or Android device (API 24+) and click **Run**.

## Educational Purpose
This project is an educational example for teaching Android application development fundamentals.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
