package com.gttms.finalexam

import kotlin.math.roundToInt

/**
 * Pure Kotlin Input-Process-Output (IPO) helper logic for the 3 core GTTMS features
 * along West Bank Road, Barangay San Andres, Cainta, Rizal.
 */
object GttmsLogic {

    private val spotNames = mapOf(
        "A" to "Spot A - Floodway Bridge Entry, West Bank Rd.",
        "B" to "Spot B - San Andres Gate 2, West Bank Rd.",
        "C" to "Spot C - Cup Street, West Bank Rd.",
        "D" to "Spot D - Creamer St., West Bank Rd.",
        "E" to "Spot E - Sitio Victoria Turnaround, Cainta",
    )

    // Feature 1: Resident Set-Out & Schedule Verification (IPO)
    fun buildScheduleSummary(
        residentNameInput: String,
        pickupSpotInput: String,
        wasteTypeInput: String,
    ): String {
        val name = residentNameInput.trim()
        val spotRaw = pickupSpotInput.trim()
        val wasteRaw = wasteTypeInput.trim()

        if (name.isEmpty() || spotRaw.isEmpty() || wasteRaw.isEmpty()) {
            return "Please fill in Resident Name, Pick-Up Spot, and Waste Category."
        }

        val spotKey = spotRaw.uppercase().take(1)
        val spotLocation = spotNames[spotKey] ?: "Custom West Bank Location: $spotRaw"

        val normalizedWaste = wasteRaw.lowercase()
        val (categoryLabel, scheduleDay, assignedTruck) = when {
            normalizedWaste.contains("di") || normalizedWaste.contains("non") ->
                Triple("DI-NABUBULOK (Non-Biodegradable)", "Wednesday • 8:00 PM", "Truck 3 (Route A)")
            normalizedWaste.contains("nabu") || normalizedWaste.contains("bio") ->
                Triple("NABUBULOK (Biodegradable)", "Mon / Tue / Fri • 8:00 PM", "Truck 3 (Route A)")
            else ->
                Triple("GENERAL WASTE", "Sun / Thu / Sat • 8:00 PM", "Truck 17 (Route A)")
        }

        return buildString {
            appendLine("Resident: $name")
            appendLine("Assigned Spot: $spotLocation")
            appendLine("Category: $categoryLabel")
            appendLine("Schedule: $scheduleDay ($assignedTruck)")
            append("Action: Keep waste indoors until truck enters nearby alert zone.")
        }
    }

    // Feature 2: Truck Arrival ETA & Proximity Alert Calculation (IPO)
    fun computeEtaSummary(
        distanceKmInput: String,
        speedKmhInput: String,
        stopsRemainingInput: String,
    ): String {
        val distanceKm = distanceKmInput.trim().toDoubleOrNull()
        val speedKmh = speedKmhInput.trim().toDoubleOrNull()
        val stopsRemaining = stopsRemainingInput.trim().toIntOrNull()

        if (distanceKm == null || speedKmh == null || stopsRemaining == null) {
            return "Enter valid numeric values for Distance (km), Speed (km/h), and Stops."
        }
        if (distanceKm < 0.0 || speedKmh <= 0.0 || stopsRemaining < 0) {
            return "Distance and Stops must be 0 or higher, and Speed must be greater than 0."
        }

        val travelMinutes = (distanceKm / speedKmh) * 60.0
        val stopDelayMinutes = stopsRemaining * 2.0
        val totalEtaMinutes = (travelMinutes + stopDelayMinutes).roundToInt().coerceAtLeast(1)

        val alertStatus = when {
            totalEtaMinutes <= 10 -> "IMMEDIATE SET-OUT ALERT (Bring trash to curb now)"
            totalEtaMinutes <= 20 -> "PREPARATION ALERT (Truck approaching next sector)"
            else -> "STANDBY (Do not leave trash on curb yet)"
        }

        return buildString {
            appendLine("Travel Time: ${"%.1f".format(travelMinutes)} mins (${"%.2f".format(distanceKm)} km @ ${"%.0f".format(speedKmh)} km/h)")
            appendLine("Stop Dwell Buffer: ${stopDelayMinutes.roundToInt()} mins ($stopsRemaining stop/s)")
            appendLine("Estimated Time of Arrival: $totalEtaMinutes Minutes")
            append("Proximity Status: $alertStatus")
        }
    }

    // Feature 3: Driver Fill Level & Trash Density Forecast (IPO)
    fun evaluateDensitySummary(
        fillPercentInput: String,
        stopsCollectedInput: String,
        roundTripsInput: String,
    ): String {
        val fillPercent = fillPercentInput.trim().toIntOrNull()
        val stopsCollected = stopsCollectedInput.trim().toIntOrNull()
        val roundTrips = roundTripsInput.trim().toIntOrNull()

        if (fillPercent == null || stopsCollected == null || roundTrips == null) {
            return "Enter valid whole numbers for Fill %, Collected Stops, and Round Trips."
        }
        if (fillPercent !in 0..100 || stopsCollected !in 0..5 || roundTrips < 0) {
            return "Fill % must be 0-100, Stops Collected must be 0-5, and Round Trips >= 0."
        }

        val remainingCapacity = 100 - fillPercent
        val routeProgress = (stopsCollected * 100) / 5
        // Weighted normalized score (0.00 - 1.00) combining fill level, stops, and round trips
        val rawDensity = (fillPercent / 100.0) * 0.65 + (stopsCollected / 5.0) * 0.25 + (roundTrips.coerceAtMost(3) / 3.0) * 0.10
        val densityScore = rawDensity.coerceIn(0.0, 1.0)

        val recommendation = when {
            fillPercent >= 90 -> "FULL LOAD — Proceed to dumpsite unloading immediately."
            densityScore >= 0.70 -> "HIGH WASTE DENSITY — Advise admin to prepare backup truck."
            densityScore >= 0.40 -> "MODERATE DENSITY — Continue normal Route A collection."
            else -> "LOW DENSITY — Normal collection capacity available."
        }

        return buildString {
            appendLine("Truck Load: $fillPercent% Full ($remainingCapacity% Capacity Remaining)")
            appendLine("Route Progress: $stopsCollected of 5 stops ($routeProgress%) | Round Trips: $roundTrips")
            appendLine("Activity Trash Density Score: ${"%.2f".format(densityScore)} / 1.00")
            append("Dispatch Status: $recommendation")
        }
    }
}
