# 🎙️ Voice Timetable Pro

[![Kotlin](https://img.shields.io/badge/kotlin-1.9.0-%237F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android SDK](https://img.shields.io/badge/Android-34%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Room Database](https://img.shields.io/badge/Room%20DB-SQLite-3182CE?style=for-the-badge)](https://developer.android.com/training/data-storage/room)
[![Gradle Kotlin DSL](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)

**Voice Timetable Pro** is an intuitive, voice-enabled daily scheduler and reminder application designed for Android. By pairing responsive SQLite storage with advanced Text-to-Speech (TTS) engines and background alarms, this application dynamically announces tasks, classes, and shifts automatically at scheduled times.

---

## ✨ Key Features

*   **🗣️ Text-To-Speech Announcements:** Integrates local voice output services so the device verbally announces your timetables and reminders when scheduled alarms trigger.
*   **🗄️ SQLite Storage with Room DB:** Utilizes native Room Database abstractions with strongly-typed DAOs (`TimetableDao.kt`) and entity objects (`TimetableEntity.kt`) for lightweight, offline data management.
*   **⏰ Background Alarm Execution:** Utilizes specialized `BroadcastReceiver` subsystems (`AlarmReceiver.kt`) and the Android `AlarmManager` to ensure alerts fire reliably, even while the device is asleep or the app is closed.
*   **🎨 Clean UI/UX Design:** Implements dynamic theme resources, gradient card styling, and an interactive `RecyclerView` (`TimetableAdapter.kt`) for fluidly listing scheduled tasks.

---

## 🛠️ Tech Stack & Architecture

*   **Language:** Kotlin
*   **Build Engine:** Gradle Kotlin DSL (`build.gradle.kts` configuration)
*   **Frameworks:** Jetpack Android Architecture Components (Room Database, Lifecycle ViewModels)
*   **API Target:** API Level 34+

---

## ⚙️ Getting Started & Installation

To run this application on your emulator or physical Android device, follow these steps:

### Prerequisites

*   [Android Studio (Ladybug / Koala or newer)](https://developer.android.com/studio)
*   [JDK 17](https://www.oracle.com/java/technologies/downloads/)
*   An Android device or emulator running API Level 33 or higher.

### Setup Instructions

#### 1. Clone the Repository
```bash
git clone [https://github.com/your-username/Voice-Timetable-Pro.git](https://github.com/your-username/Voice-Timetable-Pro.git)
cd Voice-Timetable-Pro-main
