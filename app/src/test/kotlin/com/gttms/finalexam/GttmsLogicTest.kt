package com.gttms.finalexam

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GttmsLogicTest {

    @Test
    fun feature1_registerResident_acceptsValidDetailsAndOtp() {
        val (account, msg) = GttmsLogic.registerResident(
            usernameInput = "juan2026",
            passwordInput = "secret123",
            confirmPasswordInput = "secret123",
            phoneInput = "9171234567",
            otpInput = "4821",
        )
        assertNotNull(account)
        assertTrue(msg.contains("Registration successful"))
    }

    @Test
    fun feature1_registerResident_rejectsMismatchedPassword() {
        val (account, msg) = GttmsLogic.registerResident(
            usernameInput = "juan2026",
            passwordInput = "secret123",
            confirmPasswordInput = "different",
            phoneInput = "9171234567",
            otpInput = "4821",
        )
        assertNull(account)
        assertTrue(msg.contains("do not match"))
    }

    @Test
    fun feature2_login_acceptsNewlyRegisteredAccount() {
        val (account, _) = GttmsLogic.registerResident("maria", "pass1234", "pass1234", "9175551234", "1234")
        val auth = GttmsLogic.authenticateUser("maria", "pass1234", "Resident", account)
        assertTrue(auth.success)
        assertTrue(auth.roleLabel.contains("Verified Resident"))
    }

    @Test
    fun feature2_login_rejectsWrongPassword() {
        val auth = GttmsLogic.authenticateUser("driver", "wrongpass", "Driver", null)
        assertFalse(auth.success)
    }

    @Test
    fun feature3_tracker_computesEtaAndSetOutAlert() {
        val result = GttmsLogic.evaluateTruckArrival("C", "1.8", "50")
        assertTrue(result.success)
        assertTrue(result.etaHeadline.contains("8 Minutes"))
        assertTrue(result.detailsOutput.contains("Cup Street"))
        assertTrue(result.detailsOutput.contains("Truck Is 50% Full"))
    }

    @Test
    fun feature3_tracker_validatesBounds() {
        val result = GttmsLogic.evaluateTruckArrival("C", "1.0", "150")
        assertFalse(result.success)
        assertTrue(result.detailsOutput.contains("between 0 and 100"))
    }
}
