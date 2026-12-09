package com.gttms.finalexam

import kotlin.math.roundToInt

data class RegisteredResident(
    val username: String,
    val password: String,
    val phoneNumber: String,
)

data class AuthResult(
    val success: Boolean,
    val message: String,
    val displayName: String = "",
    val roleLabel: String = "",
)

data class TrackerResult(
    val success: Boolean,
    val etaHeadline: String,
    val detailsOutput: String,
)

/**
 * Pure Kotlin Input-Process-Output (IPO) logic for the 3 Final Exam features:
 * 1. Resident Registration (Sign-Up)
 * 2. User Login & Role Verification
 * 3. Truck Arrival ETA & Set-Out Monitor
 */
object GttmsLogic {

    private val spotLocations = mapOf(
        "A" to "Pickup Point A — Floodway Bridge Entry, West Bank Rd.",
        "B" to "Pickup Point B — San Andres Gate 2, West Bank Rd.",
        "C" to "Pickup Point C — Cup Street, West Bank Rd.",
        "D" to "Pickup Point D — Creamer St., West Bank Rd.",
        "E" to "Pickup Point E — Sitio Victoria Turnaround, Cainta",
    )

    // Feature 1: Resident Registration (IPO)
    fun registerResident(
        usernameInput: String,
        passwordInput: String,
        confirmPasswordInput: String,
        phoneInput: String,
        otpInput: String,
    ): Pair<RegisteredResident?, String> {
        val username = usernameInput.trim()
        val password = passwordInput.trim()
        val confirm = confirmPasswordInput.trim()
        val phone = phoneInput.trim()
        val otp = otpInput.trim()

        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty() || phone.isEmpty() || otp.isEmpty()) {
            return null to "Please complete all registration fields and your 4-Pin OTP."
        }
        if (password.length < 6) {
            return null to "Password must be at least 6 characters long."
        }
        if (password != confirm) {
            return null to "Passwords do not match. Please re-enter Confirm Password."
        }
        val digitsOnlyPhone = phone.filter(Char::isDigit)
        if (digitsOnlyPhone.length < 10) {
            return null to "Enter a valid +63 mobile number (10 digits, e.g., 9171234567)."
        }
        if (otp.length != 4 || !otp.all(Char::isDigit)) {
            return null to "4-Pin OTP must contain exactly 4 numeric digits."
        }

        val account = RegisteredResident(
            username = username,
            password = password,
            phoneNumber = "+63$digitsOnlyPhone",
        )
        return account to "Registration successful for '$username' (${account.phoneNumber}). You may now log in!"
    }

    // Feature 2: User Login & Role Check (IPO)
    fun authenticateUser(
        usernameInput: String,
        passwordInput: String,
        roleInput: String,
        registeredResident: RegisteredResident?,
    ): AuthResult {
        val username = usernameInput.trim()
        val password = passwordInput.trim()
        val roleNormalized = roleInput.trim().lowercase()

        if (username.isEmpty() || password.isEmpty()) {
            return AuthResult(
                success = false,
                message = "Please enter both Username and Password.",
            )
        }

        val resolvedRole = when {
            roleNormalized.contains("driver") -> "Driver"
            roleNormalized.isEmpty() || roleNormalized.contains("resident") -> "Resident"
            else -> return AuthResult(
                success = false,
                message = "Invalid Role '$roleInput'. Enter 'Resident' or 'Driver'.",
            )
        }

        // Check registered account created in Feature 1 first
        if (registeredResident != null && username.equals(registeredResident.username, ignoreCase = true)) {
            return if (password == registeredResident.password) {
                AuthResult(
                    success = true,
                    message = "Login verified for registered resident ${registeredResident.username}.",
                    displayName = registeredResident.username,
                    roleLabel = "Verified Resident (${registeredResident.phoneNumber})",
                )
            } else {
                AuthResult(success = false, message = "Incorrect password for '${registeredResident.username}'.")
            }
        }

        // Built-in demo credentials for Resident & Driver flows
        return when {
            resolvedRole == "Resident" && username.equals("resident", ignoreCase = true) && password == "gttms123" ->
                AuthResult(true, "Logged in as Demo Resident.", "Maria Santos", "Verified Resident • Route A")

            resolvedRole == "Driver" && username.equals("driver", ignoreCase = true) && password == "truck17" ->
                AuthResult(true, "Logged in as Truck 17 Driver.", "Dog Driver", "Driver • Truck 17 (Route A)")

            else ->
                AuthResult(
                    success = false,
                    message = "Account not found or wrong password. Try Sign-Up first or use demo credentials.",
                )
        }
    }

    // Feature 3: Truck Arrival ETA & Set-Out Status (IPO)
    fun evaluateTruckArrival(
        spotCodeInput: String,
        distanceKmInput: String,
        fillPercentInput: String,
    ): TrackerResult {
        val spotRaw = spotCodeInput.trim()
        val distanceKm = distanceKmInput.trim().toDoubleOrNull()
        val fillPercent = fillPercentInput.trim().toIntOrNull()

        if (spotRaw.isEmpty() || distanceKm == null || fillPercent == null) {
            return TrackerResult(
                success = false,
                etaHeadline = "Estimated Time of Arrival: -- Minutes",
                detailsOutput = "Enter Pick-Up Spot (A-E), Distance (km), and Truck Fill % (0-100).",
            )
        }
        if (distanceKm < 0.0 || fillPercent !in 0..100) {
            return TrackerResult(
                success = false,
                etaHeadline = "Estimated Time of Arrival: -- Minutes",
                detailsOutput = "Distance must be >= 0 km and Fill % must be between 0 and 100.",
            )
        }

        val spotKey = spotRaw.uppercase().take(1)
        val spotAddress = spotLocations[spotKey] ?: "Custom West Bank Location: $spotRaw"

        // Corridor average speed ~18 km/h + 2 mins stop dwell buffer
        val etaMinutes = ((distanceKm / 18.0) * 60.0 + 2.0).roundToInt().coerceAtLeast(1)
        val remainingCapacity = 100 - fillPercent

        val setOutAdvice = when {
            fillPercent >= 90 -> "Truck Is Near Full ($fillPercent%) — Next round trip or backup truck may collect."
            etaMinutes <= 10 -> "IMMEDIATE SET-OUT ALERT — Bring garbage outside now."
            etaMinutes <= 20 -> "GET READY SOON — Keep garbage indoors until final alert."
            else -> "STANDBY — Do not leave garbage on West Bank Rd. curb yet."
        }

        val details = buildString {
            appendLine("Location: $spotAddress")
            appendLine("Distance: ${"%.2f".format(distanceKm)} km away | Truck Is $fillPercent% Full ($remainingCapacity% Free)")
            append("Alert Status: $setOutAdvice")
        }

        return TrackerResult(
            success = true,
            etaHeadline = "Estimated Time of Arrival: $etaMinutes Minutes",
            detailsOutput = details,
        )
    }
}
