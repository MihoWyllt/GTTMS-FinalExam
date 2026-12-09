package com.gttms.finalexam

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GttmsLogicTest {

    @Test
    fun feature1_registerResident_andDriver_acceptValidInputs() {
        val (resident, resMsg) = GttmsLogic.registerAccount(
            usernameInput = "juan2026",
            passwordInput = "secret123",
            confirmPasswordInput = "secret123",
            phoneInput = "9171234567",
            otpInput = "4821",
            role = UserRole.RESIDENT,
        )
        assertNotNull(resident)
        assertEquals(UserRole.RESIDENT, resident?.role)
        assertTrue(resMsg.contains("registered"))

        val (driver, drvMsg) = GttmsLogic.registerAccount(
            usernameInput = "driver_rey",
            passwordInput = "route777",
            confirmPasswordInput = "route777",
            phoneInput = "9187654321",
            otpInput = "1029",
            role = UserRole.DRIVER,
            existingAccounts = listOfNotNull(resident),
        )
        assertNotNull(driver)
        assertEquals(UserRole.DRIVER, driver?.role)
        assertTrue(drvMsg.contains("Driver"))
    }

    @Test
    fun feature1_registerAccount_rejectsInvalidOtpOrMismatch() {
        val (mismatch, mismatchMsg) = GttmsLogic.registerAccount(
            usernameInput = "maria",
            passwordInput = "secret123",
            confirmPasswordInput = "different",
            phoneInput = "9171234567",
            otpInput = "1234",
            role = UserRole.RESIDENT,
        )
        assertNull(mismatch)
        assertTrue(mismatchMsg.contains("do not match"))

        val (badOtp, otpMsg) = GttmsLogic.registerAccount(
            usernameInput = "maria",
            passwordInput = "secret123",
            confirmPasswordInput = "secret123",
            phoneInput = "9171234567",
            otpInput = "12a",
            role = UserRole.DRIVER,
        )
        assertNull(badOtp)
        assertTrue(otpMsg.contains("4-digit"))
    }

    @Test
    fun feature2_login_acceptsRegisteredResidentDriverAndGuest() {
        val resAccount = RegisteredAccount("juan2026", "secret123", "+639171234567", UserRole.RESIDENT)
        val drvAccount = RegisteredAccount("driver_rey", "route777", "+639187654321", UserRole.DRIVER)

        val resAuth = GttmsLogic.authenticateUser("juan2026", "secret123", UserRole.RESIDENT, listOf(resAccount, drvAccount))
        assertTrue(resAuth.success)
        assertEquals("Verified Resident", resAuth.subtitle)

        val drvAuth = GttmsLogic.authenticateUser("driver_rey", "route777", UserRole.DRIVER, listOf(resAccount, drvAccount))
        assertTrue(drvAuth.success)
        assertEquals("Driver 1 | Truck 3", drvAuth.subtitle)

        val guestAuth = GttmsLogic.buildGuestSession()
        assertTrue(guestAuth.success)
        assertEquals(UserRole.GUEST, guestAuth.role)
        assertEquals("Guest67", guestAuth.displayName)
    }

    @Test
    fun feature2_login_rejectsWrongRoleOrPassword() {
        val wrongPass = GttmsLogic.authenticateUser("driver", "wrongpass", UserRole.DRIVER)
        assertFalse(wrongPass.success)

        val wrongRole = GttmsLogic.authenticateUser("driver", "truck17", UserRole.RESIDENT)
        assertFalse(wrongRole.success)
    }

    @Test
    fun feature3_driverRouteAdvancesAndUpdatesResidentSnapshot() {
        val startSnap = GttmsLogic.routeSnapshotFor(2)
        assertEquals("C", startSnap.currentStop.code)
        assertEquals(40, startSnap.percentComplete)

        val nextSnap = GttmsLogic.advanceDriverStop(2)
        assertEquals("D", nextSnap.currentStop.code)
        assertEquals(60, nextSnap.percentComplete)
        assertEquals("3 of 5 stops collected", nextSnap.stopsSummary)

        val cycleWrap = GttmsLogic.advanceDriverStop(4)
        assertTrue(cycleWrap.completedCycle)
        assertEquals(2, cycleWrap.currentStopIndex)
    }

    @Test
    fun feature3_scheduleAndAvatarHelpersMatchGttmsApp() {
        assertEquals(7, GttmsLogic.weekSchedule.size)
        assertEquals("GENERAL WASTE", GttmsLogic.weekSchedule[0].wasteOrRouteTitle)
        assertEquals("DD", GttmsLogic.avatarForName("Dog Driver"))
        assertEquals("JU", GttmsLogic.avatarForName("juan2026"))
    }
}
