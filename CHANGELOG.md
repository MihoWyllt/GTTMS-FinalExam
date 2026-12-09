# Changelog — GTTMS Final Exam Prototype (`GTTMS-FinalExam`)

Version history for the **Mobile Application Development Final Exam Prototype** built strictly with **XML (`LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`)** and **Kotlin (`findViewById()`, `setOnClickListener`)** following the **Input–Process–Output (IPO)** model while matching the visual design of `GTTMS-APP`.

- **Repository:** https://github.com/MihoWyllt/GTTMS-FinalExam
- **Local Project Path:** `C:\Users\Miho\AndroidStudioProjects\GTTMS-FinalExam`
- **Package ID:** `com.gttms.finalexam`

---

## [v0.4.0] — 2026-12-09
### Changed
- Redesigned `activity_main.xml` and `MainActivity.kt` to match the `#1113A2` GTTMS-APP Figma UI using pure single-Activity XML `LinearLayout` sections (`sectionLogin`, `sectionSignUp`, `sectionTracker`), bundled white `gttms_logo.png`, `map_bg.png`, rounded white pill inputs (`bg_figma_pill_input.xml`), and Figma-styled buttons (`bg_figma_auth_btn.xml`).
- Updated the 3 Final Exam IPO features in `GttmsLogic.kt` and `GttmsLogicTest.kt`:
  1. **Resident Registration (`Sign-Up`)** with `+63` mobile, password match, and 4-Pin OTP validation
  2. **Role-Based User Login (`Login`)** supporting registered accounts, demo Resident/Driver accounts, and Guest Mode
  3. **Truck Arrival ETA & Set-Out Monitor** modeled after the GTTMS `Truck Details Pop-up` card
- Updated `FINAL_EXAM_DOCUMENTATION.md` with the 5-member 10-minute presentation breakdown matching the research study roles.

---

## [v0.3.0] — 2026-12-09 (`111bfdb`)
### Added
- Added `CHANGELOG.md` and `FINAL_EXAM_DOCUMENTATION.md`.

---

## [v0.2.0] — 2026-12-09 (`079c74d`)
### Added
- Converted scaffold to pure XML `AppCompatActivity` (`androidx.appcompat:appcompat:1.7.0`), initial 3 IPO features, and 6 JUnit tests (`assembleDebug` + `testDebugUnitTest` verified).

---

## [v0.1.0] — 2026-12-09 (`38983a3`)
### Added
- Initialized separate `GTTMS-FinalExam` Android Studio scaffold and created `MihoWyllt/GTTMS-FinalExam`.
