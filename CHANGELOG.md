# Changelog — GTTMS Final Exam Prototype (`GTTMS-FinalExam`)

Version history for the **Mobile Application Development Final Exam Prototype** built strictly with a single-screen **XML `LinearLayout`** (`EditText`, `Button`, `TextView`) and **Kotlin** (`findViewById()`, `setOnClickListener`) following the **Input–Process–Output (IPO)** model and Final Exam PDF instructions.

- **Repository:** https://github.com/MihoWyllt/GTTMS-FinalExam
- **Local Project Path:** `C:\Users\Miho\AndroidStudioProjects\GTTMS-FinalExam`
- **Package ID:** `com.gttms.finalexam`

---

## [v1.0.0] — 2026-12-11
### Changed
- Replaced the multi-section `GTTMS-APP` replica layout and unused Figma drawables/fonts with a clean, single-screen **`ScrollView` -> `LinearLayout`** UI (`activity_main.xml`) modeled directly on the Final Exam PDF reference (`Q-TRACK`):
  1. **Feature 1 — Resident Registration (`GttmsLogic.registerResident`)**: `etResidentName`, `etPickupSpot`, `etMobileNumber`, `btnRegisterResident`, `tvResidentOutput`.
  2. **Feature 2 — Collection Arrival Estimator (`GttmsLogic.calculateTruckEta`)**: `etDistanceKm`, `etStopDelayMinutes`, `btnComputeEta`, `tvEtaOutput`.
  3. **Feature 3 — Truck Load & Waste Density Check (`GttmsLogic.evaluateTruckLoad`)**: `etTruckLoadPercent`, `etRoundTrips`, `btnEvaluateLoad`, `tvLoadOutput`.
- Simplified `MainActivity.kt` (~60 lines of clean `findViewById()` and `setOnClickListener` bindings) and rewrote `GttmsLogicValidate.kt` (6/6 JUnit tests passing).
- Updated `FINAL_EXAM_DOCUMENTATION.md` and `Group01_GTTMS_Documentation` (Google Docs) to match the clean PDF-compliant prototype.

---

## Earlier Iterations (`v0.1.0`–`v0.5.0`)
- Previous experimental builds (`v0.4.0`–`v0.5.0`) explored full `GTTMS-APP` multi-tab UI replication in XML; simplified cleanly in **`v1.0.0`** to strictly match the Final Exam single-screen IPO rubric.
