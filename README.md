<div align="center">

# 🍳 RecipeApp

**A modern, multi-module Kotlin Multiplatform & Compose Multiplatform recipe application targeting Android and iOS.**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.21-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.8.2-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/compose-multiplatform/)
[![Android](https://img.shields.io/badge/Android-Min%20SDK%2026%20%7C%20Target%2036-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com)
[![iOS](https://img.shields.io/badge/iOS-18.2%2B-000000?style=for-the-badge&logo=apple&logoColor=white)](https://developer.apple.com/ios/)
[![Koin](https://img.shields.io/badge/Koin-4.1.0-FF6F00?style=for-the-badge)](https://insert-koin.io/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](LICENSE)

</div>

---

## 📖 Overview

**RecipeApp** is a cross-platform mobile application built with **Kotlin Multiplatform (KMP)** and **Compose Multiplatform (CMP)**. Designed with a clean **multi-module architecture**, it shares UI, navigation, dependency injection, and business logic across **Android** and **iOS** while keeping feature modules decoupled and maintainable.

---

## ✨ Features

- **🍽️ Recipe Discovery (`:feature:root:home`)**: Browse a curated list of food recipes with cover imagery, category labels, and preparation times.
- **📄 Recipe Details (`:feature:root:details`)**: Inspect detailed recipe descriptions, expandable ingredients and step-by-step cooking instructions, and toggle favorite status.
- **🔖 Saved Recipes (`:feature:root:saved`)**: View and manage your bookmarked favorite recipes in one place.
- **😄 Food Joke (`:feature:root:joke`)**: A lighthearted food-themed joke tab accessible from the bottom navigation bar.
- **🧭 Adaptive Navigation (`:feature:root`, `:navigation`)**: Combines a Material 3 Bottom Navigation Bar (`Home`, `Saved`, `Joke`) with a Custom Navigation Drawer and type-safe Compose Navigation routes powered by `kotlinx.serialization`.
- **⚙️ Settings (`:feature:settings`)**: Dedicated settings screen reachable from the root navigation graph.

---

## 📱 App Preview

<div align="center">

| Android — Home Feed (`HomeScreen`) | iOS — Recipe Details (`DetailsScreen`) |
| :---: | :---: |
| <img src="docs/screenshots/android_home.jpg" alt="Android Home Screen" width="320" /> | <img src="docs/screenshots/ios_details.jpg" alt="iOS Details Screen" width="320" /> |
| *2-column staggered grid with category labels, prep time chips, & bottom navigation bar* | *Hero recipe view with favorite toggle, prep time chip, & expandable ingredient/instruction cards* |

</div>

---

## 🛠️ Tech Stack

| Category | Technology / Library | Version |
| :--- | :--- | :--- |
| **Language** | [Kotlin](https://kotlinlang.org/) | `2.1.21` |
| **UI Framework** | [Compose Multiplatform](https://www.jetbrains.com/compose-multiplatform/) & Material 3 | `1.8.2` |
| **Navigation** | [JetBrains Compose Navigation](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-navigation-routing.html) | `2.9.0-beta03` |
| **Serialization** | [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization) | `1.8.1` |
| **Dependency Injection** | [Koin](https://insert-koin.io/) (`koin-core`, `koin-compose`, `koin-compose-viewmodel`) | `4.1.0` |
| **Image Loading** | [Landscapist Coil3](https://github.com/skydoves/landscapist) | `2.4.2` |
| **Lifecycle & ViewModel** | [JetBrains AndroidX Lifecycle](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-lifecycle.html) | `2.9.1` |
| **Android Gradle Plugin** | AGP (`compileSdk 36`, `minSdk 26`, `targetSdk 36`) | `8.9.0` |

---

## 🏗️ Architecture & Module Structure

RecipeApp is structured into **10 Gradle modules** with type-safe project accessors (`TYPESAFE_PROJECT_ACCESSORS`) enabled:

```mermaid
flowchart TD
    composeApp[":composeApp\n(Android & iOS Entry Points)"]
    navigation[":navigation\n(RootNavigationGraph)"]
    di[":di\n(Koin appModules)"]
    shared[":shared\n(Domain, Repository, Shared UI, Routes)"]

    settings[":feature:settings"]
    root[":feature:root\n(RootScreen, BottomBar, Drawer)"]
    home[":feature:root:home"]
    saved[":feature:root:saved"]
    joke[":feature:root:joke"]
    details[":feature:root:details"]

    composeApp --> navigation
    composeApp --> di
    composeApp --> shared

    navigation --> root
    navigation --> settings
    navigation --> shared

    di --> home
    di --> saved
    di --> details
    di --> shared

    root --> home
    root --> saved
    root --> joke
    root --> details
    root --> shared

    home --> shared
    saved --> shared
    details --> shared
```

### Module Breakdown

| Module | Responsibility |
| :--- | :--- |
| `:composeApp` | Application entry points (`MainActivity` for Android, `MainViewController` for iOS), `App()`, and Koin initialization (`initializeKoin`). |
| `:shared` | Shared domain models (`Recipe`), in-memory `RecipeRepository`, reusable UI components (`RecipeView`), Koin repository module, and type-safe `Screen` routes. |
| `:navigation` | Top-level `RootNavigationGraph` connecting `:feature:root` and `:feature:settings`. |
| `:di` | Centralized Koin dependency injection (`appModules`) wiring feature ViewModels. |
| `:feature:root` | Main shell containing `RootScreen`, `CustomNavigationDrawer`, and `BottomBarNavigationGraph`. |
| `:feature:root:home` | `HomeScreen` & `HomeViewModel` displaying the recipe feed. |
| `:feature:root:details` | `DetailsScreen`, `DetailsViewModel`, and expandable recipe detail cards (`ExpandleCard`). |
| `:feature:root:saved` | `SavedScreen` & `SavedViewModel` for favorite recipes. |
| `:feature:root:joke` | `JokeScreen` displaying food-related humor. |
| `:feature:settings` | `SettingsScreen` accessible from the navigation drawer. |
| `iosApp/` | Xcode project (`iOSApp.swift`, `ContentView.swift`) hosting the shared `ComposeApp` framework. |

---

## 🚀 Getting Started

### Prerequisites

- **JDK 11** or higher
- **Android Studio** (Meerkat or newer recommended) with the **Kotlin Multiplatform** plugin
- **Xcode** (latest stable, tested on **iOS 18.2**) on macOS for building and running the iOS target

### 1. Clone the Repository

```bash
git clone https://github.com/IkkyKun10/RecipeApp.git
cd RecipeApp
```

### 2. Run on Android

Using Gradle CLI:

```bash
./gradlew :composeApp:assembleDebug
```

Or open the project in **Android Studio**, select the `composeApp` run configuration, and click **Run** on an Android emulator or physical device (Android 8.0 / API 26+).

### 3. Run on iOS

1. Open `iosApp/iosApp.xcodeproj` in **Xcode** (or run the `iosApp` configuration directly from Android Studio).
2. Select an iOS Simulator (e.g., iOS 18.2) or connected device.
3. Build and run (**⌘R**).

---

## 👤 Author

**Riezky Maisyar** ([@IkkyKun10](https://github.com/IkkyKun10))

---

## 📄 License

This project is intended to be licensed under the **MIT License**. *(Note: A `LICENSE` file has not been added to the repository yet — add one to formalize the license terms.)*