# 🎙️ Voice Timetable Pro

[![Kotlin](https://img.shields.io/badge/kotlin-1.9.0-%237F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android SDK](https://img.shields.io/badge/Android-34%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Room Database](https://img.shields.io/badge/Room%20DB-SQLite-3182CE?style=for-the-badge)](https://developer.android.com/training/data-storage/room)
[![Gradle Kotlin DSL](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?style=for-the-badge&logo=gradle&logoColor=white)](https://gradle.org/)

# 🎙️ Voice Timetable & 💰 Daily Finance Assistant

An advanced, multi-functional Android application built with **Kotlin** and **SQLite** designed to assist users in managing their daily schedules using voice recognition, alongside a smart monthly income and expense tracker with drill-down dashboard capabilities.

---

## ✨ Features

### 📅 Smart Timetable
* **Voice Integration:** Add tasks, classes, or daily schedules easily using voice commands.
* **Structured View:** Organize your weekly schedules with automatic calculations for hours and minutes.
* **Local Storage:** Fast and secure data management using SQLite Database (`SQLiteOpenHelper`).

### 💰 Daily Finance Assistant
* **Dual Tracking:** Easily record both **Income (+)** and **Expenses (-)**.
* **Month-wise Grouping:** Your transactions are automatically grouped by months (e.g., *July 2026*) so that the main screen remains clean and clutter-free.
* **Drill-down Dashboard:** Click on any month card to view:
    * *Net Balance* (Changes color dynamically: Green for positive, Red for negative).
    * *Total Monthly Income* & *Total Monthly Expense*.
    * *Detailed transaction list* with precise dates.

---

## 🛠️ Tech Stack & Architecture

* **Language:** Kotlin
* **Database:** SQLite (`SQLiteOpenHelper` with SQLite database version migrations)
* **UI Components:** XML, Material Design, RecyclerView (Nested & Dynamic), CardView, RadioGroup
* **Architecture:** Clean and structured Model-View-Adapter (MVA) design pattern

---

## 📸 Screenshots & UI Flow

> **Home Screen (Timetable & Navigation)**
> * Voice input button to trigger scheduling commands.
> * Quick-access button to the Daily Finance Assistant.

> **Finance Main Screen (Month-wise Summary)**
> * Input form for transactions with Income/Expense toggle.
> * Clean list of monthly summaries showing aggregated values.

> **Month Detail Screen (Drill-down)**
> * Detailed list of transactions for the selected month with corresponding color-coded indicators.

---

## 🚀 How to Run the Project

1.  Clone this repository:
    ```bash
    git clone [https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY_NAME.git](https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPOSITORY_NAME.git)
    ```
2.  Open the project in **Android Studio** (Koala/Ladybug or newer).
3.  Let Gradle sync finish.
4.  Run on an Android Virtual Device (AVD) or a physical Android phone (API 21+).

---

## 📄 License
This project is licensed under the MIT License - see the LICENSE file for details.
