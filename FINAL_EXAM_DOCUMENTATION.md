# Group01_GTTMS_Documentation

## 1. Cover Page

| Field | Details |
| :--- | :--- |
| **Subject** | Mobile Application Development |
| **Approved Capstone Title** | GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta |
| **Prototype Name** | GTTMS Final Exam Prototype (`com.gttms.finalexam`) |
| **Group Number** | Group 01 |
| **Section** | `[Insert Section, e.g., DIT 3-1]` |
| **Instructor** | `[Insert Instructor Name]` |
| **Group Members** | Balgemino, Raffy L.; Bermas, Joshua Aaron D.; Masilang, Ian Christopher D.; Matias, Eugene Gabriel C.; Pegarro, Sapphaira Clhoe M. |
| **Submission Date** | On or before December 15, 2026 |
| **Demonstration Date** | December 16, 2026 |

---

## 2. Application Overview

**GTTMS (Real-Time Garbage Truck Tracking and Management System Prototype)** is a single-screen Android Studio application developed strictly using **XML (`ScrollView`, `LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`)** and **Kotlin (`MainActivity.kt` using `findViewById()` and `setOnClickListener`)** in compliance with the Mobile Application Development Final Examination **Input–Process–Output (IPO)** architecture.

The prototype addresses everyday waste-collection coordination challenges along **West Bank Road, Barangay San Andres, Cainta, Rizal** through three focused workflows: registering households to designated curbside pick-up spots, estimating remaining garbage truck arrival time (ETA) with timely bag set-out instructions, and evaluating current truck load capacity and waste density for dispatch decisions. Its intended users are West Bank Road residents and households, garbage collection truck drivers, and Barangay San Andres sanitation personnel.

---

## 3. Implemented Functional Features

### 3.1 Resident Registration (`GttmsLogic.registerResident`)

This feature accepts a resident's full name, a pick-up spot code (`A` to `E`), and an 11-digit Philippine mobile number starting with `09`. After trimming whitespace and normalizing the spot code to uppercase, the Kotlin logic maps the code to its corresponding West Bank Road landmark (`A` = Floodway Bridge Entry, `B` = San Andres Gate 2, `C` = Cup Street, `D` = Creamer Street, `E` = Sitio Victoria Turnaround, Cainta), rejects blank names, invalid spot codes, or malformed mobile numbers, and outputs a verified resident alert registration summary.

### 3.2 Collection Arrival Estimator (`GttmsLogic.calculateTruckEta`)

This feature accepts the collection truck's remaining distance in kilometers and any expected stop or traffic delay in minutes. Upon validating that both numbers are non-negative numeric values, the logic computes travel time using an average `18 km/h` (`0.3 km/min`) West Bank Road corridor speed plus the stop delay, then generates an actionable curbside instruction: **Set out garbage bags now** for `<= 5 minutes`, **Prepare waste bags** for `<= 15 minutes`, or **Hold garbage inside property** for longer delays to prevent uncollected curbside litter.

### 3.3 Truck Load & Waste Density Check (`GttmsLogic.evaluateTruckLoad`)

This feature accepts the truck's current fill percentage (`0` to `100%`) and the number of completed collection round trips (`>= 0`). It calculates remaining free truck capacity (`100 - fillPercent`), classifies waste density as **Low Waste Density** (`< 30%`), **Moderate Waste Density** (`30%–59%`), **High Waste Density** (`60%–84%`), or **Critical / Near Full** (`>= 85%`), and advises drivers and sanitation staff whether to continue West Bank Road collection or proceed immediately to dumpsite unloading.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` IDs) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` ID) |
| :--- | :--- | :--- | :--- |
| **1. Resident Registration** | `etResidentName`, `etPickupSpot`, `etMobileNumber` | Trims inputs, maps Spot `A`–`E` to West Bank Road landmarks, and validates 11-digit `09` mobile numbers (`registerResident`). | `tvResidentOutput` — Verified resident name, pick-up spot landmark, mobile number, and alert status. |
| **2. Collection Arrival Estimator (ETA)** | `etDistanceKm`, `etStopDelayMinutes` | Parses decimal distance and integer delay, rejects negative or blank inputs, and computes `(distanceKm / 18.0) * 60 + delay` (`calculateTruckEta`). | `tvEtaOutput` — Travel time, delay breakdown, total ETA in minutes, and curbside set-out action. |
| **3. Truck Load & Waste Density Check** | `etTruckLoadPercent`, `etRoundTrips` | Validates fill `0..100` and trips `>= 0`, calculates remaining `100 - fillPercent` space, and assigns waste density tier (`evaluateTruckLoad`). | `tvLoadOutput` — Fill percentage, free space, round trips, density classification, and dispatch advice. |

---

## 5. Application Screenshots

Run `GTTMS-FinalExam` on an Android Emulator or physical Android device and place captured screenshots inside the corresponding table rows below before exporting to PDF.

| No. | Test Scenario & Sample Inputs | Screenshot Placeholder |
| :--- | :--- | :--- |
| **5.1** | **Initial Interface (Clean Single Screen)** — Default view showing header logo, empty fields, and default output placeholders. | `[Paste Screenshot 5.1 Here]` |
| **5.2** | **Feature 1 Output (Resident Registration)** — Resident Name: `Maria Santos`, Spot: `C`, Mobile: `09171234567` mapped to `Cup Street, West Bank Rd.`. | `[Paste Screenshot 5.2 Here]` |
| **5.3** | **Features 2 & 3 Output (ETA & Truck Load)** — Distance: `0.9`, Delay: `2` (`5 minutes` ETA); Truck Fill: `50`, Trips: `2` (`50% free capacity`, `Moderate Waste Density`). | `[Paste Screenshot 5.3 Here]` |
| **5.4** | **Input Validation Handling** — Error output triggered by invalid Spot `Z`, invalid phone `12345`, negative distance `-1.0`, or Fill `120%`. | `[Paste Screenshot 5.4 Here]` |

---

## 6. Source Code Overview & Testing Results (`GttmsLogicValidate.kt`)

The prototype is organized into four core source files: `app/src/main/res/layout/activity_main.xml` (306 lines defining the `ScrollView`, header, input fields, action buttons, and dynamic output containers), `MainActivity.kt` (62 lines binding views with `findViewById()` and handling button clicks with `setOnClickListener`), `GttmsLogic.kt` (118 lines implementing `IpoResult`, `registerResident`, `calculateTruckEta`, and `evaluateTruckLoad`), and `GttmsLogicValidate.kt` (71 lines containing six JUnit 4 validation tests). Verified via `.\gradlew.bat testDebugUnitTest assembleDebug` with zero build errors and all 6 unit tests passing.

| Test Method (`GttmsLogicValidate.kt`) | Feature | Sample Test Inputs | Expected Validation Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_registerResident_acceptsValidInputAndMapsSpot` | Registration | `"Maria Santos"`, `"c"`, `"09171234567"` | `success = true`, maps to `"Cup Street"` | Passed |
| `feature1_registerResident_rejectsInvalidSpotOrMobile` | Registration Validation | Spot `"Z"` / Mobile `"12345"` | `success = false`, descriptive validation message | Passed |
| `feature2_calculateTruckEta_computesTravelPlusDelayAndAdvice` | ETA Estimator | `"0.9"`, `"2"` & `"6.0"`, `"5"` | `"5 minutes"` (`Set out...`), `"25 minutes"` (`Hold garbage...`) | Passed |
| `feature2_calculateTruckEta_rejectsNegativeOrBlankInput` | ETA Validation | `"-1.0"`, `"2"` & `""`, `"2"` | `success = false`, descriptive error message | Passed |
| `feature3_evaluateTruckLoad_calculatesCapacityAndDensity` | Truck Load | `"50"`, `"2"` & `"90"`, `"3"` | `"50% free capacity"` (`Moderate`), `"Critical / Near Full"` | Passed |
| `feature3_evaluateTruckLoad_validatesRangeAndTrips` | Truck Load Validation | `"120"`, `"1"` & `"40"`, `"-2"` | `success = false`, descriptive range error | Passed |

---

## 7. Individual Member Contributions & 10-Minute Presentation Split

Each group member is assigned roughly two minutes during the December 16, 2026 demonstration to walk through both their XML layout components and corresponding Kotlin implementation.

| Member | XML Ownership (`activity_main.xml`) | Kotlin & Validation Ownership | Live Demo & Explanation (~2 min) |
| :--- | :--- | :--- | :--- |
| **1. Balgemino, Raffy L.** | Header (`lines 16–45`: `ivHeaderLogo`, `tvAppTitle`, `tvAppSubtitle`) & Feature 1 UI (`lines 46–147`: `etResidentName`, `etPickupSpot`, `etMobileNumber`, `btnRegisterResident`, `tvResidentOutput`) | `GttmsLogic.kt` (`lines 5–48`: `IpoResult`, `pickupLandmarks`, `registerResident`) & `MainActivity.kt` (`lines 34–42`) | Introduces GTTMS West Bank Road objectives, explains Feature 1 XML/Kotlin integration, and demonstrates `Maria Santos / C / 09171234567`. |
| **2. Bermas, Joshua Aaron D.** | Root single-screen container (`lines 1–15`: `ScrollView`, `LinearLayout`) & shared drawable resources (`bg_input.xml`, `bg_output.xml`, `bg_button_primary.xml`) | `MainActivity.kt` (`lines 9–33`: `onCreate`, `setContentView`, `findViewById()` setup) | Explains how the single-screen `LinearLayout` satisfies exam rules cleanly and demonstrates invalid spot (`Z`) and phone (`12345`) handling. |
| **3. Masilang, Ian Christopher D.** | Feature 2 UI (`lines 148–226`: `etDistanceKm`, `etStopDelayMinutes`, `btnComputeEta`, `tvEtaOutput`) | `GttmsLogic.kt` (`lines 50–80`: `calculateTruckEta`) & `MainActivity.kt` (`lines 44–51`) | Explains ETA speed math (`18 km/h`), delay addition, and live-demos urgent (`0.9 km`, `2 min`) versus hold (`6.0 km`, `5 min`) advisories. |
| **4. Matias, Eugene Gabriel C.** | Feature 3 UI (`lines 227–305`: `etTruckLoadPercent`, `etRoundTrips`, `btnEvaluateLoad`, `tvLoadOutput`) | `GttmsLogic.kt` (`lines 82–117`: `evaluateTruckLoad`) & `MainActivity.kt` (`lines 53–60`) | Explains remaining space calculation (`100 - fillPercent`), waste density tiers, and live-demos `50%` (Moderate) vs `90%` (Critical). |
| **5. Pegarro, Sapphaira Clhoe M.** | Overall layout consistency review (`activity_main.xml` IDs and visual alignment) | `GttmsLogicValidate.kt` (`lines 1–71`: all 6 JUnit 4 validation tests), `FINAL_EXAM_DOCUMENTATION.md`, & submission packaging | Presents the 6 passing validation tests in `GttmsLogicValidate.kt`, walks through boundary assertions, and summarizes submission verification. |

---

## 8. References and Acknowledgments

Group 01 Research Manuscript. *GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta*. Polytechnic University of the Philippines.

Android Developers Documentation. *View Layouts (`LinearLayout`, `ScrollView`), Core Widgets (`EditText`, `Button`, `TextView`), `AppCompatActivity`, and `View.setOnClickListener`*. https://developer.android.com/

GTTMS Final Exam Prototype Source Repository. *Group 01 Mobile Application Development Prototype (`GTTMS-FinalExam`)*. https://github.com/MihoWyllt/GTTMS-FinalExam
