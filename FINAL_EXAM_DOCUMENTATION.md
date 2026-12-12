# Group01_GTTMS_Documentation

## 1. Cover Page
- **Subject:** Mobile Application Development
- **Approved Capstone Title:** GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta
- **Group Number:** Group 01 *(Update with official group number if needed)*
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
**GTTMS (Garbage Truck Tracking and Management System Prototype)** is a single-screen Android Studio prototype developed strictly in **XML (`ScrollView`, `LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`)** and **Kotlin (`MainActivity.kt` using `findViewById()` and `setOnClickListener`)** following the **Input–Process–Output (IPO)** architecture required for the Mobile Application Development Final Exam.

- **Purpose:** Demonstrates three practical waste-collection workflows along **West Bank Road, Barangay San Andres, Cainta, Rizal**: onboarding residents to pick-up spots, estimating truck arrival time (ETA), and evaluating truck fill load and waste density.
- **Intended Users:** West Bank Road residents/households, garbage collection truck drivers, and Barangay San Andres sanitation personnel.

---

## 3. Implemented Functional Features

1. **Resident Registration (`GttmsLogic.registerResident`)**
   - Accepts resident name, pick-up spot code (`A`–`E`), and an 11-digit Philippine mobile number (`09...`), validates inputs, maps the spot code to its West Bank Road landmark, and generates a resident arrival-alert profile summary.
2. **Collection Arrival Estimator / ETA (`GttmsLogic.calculateTruckEta`)**
   - Accepts the truck's remaining distance (`km`) and traffic/stop delay (`minutes`), validates non-negative numeric input, computes estimated travel time (`18 km/h` corridor speed) plus delay, and outputs a dynamic set-out instruction (*Set out garbage bags now*, *Prepare waste bags*, or *Hold garbage inside property*).
3. **Truck Load & Waste Density Check (`GttmsLogic.evaluateTruckLoad`)**
   - Accepts current truck fill percentage (`0`–`100%`) and completed round trips today, calculates remaining free truck capacity (`100 - fillPercent`), classifies waste density (*Low*, *Moderate*, *High*, *Critical / Near Full*), and outputs dispatch advice.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` IDs) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` ID) |
| :--- | :--- | :--- | :--- |
| **1. Resident Registration** | `etResidentName`, `etPickupSpot`, `etMobileNumber` | Trims inputs, maps Spot `A`–`E` to West Bank Rd. landmarks, checks 11-digit `09` mobile format (`registerResident`) | `tvResidentOutput` — Verified resident summary, landmark, and alert status |
| **2. Collection Arrival Estimator (ETA)** | `etDistanceKm`, `etStopDelayMinutes` | Parses decimals/integers, rejects negative or blank inputs, computes `(distanceKm / 18.0) * 60 + delay` (`calculateTruckEta`) | `tvEtaOutput` — Travel time, total ETA minutes, and curbside set-out action |
| **3. Truck Load & Waste Density** | `etTruckLoadPercent`, `etRoundTrips` | Validates fill `0..100` and trips `>= 0`, calculates `100 - fillPercent` free space and density tier (`evaluateTruckLoad`) | `tvLoadOutput` — Fill %, free space, round trips, density tier, dispatch advice |

---

## 5. Application Screenshots
*(Run `GTTMS-FinalExam` on your Android Emulator or smartphone and paste screenshots below before exporting to PDF.)*

- **5.1 Initial Interface (Clean Single Screen):** `[Insert Screenshot Before Input]`
- **5.2 Feature 1 Input & Output (Resident Registration):** `[Insert Screenshot with Maria Santos / Spot C / 09171234567]`
- **5.3 Feature 2 & 3 Input & Output (ETA & Truck Load Summary):** `[Insert Screenshot with Distance 0.9 km, Delay 2 mins, Fill 50%, Trips 2]`
- **5.4 Validation Error Handling Output:** `[Insert Screenshot showing invalid Spot Z or Fill 120%]`

---

## 6. Source Code Overview & Testing Results (`GttmsLogicValidate.kt`)

- **Project Files:** `activity_main.xml` (single `ScrollView` + `LinearLayout`), `MainActivity.kt` (`findViewById()` & `setOnClickListener`), `GttmsLogic.kt` (IPO functions), and `GttmsLogicValidate.kt` (unit validation tests).
- **Gradle Verification:** `.\gradlew.bat assembleDebug testDebugUnitTest` — **BUILD SUCCESSFUL (0 failures, 6/6 unit tests passed)**.

| Test Case | Feature | Sample Input | Expected Output | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_registerResident_acceptsValidInputAndMapsSpot` | Registration | `"Maria Santos"`, `"c"`, `"09171234567"` | `success = true`, maps to `"Cup Street"` | Passed |
| `feature1_registerResident_rejectsInvalidSpotOrMobile` | Registration Error | Spot `"Z"`, Phone `"12345"` | `success = false`, clear error message | Passed |
| `feature2_calculateTruckEta_computesTravelPlusDelayAndAdvice` | ETA Estimator | `"0.9"`, `"2"` & `"6.0"`, `"5"` | `"5 minutes"` (`Set out...`), `"25 minutes"` (`Hold...`) | Passed |
| `feature2_calculateTruckEta_rejectsNegativeOrBlankInput` | ETA Error | `"-1.0"`, `""` | `success = false` | Passed |
| `feature3_evaluateTruckLoad_calculatesCapacityAndDensity` | Truck Load | `"50"`, `"2"` & `"90"`, `"3"` | `"50% free capacity"`, `"Critical / Near Full"` | Passed |
| `feature3_evaluateTruckLoad_validatesRangeAndTrips` | Load Error | `"120"`, `"-2"` | `success = false` | Passed |

---

## 7. Individual Member Contributions & 10-Minute Presentation Split (2 min / member)

| Member | Code Ownership (XML + Kotlin) | Live Explanation & Demo (~2 min each) |
| :--- | :--- | :--- |
| **1. Balgemino, Raffy L.** | `activity_main.xml` Header & Feature 1 UI (`etResidentName`, `etPickupSpot`, `etMobileNumber`, `btnRegisterResident`, `tvResidentOutput`) + `GttmsLogic.registerResident()` | Introduces GTTMS West Bank Road purpose, walks through Feature 1 XML + Kotlin, and live-demos Resident Registration (`Maria Santos`, `C`, `09171234567`). |
| **2. Bermas, Joshua Aaron D.** | Shared XML structure (`ScrollView`, `LinearLayout`, `bg_input.xml`, `bg_output.xml`, `bg_button_primary.xml`) & `MainActivity.onCreate` `findViewById()` setup | Explains how the single-screen `LinearLayout` XML follows the exam specification cleanly without multi-screen clutter and shows invalid input handling (`Spot Z`). |
| **3. Masilang, Ian Christopher D.** | Feature 2 UI (`etDistanceKm`, `etStopDelayMinutes`, `btnComputeEta`, `tvEtaOutput`) + `GttmsLogic.calculateTruckEta()` + `btnComputeEta.setOnClickListener` | Walks through ETA distance/speed math (`18 km/h`) and live-demos both urgent (`0.9 km`, `2 min`) and hold (`6.0 km`, `5 min`) ETA advisories. |
| **4. Matias, Eugene Gabriel C.** | Feature 3 UI (`etTruckLoadPercent`, `etRoundTrips`, `btnEvaluateLoad`, `tvLoadOutput`) + `GttmsLogic.evaluateTruckLoad()` + `btnEvaluateLoad.setOnClickListener` | Explains truck capacity math (`100 - fillPercent`), density classification tiers, and live-demos `50%` (Moderate) vs `90%` (Critical / Unload). |
| **5. Pegarro, Sapphaira Clhoe M.** | Unit Testing & Documentation (`GttmsLogicValidate.kt` all 6 JUnit validation tests + submission ZIP/PDF compilation) | Presents the 6 passing JUnit validation cases, walks through boundary validations, and summarizes project verification (`assembleDebug testDebugUnitTest`). |

---

## 8. References and Acknowledgments
- **Approved Capstone System:** *GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta* (Group 01 Research Manuscript).
- **Android Documentation:** Android Developers — `LinearLayout`, `EditText`, `Button`, `TextView`, `AppCompatActivity`, and `View.setOnClickListener` (https://developer.android.com/).
- **Prototype Repository:** https://github.com/MihoWyllt/GTTMS-FinalExam
