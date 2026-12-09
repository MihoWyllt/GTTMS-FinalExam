# Group01_GTTMS_Documentation

## 1. Cover Page
- **Subject:** Mobile Application Development
- **Approved Capstone Title:** GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta
- **Group Number:** Group 01 *(Update if different)*
- **Section:** `[Insert Section, e.g., DIT 3-X]`
- **Instructor:** `[Insert Instructor Name]`
- **Group Members:**
  - Balgemino, Raffy L.
  - Bermas, Joshua Aaron D.
  - Masilang, Ian Christopher D.
  - Matias, Eugene Gabriel C.
  - Pegarro, Sapphaira Clhoe M.
- **Submission Deadline:** On or before December 15, 2026
- **Demonstration Date:** December 16, 2026

---

## 2. Application Overview
**GTTMS (Real-Time Garbage Truck Tracking and Management System — Mobile Prototype)** brings the full **GTTMS-APP** user experience—including **Login**, **Sign-Up**, **Map**, **Schedule**, and **Settings** across **Resident**, **Driver**, and **Guest** roles—into a standalone Android Studio XML + Kotlin prototype built strictly for the Mobile Application Development Final Exam.

- **Purpose:** Provides residents and compound homeowners along West Bank Road (Barangay San Andres, Cainta, Rizal) with real-time truck ETA visibility and weekly waste collection schedules, while equipping truck drivers with route progression, stop collection logging, and issue reporting controls.
- **Intended Users:** Residents/homeowners, Barangay San Andres garbage truck drivers, and guest viewers.
- **Technical Architecture:** Single-Activity XML architecture (`MainActivity.kt` + `activity_main.xml` using `LinearLayout`, `ScrollView`, `FrameLayout`, `EditText`, `Button`, `TextView`, `ImageView`) wired exclusively through `findViewById()` and `setOnClickListener`, backed by pure Kotlin business logic in `GttmsLogic.kt` following the **Input–Process–Output (IPO)** model.

---

## 3. Implemented Functional Features

1. **Resident & Driver Registration (`Sign-Up` — `GttmsLogic.registerAccount`)**
   - Replicates the `#1113A2` GTTMS Sign-Up screen with **Resident** and **Driver** role selector chips, white rounded pill inputs (`Username`, `Password`, `Confirm Password`, `+63 Phone Number`), and 4 individual `4-Pin OTP` boxes with automatic cursor advancement. Validates unique usernames, password length (`>= 6`), matching password confirmation, 10-digit `+63` mobile format, and 4-digit numeric OTP, storing newly created accounts in session memory for login.
2. **Role-Based User Login & Guest Mode (`Login` — `GttmsLogic.authenticateUser`)**
   - Replicates the `#1113A2` GTTMS Login screen with **Resident / Guest** and **Driver** role pills, password recovery prompt, `LOGIN`, `Sign-Up`, and `Continue as Guest` (restricted to the Resident/Guest tab). Authenticates registered Resident/Driver accounts or built-in demo accounts (`resident / gttms123` and `driver / truck17`) and launches the role-tailored GTTMS workspace.
3. **Interactive GTTMS Workspace (`Map`, `Schedule`, and `Settings`)**
   - **Map Tab:** Displays the West Bank Road corridor map (`map_bg.png` + `route_line.png`) with collapsible floating bottom sheets — **Truck Details Pop-up** (`Truck 17`, ETA, distance, Spot A–E, and fill-level progress bar) for **Resident/Guest**, and **Driver Route Sheet** (`Start Route`, `GPS Broadcast Active (5s)` banner, `Mark As Collected`, and `Report Issue` dialog) for **Driver**.
   - **Schedule Tab:** Interactive 7-day selector (`1 SUN`–`7 SAT`) switching `CURRENT` and `COMING UP` cards (displaying waste classification for Resident/Guest or `Route A` + `View Route` jump-to-map action for Driver).
   - **Settings Tab:** Editable Profile Card (`Edit` dialog disabled for Guest), Resident `SMS Notifications` & `When to Alert?` selector, Guest `"Login to Access / Sign-Up"` overlay, Driver `LOCATION SHARING` & `NAVIGATION AND ALERTS` switches, `Dark Mode` theme toggle, and `Log Out`.

---

## 4. Input–Process–Output (IPO) Table

| Feature | Input (`EditText` / Controls) | Process (Kotlin Logic in `GttmsLogic.kt`) | Output (`TextView` / Dynamic UI) |
| :--- | :--- | :--- | :--- |
| **1. Resident & Driver Registration** | `btnRegRoleResident` / `Driver`, `etRegUsername`, `etRegPassword`, `etRegConfirmPassword`, `etRegPhone`, `etRegOtp1`–`4` | Validates role selection, username (`>= 3` chars), uniqueness, password (`>= 6` chars), confirmation equality, 10-digit `+63` phone digits, and 4-digit numeric OTP (`registerAccount`) | `tvRegOutput` / `tvLoginOutput` validation feedback + registers `RegisteredAccount` and pre-fills Login |
| **2. Role-Based Login & Guest Access** | `btnLoginRoleResident` / `Driver`, `etLoginUsername`, `etLoginPassword`, `btnLogin`, `btnContinueGuest` | Checks non-empty credentials, verifies role + password against `registeredAccounts` or built-in demo accounts, or initializes a `Guest67` session (`authenticateUser`, `buildGuestSession`) | `tvLoginOutput` feedback + transitions to `sectionMain` with role-specific tabs and sheets |
| **3. Map Route, Schedule & Settings** | `btnStartRoute`, `btnMarkCollected`, `btnReportIssue` dialog `EditText`, `daySquare0`–`6`, `btnSettingsEdit` dialog `EditText`, toggles | Advances Route A stops `A`–`E`, recalculates completion percentage & fill bar (`advanceDriverStop`), re-sorts 7-day `CURRENT` vs `COMING UP` schedule (`weekSchedule`), updates profile avatar (`avatarForName`) & Dark Mode | Dynamic ETA/stop counts, GPS broadcast pill, live schedule cards, Dark Mode styling, issue logs, and `Log Out` |

---

## 5. Application Screenshots
*(Paste your Android Emulator or physical Android device screenshots inside each placeholder below before exporting to PDF.)*

- **5.1 Initial Interface — Login Screen (Resident / Guest & Driver Role Selector):** `[Insert Screenshot Here]`
- **5.2 Feature 1 Input & Output — Sign-Up Screen (Registration Validation & 4-Pin OTP):** `[Insert Screenshot Here]`
- **5.3 Feature 2 & 3 Output (Resident / Guest) — Map (`Truck 17` Details), Schedule & Guest Settings:** `[Insert Screenshot Here]`
- **5.4 Feature 3 Output (Driver) — Active Route (`Start Route`, `Mark As Collected`, `Schedule/Routes`, Driver Settings):** `[Insert Screenshot Here]`

---

## 6. Source Code Overview & Testing Results (`GttmsLogicTest.kt`)

- **Key Source Files:** `activity_main.xml` (`sectionLogin`, `sectionSignUp`, `tabMap`, `tabSchedule`, `tabSettings`, bottom nav), `item_schedule_upcoming.xml`, `MainActivity.kt` (`findViewById()` & `setOnClickListener` bindings), and `GttmsLogic.kt` (pure Kotlin validation and route math).
- **Gradle Verification Command:** `./gradlew assembleDebug testDebugUnitTest` — **BUILD SUCCESSFUL (0 failures, 6/6 JUnit tests passed)**.

| Test Case | Feature | Sample Input | Expected Output | Status |
| :--- | :--- | :--- | :--- | :--- |
| `feature1_registerResident_andDriver_acceptValidInputs` | Registration | Valid Resident (`juan2026`) & Driver (`driver_rey`) + 4-digit OTP | Creates both accounts with matching `UserRole` | Passed |
| `feature1_registerAccount_rejectsInvalidOtpOrMismatch` | Validation | Mismatched passwords & `"12a"` OTP | Returns `null` + validation error text | Passed |
| `feature2_login_acceptsRegisteredResidentDriverAndGuest` | Login & Guest | Registered Resident/Driver + `buildGuestSession()` | `Verified Resident`, `Driver 1 \| Truck 3`, `Guest67` | Passed |
| `feature2_login_rejectsWrongRoleOrPassword` | Login Security | Wrong password or wrong role chip | `success = false` rejection | Passed |
| `feature3_driverRouteAdvancesAndUpdatesResidentSnapshot` | Map Route IPO | `routeSnapshotFor(2)` -> `advanceDriverStop(2)` | Advances Spot `C` (`40%`) -> Spot `D` (`60%`, `3 of 5 stops collected`) | Passed |
| `feature3_scheduleAndAvatarHelpersMatchGttmsApp` | Schedule & Profile | `weekSchedule[0]`, `"Dog Driver"`, `"juan2026"` | `7` days, `"GENERAL WASTE"`, `"DD"`, `"JU"` | Passed |

---

## 7. Individual Member Contributions & 10-Minute Presentation Split (2 min / member)

Every member owns **both the XML layout and Kotlin logic/event handling** for one distinct module so all 5 members can explain their own source code and live-demo it within the 10-minute exam limit:

| Member | Assigned Module | Exact XML & Kotlin Code Ownership | Live Demonstration Part (~2 min) |
| :--- | :--- | :--- | :--- |
| **1. Balgemino, Raffy L.** | **Resident & Driver Registration (`Sign-Up`)** | `activity_main.xml` (`sectionSignUp`), `GttmsLogic.registerAccount()`, `MainActivity.kt` (`btnSignUp.setOnClickListener`, `wireOtpAutoAdvance()`, `clearSignUpForm()`) | Walks through `sectionSignUp` XML + OTP validation, demonstrates an invalid OTP/mismatch error, then registers a new Resident or Driver account. |
| **2. Bermas, Joshua Aaron D.** | **Role-Based Login & Guest Mode (`Login`)** | `activity_main.xml` (`sectionLogin`), `GttmsLogic.kt` (`UserRole`, `authenticateUser()`, `buildGuestSession()`), `MainActivity.kt` (`btnLogin`, `btnContinueGuest`, `styleRoleChips()`) | Walks through `sectionLogin` XML + auth logic, tests wrong-password validation, and logs in with the newly registered account + `Guest` mode. |
| **3. Masilang, Ian Christopher D.** | **Map Route Tracking (Resident & Driver)** | `activity_main.xml` (`tabMap`), `GttmsLogic.kt` (`routeAStops`, `routeSnapshotFor()`, `advanceDriverStop()`), `MainActivity.kt` (`btnStartRoute`, `btnMarkCollected`, `btnReportIssue`, `renderMapTab()`) | Shows Resident `Truck 17` pop-up (`10 Minutes`, `Truck Is 50% Full`), then logs in as Driver (`driver / truck17`) -> `Start Route` -> `Mark As Collected` -> `Report Issue`. |
| **4. Matias, Eugene Gabriel C.** | **7-Day Schedule & Bottom Navigation** | `activity_main.xml` (`tabSchedule` & `layoutBottomNav`) + `item_schedule_upcoming.xml`, `GttmsLogic.kt` (`MainTab`, `ScheduleDay`, `weekSchedule`), `MainActivity.kt` (`renderBottomBar()`, `renderScheduleTab()`, `daySquare0..6`) | Taps days `1 SUN`–`7 SAT` to show dynamic `CURRENT` vs `COMING UP` cards, and explains Resident waste schedule vs Driver `Route A` + `View Route`. |
| **5. Pegarro, Sapphaira Clhoe M.** | **Role Settings, Dark Mode & QA Testing** | `activity_main.xml` (`tabSettings`), `GttmsLogic.kt` (`avatarForName()`, `alertLeadOptions`), `MainActivity.kt` (`renderSettingsTab()`, `btnSettingsEdit`, `rowAlertLead`, `updateSwitch()`), and `GttmsLogicTest.kt` | Demos `Edit` profile dialog, Resident `SMS`/`When to Alert?`, Guest `"Login to Access"` overlay, `Dark Mode` toggle, `Log Out`, and the 6 passing JUnit tests. |

---

## 8. References and Acknowledgments
- **Approved Capstone System:** *GTTMS: Real-Time Garbage Truck Tracking and Management System for West Bank Road, Barangay San Andres, Cainta* (Group 01 Research Paper & `MihoWyllt/GTTMS-APP` UI/UX Reference).
- **Android Documentation:** Android Developers — `LinearLayout`, `EditText`, `Button`, `TextView`, `AppCompatActivity`, and `View.setOnClickListener` Reference (https://developer.android.com/).
- **Prototype Source Repository:** `MihoWyllt/GTTMS-FinalExam` (https://github.com/MihoWyllt/GTTMS-FinalExam).
