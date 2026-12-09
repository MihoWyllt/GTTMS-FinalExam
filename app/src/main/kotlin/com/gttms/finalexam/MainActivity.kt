package com.gttms.finalexam

import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val registeredAccounts = mutableListOf<RegisteredAccount>()

    // Auth & Navigation state
    private var loginRole = UserRole.RESIDENT
    private var regRole = UserRole.RESIDENT
    private var activeRole = UserRole.GUEST
    private var activeTab = MainTab.MAP

    // Session profile & interactive workspace state
    private var displayName = "Guest67"
    private var subtitle = "Login to edit profile"
    private var avatarTag = ":3"
    private var isSheetExpanded = true
    private var isRouteStarted = false
    private var currentStopIndex = 2
    private var truckFillPercent = 50
    private var selectedDayIndex = 0
    private var alertLeadIndex = 0

    // Settings toggles
    private var smsEnabled = false
    private var shareLocEnabled = true
    private var keepScreenEnabled = true
    private var ttsEnabled = false
    private var scheduleAlertEnabled = true
    private var darkModeEnabled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val sectionLogin: ScrollView = findViewById(R.id.sectionLogin)
        val sectionSignUp: ScrollView = findViewById(R.id.sectionSignUp)
        val sectionMain: LinearLayout = findViewById(R.id.sectionMain)

        // Auth controls (Login & Sign-Up)
        val btnLoginRoleResident: Button = findViewById(R.id.btnLoginRoleResident)
        val btnLoginRoleDriver: Button = findViewById(R.id.btnLoginRoleDriver)
        val etLoginUsername: EditText = findViewById(R.id.etLoginUsername)
        val etLoginPassword: EditText = findViewById(R.id.etLoginPassword)
        val tvForgotPassword: TextView = findViewById(R.id.tvForgotPassword)
        val btnLogin: Button = findViewById(R.id.btnLogin)
        val tvLoginOutput: TextView = findViewById(R.id.tvLoginOutput)
        val btnGoToSignUp: TextView = findViewById(R.id.btnGoToSignUp)
        val tvLoginOrLabel: TextView = findViewById(R.id.tvLoginOrLabel)
        val btnContinueGuest: TextView = findViewById(R.id.btnContinueGuest)

        val btnRegRoleResident: Button = findViewById(R.id.btnRegRoleResident)
        val btnRegRoleDriver: Button = findViewById(R.id.btnRegRoleDriver)
        val etRegUsername: EditText = findViewById(R.id.etRegUsername)
        val etRegPassword: EditText = findViewById(R.id.etRegPassword)
        val etRegConfirmPassword: EditText = findViewById(R.id.etRegConfirmPassword)
        val etRegPhone: EditText = findViewById(R.id.etRegPhone)
        val otpBoxes = listOf<EditText>(
            findViewById(R.id.etRegOtp1),
            findViewById(R.id.etRegOtp2),
            findViewById(R.id.etRegOtp3),
            findViewById(R.id.etRegOtp4),
        )
        val btnSignUp: Button = findViewById(R.id.btnSignUp)
        val tvRegOutput: TextView = findViewById(R.id.tvRegOutput)
        val btnBackToLogin: TextView = findViewById(R.id.btnBackToLogin)

        // Underline auth links to match GTTMS-APP
        listOf(tvForgotPassword, btnGoToSignUp, btnContinueGuest, btnBackToLogin).forEach {
            it.paintFlags = it.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        }

        wireOtpAutoAdvance(otpBoxes)

        fun showScreen(target: View) {
            sectionLogin.visibility = if (target == sectionLogin) View.VISIBLE else View.GONE
            sectionSignUp.visibility = if (target == sectionSignUp) View.VISIBLE else View.GONE
            sectionMain.visibility = if (target == sectionMain) View.VISIBLE else View.GONE
        }

        fun updateLoginRoleChips() {
            val isDriver = loginRole == UserRole.DRIVER
            styleRoleChips(btnLoginRoleResident, btnLoginRoleDriver, isDriver)
            val guestVis = if (isDriver) View.GONE else View.VISIBLE
            tvLoginOrLabel.visibility = guestVis
            btnContinueGuest.visibility = guestVis
        }

        fun updateRegRoleChips() {
            styleRoleChips(btnRegRoleResident, btnRegRoleDriver, regRole == UserRole.DRIVER)
        }

        btnLoginRoleResident.setOnClickListener {
            loginRole = UserRole.RESIDENT
            updateLoginRoleChips()
        }
        btnLoginRoleDriver.setOnClickListener {
            loginRole = UserRole.DRIVER
            updateLoginRoleChips()
        }
        btnRegRoleResident.setOnClickListener {
            regRole = UserRole.RESIDENT
            updateRegRoleChips()
        }
        btnRegRoleDriver.setOnClickListener {
            regRole = UserRole.DRIVER
            updateRegRoleChips()
        }

        tvForgotPassword.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Reset Password")
                .setMessage("Password recovery requests for West Bank Road residents and GTTMS drivers are verified by the Barangay San Andres Administrator.")
                .setPositiveButton("OK", null)
                .show()
        }

        btnGoToSignUp.setOnClickListener {
            regRole = loginRole
            updateRegRoleChips()
            showScreen(sectionSignUp)
        }

        btnBackToLogin.setOnClickListener {
            showScreen(sectionLogin)
        }

        // Feature 1: Resident & Driver Registration
        btnSignUp.setOnClickListener {
            val otp = otpBoxes.joinToString("") { it.text.toString().trim() }
            val (newAccount, statusMessage) = GttmsLogic.registerAccount(
                usernameInput = etRegUsername.text.toString(),
                passwordInput = etRegPassword.text.toString(),
                confirmPasswordInput = etRegConfirmPassword.text.toString(),
                phoneInput = etRegPhone.text.toString(),
                otpInput = otp,
                role = regRole,
                existingAccounts = registeredAccounts,
            )
            tvRegOutput.text = statusMessage
            if (newAccount != null) {
                registeredAccounts.add(newAccount)
                loginRole = newAccount.role
                updateLoginRoleChips()
                etLoginUsername.setText(newAccount.username)
                etLoginPassword.text.clear()
                tvLoginOutput.text = statusMessage
                clearSignUpForm(etRegUsername, etRegPassword, etRegConfirmPassword, etRegPhone, otpBoxes)
                showScreen(sectionLogin)
            }
        }

        // Feature 2: Role-Based Login & Guest Access
        btnLogin.setOnClickListener {
            val auth = GttmsLogic.authenticateUser(
                usernameInput = etLoginUsername.text.toString(),
                passwordInput = etLoginPassword.text.toString(),
                selectedRole = loginRole,
                registeredAccounts = registeredAccounts,
            )
            tvLoginOutput.text = auth.message
            if (auth.success) {
                enterMainWorkspace(auth)
                showScreen(sectionMain)
            }
        }

        btnContinueGuest.setOnClickListener {
            enterMainWorkspace(GttmsLogic.buildGuestSession())
            showScreen(sectionMain)
        }

        // Feature 3: Main GTTMS Workspace (Map + Schedule + Settings + Bottom Nav)
        wireMainWorkspace(
            onNavigateAuth = { destination ->
                if (destination == sectionLogin) {
                    etLoginPassword.text.clear()
                    tvLoginOutput.text = "Demo: resident / gttms123  •  driver / truck17"
                    showScreen(sectionLogin)
                } else {
                    regRole = UserRole.RESIDENT
                    updateRegRoleChips()
                    showScreen(sectionSignUp)
                }
            },
            sectionLogin = sectionLogin,
        )

        updateLoginRoleChips()
        updateRegRoleChips()
    }

    private fun styleRoleChips(firstBtn: Button, secondBtn: Button, secondSelected: Boolean) {
        if (secondSelected) {
            firstBtn.setBackgroundResource(android.R.color.transparent)
            firstBtn.setTextColor(Color.WHITE)
            secondBtn.setBackgroundResource(R.drawable.bg_role_chip_selected)
            secondBtn.setTextColor(Color.parseColor("#1113A2"))
        } else {
            firstBtn.setBackgroundResource(R.drawable.bg_role_chip_selected)
            firstBtn.setTextColor(Color.parseColor("#1113A2"))
            secondBtn.setBackgroundResource(android.R.color.transparent)
            secondBtn.setTextColor(Color.WHITE)
        }
    }

    private fun wireOtpAutoAdvance(otpBoxes: List<EditText>) {
        otpBoxes.forEachIndexed { index, box ->
            box.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < otpBoxes.lastIndex) {
                        otpBoxes[index + 1].requestFocus()
                    }
                }
            })
        }
    }

    private fun clearSignUpForm(
        user: EditText,
        pass: EditText,
        confirm: EditText,
        phone: EditText,
        otpBoxes: List<EditText>,
    ) {
        user.text.clear()
        pass.text.clear()
        confirm.text.clear()
        phone.text.clear()
        otpBoxes.forEach { it.text.clear() }
    }

    private fun enterMainWorkspace(auth: AuthResult) {
        activeRole = auth.role
        displayName = auth.displayName
        subtitle = auth.subtitle
        avatarTag = auth.avatarTag
        activeTab = MainTab.MAP
        isSheetExpanded = true
        isRouteStarted = false
        currentStopIndex = 2
        truckFillPercent = 50
        selectedDayIndex = 0
        refreshWorkspace()
    }

    private fun wireMainWorkspace(onNavigateAuth: (View) -> Unit, sectionLogin: View) {
        val navMap: LinearLayout = findViewById(R.id.navMap)
        val navSchedule: LinearLayout = findViewById(R.id.navSchedule)
        val navSettings: LinearLayout = findViewById(R.id.navSettings)

        navMap.setOnClickListener { activeTab = MainTab.MAP; refreshWorkspace() }
        navSchedule.setOnClickListener { activeTab = MainTab.SCHEDULE; refreshWorkspace() }
        navSettings.setOnClickListener { activeTab = MainTab.SETTINGS; refreshWorkspace() }

        // Map Sheet Controls
        val pillMapCollapsed: LinearLayout = findViewById(R.id.pillMapCollapsed)
        val btnResidentSheetCollapse: View = findViewById(R.id.btnResidentSheetCollapse)
        val btnDriverSheetCollapse: View = findViewById(R.id.btnDriverSheetCollapse)
        val btnStartRoute: LinearLayout = findViewById(R.id.btnStartRoute)
        val btnMarkCollected: Button = findViewById(R.id.btnMarkCollected)
        val btnReportIssue: Button = findViewById(R.id.btnReportIssue)
        val tvDriverFooterNote: TextView = findViewById(R.id.tvDriverFooterNote)

        pillMapCollapsed.setOnClickListener { isSheetExpanded = true; refreshWorkspace() }
        btnResidentSheetCollapse.setOnClickListener { isSheetExpanded = false; refreshWorkspace() }
        btnDriverSheetCollapse.setOnClickListener { isSheetExpanded = false; refreshWorkspace() }

        btnStartRoute.setOnClickListener {
            isRouteStarted = true
            tvDriverFooterNote.text = "Confirm only after pickup is complete"
            refreshWorkspace()
        }

        btnMarkCollected.setOnClickListener {
            val next = GttmsLogic.advanceDriverStop(currentStopIndex)
            currentStopIndex = next.currentStopIndex
            if (next.completedCycle) {
                isRouteStarted = false
            }
            truckFillPercent = ((currentStopIndex + 1) * 18).coerceIn(20, 95)
            refreshWorkspace()
        }

        btnReportIssue.setOnClickListener {
            val input = EditText(this).apply {
                hint = "Traffic bottleneck, obstruction, or delay"
                setPadding(48, 28, 48, 28)
            }
            AlertDialog.Builder(this)
                .setTitle("Report Route Issue")
                .setMessage("Log a road obstruction or vehicle delay on West Bank Road:")
                .setView(input)
                .setPositiveButton("Send Report") { _, _ ->
                    val note = input.text.toString().trim().ifEmpty { "General route delay" }
                    tvDriverFooterNote.text = "Issue sent: $note"
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // Schedule 7-day selector clicks
        val dayCardIds = listOf(
            R.id.daySquare0, R.id.daySquare1, R.id.daySquare2,
            R.id.daySquare3, R.id.daySquare4, R.id.daySquare5, R.id.daySquare6,
        )
        dayCardIds.forEachIndexed { idx, viewId ->
            findViewById<LinearLayout>(viewId).setOnClickListener {
                selectedDayIndex = idx
                refreshWorkspace()
            }
        }

        val tvSchedCurAction: TextView = findViewById(R.id.tvSchedCurAction)
        tvSchedCurAction.setOnClickListener {
            if (activeRole == UserRole.DRIVER) {
                activeTab = MainTab.MAP
                isSheetExpanded = true
                refreshWorkspace()
            }
        }

        // Settings Controls
        val btnSettingsEdit: Button = findViewById(R.id.btnSettingsEdit)
        btnSettingsEdit.setOnClickListener {
            if (activeRole == UserRole.GUEST) return@setOnClickListener
            val input = EditText(this).apply {
                setText(displayName)
                setSelection(text.length)
                setPadding(48, 28, 48, 28)
            }
            AlertDialog.Builder(this)
                .setTitle("Edit Profile Name")
                .setView(input)
                .setPositiveButton("Save") { _, _ ->
                    val updated = input.text.toString().trim()
                    if (updated.isNotEmpty()) {
                        displayName = updated
                        avatarTag = GttmsLogic.avatarForName(updated)
                        refreshWorkspace()
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        findViewById<FrameLayout>(R.id.toggleShareLoc).setOnClickListener {
            shareLocEnabled = !shareLocEnabled; refreshWorkspace()
        }
        findViewById<FrameLayout>(R.id.toggleKeepScreen).setOnClickListener {
            keepScreenEnabled = !keepScreenEnabled; refreshWorkspace()
        }
        findViewById<FrameLayout>(R.id.toggleTts).setOnClickListener {
            ttsEnabled = !ttsEnabled; refreshWorkspace()
        }
        findViewById<FrameLayout>(R.id.toggleScheduleAlert).setOnClickListener {
            scheduleAlertEnabled = !scheduleAlertEnabled; refreshWorkspace()
        }
        findViewById<FrameLayout>(R.id.toggleSms).setOnClickListener {
            if (activeRole != UserRole.GUEST) {
                smsEnabled = !smsEnabled
                refreshWorkspace()
            }
        }
        findViewById<LinearLayout>(R.id.rowAlertLead).setOnClickListener {
            if (activeRole == UserRole.GUEST) return@setOnClickListener
            val options = GttmsLogic.alertLeadOptions.toTypedArray()
            AlertDialog.Builder(this)
                .setTitle("When to Alert?")
                .setSingleChoiceItems(options, alertLeadIndex) { dialog, which ->
                    alertLeadIndex = which
                    refreshWorkspace()
                    dialog.dismiss()
                }
                .show()
        }
        findViewById<FrameLayout>(R.id.toggleDarkMode).setOnClickListener {
            darkModeEnabled = !darkModeEnabled; refreshWorkspace()
        }
        findViewById<Button>(R.id.btnGuestOverlaySignUp).setOnClickListener {
            onNavigateAuth(findViewById(R.id.sectionSignUp))
        }
        findViewById<LinearLayout>(R.id.btnLogoutCard).setOnClickListener {
            onNavigateAuth(sectionLogin)
        }
    }

    private fun refreshWorkspace() {
        val tabMap: FrameLayout = findViewById(R.id.tabMap)
        val tabSchedule: ScrollView = findViewById(R.id.tabSchedule)
        val tabSettings: ScrollView = findViewById(R.id.tabSettings)

        tabMap.visibility = if (activeTab == MainTab.MAP) View.VISIBLE else View.GONE
        tabSchedule.visibility = if (activeTab == MainTab.SCHEDULE) View.VISIBLE else View.GONE
        tabSettings.visibility = if (activeTab == MainTab.SETTINGS) View.VISIBLE else View.GONE

        renderBottomBar()
        renderMapTab()
        renderScheduleTab()
        renderSettingsTab()
    }

    private fun renderBottomBar() {
        val navBg = if (darkModeEnabled) Color.parseColor("#1A1E2E") else Color.WHITE
        val navText = if (darkModeEnabled) Color.parseColor("#F4F6FB") else Color.parseColor("#111827")
        val blue = Color.parseColor("#1113A2")

        findViewById<LinearLayout>(R.id.layoutBottomNav).setBackgroundColor(navBg)

        val tabs = listOf(
            Triple(MainTab.MAP, findViewById<LinearLayout>(R.id.navMap), findViewById<View>(R.id.indMap)),
            Triple(MainTab.SCHEDULE, findViewById<LinearLayout>(R.id.navSchedule), findViewById<View>(R.id.indSchedule)),
            Triple(MainTab.SETTINGS, findViewById<LinearLayout>(R.id.navSettings), findViewById<View>(R.id.indSettings)),
        )
        val navIcons = listOf(
            findViewById<ImageView>(R.id.ivNavMap),
            findViewById<ImageView>(R.id.ivNavSchedule),
            findViewById<ImageView>(R.id.ivNavSettings),
        )
        val navLabels = listOf(
            findViewById<TextView>(R.id.tvNavMap),
            findViewById<TextView>(R.id.tvNavSchedule),
            findViewById<TextView>(R.id.tvNavSettings),
        )
        tabs.forEachIndexed { i, (tab, container, indicator) ->
            val selected = tab == activeTab
            container.alpha = if (selected) 1f else 0.35f
            indicator.setBackgroundColor(if (selected) blue else Color.TRANSPARENT)
            navIcons[i].setColorFilter(navText)
            navLabels[i].setTextColor(navText)
        }
    }

    private fun renderMapTab() {
        val isDriver = activeRole == UserRole.DRIVER
        val snapshot = GttmsLogic.routeSnapshotFor(currentStopIndex)

        findViewById<LinearLayout>(R.id.pillGpsBroadcast).visibility =
            if (isDriver && isRouteStarted) View.VISIBLE else View.GONE

        val pillCollapsed: LinearLayout = findViewById(R.id.pillMapCollapsed)
        val cardResident: LinearLayout = findViewById(R.id.cardResidentSheet)
        val cardDriver: LinearLayout = findViewById(R.id.cardDriverSheet)

        pillCollapsed.visibility = if (!isSheetExpanded) View.VISIBLE else View.GONE
        cardResident.visibility = if (isSheetExpanded && !isDriver) View.VISIBLE else View.GONE
        cardDriver.visibility = if (isSheetExpanded && isDriver) View.VISIBLE else View.GONE

        // Theme surfaces on map cards
        val sheetBg = if (darkModeEnabled) R.drawable.bg_figma_popup_card_dark else R.drawable.bg_figma_popup_card
        val textPrimary = if (darkModeEnabled) Color.parseColor("#F4F6FB") else Color.parseColor("#111827")
        pillCollapsed.setBackgroundResource(if (darkModeEnabled) R.drawable.bg_collapsed_pill_dark else R.drawable.bg_collapsed_pill)
        cardResident.setBackgroundResource(sheetBg)
        cardDriver.setBackgroundResource(sheetBg)

        // Update Resident / Guest sheet values
        findViewById<TextView>(R.id.tvResidentEtaValue).apply {
            text = "${snapshot.currentStop.etaMinutes} Minutes"
            setTextColor(textPrimary)
        }
        findViewById<TextView>(R.id.tvResidentDistance).apply {
            text = snapshot.currentStop.distanceKmLabel
            setTextColor(textPrimary)
        }
        findViewById<TextView>(R.id.tvResidentSpotPrefix).setTextColor(textPrimary)
        findViewById<TextView>(R.id.tvResidentSpotName).text = "Pickup Point ${snapshot.currentStop.code}"

        findViewById<FrameLayout>(R.id.flResidentProgressBox).setBackgroundResource(
            if (darkModeEnabled) R.drawable.bg_progress_box_dark else R.drawable.bg_progress_box,
        )
        setLinearWeight(findViewById(R.id.viewResidentFillBar), truckFillPercent.toFloat())
        setLinearWeight(findViewById(R.id.viewResidentFillSpace), (100 - truckFillPercent).toFloat())
        findViewById<TextView>(R.id.tvResidentFillLabel).apply {
            text = "Truck Is $truckFillPercent% Full"
            setTextColor(if (truckFillPercent >= 45 || darkModeEnabled) Color.WHITE else Color.parseColor("#111827"))
        }

        // Update Driver sheet state
        findViewById<TextView>(R.id.tvDriverPreStartAddress).setTextColor(textPrimary)
        findViewById<LinearLayout>(R.id.layoutDriverPreStart).visibility = if (isRouteStarted) View.GONE else View.VISIBLE
        findViewById<LinearLayout>(R.id.layoutDriverActiveRoute).visibility = if (isRouteStarted) View.VISIBLE else View.GONE

        findViewById<TextView>(R.id.tvDriverCurrentSpotCode).text = snapshot.currentStop.code
        findViewById<TextView>(R.id.tvDriverCurrentStopName).apply {
            text = snapshot.currentStop.name
            setTextColor(textPrimary)
        }
        findViewById<TextView>(R.id.tvDriverNextStop).apply {
            text = snapshot.nextStop?.let { "Next: Spot ${it.code} | ${it.name}" }
                ?: "Next: Final Turnaround & Dumpsite Unload"
            setTextColor(textPrimary)
        }
        findViewById<TextView>(R.id.tvDriverStopsCount).text = snapshot.stopsSummary
        findViewById<TextView>(R.id.tvDriverStopsPercent).text = "${snapshot.percentComplete}%"
        setLinearWeight(findViewById(R.id.viewDriverRouteFill), snapshot.percentComplete.toFloat())
        setLinearWeight(findViewById(R.id.viewDriverRouteSpace), (100 - snapshot.percentComplete).toFloat())

        findViewById<Button>(R.id.btnReportIssue).setBackgroundResource(
            if (darkModeEnabled) R.drawable.bg_outlined_action_btn_dark else R.drawable.bg_outlined_action_btn,
        )
    }

    private fun renderScheduleTab() {
        val isDriver = activeRole == UserRole.DRIVER
        val bg = if (darkModeEnabled) Color.parseColor("#10131C") else Color.WHITE
        val textPrimary = if (darkModeEnabled) Color.parseColor("#F4F6FB") else Color.parseColor("#111827")
        val blue = Color.parseColor("#1113A2")
        val outlineCardRes = if (darkModeEnabled) R.drawable.bg_card_blue_outline_dark else R.drawable.bg_card_blue_outline

        findViewById<ScrollView>(R.id.tabSchedule).setBackgroundColor(bg)
        findViewById<TextView>(R.id.tvScheduleTitle).apply {
            text = if (isDriver) "Schedule/Routes" else "Schedule"
            setTextColor(textPrimary)
        }

        val squareIds = listOf(
            Triple(R.id.daySquare0, R.id.daySquareNum0, R.id.daySquareShort0),
            Triple(R.id.daySquare1, R.id.daySquareNum1, R.id.daySquareShort1),
            Triple(R.id.daySquare2, R.id.daySquareNum2, R.id.daySquareShort2),
            Triple(R.id.daySquare3, R.id.daySquareNum3, R.id.daySquareShort3),
            Triple(R.id.daySquare4, R.id.daySquareNum4, R.id.daySquareShort4),
            Triple(R.id.daySquare5, R.id.daySquareNum5, R.id.daySquareShort5),
            Triple(R.id.daySquare6, R.id.daySquareNum6, R.id.daySquareShort6),
        )
        squareIds.forEachIndexed { idx, (cardId, numId, shortId) ->
            val selected = idx == selectedDayIndex
            findViewById<LinearLayout>(cardId).setBackgroundResource(
                if (selected) R.drawable.bg_card_blue_solid else outlineCardRes,
            )
            val fg = if (selected) Color.WHITE else blue
            findViewById<TextView>(numId).setTextColor(fg)
            findViewById<TextView>(shortId).setTextColor(fg)
        }

        val days = GttmsLogic.weekSchedule
        val currentDay = days[selectedDayIndex.coerceIn(days.indices)]
        findViewById<TextView>(R.id.tvSchedCurNum).text = currentDay.dayNumber.toString()
        findViewById<TextView>(R.id.tvSchedCurShort).text = currentDay.shortDay
        findViewById<TextView>(R.id.tvSchedCurTitle).text =
            if (isDriver) currentDay.driverRouteTitle else currentDay.wasteOrRouteTitle
        findViewById<TextView>(R.id.tvSchedCurTime).text = currentDay.timeWindow
        findViewById<TextView>(R.id.tvSchedCurAction).apply {
            text = if (isDriver) "View\nRoute" else currentDay.truckLabel
            paintFlags = if (isDriver) {
                paintFlags or Paint.UNDERLINE_TEXT_FLAG
            } else {
                paintFlags and Paint.UNDERLINE_TEXT_FLAG.inv()
            }
        }

        val container: LinearLayout = findViewById(R.id.layoutUpcomingList)
        container.removeAllViews()
        val inflater = LayoutInflater.from(this)
        days.filterIndexed { idx, _ -> idx != selectedDayIndex }.forEach { day ->
            val itemView = inflater.inflate(R.layout.item_schedule_upcoming, container, false)
            itemView.setBackgroundResource(outlineCardRes)
            itemView.findViewById<TextView>(R.id.tvItemDayNum).text = day.dayNumber.toString()
            itemView.findViewById<TextView>(R.id.tvItemDayShort).text = day.shortDay
            itemView.findViewById<TextView>(R.id.tvItemTitle).text =
                if (isDriver) day.driverRouteTitle else day.wasteOrRouteTitle
            itemView.findViewById<TextView>(R.id.tvItemTime).text = day.timeWindow
            val actionView = itemView.findViewById<TextView>(R.id.tvItemAction)
            actionView.text = if (isDriver) "View\nRoute" else day.truckLabel
            if (isDriver) {
                actionView.paintFlags = actionView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
                actionView.setOnClickListener {
                    activeTab = MainTab.MAP
                    isSheetExpanded = true
                    refreshWorkspace()
                }
            }
            container.addView(itemView)
        }
    }

    private fun renderSettingsTab() {
        val isDriver = activeRole == UserRole.DRIVER
        val isGuest = activeRole == UserRole.GUEST
        val bg = if (darkModeEnabled) Color.parseColor("#10131C") else Color.WHITE
        val textPrimary = if (darkModeEnabled) Color.parseColor("#F4F6FB") else Color.parseColor("#111827")
        val textSubtle = if (darkModeEnabled) Color.parseColor("#B5BDD4") else Color.parseColor("#737B8C")
        val outlineCardRes = if (darkModeEnabled) R.drawable.bg_card_blue_outline_dark else R.drawable.bg_card_blue_outline
        val profileCardRes = if (darkModeEnabled) R.drawable.bg_card_profile_dark else R.drawable.bg_card_profile

        findViewById<ScrollView>(R.id.tabSettings).setBackgroundColor(bg)
        findViewById<TextView>(R.id.tvSettingsTitle).setTextColor(textPrimary)
        findViewById<LinearLayout>(R.id.cardSettingsProfile).setBackgroundResource(profileCardRes)
        findViewById<TextView>(R.id.tvSettingsAvatar).text = avatarTag
        findViewById<TextView>(R.id.tvSettingsDisplayName).apply {
            text = displayName
            setTextColor(textPrimary)
        }
        findViewById<TextView>(R.id.tvSettingsSubtitle).apply {
            text = subtitle
            setTextColor(textSubtle)
        }
        findViewById<Button>(R.id.btnSettingsEdit).apply {
            isEnabled = !isGuest
            setBackgroundResource(if (isGuest) R.drawable.bg_edit_btn_disabled else R.drawable.bg_edit_btn_enabled)
        }

        findViewById<LinearLayout>(R.id.panelDriverSettings).visibility = if (isDriver) View.VISIBLE else View.GONE
        findViewById<LinearLayout>(R.id.panelResidentNotifications).visibility = if (isDriver) View.GONE else View.VISIBLE
        findViewById<LinearLayout>(R.id.overlayGuestNotif).visibility = if (isGuest) View.VISIBLE else View.GONE

        // Update Settings card backgrounds and row text colors for dark mode
        listOf(
            R.id.cardDriverLoc, R.id.cardDriverNav, R.id.cardResidentNotif,
            R.id.cardPreferences, R.id.btnLogoutCard,
        ).forEach { cardId ->
            findViewById<LinearLayout>(cardId).setBackgroundResource(outlineCardRes)
        }
        listOf(
            R.id.tvLblShareLoc, R.id.tvLblKeepScreen, R.id.tvLblTts,
            R.id.tvLblScheduleChanges, R.id.tvLblSmsNotif, R.id.tvLblWhenToAlert, R.id.tvLblDarkMode,
        ).forEach { labelId ->
            findViewById<TextView>(labelId).setTextColor(textPrimary)
        }

        findViewById<TextView>(R.id.tvAlertLeadValue).apply {
            text = GttmsLogic.alertLeadOptions[alertLeadIndex]
            setTextColor(textSubtle)
        }

        updateSwitch(findViewById(R.id.toggleShareLoc), findViewById(R.id.thumbShareLoc), shareLocEnabled)
        updateSwitch(findViewById(R.id.toggleKeepScreen), findViewById(R.id.thumbKeepScreen), keepScreenEnabled)
        updateSwitch(findViewById(R.id.toggleTts), findViewById(R.id.thumbTts), ttsEnabled)
        updateSwitch(findViewById(R.id.toggleScheduleAlert), findViewById(R.id.thumbScheduleAlert), scheduleAlertEnabled)
        updateSwitch(findViewById(R.id.toggleSms), findViewById(R.id.thumbSms), smsEnabled)
        updateSwitch(findViewById(R.id.toggleDarkMode), findViewById(R.id.thumbDarkMode), darkModeEnabled)

        val logoutColor = if (isGuest) Color.parseColor("#BCBCBC") else Color.parseColor("#FF0000")
        findViewById<TextView>(R.id.tvLogoutLabel).apply {
            text = if (isGuest) "Log Out / Exit Guest" else "Log Out"
            setTextColor(logoutColor)
        }
        findViewById<ImageView>(R.id.ivLogoutIcon).setColorFilter(logoutColor)
    }

    private fun updateSwitch(track: FrameLayout, thumb: View, checked: Boolean) {
        track.setBackgroundResource(if (checked) R.drawable.bg_toggle_on else R.drawable.bg_toggle_off)
        val lp = thumb.layoutParams as FrameLayout.LayoutParams
        lp.gravity = if (checked) Gravity.END else Gravity.START
        thumb.layoutParams = lp
    }

    private fun setLinearWeight(view: View, weight: Float) {
        val lp = view.layoutParams as LinearLayout.LayoutParams
        lp.weight = weight.coerceAtLeast(0f)
        view.layoutParams = lp
    }
}
