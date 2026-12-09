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
**GTTMS (Garbage Truck Tracking and Management System — Functional Mobile Prototype)** brings the official `#1113A2` GTTMS mobile interface into a standalone Android XML + Kotlin prototype built strictly for the Mobile Application Development Final Exam.

- **Target Users:** Residents/compound homeowners along West Bank Road (Barangay San Andres, Cainta, Rizal) and garbage collection drivers.
- **Technical Architecture:** Single-Activity XML layout (`activity_main.xml` using `LinearLayout`, `ScrollView`, `EditText`, `Button`, `TextView`, `ImageView`) wired to Kotlin (`MainActivity.kt` & `GttmsLogic.kt`) via `findViewById()` and `setOnClickListener`, implementing three interactive **Input–Process–Output (IPO)** sections (`sectionLogin`, `sectionSignUp`, and `sectionTracker`).

---

## 3. Implemented Functional Features

1. **Resident Registration (`Sign-Up` — `GttmsLogic.registerResident`)**
   - Mirrors the GTTMS Figma Sign-Up screen (`#1113A2` theme + white pill inputs + `4-Pin OTP` box). Accepts username, password, confirmation password, `+63` mobile number, and 4-digit OTP, validates formatting and matching passwords, and registers the account in session memory for login.
2. **Role-Based User Login (`Login` — `GttmsLogic.authenticateUser`)**
   - Mirrors the GTTMS Figma Landing/Login screen (`#1113A2` theme). Accepts username, password, and role (`Resident` or `Driver`), verifies against either the newly registered resident or built-in demo accounts (`resident / gttms123` or `driver / truck17`), displays live validation feedback, and unlocks the Truck Tracker dashboard (with optional `GUEST MODE` view-only entry).
3. **Truck Arrival ETA & Set-Out Monitor (`GttmsLogic.evaluateTruckArrival`)**
   - Mirrors the Figma **Truck Details Pop-up** card over the West Bank Road map. Accepts a pick-up spot (`A`–`E`), remaining distance (`km`), and truck fill percentage (`0–100%`), computes travel ETA in minutes + remaining truck capacity, and outputs an actionable curbside set-out instruction.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` Fields) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` Display) |
| :--- | :--- | :--- | :--- |
| **1. Resident Registration (Sign-Up)** | `etRegUsername`, `etRegPassword`, `etRegConfirmPassword`, `etRegPhone`, `etRegOtp` | Validates non-empty fields, `password.length >= 6`, `password == confirm`, 10-digit `+63` phone digits, and 4-digit numeric OTP; creates `RegisteredResident` | `tvRegOutput` / `tvLoginOutput` showing registration confirmation and auto-filling username on the Login screen |
| **2. Role-Based User Login** | `etLoginUsername`, `etLoginPassword`, `etLoginRole` | Checks empty fields, normalizes `Resident` vs. `Driver` role, validates password against `registeredAccount` or demo credentials, and determines session access level | `tvLoginOutput` feedback + unlocks `sectionTracker` showing `tvWelcomeUser` & `tvSessionRole` |
| **3. Truck Arrival ETA & Set-Out Monitor** | `etSpotCode`, `etDistanceKm`, `etFillPercent` | Validates `distance >= 0` and `fillPercent` in `0..100`, maps spot `A`–`E` to West Bank Road landmark, computes `((distance / 18.0) * 60 + 2)` ETA minutes and `100 - fill` free capacity, and evaluates set-out thresholds | `tvEtaHeadline` (`Estimated Time of Arrival: X Minutes`) + `tvTrackerOutput` (landmark, distance, fill %, alert instruction) |

---

## 5. Application Testing & Verification (`GttmsLogicTest.kt`)

| Test Case | Feature | Sample Input | Expected Output | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_registerResident_acceptsValidDetailsAndOtp` | Registration | `"juan2026"`, `"secret123"`, `"secret123"`, `"9171234567"`, `"4821"` | Creates account + `"Registration successful"` | Passed (`testDebugUnitTest`) |
| `feature1_registerResident_rejectsMismatchedPassword` | Registration Validation | `"secret123"` vs `"different"` | Returns `null` + `"do not match"` | Passed (`testDebugUnitTest`) |
| `feature2_login_acceptsNewlyRegisteredAccount` | Login | `"maria"`, `"pass1234"`, `"Resident"` | `success = true`, `"Verified Resident"` | Passed (`testDebugUnitTest`) |
| `feature2_login_rejectsWrongPassword` | Login Validation | `"driver"`, `"wrongpass"`, `"Driver"` | `success = false` error feedback | Passed (`testDebugUnitTest`) |
| `feature3_tracker_computesEtaAndSetOutAlert` | ETA & Set-Out | `"C"`, `"1.8"`, `"50"` | `"8 Minutes"`, `"Cup Street"`, `"Truck Is 50% Full"` | Passed (`testDebugUnitTest`) |
| `feature3_tracker_validatesBounds` | ETA Validation | `"C"`, `"1.0"`, `"150"` | `success = false`, `"between 0 and 100"` | Passed (`testDebugUnitTest`) |

---

## 6. 10-Minute Presentation Split & Member Contributions

| Order & Time | Member | Responsibilities & Exam Contribution | Live Code / App Walkthrough |
| :--- | :--- | :--- | :--- |
| **1. Intro & Overview** *(1.5 min)* | **Balgemino, Raffy L.** | Project Lead & Documentation — Capstone alignment, IPO architecture, and submission package | Explains GTTMS West Bank Road purpose, 3 selected features, and overall IPO flow on startup screen. |
| **2. XML UI Design** *(2 min)* | **Bermas, Joshua Aaron D.** | XML Layout & Visual Assets — `#1113A2` GTTMS UI layout (`activity_main.xml`), drawables, and logos | Walks through `activity_main.xml` (`LinearLayout`, `ImageView`, `EditText`, `Button`, `TextView` IDs) and explains how the UI matches GTTMS. |
| **3. Feature 1 & Events** *(2 min)* | **Masilang, Ian Christopher D.** | XML-to-Kotlin Integration (`MainActivity.kt`) — `findViewById()` bindings & `setOnClickListener` | Explains `MainActivity.kt` event handlers and live-demos **Feature 1 (`Sign-Up`)** with OTP & validation. |
| **4. Feature 2 & Logic** *(2.5 min)* | **Matias, Eugene Gabriel C.** | Kotlin Processing Logic (`GttmsLogic.kt`) — Auth verification, role mapping & ETA math | Explains `GttmsLogic.kt` processing functions and live-demos **Feature 2 (`Login`)** using the newly registered user + wrong-password validation. |
| **5. Feature 3 & QA** *(2 min)* | **Pegarro, Sapphaira Clhoe M.** | QA Testing & Reliability (`GttmsLogicTest.kt`) — Unit tests, screenshots & Feature 3 live demo | Live-demos **Feature 3 (`Truck ETA & Set-Out Monitor`)** (`"C"`, `"1.8"`, `"50"`), shows `Log Out`, and presents the 6 passing JUnit tests. |

---

## 7. Submission Naming Reminders (From Exam Guidelines)
- **Project Archive:** `Group01_GTTMS_Project.zip` *(update `01` to your official group number)*
- **Documentation PDF:** `Group01_GTTMS_Documentation.pdf` *(embed 4 phone/emulator screenshots: Login, Sign-Up, Tracker Output, Error Validation before exporting to PDF)*
