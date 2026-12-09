# Final Exam Application Documentation

## 1. Cover Page
- **Subject:** Mobile Application Development
- **Approved Capstone Title:** GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta
- **Group Number:** Group 1 *(Update with official group number if needed, e.g., Group01)*
- **Section:** `[Insert Section, e.g., DIT 3-X]`
- **Instructor:** `[Insert Instructor Name]`
- **Members:**
  - Balgemino, Raffy L.
  - Bermas, Joshua Aaron D.
  - Masilang, Ian Christopher D.
  - Matias, Eugene Gabriel C.
  - Pegarro, Sapphaira Clhoe M.
- **Submission Date:** On or before December 15, 2026
- **Demonstration Date:** December 16, 2026

---

## 2. Application Overview
**GTTMS (Garbage Truck Tracking and Management System — Functional Mobile Prototype)** translates three core operational features from our approved Capstone System into a standalone, offline-friendly Android application built with **Kotlin** and **XML (`LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`)**.

- **Target Users:** Residents/compound homeowners along West Bank Road (Barangay San Andres, Cainta, Rizal) and garbage collection truck drivers/dispatchers.
- **Technical Scope:** Single-screen XML layout (`activity_main.xml`) connected to Kotlin logic (`MainActivity.kt` & `GttmsLogic.kt`) via `findViewById()` and `setOnClickListener`, strictly following the **Input–Process–Output (IPO)** model.

---

## 3. Implemented Functional Features

1. **Resident Set-Out & Schedule Verification (`buildScheduleSummary`)**
   - Helps West Bank Road households determine the exact garbage collection day, truck assignment, and set-out reminder based on their name, corridor pick-up spot (`A`–`E`), and waste type (`Nabubulok`, `Di-Nabubulok`, or `General`).
2. **Truck Arrival ETA & Proximity Alert (`computeEtaSummary`)**
   - Computes real-time Estimated Time of Arrival (ETA) in minutes from remaining corridor distance (`km`), truck speed (`km/h`), and remaining pick-up stops (`2 mins` service dwell time per stop), classifying proximity into *Immediate Set-Out Alert* (`<= 10 mins`), *Preparation Alert* (`11–20 mins`), or *Standby*.
3. **Driver Fill Level & Trash Density Forecast (`evaluateDensitySummary`)**
   - Accepts driver truck fill percentage (`0–100%`), completed pick-up spots (`0–5`), and round trips completed today, then computes remaining capacity, route completion percentage, an activity-based **Trash Density Score (`0.00–1.00`)**, and a dispatch recommendation.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` Fields) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` Display) |
| :--- | :--- | :--- | :--- |
| **1. Resident Set-Out & Schedule Verification** | `etResidentName`, `etPickupSpot`, `etWasteType` | Validates non-empty strings, maps pick-up spot (`A`–`E`) to West Bank Road landmarks, matches waste category (`Nabubulok` / `Di-Nabubulok` / `General`) to collection day and truck | `tvScheduleOutput` showing resident name, spot address, schedule window, truck ID, and set-out reminder |
| **2. Truck Arrival ETA & Proximity Alert** | `etDistanceKm`, `etTruckSpeedKmh`, `etRemainingStops` | Parses numeric inputs (`toDoubleOrNull`, `toIntOrNull`), validates `speed > 0` and non-negative values, computes `(distance / speed) * 60 + (stops * 2)` minutes, and classifies urgency threshold | `tvEtaOutput` displaying travel time, stop dwell buffer, total **ETA in minutes**, and **Proximity Status** |
| **3. Driver Fill Level & Trash Density Forecast** | `etFillPercent`, `etStopsCollected`, `etRoundTrips` | Validates `fill` (`0–100`), `stops` (`0–5`), `roundTrips` (`>= 0`), calculates remaining capacity (`100 - fill`), route `%`, weighted density score `0.00–1.00`, and unloading rule (`>= 90%`) | `tvDensityOutput` displaying truck load `%`, route progress, **Activity Trash Density Score**, and dispatch action |

---

## 5. Application Testing & Verification (`GttmsLogicTest.kt`)

| Test Case | Feature | Sample Input | Expected Output | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_scheduleSummary_processesValidInput` | Schedule Verification | `"Maria Santos"`, `"C"`, `"Nabubulok"` | Displays `Maria Santos`, `Cup Street`, and `Mon / Tue / Fri` | Passed (`testDebugUnitTest`) |
| `feature1_scheduleSummary_handlesEmptyInput` | Validation | `""`, `"C"`, `"General"` | Validation prompt (`Please fill in...`) | Passed (`testDebugUnitTest`) |
| `feature2_etaCalculation_triggersImmediateAlert` | ETA & Proximity | `"1.8"`, `"18"`, `"2"` | `10 Minutes` + `IMMEDIATE SET-OUT ALERT` | Passed (`testDebugUnitTest`) |
| `feature2_etaCalculation_rejectsZeroSpeed` | Validation | `"1.8"`, `"0"`, `"2"` | Error notice (`Speed must be greater than 0`) | Passed (`testDebugUnitTest`) |
| `feature3_densityEvaluation_computesLoadAndScore` | Fill & Density | `"50"`, `"2"`, `"1"` | `50% Full (50% Capacity Remaining)`, `2 of 5 stops (40%)`, `MODERATE DENSITY` | Passed (`testDebugUnitTest`) |
| `feature3_densityEvaluation_flagsFullLoadAtNinety` | Full Load Check | `"95"`, `"5"`, `"2"` | Flags `FULL LOAD — Proceed to dumpsite unloading` | Passed (`testDebugUnitTest`) |

---

## 6. Application Screenshots Checklist *(Attach before submitting PDF)*
1. Initial blank interface (`activity_main.xml` startup state)
2. Feature 1 sample input + dynamic `tvScheduleOutput`
3. Feature 2 sample input + dynamic `tvEtaOutput`
4. Feature 3 sample input + dynamic `tvDensityOutput`

---

## 7. Individual Member Contributions
*(Update exact breakdown as agreed by the group before PDF export)*
- **Balgemino, Raffy L.** — Requirements mapping, IPO logic verification & project documentation
- **Bermas, Joshua Aaron D.** — XML layout structuring (`activity_main.xml`) & logo asset preparation
- **Masilang, Ian Christopher D.** — Kotlin `MainActivity.kt` event handling (`findViewById` & `setOnClickListener`)
- **Matias, Eugene Gabriel C.** — Data processing logic (`GttmsLogic.kt`) & input validation
- **Pegarro, Sapphaira Clhoe M.** — Unit test verification (`GttmsLogicTest.kt`), QA testing & screenshots

---

## 8. Submission Naming Reminders (From Exam Guidelines)
- Project Archive: `Group01_GTTMS_Project.zip` *(replace `01` with your assigned group number)*
- Documentation PDF: `Group01_GTTMS_Documentation.pdf` *(export this document with your device/emulator screenshots embedded)*
