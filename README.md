<p align="center">
  <h1 align="center">🚀 AndroViews</h1>
  <p align="center">
    <b>Declarative, Compose-like Android View DSL, Component & MVVM Framework</b>
    <br />
    <i>Build rich, reactive Android UIs on top of standard Android Views with Zero Compiler Overhead.</i>
  </p>
</p>

<p align="center">
  <a href="https://jitpack.io/#axen521/AndroViews"><img src="https://jitpack.io/v/axen521/AndroViews.svg" alt="JitPack"></a>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-2.2.10-blue.svg" alt="Kotlin"></a>
  <a href="https://developer.android.com"><img src="https://img.shields.io/badge/Android-Min%20SDK%2029-green.svg" alt="Android"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache%202.0-orange.svg" alt="License"></a>
</p>

---

## 📌 Table of Contents
- [Why AndroViews?](#-why-androviews)
- [Key Advantages](#-key-advantages)
- [Installation](#-installation)
- [Quick Start](#-quick-start)
- [Core Modules & Features](#-core-modules--features)
  - [1. Declarative UI Scope](#1-declarative-ui-scope)
  - [2. Automated MVVM State Management](#2-automated-mvvm-state-management)
  - [3. Screen Navigation Manager](#3-screen-navigation-manager)
  - [4. FlexPlayer Video Component](#4-flexplayer-video-component)
  - [5. Browser Component](#5-browser-component)
  - [6. Skeleton Loading](#6-skeleton-loading)
  - [7. 3D Parallax & Depth](#7-3d-parallax--depth)
  - [8. Interactive Swipeable Cards](#8-interactive-swipeable-cards)
- [HTML Documentation](#-html-documentation)
- [License](#-license)

---

## 💡 Why AndroViews?

**AndroViews** bridges the gap between classic Android `View` / `ConstraintLayout` systems and modern **Declarative UI (Compose)** paradigms.

It provides a type-safe Kotlin DSL that eliminates XML boilerplate, drastically speeds up UI iteration, and introduces powerful built-in components (Video Player, Multi-Tab Browser, 3D Parallax, Navigation BackStack, Automatic MVVM) — **all without custom compiler plugins, heavy overhead, or breaking standard View compatibility.**

---

## ⚡ Key Advantages

| Feature | Standard XML Views | Jetpack Compose | **AndroViews** |
| :--- | :---: | :---: | :---: |
| **Declarative Syntax** | ❌ No | ✅ Yes | ✅ **Yes (`AndroViewScope`)** |
| **Compilation Speed** | ⚠️ Slow XML | ⚠️ Compiler Plugin | ⚡ **Blazing Fast (Pure Kotlin)** |
| **Standard View Compatibility** | ✅ Native | ⚠️ AndroidView wrapper | ✅ **100% Native** |
| **Automated MVVM State** | ❌ Manual ViewModel | ⚠️ Manual State | ⚡ **Built-in (`StateCollector`)** |
| **Built-in Media Player & Browser** | ❌ Manual | ❌ Manual | 🎬 **Built-in Out of the Box** |
| **3D Parallax & Motion Effects** | ❌ Complex | ⚠️ Complex | 🌌 **Single Line DSL** |

---

## 📦 Installation

Add JitPack repository to your `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = java.net.URI("https://jitpack.io") }
    }
}
```

Add the dependency to your app `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.axen521:AndroViews:v1.0.3")
}
```

---

## 🚀 Quick Start

Build full Android layouts declaratively inside any `ConstraintLayout` or `ViewGroup`:

```kotlin
container.asScope {
    val toast = Toast("Welcome to AndroViews!")

    Txt("Hello, World!") {
        setCenterLocation(50, 20)
    }

    Button("Click Me", {
        setCenterLocation(50, 40)
    }) {
        toast.showText()
    }
}
```

---

## 🧩 Core Modules & Features

### 1. Declarative UI Scope
Create nested rows, columns, cards, and custom views seamlessly:

```kotlin
Column {
    Row {
        Image(R.drawable.avatar)
        Txt("John Doe")
    }
    Button("Follow")
}
```

### 2. Automated MVVM State Management
Automatically persist state across configuration changes (screen rotations) and execute async data recipes:

```kotlin
val timeState = stateCollector.createState(id = 1, initialValue = 0L) {
    System.currentTimeMillis() - startTime
}

container.asScope {
    Txt("Time Elapsed: 0").modifyWithState(timeState) { time ->
        text("Time Elapsed: $time")
    }
}
```

### 3. Screen Navigation Manager
Single-Activity navigation with BackStack support, Top/Bottom bars, and transition animations:

```kotlin
container.asScreenManager {
    var homeScreen: AndroViewScreen? = null
    var profileScreen: AndroViewScreen? = null

    Screens {
        homeScreen = Screen { Txt("Home Page") }
        profileScreen = Screen { Txt("Profile Page") }
    }

    Bars {
        BottomBar {
            Row {
                Button("Home") { navigateTo(homeScreen, NavigateAnimation.MoveLeft) }
                Button("Profile") { navigateTo(profileScreen, NavigateAnimation.MoveLeft) }
            }
        }
    }
}
```

### 4. FlexPlayer Video Component
Built-in ExoPlayer wrapper with auto-hiding controls, seekbar sync, and fullscreen frame switching:

```kotlin
FlexPlayerView(
    fullScreenFrame = fullScreenFrame
).flexPlayer.setSource("https://example.com/video.mp4", autoPlay = true)
```

### 5. Browser Component
Multi-tab web browser component with custom overlays and desktop mode toggle:

```kotlin
BrowserScreen(activity = this)
```

### 6. Skeleton Loading
Pulse and sliding glow loading placeholders:

```kotlin
ShimmerLayout {
    ShimmerView(
        modifier = { setCenterLocation(50, 20).setH(20.dp()).setW(LayParams.MatchParent) },
        animation = ShimmerAnimation.slidingGlowAnimation
    )
}
```

### 7. 3D Parallax & Depth
Gyroscope-driven 3D depth tilt effects for spatial UIs:

```kotlin
DepthRoot(sensitivity = 1.5f) {
    Card({ setCenterLocation(50, 50) }) {
        Txt("Interactive 3D Depth Card")
    }
}
```

### 8. Interactive Swipeable Cards
Tinder-style or dismissible cards with gesture callbacks:

```kotlin
SwipeableCard(
    onSwipeRight = { Toast("Liked!") },
    onSwipeLeft = { Toast("Dismissed!") }
) {
    Txt("Swipe Left or Right")
}
```

---

## 📄 HTML Documentation

To generate interactive HTML documentation locally using Dokka:

```bash
./gradlew dokkaGenerateHtml
```

The output HTML documentation website will be generated in:
`AndroViews/build/dokka/html`

---

## 🛠️ Built With

- **Kotlin** & **Coroutines**
- **AndroidX Core & AppCompat**
- **AndroidX ConstraintLayout**
- **AndroidX Media3 ExoPlayer**
- **Google Material Components**

---

## 📄 License

```text
Copyright 2026 AndroByte

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0
```

---

<p align="center">Made with ❤️ by <b>AndroByte</b></p>
