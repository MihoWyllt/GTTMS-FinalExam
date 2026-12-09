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

        // Feature 1 UI references
        val etResidentName: EditText = findViewById(R.id.etResidentName)
        val etPickupSpot: EditText = findViewById(R.id.etPickupSpot)
        val etWasteType: EditText = findViewById(R.id.etWasteType)
        val btnCheckSchedule: Button = findViewById(R.id.btnCheckSchedule)
        val tvScheduleOutput: TextView = findViewById(R.id.tvScheduleOutput)

        // Feature 2 UI references
        val etDistanceKm: EditText = findViewById(R.id.etDistanceKm)
        val etTruckSpeedKmh: EditText = findViewById(R.id.etTruckSpeedKmh)
        val etRemainingStops: EditText = findViewById(R.id.etRemainingStops)
        val btnCalculateEta: Button = findViewById(R.id.btnCalculateEta)
        val tvEtaOutput: TextView = findViewById(R.id.tvEtaOutput)

        // Feature 3 UI references
        val etFillPercent: EditText = findViewById(R.id.etFillPercent)
        val etStopsCollected: EditText = findViewById(R.id.etStopsCollected)
        val etRoundTrips: EditText = findViewById(R.id.etRoundTrips)
        val btnCalculateDensity: Button = findViewById(R.id.btnCalculateDensity)
        val tvDensityOutput: TextView = findViewById(R.id.tvDensityOutput)

        val btnResetAll: Button = findViewById(R.id.btnResetAll)

        // Feature 1 Button Click -> Process Input -> Display Dynamic Output
        btnCheckSchedule.setOnClickListener {
            tvScheduleOutput.text = GttmsLogic.buildScheduleSummary(
                residentNameInput = etResidentName.text.toString(),
                pickupSpotInput = etPickupSpot.text.toString(),
                wasteTypeInput = etWasteType.text.toString(),
            )
        }

        // Feature 2 Button Click -> Calculate ETA -> Display Proximity Output
        btnCalculateEta.setOnClickListener {
            tvEtaOutput.text = GttmsLogic.computeEtaSummary(
                distanceKmInput = etDistanceKm.text.toString(),
                speedKmhInput = etTruckSpeedKmh.text.toString(),
                stopsRemainingInput = etRemainingStops.text.toString(),
            )
        }

        // Feature 3 Button Click -> Compute Load & Density -> Display Dispatch Output
        btnCalculateDensity.setOnClickListener {
            tvDensityOutput.text = GttmsLogic.evaluateDensitySummary(
                fillPercentInput = etFillPercent.text.toString(),
                stopsCollectedInput = etStopsCollected.text.toString(),
                roundTripsInput = etRoundTrips.text.toString(),
            )
        }

        // Clear all fields cleanly during live demo
        btnResetAll.setOnClickListener {
            listOf(
                etResidentName, etPickupSpot, etWasteType,
                etDistanceKm, etTruckSpeedKmh, etRemainingStops,
                etFillPercent, etStopsCollected, etRoundTrips,
            ).forEach { it.text.clear() }

            tvScheduleOutput.text = "Set-out schedule summary will appear here."
            tvEtaOutput.text = "Estimated arrival time and alert status will appear here."
            tvDensityOutput.text = "Truck capacity and trash density summary will appear here."
        }
    }
}
