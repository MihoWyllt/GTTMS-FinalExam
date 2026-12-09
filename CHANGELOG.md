# Changelog — GTTMS Final Exam Prototype (`GTTMS-FinalExam`)

Version history for the **Mobile Application Development Final Exam Prototype** built strictly with **XML (`LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`)** and **Kotlin (`findViewById()`, `setOnClickListener`)** mirroring the full **GTTMS-APP** user experience.

- **Repository:** https://github.com/MihoWyllt/GTTMS-FinalExam
- **Local Project Path:** `C:\Users\Miho\AndroidStudioProjects\GTTMS-FinalExam`
- **Package ID:** `com.gttms.finalexam`

---

## [v0.5.0] — 2026-12-09
### Changed
- Rebuilt `activity_main.xml`, `MainActivity.kt`, and `GttmsLogic.kt` in pure XML + Kotlin so **every screen matches `GTTMS-APP`** (`Login`, `Sign-Up`, `Map`, `Schedule`, `Settings`, and Bottom Navigation Bar) across **Resident**, **Driver**, and **Guest** roles:
  1. **Registration (`Sign-Up`):** Supports registering both **Resident** and **Driver** accounts with `+63` mobile formatting and 4-box `4-Pin OTP` input.
  2. **Role-Based Login & Guest Mode (`Login`):** Role pills (`Resident / Guest` vs `Driver`), forgot-password prompt, credential verification for registered/demo accounts, and `Continue as Guest`.
  3. **Full `GTTMS-APP` Workspace (`Map`, `Schedule`, `Settings`):** Resident/Guest `Truck Details Pop-up`, Driver `Start Route` / `GPS Broadcast Active (5s)` / `Mark As Collected` / `Report Issue`, interactive 7-day `Schedule` / `Schedule/Routes`, role-specific `Settings` (with Guest `"Login to Access"` overlay, `Edit` profile dialog, and `Dark Mode`), and `Log Out`.
- Bundled `GTTMS-APP` vector icons (`ic_nav_map`, `ic_nav_schedule`, `ic_nav_settings`, `ic_play_arrow`, `ic_dropdown`, `ic_logout`, `route_line`) and `karla_regular.ttf` / `montserrat_regular.ttf` fonts.

---

## [v0.4.0] — 2026-12-09 (`74dc14a`)
### Changed
- Initial `#1113A2` Figma visual alignment pass for Login, Sign-Up, and single-card Truck ETA monitor.

---

## [v0.3.0] — 2026-12-09 (`111bfdb`)
### Added
- Added `CHANGELOG.md` and `FINAL_EXAM_DOCUMENTATION.md`.

---

## [v0.2.0] — 2026-12-09 (`079c74d`)
### Added
- Converted scaffold to pure XML `AppCompatActivity` (`androidx.appcompat:appcompat:1.7.0`), initial 3 IPO features, and 6 JUnit tests.

---

## [v0.1.0] — 2026-12-09 (`38983a3`)
### Added
- Initialized separate `GTTMS-FinalExam` Android Studio scaffold and created `MihoWyllt/GTTMS-FinalExam`.
