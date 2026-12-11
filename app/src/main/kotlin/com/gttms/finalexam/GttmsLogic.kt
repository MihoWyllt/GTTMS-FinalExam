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
