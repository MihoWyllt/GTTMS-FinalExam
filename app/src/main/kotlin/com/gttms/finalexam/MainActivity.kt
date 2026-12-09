package com.gttms.finalexam

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var registeredAccount: RegisteredResident? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Screen sections inside single XML layout
        val sectionLogin: ScrollView = findViewById(R.id.sectionLogin)
        val sectionSignUp: ScrollView = findViewById(R.id.sectionSignUp)
        val sectionTracker: ScrollView = findViewById(R.id.sectionTracker)

        // Login controls (Feature 2)
        val etLoginUsername: EditText = findViewById(R.id.etLoginUsername)
        val etLoginPassword: EditText = findViewById(R.id.etLoginPassword)
        val etLoginRole: EditText = findViewById(R.id.etLoginRole)
        val btnLogin: Button = findViewById(R.id.btnLogin)
        val btnGoToSignUp: Button = findViewById(R.id.btnGoToSignUp)
        val btnContinueGuest: Button = findViewById(R.id.btnContinueGuest)
        val tvLoginOutput: TextView = findViewById(R.id.tvLoginOutput)

        // Registration controls (Feature 1)
        val etRegUsername: EditText = findViewById(R.id.etRegUsername)
        val etRegPassword: EditText = findViewById(R.id.etRegPassword)
        val etRegConfirmPassword: EditText = findViewById(R.id.etRegConfirmPassword)
        val etRegPhone: EditText = findViewById(R.id.etRegPhone)
        val etRegOtp: EditText = findViewById(R.id.etRegOtp)
        val btnSignUp: Button = findViewById(R.id.btnSignUp)
        val btnBackToLogin: Button = findViewById(R.id.btnBackToLogin)
        val tvRegOutput: TextView = findViewById(R.id.tvRegOutput)

        // Truck ETA & Set-Out Monitor controls (Feature 3)
        val tvWelcomeUser: TextView = findViewById(R.id.tvWelcomeUser)
        val tvSessionRole: TextView = findViewById(R.id.tvSessionRole)
        val btnLogout: Button = findViewById(R.id.btnLogout)
        val tvEtaHeadline: TextView = findViewById(R.id.tvEtaHeadline)
        val etSpotCode: EditText = findViewById(R.id.etSpotCode)
        val etDistanceKm: EditText = findViewById(R.id.etDistanceKm)
        val etFillPercent: EditText = findViewById(R.id.etFillPercent)
        val btnCheckTruckEta: Button = findViewById(R.id.btnCheckTruckEta)
        val tvTrackerOutput: TextView = findViewById(R.id.tvTrackerOutput)

        fun showSection(target: View) {
            sectionLogin.visibility = if (target == sectionLogin) View.VISIBLE else View.GONE
            sectionSignUp.visibility = if (target == sectionSignUp) View.VISIBLE else View.GONE
            sectionTracker.visibility = if (target == sectionTracker) View.VISIBLE else View.GONE
        }

        // Navigate Login <-> Sign-Up
        btnGoToSignUp.setOnClickListener {
            showSection(sectionSignUp)
        }
        btnBackToLogin.setOnClickListener {
            showSection(sectionLogin)
        }

        // Feature 1: Resident Registration
        btnSignUp.setOnClickListener {
            val (newUser, statusMessage) = GttmsLogic.registerResident(
                usernameInput = etRegUsername.text.toString(),
                passwordInput = etRegPassword.text.toString(),
                confirmPasswordInput = etRegConfirmPassword.text.toString(),
                phoneInput = etRegPhone.text.toString(),
                otpInput = etRegOtp.text.toString(),
            )
            tvRegOutput.text = statusMessage
            if (newUser != null) {
                registeredAccount = newUser
                etLoginUsername.setText(newUser.username)
                etLoginRole.setText("Resident")
                tvLoginOutput.text = statusMessage
                showSection(sectionLogin)
            }
        }

        // Feature 2: User Login & Role Verification
        btnLogin.setOnClickListener {
            val result = GttmsLogic.authenticateUser(
                usernameInput = etLoginUsername.text.toString(),
                passwordInput = etLoginPassword.text.toString(),
                roleInput = etLoginRole.text.toString(),
                registeredResident = registeredAccount,
            )
            tvLoginOutput.text = result.message
            if (result.success) {
                tvWelcomeUser.text = "Welcome, ${result.displayName}"
                tvSessionRole.text = result.roleLabel
                showSection(sectionTracker)
            }
        }

        // Guest Mode shortcut (read-only access to Feature 3)
        btnContinueGuest.setOnClickListener {
            tvWelcomeUser.text = "Welcome, Guest67"
            tvSessionRole.text = "Guest Mode (View-Only Schedule & ETA)"
            showSection(sectionTracker)
        }

        // Feature 3: Truck Arrival ETA & Set-Out Check
        btnCheckTruckEta.setOnClickListener {
            val trackerResult = GttmsLogic.evaluateTruckArrival(
                spotCodeInput = etSpotCode.text.toString(),
                distanceKmInput = etDistanceKm.text.toString(),
                fillPercentInput = etFillPercent.text.toString(),
            )
            tvEtaHeadline.text = trackerResult.etaHeadline
            tvTrackerOutput.text = trackerResult.detailsOutput
        }

        // Log Out back to Login Screen
        btnLogout.setOnClickListener {
            etLoginPassword.text.clear()
            tvEtaHeadline.text = "Estimated Time of Arrival: -- Minutes"
            tvTrackerOutput.text = "Spot location, ETA status, and Truck fill summary will appear here."
            showSection(sectionLogin)
        }
    }
}
