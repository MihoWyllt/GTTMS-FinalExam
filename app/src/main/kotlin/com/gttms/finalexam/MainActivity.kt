package com.gttms.finalexam

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Feature 1 views: Resident Registration
        val etResidentName: EditText = findViewById(R.id.etResidentName)
        val etPickupSpot: EditText = findViewById(R.id.etPickupSpot)
        val etMobileNumber: EditText = findViewById(R.id.etMobileNumber)
        val btnRegisterResident: Button = findViewById(R.id.btnRegisterResident)
        val tvResidentOutput: TextView = findViewById(R.id.tvResidentOutput)

        // Feature 2 views: Collection Arrival Estimator (ETA)
        val etDistanceKm: EditText = findViewById(R.id.etDistanceKm)
        val etStopDelayMinutes: EditText = findViewById(R.id.etStopDelayMinutes)
        val btnComputeEta: Button = findViewById(R.id.btnComputeEta)
        val tvEtaOutput: TextView = findViewById(R.id.tvEtaOutput)

        // Feature 3 views: Truck Load & Waste Density
        val etTruckLoadPercent: EditText = findViewById(R.id.etTruckLoadPercent)
        val etRoundTrips: EditText = findViewById(R.id.etRoundTrips)
        val btnEvaluateLoad: Button = findViewById(R.id.btnEvaluateLoad)
        val tvLoadOutput: TextView = findViewById(R.id.tvLoadOutput)

        // Feature 1 Click Listener
        btnRegisterResident.setOnClickListener {
            val result = GttmsLogic.registerResident(
                nameInput = etResidentName.text.toString(),
                spotInput = etPickupSpot.text.toString(),
                mobileInput = etMobileNumber.text.toString(),
            )
            tvResidentOutput.text = result.summaryText
        }

        // Feature 2 Click Listener
        btnComputeEta.setOnClickListener {
            val result = GttmsLogic.calculateTruckEta(
                distanceKmInput = etDistanceKm.text.toString(),
                delayMinutesInput = etStopDelayMinutes.text.toString(),
            )
            tvEtaOutput.text = result.summaryText
        }

        // Feature 3 Click Listener
        btnEvaluateLoad.setOnClickListener {
            val result = GttmsLogic.evaluateTruckLoad(
                fillPercentInput = etTruckLoadPercent.text.toString(),
                roundTripsInput = etRoundTrips.text.toString(),
            )
            tvLoadOutput.text = result.summaryText
        }
    }
}
