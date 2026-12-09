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
**GTTMS (Garbage Truck Tracking and Management System — Mobile Prototype)** replicates the full **GTTMS-APP** user experience—including **Login**, **Sign-Up**, **Map**, **Schedule**, and **Settings** for **Resident**, **Driver**, and **Guest** roles—built strictly with Android XML layouts and Kotlin (`findViewById()` and `setOnClickListener`) for the Mobile Application Development Final Exam.

- **Target Users:** Residents/compound homeowners along West Bank Road (Barangay San Andres, Cainta, Rizal), garbage collection truck drivers, and guest viewers.
- **Technical Architecture:** Single-Activity XML (`activity_main.xml` using `LinearLayout`, `ScrollView`, `FrameLayout`, `EditText`, `Button`, `TextView`, `ImageView`) wired to Kotlin (`MainActivity.kt` & `GttmsLogic.kt`) via `findViewById()` and `setOnClickListener`, delivering authentic **Input–Process–Output (IPO)** behavior across all GTTMS screens.

---

## 3. Implemented Functional Features

1. **Resident & Driver Registration (`Sign-Up` — `GttmsLogic.registerAccount`)**
   - Matches the `#1113A2` GTTMS Sign-Up screen with **Resident** / **Driver** role selector chips, white rounded pill inputs (`Username`, `Password`, `Confirm Password`, `+63 Phone Number`), and 4-box `4-Pin OTP` input. Validates matching passwords, 10-digit PH mobile formatting, unique usernames, and 4-digit OTP, then stores the account in session memory for immediate login.
2. **Role-Based User Login & Guest Mode (`Login` — `GttmsLogic.authenticateUser`)**
   - Matches the `#1113A2` GTTMS Login screen with **Resident / Guest** and **Driver** role pills, password recovery prompt, `LOGIN`, `Sign-Up`, and `Continue as Guest`. Authenticates newly registered Resident/Driver accounts or built-in demo credentials (`resident / gttms123` or `driver / truck17`) and launches the role-tailored GTTMS workspace.
3. **Role-Tailored GTTMS Workspace (`Map`, `Schedule`, and `Settings`)**
   - **Map Tab:** Shows the West Bank Road map (`map_bg.png` + `route_line.png`) with collapsible bottom sheets—**Truck Details Pop-up** (`Truck 17`, dynamic ETA, pickup spot, fill bar) for **Resident/Guest**, and **Driver Route Sheet** (`Start Route`, `GPS Broadcast Active (5s)`, `Mark As Collected`, `Report Issue` dialog) for **Driver**.
   - **Schedule Tab:** Interactive 7-day grid (`1 SUN`–`7 SAT`) switching `CURRENT` and `COMING UP` collection cards (waste types for Residents/Guests; `Route A` + `View Route` navigation for Drivers).
   - **Settings Tab:** Editable Profile Name (`Edit` dialog), Resident `SMS Notifications` & `When to Alert?`, Guest `"Login to Access / Sign-Up"` overlay, Driver `LOCATION SHARING` & `NAVIGATION AND ALERTS` toggles, `Dark Mode` switch, and `Log Out`.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` / Controls) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` / Dynamic UI) |
| :--- | :--- | :--- | :--- |
| **1. Resident & Driver Registration** | `btnRegRoleResident` / `Driver`, `etRegUsername`, `etRegPassword`, `etRegConfirmPassword`, `etRegPhone`, `etRegOtp1`..`4` | Checks role, username length `>= 3`, uniqueness, password `>= 6`, password equality, 10-digit `+63` phone, and 4-digit OTP (`registerAccount`) | `tvRegOutput` / `tvLoginOutput` feedback + creates `RegisteredAccount` and pre-fills Login |
| **2. Role-Based Login & Guest Access** | `btnLoginRoleResident` / `Driver`, `etLoginUsername`, `etLoginPassword`, `btnLogin`, `btnContinueGuest` | Validates credentials against session `registeredAccounts` or demo `resident`/`driver` logins, or creates a `Guest67` session (`authenticateUser`) | `tvLoginOutput` validation error or opens `sectionMain` with role-specific tabs & sheets |
| **3. Map Route, Schedule & Settings** | `btnStartRoute`, `btnMarkCollected`, `btnReportIssue` dialog `EditText`, `daySquare0..6`, `btnSettingsEdit` dialog `EditText`, toggles | Advances Route A stops `A–E`, recalculates completion `%` & fill bar (`advanceDriverStop`), re-sorts 7-day schedule (`weekSchedule`), updates avatar/name (`avatarForName`) & theme | Live ETA/stop counts, GPS broadcast pill, dynamic `CURRENT` schedule card, Dark Mode, and `Log Out` |

---

## 5. Application Testing & Verification (`GttmsLogicTest.kt`)

| Test Case | Feature | Sample Input | Expected Output | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_registerResident_andDriver_acceptValidInputs` | Registration | Valid Resident (`juan2026`) & Driver (`driver_rey`) + 4-digit OTP | Creates both accounts with matching `UserRole` | Passed (`testDebugUnitTest`) |
| `feature1_registerAccount_rejectsInvalidOtpOrMismatch` | Validation | Mismatched passwords & `"12a"` OTP | Returns `null` + validation error text | Passed (`testDebugUnitTest`) |
| `feature2_login_acceptsRegisteredResidentDriverAndGuest` | Login & Guest | Registered Resident/Driver + `buildGuestSession()` | `Verified Resident`, `Driver 1 \| Truck 3`, `Guest67` | Passed (`testDebugUnitTest`) |
| `feature2_login_rejectsWrongRoleOrPassword` | Login Security | Wrong password or wrong role chip | `success = false` rejection | Passed (`testDebugUnitTest`) |
| `feature3_driverRouteAdvancesAndUpdatesResidentSnapshot` | Map Route IPO | `routeSnapshotFor(2)` -> `advanceDriverStop(2)` | Advances Spot `C` (`40%`) -> Spot `D` (`60%`, `3 of 5 stops collected`) | Passed (`testDebugUnitTest`) |
| `feature3_scheduleAndAvatarHelpersMatchGttmsApp` | Schedule & Profile | `weekSchedule[0]`, `"Dog Driver"`, `"juan2026"` | `7` days, `"GENERAL WASTE"`, `"DD"`, `"JU"` | Passed (`testDebugUnitTest`) |

---

## 6. 10-Minute Presentation Split & Member Contributions

| Order & Time | Member | Responsibilities & Exam Contribution | Live Code / App Walkthrough |
| :--- | :--- | :--- | :--- |
| **1. Intro & Overview** *(1.5 min)* | **Balgemino, Raffy L.** | Project Lead & Documentation — Capstone alignment, IPO architecture, and submission package | Explains GTTMS West Bank Road purpose, how the prototype mirrors `GTTMS-APP`, and the 3 roles (Resident, Driver, Guest). |
| **2. XML UI Design** *(2 min)* | **Bermas, Joshua Aaron D.** | XML Layout & Visual Assets — `#1113A2` auth screens, bottom navigation, map cards, drawables, and fonts in `activity_main.xml` | Walks through `activity_main.xml` (`LinearLayout`, `EditText`, `Button`, `TextView`, `ImageView`) and dark/light drawables. |
| **3. Registration (Feature 1)** *(2 min)* | **Masilang, Ian Christopher D.** | Sign-Up Event Wiring (`MainActivity.kt`) — Role pills, 4-box OTP auto-advance, and `setOnClickListener` bindings | Live-demos **Sign-Up** registering both a Resident and a Driver account (+ error validation). |
| **4. Login & Guest (Feature 2)** *(2.5 min)* | **Matias, Eugene Gabriel C.** | Authentication Logic (`GttmsLogic.kt`) — Credential verification, role enforcement, and Guest Mode session routing | Explains `GttmsLogic.kt` auth logic and live-demos **Driver Login** (`Start Route`, `Mark As Collected`, `Schedule/Routes`, `Driver Settings`). |
| **5. Map, Schedule, Settings & QA** *(2 min)* | **Pegarro, Sapphaira Clhoe M.** | Workspace Integration & QA (`GttmsLogicTest.kt`) — Schedule day switching, Resident/Guest settings, Dark Mode, and unit tests | Live-demos **Resident** & **Guest Mode** (`Truck Details`, `Schedule`, `Settings` overlay + `Dark Mode`) and presents the 6 passing JUnit tests. |

---

## 7. Submission Naming Reminders (From Exam Guidelines)
- **Project Archive:** `Group01_GTTMS_Project.zip` *(update `01` to your official group number)*
- **Documentation PDF:** `Group01_GTTMS_Documentation.pdf` *(embed screenshots of Login, Sign-Up, Map [Resident & Driver], Schedule, and Settings before exporting to PDF)*
