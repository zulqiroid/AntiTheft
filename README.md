# 🔐 Anti-Theft Android App

### Intelligent Device Protection System

A modern Android application built with **Jetpack Compose, Clean Architecture, and Koin**, designed to protect user devices using **sensor-driven detection and system-level event handling**.

---

## 📌 Overview

This application continuously monitors device conditions using multiple detection strategies.
When suspicious activity is detected, a high-priority alarm is triggered that can only be dismissed through a **verified system interaction (lock → unlock)**.

The project focuses on **real-world reliability**, minimizing false positives using **state management, stability checks, and debouncing techniques**.

---

## 🎯 Core Features

### 📱 Pocket Removal Detection

* Uses **Proximity Sensor**
* Implements **arming mechanism**
* Applies **time-based stability validation**
* Prevents false triggers caused by noise or quick sensor changes

---

### 🔌 Charger Removal Detection

* Listens to **system broadcast events**
* Activates only when device is charging (armed state)
* Triggers alarm when charger is unplugged

---

### 📳 Motion Detection

* Uses **Accelerometer Sensor**
* Includes:

    * Threshold-based detection
    * Debounce logic
* Filters out minor or accidental movements

---

### 🚨 Alarm System

* Uses **MediaPlayer with USAGE_ALARM**
* Continuous **vibration feedback**
* Ensures **single active alarm instance**
* Dynamically updates notification state

---

### 🔐 Secure Alarm Dismissal

Alarm can ONLY be stopped via:

✔ Lock device → Unlock device

Implementation:

* `ACTION_SCREEN_OFF`
* `ACTION_USER_PRESENT`

Ensures:

* No in-app bypass
* No custom authentication shortcuts
* System-level verification

---

### 🔄 Foreground Service

* Runs independently of UI lifecycle
* Uses `START_STICKY` for resilience
* Keeps monitoring active even when app is closed
* Restores active modes using **DataStore**
* Lifecycle-safe using **CoroutineScope**

---

## 🏗️ Architecture

The project follows **Clean Architecture principles** with clear separation of concerns.

```id="arch123"
presentation/
    ├── main/
    │   ├── components/
    │   ├── screen/
    │   ├── viewModel/
    │   ├── states/
    │   └── events/
    │
    ├── splash/
    │   ├── components/
    │   ├── screen/
    │   ├── viewModel/
    │   ├── states/
    │   └── events/
    │
    ├── navigation/
    ├── components/   // shared UI
    └── theme/

domain/
    ├── models/
    ├── repository/
    └── usecases/

data/
    ├── detectors/
    ├── alarm/
    ├── services/
    ├── local/
    └── repository/

di/
    └── modules/
```

---

## 🧩 Detection System Design

Each detection mechanism is implemented as an independent module:

* `ChargerDetector`
* `MotionDetector`
* `PocketDetector`
* `LockMonitor`

### Design Benefits:

* Separation of responsibilities
* Improved maintainability
* Easier debugging and scaling
* Cleaner service orchestration

---

## ⚙️ Service Design

`AntiTheftService` acts as a central orchestrator.

Responsibilities:

* Manage active detection modes
* Coordinate detectors
* Trigger and stop alarm
* Maintain notification state

All detection logic is delegated to dedicated detector classes.

---

## 🎨 UI & UX

* Built using **Jetpack Compose (Material 3)**
* Card-based interaction design
* Real-time state reflection
* Smooth animations and transitions
* Dark theme optimized for security-focused apps

---

## 🛠️ Technology Stack

| Category        | Technology                |
| --------------- | ------------------------- |
| Language        | Kotlin                    |
| UI              | Jetpack Compose           |
| DI              | Koin                      |
| Persistence     | DataStore                 |
| Background Work | Foreground Service        |
| Sensors         | Proximity, Accelerometer  |
| System Events   | Broadcast Receivers       |
| Audio           | MediaPlayer (Alarm Usage) |
| Vibration       | Vibrator API              |

---

## 🧠 Engineering Highlights

* ✔ Clean Architecture implementation
* ✔ Feature-oriented presentation layer
* ✔ Dependency Injection using Koin
* ✔ Lifecycle-aware foreground service
* ✔ Time-based stability logic for sensors
* ✔ Debounce mechanisms for motion detection
* ✔ Modular detector pattern
* ✔ System-level security handling

---

## ⚙️ Setup

1. Clone the repository:

```bash id="clone123"
git clone https://github.com/yourusername/anti-theft-app.git
```

2. Open in Android Studio

3. Run on a **physical device** (required for sensors)

---

## 🔐 Permissions

* Foreground Service
* Post Notifications
* Vibrate
* Sensor access (implicit)

---

## 🚧 Future Improvements

* Sensitivity control for detection modes
* Boot receiver for automatic service restart
* Custom alarm tones
* Material You dynamic theming
* Detection event logging

---

## 👨‍💻 Author

**Muhammad Zulqarnain**
Android Developer

---

## 📌 Final Notes

This project demonstrates:

* Practical Android system handling
* Sensor-based detection logic
* Scalable architecture design
* Focus on reliability and user experience

---

> Built with emphasis on performance, stability, and professional engineering practices.
