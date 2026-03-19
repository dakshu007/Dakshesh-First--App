# DAKSHESH Portfolio App — Setup Guide

## 📱 App Overview
A beautiful Kotlin Android portfolio app for **Dakshesh B**, Web Developer & Designer at Cartrabbit.

### Features
- ✅ Animated "D" splash screen with overshoot spring effect
- ✅ Dark / Light mode toggle (persists between sessions)
- ✅ Home — Hero card, stats (50K+ users, 6 products, 4 projects), contact links
- ✅ Work — All 6 SaaS products with live website links
- ✅ Projects — WordPress plugin + 3 Chrome extensions
- ✅ Skills — Color-coded chip groups by category
- ✅ Smooth fragment transition animations
- ✅ Material Design 3 components
- ✅ Full light + dark theme support
- ✅ "D" adaptive launcher icon

---

## 🚀 Build in Android Studio (Easiest — 5 min)

### Step 1: Open the project
1. Open **Android Studio** (Electric Eel or newer)
2. Click **File → Open**
3. Select this `DaksheshPortfolio` folder
4. Wait for Gradle sync (downloads dependencies automatically ~2 min)

### Step 2: Download Gradle Wrapper JAR
Android Studio will auto-detect the missing wrapper. If it prompts you to download — click **OK**.

If not prompted, open a terminal in Android Studio and run:
```bash
gradle wrapper --gradle-version 8.4
```

### Step 3: Build the APK
- Go to **Build → Build Bundle(s) / APK(s) → Build APK(s)**
- Wait ~1-2 minutes
- Click **locate** in the popup

### APK Location
```
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🖥 Build from Command Line

```bash
cd DaksheshPortfolio

# First time — download gradle wrapper jar:
gradle wrapper --gradle-version 8.4

# Then build:
./gradlew assembleDebug

# APK will be at:
# app/build/outputs/apk/debug/app-debug.apk
```

---

## 📦 Install on Device / Emulator

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

Or simply drag the APK onto an Android emulator window.

---

## 📁 Project Structure

```
DaksheshPortfolio/
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/dakshesh/portfolio/
│   │   ├── SplashActivity.kt          ← Animated D logo splash
│   │   ├── MainActivity.kt            ← Dark/light toggle + bottom nav
│   │   ├── model/
│   │   │   ├── Models.kt              ← Product, Project, Skill data classes
│   │   │   └── DataProvider.kt        ← All portfolio data
│   │   ├── adapter/
│   │   │   ├── ProductAdapter.kt      ← SaaS products RecyclerView
│   │   │   └── ProjectAdapter.kt      ← Personal projects RecyclerView
│   │   └── ui/
│   │       ├── home/HomeFragment.kt
│   │       ├── work/WorkFragment.kt
│   │       ├── projects/ProjectsFragment.kt
│   │       └── skills/SkillsFragment.kt
│   └── res/
│       ├── layout/                    ← All XML layouts
│       ├── drawable/                  ← Vector icons + shape drawables
│       ├── anim/                      ← Smooth animations
│       ├── values/                    ← Colors, themes, strings (Light)
│       ├── values-night/              ← Colors, themes (Dark override)
│       └── menu/                      ← Bottom nav menu
```

---

## 🎨 Design System

| Token | Value |
|---|---|
| Primary | `#4F46E5` (Indigo) |
| Accent  | `#F59E0B` (Amber) |
| Success | `#10B981` (Emerald) |
| BG Light | `#F8F9FF` |
| BG Dark  | `#0F1117` |
| Card Light | `#FFFFFF` |
| Card Dark  | `#1C1F2A` |

---

## ⚙️ Requirements

| Tool | Min Version |
|---|---|
| Android Studio | Electric Eel (2022.1.1)+ |
| JDK | 11+ |
| Android SDK | API 24+ (Android 7.0) |
| Kotlin | 1.9.22 |
| Gradle | 8.4 |
| compileSdk | 34 |

---

Built with ❤️ for Dakshesh B
