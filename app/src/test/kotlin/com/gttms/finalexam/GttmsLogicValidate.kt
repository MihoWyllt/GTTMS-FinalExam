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
