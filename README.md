# 🚀 AndroViews Core
> **Declarative, Compose-like Android View DSL & Component Framework by AndroByte**

[![JitPack](https://jitpack.io/v/axen521/AndroViews.svg)](https://jitpack.io/#axen521/AndroViews)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-blue.svg)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-Min%20SDK%2029-green.svg)](https://developer.android.com)

**AndroViews** is a modern, lightweight, declarative UI framework built on top of standard Android `View` and `ConstraintLayout` systems. It allows you to build rich, reactive Android UIs using a Compose-like DSL without giving up standard View compatibility or suffering long compilation times.

---

## ✨ Features

- 🎨 **Declarative Scope DSL (`AndroViewScope`):** Build complex layouts with minimal boilerplate.
- 🎬 **`FlexPlayerView`:** Full-featured Media3 / ExoPlayer wrapper with auto-hiding controls, seekbar sync, and fullscreen support.
- 🌐 **`BrowserScreen` / `BrowserView`:** Built-in multi-tab web browser component with custom overlays and desktop mode.
- 📱 **`ScreenManagerScope`:** Single-Activity navigation manager with BackStack, top/bottom bars, and screen transition animations.
- 🌌 **3D Parallax (`DepthRoot`):** Sensor-driven 3D depth and tilt effects using device gyroscope.
- ✨ **Shimmer Skeleton Loading (`ShimmerLayout`):** Built-in pulse and sliding glow loading animations.
- 🃏 **`SwipeableCard`:** Real-time swipeable Tinder-style or dismissible cards with touch gestures.
- 💡 **Visual Effects:** Neon `GlowCard`, notification `badge()`, `applyRatio()`, and lambda-based `setConstraints()`.
- ⚡ **Zero Compiler Overhead:** Pure Kotlin extension-based architecture.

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
    implementation("com.github.axen521:AndroViews:v1.0.0")
}
```

---

## 🚀 Quick Start

### 1. Basic Declarative UI

```kotlin
container.asScope {
    val toast = Toast("Hey, welcome to AndroViews!")

    Txt("Hello World!") {
        setCenterLocation(50, 20)
    }

    Button("Show Toast", {
        setCenterLocation(50, 40)
    }) {
        toast.showText()
    }
}
```

---

### 2. Attention Dialogs & Custom Toasts

```kotlin
AttentionDialog(
    title = "Permission Required",
    description = "Do you accept the terms and conditions?",
    agreeButtonText = "Agree",
    agreeButtonOnclick = { Toast("Thank you for agreeing!") }
)
```

---

### 3. Screen Navigation (`ScreenManagerScope`)

```kotlin
container.asScreenManager {
    var homeScreen: AndroViewScreen? = null
    var profileScreen: AndroViewScreen? = null

    Screens {
        homeScreen = Screen {
            Txt("Home Page")
        }
        profileScreen = Screen {
            Txt("Profile Page")
        }
    }

    Bars {
        BottomBar {
            Row {
                Button("Home") { navigateTo(homeScreen, NavigateAnimation.MoveLeft) }
                Spacer(8.dp())
                Button("Profile") { navigateTo(profileScreen, NavigateAnimation.MoveLeft) }
            }
        }
    }
}
```

---

### 4. Media Player (`FlexPlayerView`)

```kotlin
FlexPlayerView(
    fullScreenFrame = fullScreenFrame
).flexPlayer.setSource(
    "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
    autoPlay = true
)
```

---

### 5. Skeleton Loading (`ShimmerLayout`)

```kotlin
ShimmerLayout {
    ShimmerView(
        modifier = { setCenterLocation(50, 20).setH(20.dp()).setW(LayParams.MatchParent) },
        animation = ShimmerAnimation.alphaAnimation
    )
    ShimmerView(
        modifier = { setCenterLocation(50, 80).setH(20.dp()).setW(LayParams.MatchParent) },
        animation = ShimmerAnimation.slidingGlowAnimation
    )
}
```

---

### 6. Interactive Swipeable Card (`SwipeableCard`)

```kotlin
SwipeableCard(
    modifier = { setCenterLocation(50, 50) },
    onSwipeRight = { Toast("Liked!") },
    onSwipeLeft = { Toast("Dismissed!") }
) {
    Txt("Swipe Me Left or Right")
}
```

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
