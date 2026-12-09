package com.gttms.finalexam

enum class UserRole(val label: String) {
    RESIDENT("Resident"),
    DRIVER("Driver"),
    GUEST("Guest"),
}

enum class MainTab {
    MAP,
    SCHEDULE,
    SETTINGS,
}

data class RegisteredAccount(
    val username: String,
    val password: String,
    val phone: String,
    val role: UserRole,
)

data class AuthResult(
    val success: Boolean,
    val displayName: String,
    val subtitle: String,
    val avatarTag: String,
    val role: UserRole,
    val message: String,
)

data class ScheduleDay(
    val dayNumber: Int,
    val shortDay: String,
    val wasteOrRouteTitle: String,
    val driverRouteTitle: String,
    val timeWindow: String,
    val truckLabel: String,
)

data class PickupStop(
    val code: String,
    val name: String,
    val distanceKmLabel: String,
    val etaMinutes: Int,
)

data class DriverRouteSnapshot(
    val currentStopIndex: Int,
    val currentStop: PickupStop,
    val nextStop: PickupStop?,
    val percentComplete: Int,
    val stopsSummary: String,
    val completedCycle: Boolean,
)

object GttmsLogic {

    val weekSchedule = listOf(
        ScheduleDay(1, "SUN", "GENERAL WASTE", "Route A", "8:00PM - -:--", "TRUCK\n3"),
        ScheduleDay(2, "MON", "NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK\n3"),
        ScheduleDay(3, "TUE", "NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK\n3"),
        ScheduleDay(4, "WED", "DI-NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK\n3"),
        ScheduleDay(5, "THU", "GENERAL WASTE", "Route A", "8:00PM - -:--", "TRUCK\n3"),
        ScheduleDay(6, "FRI", "NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK\n3"),
        ScheduleDay(7, "SAT", "GENERAL WASTE", "Route A", "8:00PM - -:--", "TRUCK\n3"),
    )

    val routeAStops = listOf(
        PickupStop("A", "Floodway Bridge Entry, West Bank Rd.", "2.2km away", 18),
        PickupStop("B", "San Andres Gate 2, West Bank Rd.", "1.6km away", 14),
        PickupStop("C", "Cup Street West Bank Rd.", "1km away", 10),
        PickupStop("D", "Creamer St. West Bank Rd.", "0.5km away", 5),
        PickupStop("E", "Sitio Victoria Turnaround, Cainta", "0.2km away", 2),
    )

    val alertLeadOptions = listOf(
        "1 Pick-up Point Early",
        "2 Pick-up Points Early",
        "10 Minutes Before Arrival",
    )

    /** Feature 1: Registers a Resident or Driver account after validating inputs and 4-digit OTP. */
    fun registerAccount(
        usernameInput: String,
        passwordInput: String,
        confirmPasswordInput: String,
        phoneInput: String,
        otpInput: String,
        role: UserRole,
        existingAccounts: List<RegisteredAccount> = emptyList(),
    ): Pair<RegisteredAccount?, String> {
        val username = usernameInput.trim()
        val phone = phoneInput.trim().filter(Char::isDigit)
        val otp = otpInput.trim()

        return when {
            role == UserRole.GUEST ->
                null to "Guest accounts do not require registration."
            username.length < 3 ->
                null to "Username must be at least 3 characters."
            existingAccounts.any { it.username.equals(username, ignoreCase = true) } ->
                null to "Username '$username' is already registered."
            passwordInput.length < 6 ->
                null to "Password must be at least 6 characters."
            passwordInput != confirmPasswordInput ->
                null to "Passwords do not match. Re-enter confirmation."
            phone.length != 10 ->
                null to "Enter the 10-digit +63 mobile number (e.g., 9171234567)."
            otp.length != 4 || !otp.all(Char::isDigit) ->
                null to "Enter a valid 4-digit numeric OTP."
            else -> {
                val account = RegisteredAccount(username, passwordInput, "+63$phone", role)
                account to "${role.label} '$username' registered. Please login to continue."
            }
        }
    }

    /** Feature 2: Authenticates Resident or Driver against session accounts or demo credentials. */
    fun authenticateUser(
        usernameInput: String,
        passwordInput: String,
        selectedRole: UserRole,
        registeredAccounts: List<RegisteredAccount> = emptyList(),
    ): AuthResult {
        val username = usernameInput.trim()
        if (username.isEmpty() || passwordInput.isEmpty()) {
            return AuthResult(
                success = false,
                displayName = "",
                subtitle = "",
                avatarTag = "",
                role = selectedRole,
                message = "Please enter both username and password.",
            )
        }

        val matchingRegistered = registeredAccounts.firstOrNull {
            it.username.equals(username, ignoreCase = true) && it.role == selectedRole
        }
        if (matchingRegistered != null) {
            return if (passwordInput == matchingRegistered.password) {
                buildAuthenticatedSession(matchingRegistered.username, selectedRole)
            } else {
                AuthResult(
                    success = false,
                    displayName = "",
                    subtitle = "",
                    avatarTag = "",
                    role = selectedRole,
                    message = "Incorrect password for ${selectedRole.label} '$username'.",
                )
            }
        }

        val expectedDemoUser = if (selectedRole == UserRole.DRIVER) "driver" else "resident"
        val expectedDemoPass = if (selectedRole == UserRole.DRIVER) "truck17" else "gttms123"
        if (!username.equals(expectedDemoUser, ignoreCase = true) || passwordInput != expectedDemoPass) {
            return AuthResult(
                success = false,
                displayName = "",
                subtitle = "",
                avatarTag = "",
                role = selectedRole,
                message = "Invalid ${selectedRole.label} login. Register via Sign-Up or use $expectedDemoUser / $expectedDemoPass.",
            )
        }

        val sessionDisplay = if (selectedRole == UserRole.DRIVER) "Dog Driver" else username
        return buildAuthenticatedSession(sessionDisplay, selectedRole)
    }

    fun buildGuestSession(): AuthResult = AuthResult(
        success = true,
        displayName = "Guest67",
        subtitle = "Login to edit profile",
        avatarTag = ":3",
        role = UserRole.GUEST,
        message = "Browsing as Guest.",
    )

    private fun buildAuthenticatedSession(displayName: String, role: UserRole): AuthResult {
        val subtitle = if (role == UserRole.DRIVER) "Driver 1 | Truck 3" else "Verified Resident"
        return AuthResult(
            success = true,
            displayName = displayName,
            subtitle = subtitle,
            avatarTag = avatarForName(displayName),
            role = role,
            message = "Logged in as $displayName (${role.label}).",
        )
    }

    fun avatarForName(name: String): String {
        val parts = name.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return when {
            parts.isEmpty() -> "GT"
            parts.size >= 2 -> "${parts[0].first()}${parts[1].first()}".uppercase()
            else -> parts[0].take(2).uppercase()
        }
    }

    /** Feature 3: Computes active route stop progress when a Driver advances collection. */
    fun routeSnapshotFor(stopIndex: Int, completedCycle: Boolean = false): DriverRouteSnapshot {
        val safeIdx = stopIndex.coerceIn(0, routeAStops.lastIndex)
        val current = routeAStops[safeIdx]
        val next = routeAStops.getOrNull(safeIdx + 1)
        val percent = ((safeIdx * 100) / routeAStops.size).coerceIn(0, 100)
        return DriverRouteSnapshot(
            currentStopIndex = safeIdx,
            currentStop = current,
            nextStop = next,
            percentComplete = percent,
            stopsSummary = "$safeIdx of ${routeAStops.size} stops collected",
            completedCycle = completedCycle,
        )
    }

    fun advanceDriverStop(currentStopIndex: Int): DriverRouteSnapshot {
        val nextIdx = (currentStopIndex + 1) % routeAStops.size
        val finished = nextIdx == 0
        return routeSnapshotFor(if (finished) 2 else nextIdx, completedCycle = finished)
    }
}
