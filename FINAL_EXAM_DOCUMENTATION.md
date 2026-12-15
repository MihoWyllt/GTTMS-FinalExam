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

This feature accepts the collection truck's remaining distance in kilometers and any expected stop or traffic delay in minutes. Upon validating that both numbers are non-negative numeric values, the logic computes travel time using an average `18 km/h` (`0.3 km/min`) West Bank Road corridor speed plus the stop delay, then generates an actionable curbside instruction: **Set out garbage bags now** for 5 minutes or less, **Prepare waste bags** for 6 to 15 minutes, or **Hold garbage inside property** for longer delays to prevent uncollected curbside litter.

### 3.3 Truck Load & Waste Density Check (`GttmsLogic.evaluateTruckLoad`)

This feature accepts the truck's current fill percentage (`0` to `100%`) and the number of completed collection round trips (`>= 0`). It calculates remaining free truck capacity (`100 - fillPercent`), classifies waste density as **Low Waste Density** (below `30%`), **Moderate Waste Density** (`30%` to `59%`), **High Waste Density** (`60%` to `84%`), or **Critical / Near Full** (`85%` and above), and advises drivers and sanitation staff whether to continue West Bank Road collection or proceed immediately to dumpsite unloading.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` IDs) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` ID) |
| :--- | :--- | :--- | :--- |
| **1. Resident Registration** | `etResidentName`, `etPickupSpot`, `etMobileNumber` | Trims inputs, maps Spot `A`–`E` to West Bank Road landmarks, and validates 11-digit `09` mobile numbers (`registerResident`). | `tvResidentOutput` — Verified resident name, pick-up spot landmark, mobile number, and alert status. |
| **2. Collection Arrival Estimator (ETA)** | `etDistanceKm`, `etStopDelayMinutes` | Parses decimal distance and integer delay, rejects negative or blank inputs, and computes `(distanceKm / 18.0) * 60 + delay` (`calculateTruckEta`). | `tvEtaOutput` — Travel time, delay breakdown, total ETA in minutes, and curbside set-out action. |
| **3. Truck Load & Waste Density Check** | `etTruckLoadPercent`, `etRoundTrips` | Validates fill `0..100` and trips `>= 0`, calculates remaining `100 - fillPercent` space, and assigns waste density tier (`evaluateTruckLoad`). | `tvLoadOutput` — Fill percentage, free space, round trips, density classification, and dispatch advice. |

---

## 5. Application Screenshots

Screenshots captured from `GTTMS-FinalExam` running on an Android Emulator (`Medium_Phone_API_37.0`) verifying initial layout, Feature 1, Features 2 and 3, and input validation handling are presented below.

| No. | Test Scenario & Sample Inputs | Captured Screenshot |
| :--- | :--- | :--- |
| **5.1** | **Initial Interface (Clean Single Screen)** — Default view showing header logo, empty fields, and default output placeholders. | ![Screenshot 5.1](screenshots/screenshot_5_1.png) |
| **5.2** | **Feature 1 Output (Resident Registration)** — Resident Name: `Maria Santos`, Spot: `C`, Mobile: `09171234567` mapped to `Cup Street, West Bank Rd.`. | ![Screenshot 5.2](screenshots/screenshot_5_2.png) |
| **5.3** | **Features 2 & 3 Output (ETA & Truck Load)** — Distance: `0.9`, Delay: `2` (`5 minutes` ETA); Truck Fill: `50`, Trips: `2` (`50% free capacity`, `Moderate Waste Density`). | ![Screenshot 5.3](screenshots/screenshot_5_3.png) |
| **5.4** | **Input Validation Handling** — Validation errors triggered across Features 1–3 by invalid Spot `Z`, blank distance, and Truck Fill `120%`. | ![Screenshot 5.4](screenshots/screenshot_5_4.png) |

---

## 6. Source Code Overview & Testing Results (`GttmsLogicValidate.kt`)

The prototype is organized into four core source files: `app/src/main/res/layout/activity_main.xml` (306 lines defining the `ScrollView`, header, input fields, action buttons, and dynamic output containers), `MainActivity.kt` (62 lines binding views with `findViewById()` and handling button clicks with `setOnClickListener`), `GttmsLogic.kt` (118 lines implementing `IpoResult`, `registerResident`, `calculateTruckEta`, and `evaluateTruckLoad`), and `GttmsLogicValidate.kt` (71 lines containing six JUnit 4 validation tests), supported by three XML shape drawables (`bg_input.xml`, `bg_output.xml`, `bg_button_primary.xml`). Verified via `.\gradlew.bat testDebugUnitTest assembleDebug` with zero build errors and all 6 unit tests passing.

| Test Method (`GttmsLogicValidate.kt`) | Feature | Sample Test Inputs | Expected Validation Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_registerResident_acceptsValidInputAndMapsSpot` | Registration | `"Maria Santos"`, `"c"`, `"09171234567"` | `success = true`, maps to `"Cup Street"` | Passed |
| `feature1_registerResident_rejectsInvalidSpotOrMobile` | Registration Validation | Spot `"Z"` / Mobile `"12345"` | `success = false`, descriptive validation message | Passed |
| `feature2_calculateTruckEta_computesTravelPlusDelayAndAdvice` | ETA Estimator | `"0.9"`, `"2"` & `"6.0"`, `"5"` | `"5 minutes"` (`Set out...`), `"25 minutes"` (`Hold garbage...`) | Passed |
| `feature2_calculateTruckEta_rejectsNegativeOrBlankInput` | ETA Validation | `"-1.0"`, `"2"` & `""`, `"2"` | `success = false`, descriptive error message | Passed |
| `feature3_evaluateTruckLoad_calculatesCapacityAndDensity` | Truck Load | `"50"`, `"2"` & `"90"`, `"3"` | `"50% free capacity"` (`Moderate`), `"Critical / Near Full"` | Passed |
| `feature3_evaluateTruckLoad_validatesRangeAndTrips` | Truck Load Validation | `"120"`, `"1"` & `"40"`, `"-2"` | `success = false`, descriptive range error | Passed |

---

## 7. Individual Member Contributions, Presentation Split & Source Code per Member

Each group member is assigned roughly two minutes during the December 16, 2026 demonstration to walk through both their XML layout components and corresponding Kotlin implementation. Complete source code listings per member are provided in Subsections 7.1 through 7.5 below.

| Member | XML Ownership (`activity_main.xml`) | Kotlin & Validation Ownership | Live Demo & Explanation (~2 min) |
| :--- | :--- | :--- | :--- |
| **1. Balgemino, Raffy L.** | Header (`lines 16–45`: `ivHeaderLogo`, `tvAppTitle`, `tvAppSubtitle`) & Feature 1 UI (`lines 46–147`: `etResidentName`, `etPickupSpot`, `etMobileNumber`, `btnRegisterResident`, `tvResidentOutput`) | `GttmsLogic.kt` (`lines 1–48`: `IpoResult`, `pickupLandmarks`, `registerResident`) & `MainActivity.kt` (`lines 34–42`) | Introduces GTTMS West Bank Road objectives, explains Feature 1 XML/Kotlin integration, and demonstrates `Maria Santos / C / 09171234567`. |
| **2. Bermas, Joshua Aaron D.** | Root single-screen container (`lines 1–15` & `305–306`: `ScrollView`, `LinearLayout`) & shared drawable resources (`bg_input.xml`, `bg_output.xml`, `bg_button_primary.xml`) | `MainActivity.kt` (`lines 1–33` & `61–62`: `onCreate`, `setContentView`, `findViewById()` setup) | Explains how the single-screen `LinearLayout` satisfies exam rules cleanly and demonstrates invalid spot (`Z`) and phone (`12345`) handling. |
| **3. Masilang, Ian Christopher D.** | Feature 2 UI (`lines 148–226`: `etDistanceKm`, `etStopDelayMinutes`, `btnComputeEta`, `tvEtaOutput`) | `GttmsLogic.kt` (`lines 50–80`: `calculateTruckEta`) & `MainActivity.kt` (`lines 44–51`) | Explains ETA speed math (`18 km/h`), delay addition, and live-demos urgent (`0.9 km`, `2 min`) versus hold (`6.0 km`, `5 min`) advisories. |
| **4. Matias, Eugene Gabriel C.** | Feature 3 UI (`lines 227–304`: `etTruckLoadPercent`, `etRoundTrips`, `btnEvaluateLoad`, `tvLoadOutput`) | `GttmsLogic.kt` (`lines 82–118`: `evaluateTruckLoad`) & `MainActivity.kt` (`lines 53–60`) | Explains remaining space calculation (`100 - fillPercent`), waste density tiers, and live-demos `50%` (Moderate) vs `90%` (Critical). |
| **5. Pegarro, Sapphaira Clhoe M.** | Overall layout consistency review (`activity_main.xml` IDs and visual alignment) | `GttmsLogicValidate.kt` (`lines 1–71`: all 6 JUnit 4 validation tests), `FINAL_EXAM_DOCUMENTATION.md`, & submission packaging | Presents the 6 passing validation tests in `GttmsLogicValidate.kt`, walks through boundary assertions, and summarizes submission verification. |

### 7.1 Member 1 Source Code — Balgemino, Raffy L.

**Assigned Files & Line Ranges:** `app/src/main/res/layout/activity_main.xml` (`lines 16–147`), `app/src/main/kotlin/com/gttms/finalexam/GttmsLogic.kt` (`lines 1–48`), and `app/src/main/kotlin/com/gttms/finalexam/MainActivity.kt` (`lines 34–42`).

**XML Layout (`activity_main.xml`, lines 16–147):**

```xml
        <!-- Header matching the clean Q-TRACK reference layout -->
        <ImageView
            android:id="@+id/ivHeaderLogo"
            android:layout_width="110dp"
            android:layout_height="44dp"
            android:layout_gravity="center_horizontal"
            android:contentDescription="GTTMS Logo"
            android:scaleType="fitCenter"
            android:src="@drawable/gttms_logo_blue" />

        <TextView
            android:id="@+id/tvAppTitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center_horizontal"
            android:layout_marginTop="4dp"
            android:text="GTTMS"
            android:textColor="#000000"
            android:textSize="22sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvAppSubtitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center_horizontal"
            android:text="West Bank Road Trash Tracking Prototype"
            android:textColor="#4B5563"
            android:textSize="12sp" />

        <!-- =============================================================== -->
        <!-- FEATURE 1: RESIDENT REGISTRATION                                -->
        <!-- =============================================================== -->
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="1. Resident registration"
            android:textColor="#000000"
            android:textSize="16sp"
            android:textStyle="bold" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Resident name"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etResidentName"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., Maria Santos"
            android:inputType="textPersonName"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Pick-up spot (A to E)"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etPickupSpot"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., C"
            android:inputType="textCapCharacters"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Mobile number"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etMobileNumber"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., 09171234567"
            android:inputType="phone"
            android:maxLength="11"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <Button
            android:id="@+id/btnRegisterResident"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="12dp"
            android:background="@drawable/bg_button_primary"
            android:stateListAnimator="@null"
            android:text="SHOW RESIDENT INFORMATION"
            android:textColor="#FFFFFF"
            android:textSize="13sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvResidentOutput"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:background="@drawable/bg_output"
            android:padding="12dp"
            android:text="Resident information will appear here."
            android:textColor="#111827"
            android:textSize="13sp" />
```

**Kotlin Logic (`GttmsLogic.kt`, lines 1–48):**

```kotlin
package com.gttms.finalexam

import kotlin.math.roundToInt

data class IpoResult(
    val success: Boolean,
    val summaryText: String,
)

object GttmsLogic {

    private val pickupLandmarks = mapOf(
        "A" to "Floodway Bridge Entry, West Bank Rd.",
        "B" to "San Andres Gate 2, West Bank Rd.",
        "C" to "Cup Street, West Bank Rd.",
        "D" to "Creamer Street, West Bank Rd.",
        "E" to "Sitio Victoria Turnaround, Cainta",
    )

    /** Feature 1: Validates and formats resident registration details for West Bank Road alerts. */
    fun registerResident(
        nameInput: String,
        spotInput: String,
        mobileInput: String,
    ): IpoResult {
        val cleanName = nameInput.trim()
        val spotCode = spotInput.trim().uppercase()
        val digitsOnly = mobileInput.trim().filter(Char::isDigit)
        val landmark = pickupLandmarks[spotCode]

        return when {
            cleanName.isEmpty() ->
                IpoResult(false, "Please enter the resident name.")
            landmark == null ->
                IpoResult(false, "Invalid pick-up spot. Enter A, B, C, D, or E.")
            digitsOnly.length != 11 || !digitsOnly.startsWith("09") ->
                IpoResult(false, "Enter a valid 11-digit mobile number starting with 09.")
            else -> {
                val summary = buildString {
                    appendLine("Resident: $cleanName")
                    appendLine("Pick-Up Spot: Spot $spotCode ($landmark)")
                    appendLine("Mobile Alert: $digitsOnly")
                    append("Status: Registered for collection arrival alerts")
                }
                IpoResult(true, summary)
            }
        }
    }
```

**Kotlin Click Handler (`MainActivity.kt`, lines 34–42):**

```kotlin
        // Feature 1 Click Listener
        btnRegisterResident.setOnClickListener {
            val result = GttmsLogic.registerResident(
                nameInput = etResidentName.text.toString(),
                spotInput = etPickupSpot.text.toString(),
                mobileInput = etMobileNumber.text.toString(),
            )
            tvResidentOutput.text = result.summaryText
        }
```

---

### 7.2 Member 2 Source Code — Bermas, Joshua Aaron D.

**Assigned Files & Line Ranges:** `app/src/main/res/layout/activity_main.xml` (`lines 1–15` & `305–306`), drawable resources (`bg_input.xml`, `bg_output.xml`, `bg_button_primary.xml`), and `app/src/main/kotlin/com/gttms/finalexam/MainActivity.kt` (`lines 1–33` & `61–62`).

**XML Root Container (`activity_main.xml`, lines 1–15 & 305–306):**

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF"
    android:fillViewport="true">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:paddingHorizontal="24dp"
        android:paddingTop="28dp"
        android:paddingBottom="32dp">
        <!-- Feature 1 to Feature 3 UI sections inside LinearLayout -->
    </LinearLayout>
</ScrollView>
```

**Shared Drawable Resources (`bg_input.xml`, `bg_output.xml`, `bg_button_primary.xml`):**

```xml
<!-- res/drawable/bg_input.xml -->
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="#FFFFFF" />
    <stroke android:width="1dp" android:color="#D1D5DB" />
    <corners android:radius="8dp" />
</shape>

<!-- res/drawable/bg_output.xml -->
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="#F3F4F6" />
    <stroke android:width="1dp" android:color="#E5E7EB" />
    <corners android:radius="8dp" />
</shape>

<!-- res/drawable/bg_button_primary.xml -->
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="#000000" />
    <corners android:radius="8dp" />
</shape>
```

**Kotlin View Binding Setup (`MainActivity.kt`, lines 1–33 & 61–62):**

```kotlin
package com.gttms.finalexam

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Feature 1 views: Resident Registration
        val etResidentName: EditText = findViewById(R.id.etResidentName)
        val etPickupSpot: EditText = findViewById(R.id.etPickupSpot)
        val etMobileNumber: EditText = findViewById(R.id.etMobileNumber)
        val btnRegisterResident: Button = findViewById(R.id.btnRegisterResident)
        val tvResidentOutput: TextView = findViewById(R.id.tvResidentOutput)

        // Feature 2 views: Collection Arrival Estimator (ETA)
        val etDistanceKm: EditText = findViewById(R.id.etDistanceKm)
        val etStopDelayMinutes: EditText = findViewById(R.id.etStopDelayMinutes)
        val btnComputeEta: Button = findViewById(R.id.btnComputeEta)
        val tvEtaOutput: TextView = findViewById(R.id.tvEtaOutput)

        // Feature 3 views: Truck Load & Waste Density
        val etTruckLoadPercent: EditText = findViewById(R.id.etTruckLoadPercent)
        val etRoundTrips: EditText = findViewById(R.id.etRoundTrips)
        val btnEvaluateLoad: Button = findViewById(R.id.btnEvaluateLoad)
        val tvLoadOutput: TextView = findViewById(R.id.tvLoadOutput)
        // Feature click listeners attached below
    }
}
```

---

### 7.3 Member 3 Source Code — Masilang, Ian Christopher D.

**Assigned Files & Line Ranges:** `app/src/main/res/layout/activity_main.xml` (`lines 148–226`), `app/src/main/kotlin/com/gttms/finalexam/GttmsLogic.kt` (`lines 50–80`), and `app/src/main/kotlin/com/gttms/finalexam/MainActivity.kt` (`lines 44–51`).

**XML Layout (`activity_main.xml`, lines 148–226):**

```xml
        <!-- =============================================================== -->
        <!-- FEATURE 2: COLLECTION ARRIVAL ESTIMATOR (ETA)                   -->
        <!-- =============================================================== -->
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="2. Collection arrival estimator"
            android:textColor="#000000"
            android:textSize="16sp"
            android:textStyle="bold" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Remaining truck distance (km)"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etDistanceKm"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., 1.8"
            android:inputType="numberDecimal"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Traffic or stop delay (minutes)"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etStopDelayMinutes"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., 2"
            android:inputType="number"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <Button
            android:id="@+id/btnComputeEta"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="12dp"
            android:background="@drawable/bg_button_primary"
            android:stateListAnimator="@null"
            android:text="CALCULATE TRUCK ETA"
            android:textColor="#FFFFFF"
            android:textSize="13sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvEtaOutput"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:background="@drawable/bg_output"
            android:padding="12dp"
            android:text="Estimated arrival time will appear here."
            android:textColor="#111827"
            android:textSize="13sp" />
```

**Kotlin Logic (`GttmsLogic.kt`, lines 50–80):**

```kotlin
    /** Feature 2: Calculates estimated truck arrival time and Just-In-Time set-out guidance. */
    fun calculateTruckEta(
        distanceKmInput: String,
        delayMinutesInput: String,
    ): IpoResult {
        val distanceKm = distanceKmInput.trim().toDoubleOrNull()
        val delayMinutes = delayMinutesInput.trim().toIntOrNull()

        return when {
            distanceKm == null || distanceKm < 0.0 ->
                IpoResult(false, "Enter a valid non-negative distance in km.")
            delayMinutes == null || delayMinutes < 0 ->
                IpoResult(false, "Enter a valid non-negative delay in minutes.")
            else -> {
                // Assumes 18 km/h average West Bank Road speed (0.3 km/min)
                val travelMinutes = ((distanceKm / 18.0) * 60.0).roundToInt()
                val totalEta = travelMinutes + delayMinutes
                val advice = when {
                    totalEta <= 5 -> "Set out garbage bags now — truck is arriving soon."
                    totalEta <= 15 -> "Prepare waste bags for upcoming curbside pickup."
                    else -> "Hold garbage inside property to keep West Bank Rd. clear."
                }
                val summary = buildString {
                    appendLine("Travel Time: $travelMinutes min (+$delayMinutes min delay)")
                    appendLine("Estimated Arrival: $totalEta minutes")
                    append("Action: $advice")
                }
                IpoResult(true, summary)
            }
        }
    }
```

**Kotlin Click Handler (`MainActivity.kt`, lines 44–51):**

```kotlin
        // Feature 2 Click Listener
        btnComputeEta.setOnClickListener {
            val result = GttmsLogic.calculateTruckEta(
                distanceKmInput = etDistanceKm.text.toString(),
                delayMinutesInput = etStopDelayMinutes.text.toString(),
            )
            tvEtaOutput.text = result.summaryText
        }
```

---

### 7.4 Member 4 Source Code — Matias, Eugene Gabriel C.

**Assigned Files & Line Ranges:** `app/src/main/res/layout/activity_main.xml` (`lines 227–304`), `app/src/main/kotlin/com/gttms/finalexam/GttmsLogic.kt` (`lines 82–118`), and `app/src/main/kotlin/com/gttms/finalexam/MainActivity.kt` (`lines 53–60`).

**XML Layout (`activity_main.xml`, lines 227–304):**

```xml
        <!-- =============================================================== -->
        <!-- FEATURE 3: TRUCK LOAD & WASTE DENSITY CHECK                     -->
        <!-- =============================================================== -->
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="3. Truck load &amp; waste density"
            android:textColor="#000000"
            android:textSize="16sp"
            android:textStyle="bold" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Truck fill percentage (0–100%)"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etTruckLoadPercent"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., 50"
            android:inputType="number"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="10dp"
            android:text="Completed round trips today"
            android:textColor="#374151"
            android:textSize="13sp" />

        <EditText
            android:id="@+id/etRoundTrips"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="4dp"
            android:background="@drawable/bg_input"
            android:hint="e.g., 2"
            android:inputType="number"
            android:paddingHorizontal="14dp"
            android:singleLine="true"
            android:textColor="#000000"
            android:textColorHint="#9CA3AF"
            android:textSize="14sp" />

        <Button
            android:id="@+id/btnEvaluateLoad"
            android:layout_width="match_parent"
            android:layout_height="46dp"
            android:layout_marginTop="12dp"
            android:background="@drawable/bg_button_primary"
            android:stateListAnimator="@null"
            android:text="SHOW TRUCK LOAD SUMMARY"
            android:textColor="#FFFFFF"
            android:textSize="13sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvLoadOutput"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:background="@drawable/bg_output"
            android:padding="12dp"
            android:text="Truck load summary will appear here."
            android:textColor="#111827"
            android:textSize="13sp" />
```

**Kotlin Logic (`GttmsLogic.kt`, lines 82–118):**

```kotlin
    /** Feature 3: Evaluates truck load percentage, waste density level, and dispatch status. */
    fun evaluateTruckLoad(
        fillPercentInput: String,
        roundTripsInput: String,
    ): IpoResult {
        val fillPercent = fillPercentInput.trim().toIntOrNull()
        val roundTrips = roundTripsInput.trim().toIntOrNull()

        return when {
            fillPercent == null || fillPercent !in 0..100 ->
                IpoResult(false, "Enter a valid truck fill percentage between 0 and 100.")
            roundTrips == null || roundTrips < 0 ->
                IpoResult(false, "Enter a valid non-negative number of round trips.")
            else -> {
                val remaining = 100 - fillPercent
                val densityLevel = when {
                    fillPercent >= 85 -> "Critical / Near Full"
                    fillPercent >= 60 -> "High Waste Density"
                    fillPercent >= 30 -> "Moderate Waste Density"
                    else -> "Low Waste Density"
                }
                val recommendation = if (fillPercent >= 85) {
                    "Proceed to dumpsite unload; schedule extra round trip if needed."
                } else {
                    "Continue West Bank Road collection ($remaining% space left)."
                }
                val summary = buildString {
                    appendLine("Truck Load: $fillPercent% full ($remaining% free capacity)")
                    appendLine("Completed Trips: $roundTrips round trip(s)")
                    appendLine("Density Level: $densityLevel")
                    append("Dispatch Advice: $recommendation")
                }
                IpoResult(true, summary)
            }
        }
    }
}
```

**Kotlin Click Handler (`MainActivity.kt`, lines 53–60):**

```kotlin
        // Feature 3 Click Listener
        btnEvaluateLoad.setOnClickListener {
            val result = GttmsLogic.evaluateTruckLoad(
                fillPercentInput = etTruckLoadPercent.text.toString(),
                roundTripsInput = etRoundTrips.text.toString(),
            )
            tvLoadOutput.text = result.summaryText
        }
```

---

### 7.5 Member 5 Source Code — Pegarro, Sapphaira Clhoe M.

**Assigned Files & Line Ranges:** `app/src/test/kotlin/com/gttms/finalexam/GttmsLogicValidate.kt` (`lines 1–71`), full XML ID/layout audit across `activity_main.xml` (`lines 1–306`), `FINAL_EXAM_DOCUMENTATION.md`, and ZIP/PDF final packaging.

**JUnit 4 Validation Suite (`GttmsLogicValidate.kt`, lines 1–71):**

```kotlin
package com.gttms.finalexam

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GttmsLogicValidate {

    @Test
    fun feature1_registerResident_acceptsValidInputAndMapsSpot() {
        val result = GttmsLogic.registerResident("Maria Santos", "c", "09171234567")
        assertTrue(result.success)
        assertTrue(result.summaryText.contains("Maria Santos"))
        assertTrue(result.summaryText.contains("Cup Street"))
    }

    @Test
    fun feature1_registerResident_rejectsInvalidSpotOrMobile() {
        val badSpot = GttmsLogic.registerResident("Maria Santos", "Z", "09171234567")
        assertFalse(badSpot.success)
        assertTrue(badSpot.summaryText.contains("Invalid pick-up spot"))

        val badPhone = GttmsLogic.registerResident("Maria Santos", "B", "12345")
        assertFalse(badPhone.success)
        assertTrue(badPhone.summaryText.contains("11-digit"))
    }

    @Test
    fun feature2_calculateTruckEta_computesTravelPlusDelayAndAdvice() {
        val nearResult = GttmsLogic.calculateTruckEta("0.9", "2")
        assertTrue(nearResult.success)
        assertTrue(nearResult.summaryText.contains("5 minutes"))
        assertTrue(nearResult.summaryText.contains("Set out garbage bags now"))

        val farResult = GttmsLogic.calculateTruckEta("6.0", "5")
        assertTrue(farResult.success)
        assertTrue(farResult.summaryText.contains("25 minutes"))
        assertTrue(farResult.summaryText.contains("Hold garbage"))
    }

    @Test
    fun feature2_calculateTruckEta_rejectsNegativeOrBlankInput() {
        val negative = GttmsLogic.calculateTruckEta("-1.0", "2")
        assertFalse(negative.success)

        val nonNumeric = GttmsLogic.calculateTruckEta("", "2")
        assertFalse(nonNumeric.success)
    }

    @Test
    fun feature3_evaluateTruckLoad_calculatesCapacityAndDensity() {
        val moderate = GttmsLogic.evaluateTruckLoad("50", "2")
        assertTrue(moderate.success)
        assertTrue(moderate.summaryText.contains("50% free capacity"))
        assertTrue(moderate.summaryText.contains("Moderate Waste Density"))

        val critical = GttmsLogic.evaluateTruckLoad("90", "3")
        assertTrue(critical.success)
        assertTrue(critical.summaryText.contains("Critical / Near Full"))
        assertTrue(critical.summaryText.contains("dumpsite unload"))
    }

    @Test
    fun feature3_evaluateTruckLoad_validatesRangeAndTrips() {
        val overLimit = GttmsLogic.evaluateTruckLoad("120", "1")
        assertFalse(overLimit.success)

        val negativeTrips = GttmsLogic.evaluateTruckLoad("40", "-2")
        assertFalse(negativeTrips.success)
    }
}
```

---

## 8. References and Acknowledgments

Group 01 Research Manuscript. *GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta*. Polytechnic University of the Philippines.

Android Developers Documentation. *View Layouts (`LinearLayout`, `ScrollView`), Core Widgets (`EditText`, `Button`, `TextView`), `AppCompatActivity`, and `View.setOnClickListener`*. https://developer.android.com/

GTTMS Final Exam Prototype Source Repository. *Group 01 Mobile Application Development Prototype (`GTTMS-FinalExam`)*. https://github.com/MihoWyllt/GTTMS-FinalExam

### 8.1 AI Model Reference & Academic Integrity Disclosure

Google DeepMind. (2026). *Antigravity* (Gemini Large Language Model agentic coding assistant; session model identifier: `gemini-4-hydrogen-high`) [Large language model]. Accessed December 2026.

In accordance with **General Examination Instruction No. 16**, Group 01 acknowledges using **Google DeepMind's Antigravity**, an agentic **Large Language Model (LLM)** built on the **Gemini** generative AI model family (`gemini-4-hydrogen-high`), solely as a development and documentation assistant. Specifically, the AI model assisted with structuring XML layouts in `activity_main.xml`, refactoring the prototype into the single-screen Kotlin Input–Process–Output (IPO) pattern (`MainActivity.kt` and `GttmsLogic.kt`), drafting JUnit 4 validation assertions (`GttmsLogicValidate.kt`), and formatting `FINAL_EXAM_DOCUMENTATION.md`. Every source file, conditional check, calculation formula, and documentation entry was manually reviewed, compiled, and verified by Group 01 via `.\gradlew.bat testDebugUnitTest assembleDebug` (`6/6` tests passing), and each member retains full technical understanding of their assigned code for the live face-to-face demonstration.

As a technical scope distinction, the **Gemini Large Language Model** referenced above applies only as an external software-development aid; the runtime Android final exam prototype executes deterministic offline Kotlin logic with zero live AI/ML API calls, whereas the full **GTTMS Capstone System** uses **Multiple Linear Regression** (ETA estimation) and **Random Forest** classification (street waste density).
