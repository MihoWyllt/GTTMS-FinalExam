# Changelog — GTTMS Final Exam Prototype (`GTTMS-FinalExam`)

Version history for the **Mobile Application Development Final Exam Prototype** built strictly with **XML (`LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`)** and **Kotlin (`findViewById()`, `setOnClickListener`)** following the **Input–Process–Output (IPO)** model.

- **Repository:** https://github.com/MihoWyllt/GTTMS-FinalExam
- **Local Project Path:** `C:\Users\Miho\AndroidStudioProjects\GTTMS-FinalExam`
- **Package ID:** `com.gttms.finalexam`

---

## [v0.3.0] — 2026-12-09
### Added
- Added `CHANGELOG.md` and `FINAL_EXAM_DOCUMENTATION.md` covering all required PDF documentation sections (Cover Page, Application Overview, Implemented Functional Features, IPO Table, Unit Test Cases, and Member Contributions).

---

## [v0.2.0] — 2026-12-09
### Added
- Removed Jetpack Compose dependencies and configured clean `AppCompatActivity` + XML Views (`androidx.appcompat:appcompat:1.7.0`, `androidx.core:core-ktx`).
- Built `res/layout/activity_main.xml` using `ScrollView` and `LinearLayout` with GTTMS logo (`gttms_logo_blue.png`), 9 `EditText` inputs, 4 `Button`s, and dynamic `TextView` output panels.
- Implemented all 3 Capstone-aligned IPO features in `GttmsLogic.kt` and wired XML-to-Kotlin events via `findViewById()` and `setOnClickListener` in `MainActivity.kt`:
  1. **Resident Set-Out & Schedule Verification**
  2. **Truck Arrival ETA & Proximity Alert**
  3. **Driver Fill Level & Trash Density Forecast**
- Added `GttmsLogicTest.kt` (6 unit tests) and verified `assembleDebug` + `testDebugUnitTest` pass cleanly.

---

## [v0.1.0] — 2026-12-09
### Added
- Initialized separate `GTTMS-FinalExam` Android Studio scaffold and created remote repository `MihoWyllt/GTTMS-FinalExam`.
