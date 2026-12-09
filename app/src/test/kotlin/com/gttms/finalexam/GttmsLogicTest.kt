package com.gttms.finalexam

import org.junit.Assert.assertTrue
import org.junit.Test

class GttmsLogicTest {

    @Test
    fun feature1_scheduleSummary_processesValidInput() {
        val output = GttmsLogic.buildScheduleSummary("Maria Santos", "C", "Nabubulok")
        assertTrue(output.contains("Maria Santos"))
        assertTrue(output.contains("Cup Street"))
        assertTrue(output.contains("Mon / Tue / Fri"))
    }

    @Test
    fun feature1_scheduleSummary_handlesEmptyInput() {
        val output = GttmsLogic.buildScheduleSummary("", "C", "General")
        assertTrue(output.contains("Please fill in"))
    }

    @Test
    fun feature2_etaCalculation_triggersImmediateAlert() {
        val output = GttmsLogic.computeEtaSummary("1.8", "18", "2")
        assertTrue(output.contains("10 Minutes"))
        assertTrue(output.contains("IMMEDIATE SET-OUT ALERT"))
    }

    @Test
    fun feature2_etaCalculation_rejectsZeroSpeed() {
        val output = GttmsLogic.computeEtaSummary("1.8", "0", "2")
        assertTrue(output.contains("greater than 0"))
    }

    @Test
    fun feature3_densityEvaluation_computesLoadAndScore() {
        val output = GttmsLogic.evaluateDensitySummary("50", "2", "1")
        assertTrue(output.contains("50% Full (50% Capacity Remaining)"))
        assertTrue(output.contains("2 of 5 stops (40%)"))
        assertTrue(output.contains("MODERATE DENSITY"))
    }

    @Test
    fun feature3_densityEvaluation_flagsFullLoadAtNinety() {
        val output = GttmsLogic.evaluateDensitySummary("95", "5", "2")
        assertTrue(output.contains("FULL LOAD"))
    }
}
