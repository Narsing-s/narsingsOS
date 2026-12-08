package org.narsingos.companion

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Build
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.text.Editable
import android.text.TextWatcher
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {
    private val bgColor = Color.rgb(16, 24, 32)
    private val surface = Color.rgb(27, 39, 49)
    private val mint = Color.rgb(121, 226, 192)
    private val muted = Color.rgb(169, 184, 194)
    private val prefs by lazy { getSharedPreferences("narsingos_local", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bgColor
        window.navigationBarColor = bgColor
        renderDashboard()
    }

    private fun renderDashboard() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(bgColor)
            isFillViewport = true
        }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(32))
        }
        scroll.addView(page)

        page.addView(text("NARSINGOS", 13, mint, true))
        page.addView(text("Your privacy,\nyour control.", 32, Color.WHITE, true, top = 10))
        page.addView(text("A simple companion for a more transparent Android experience.", 15, muted, false, top = 10))

        val status = card()
        status.addView(text("PRIVACY STATUS", 12, mint, true))
        status.addView(text("Protected by default", 21, Color.WHITE, true, top = 8))
        status.addView(text("This prototype works offline. It has no internet permission and does not read your personal data.", 14, muted, false, top = 7))
        status.addView(text("●  No network access     ●  No sensitive permissions", 12, mint, true, top = 14))
        page.addView(status)

        page.addView(deviceSnapshotCard())

        page.addView(sectionTitle("Pixel quick controls"))
        page.addView(actionCard("Display & brightness", "Open Android display controls for brightness, screen timeout, dark theme and display size.", "Open display settings") {
            openIntent(Intent(Settings.ACTION_DISPLAY_SETTINGS))
        })
        page.addView(actionCard("Sound & vibration", "Manage ringtone, notification volume, vibration and Do Not Disturb in Android Settings.", "Open sound settings") {
            openIntent(Intent(Settings.ACTION_SOUND_SETTINGS))
        })
        page.addView(actionCard("Wi-Fi & connectivity", "Open Android network controls to manage Wi-Fi and mobile connectivity. This app does not read network traffic.", "Open network settings") {
            openIntent(Intent(Settings.ACTION_WIFI_SETTINGS))
        })
        page.addView(actionCard("Storage", "Review device storage usage and Android storage controls. NarsingOS Companion does not scan your files.", "Open storage settings") {
            openIntent(Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS))
        })
        page.addView(actionCard("Accessibility", "Open TalkBack, display and interaction accessibility options.", "Open accessibility settings") {
            openIntent(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        })

        page.addView(actionCard("Local assistant preview", "A private offline workspace for drafting and checking text. No AI model is connected and nothing leaves this screen.", "Open local assistant") {
            renderLocalAssistant()
        })

        page.addView(sectionTitle("Privacy checkup"))
        page.addView(actionCard("App permissions", "Review camera, microphone, location and other app access in Android Settings.", "Open app settings") {
            openIntent(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:$packageName")))
        })
        page.addView(actionCard("Android privacy", "Visit Android's own privacy controls. NarsingOS Companion does not scan or change other apps.", "Open privacy settings") {
            openIntent(Intent(Settings.ACTION_PRIVACY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        })
        page.addView(actionCard("Security & updates", "Review your device screen lock, security options and available system update controls. This app does not change them.", "Open security settings") {
            openIntent(Intent(Settings.ACTION_SECURITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        })

        page.addView(sectionTitle("AI privacy"))
        val aiCard = card()
        aiCard.addView(text("Remote AI permission", 18, Color.WHITE, true))
        aiCard.addView(text("Off by default. No AI provider is connected in this prototype. This switch records your preference locally only; it does not send data or activate an AI service.", 14, muted, false, top = 7))
        val enabled = prefs.getBoolean("remote_ai_preference", false)
        val toggle = Button(this).apply {
            text = if (enabled) "Preference: ON (local only)" else "Preference: OFF"
            isAllCaps = false
            setTextColor(bgColor)
            setBackgroundColor(mint)
            contentDescription = if (enabled) {
                "Remote AI preference is on. This is stored locally only and does not connect to an AI provider. Double tap to turn it off."
            } else {
                "Remote AI preference is off. This is stored locally only and does not connect to an AI provider. Double tap to turn it on."
            }
            minHeight = dp(48)
            setOnClickListener {
                val next = !prefs.getBoolean("remote_ai_preference", false)
                prefs.edit().putBoolean("remote_ai_preference", next).apply()
                renderDashboard()
            }
        }
        aiCard.addView(toggle, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(14) })
        page.addView(aiCard)

        page.addView(sectionTitle("Local data"))
        page.addView(actionCard("Reset local preferences", "Clear the only preference this prototype stores on this device. This does not affect Android settings or other apps.", "Reset preferences") {
            confirmLocalReset()
        })

        page.addView(sectionTitle("Performance"))
        page.addView(actionCard("Battery settings", "Explore Android battery and power settings. No background service runs from this app.", "Open battery settings") {
            openIntent(Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS))
        })

        page.addView(sectionTitle("Transparency"))
        page.addView(actionCard("What this app can access", "No internet, contacts, messages, photos, microphone, camera, location, accessibility or notification-listener permission is declared.", "View data details") {
            showDataDetails()
        })
        page.addView(text("NarsingOS Companion  •  Prototype 0.1.0\nNot the NarsingOS operating system. No ROM is installed or modified.", 12, muted, false, top = 24))
        setContentView(scroll)
    }


    private fun deviceSnapshotCard(): LinearLayout {
        val box = card()
        box.addView(text("DEVICE SNAPSHOT", 12, mint, true))
        val details = text("", 14, muted, false, top = 10)
        fun refresh() {
            val battery = registerReceiver(null, android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            val level = battery?.getIntExtra(android.os.BatteryManager.EXTRA_LEVEL, -1) ?: -1
            val scale = battery?.getIntExtra(android.os.BatteryManager.EXTRA_SCALE, -1) ?: -1
            val percent = if (level >= 0 && scale > 0) (level * 100 / scale).toString() + "%" else "Unavailable"
            val status = battery?.getIntExtra(android.os.BatteryManager.EXTRA_STATUS, -1) ?: -1
            val charging = when (status) {
                android.os.BatteryManager.BATTERY_STATUS_CHARGING -> "Charging"
                android.os.BatteryManager.BATTERY_STATUS_FULL -> "Full"
                android.os.BatteryManager.BATTERY_STATUS_DISCHARGING -> "Not charging"
                else -> "Unknown"
            }
            val tempTenths = battery?.getIntExtra(android.os.BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
            val temp = if (tempTenths >= 0) String.format(java.util.Locale.US, "%.1f°C", tempTenths / 10.0) else "Unavailable"
            val patch = if (Build.VERSION.SECURITY_PATCH.isNullOrBlank()) "Not reported" else Build.VERSION.SECURITY_PATCH
            details.text = "Model: ${Build.MANUFACTURER} ${Build.MODEL}\nAndroid: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})\nSecurity patch: $patch\nBattery: $percent • $charging\nBattery temperature: $temp"
        }
        refresh()
        box.addView(details)
        val refreshButton = Button(this).apply {
            text = "Refresh device snapshot"
            isAllCaps = false
            setTextColor(bgColor)
            setBackgroundColor(mint)
            minHeight = dp(48)
            contentDescription = "Refresh device model, Android version, security patch and battery information"
            setOnClickListener { refresh() }
        }
        box.addView(refreshButton, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(12) })
        box.addView(text("Read-only information from Android system APIs. No device data is uploaded or stored.", 12, muted, false, top = 8))
        return box
    }

    private fun renderLocalAssistant() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(bgColor)
            isFillViewport = true
        }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(24), dp(22), dp(32))
        }
        scroll.addView(page)

        val back = Button(this).apply {
            text = "←  Back to dashboard"
            isAllCaps = false
            setTextColor(mint)
            setBackgroundColor(surface)
            contentDescription = "Back to NarsingOS privacy dashboard"
            minHeight = dp(48)
            setOnClickListener { renderDashboard() }
        }
        page.addView(back, LinearLayout.LayoutParams(-1, dp(48)))
        page.addView(text("NARSINGOS / LOCAL", 12, mint, true, top = 24))
        page.addView(text("Your private\nworkspace.", 30, Color.WHITE, true, top = 8))
        page.addView(text("Write or paste text below. This screen works offline and keeps the text in memory only while it is open.", 15, muted, false, top = 10))

        val notice = card()
        notice.addView(text("PREVIEW — NOT AN AI MODEL", 12, mint, true))
        notice.addView(text("No language model is installed or connected. This preview provides local text entry and basic word/character counts only. It does not generate answers or send your text anywhere.", 14, muted, false, top = 8))
        page.addView(notice)

        page.addView(sectionTitle("Private scratchpad"))
        val editor = EditText(this).apply {
            hint = "Start writing here…"
            setHintTextColor(muted)
            setTextColor(Color.WHITE)
            textSize = 16f
            gravity = Gravity.TOP or Gravity.START
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE or
                android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            minHeight = dp(190)
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = GradientDrawable().apply {
                setColor(surface)
                cornerRadius = dp(16).toFloat()
                setStroke(dp(1), Color.rgb(65, 87, 96))
            }
            contentDescription = "Private scratchpad. Text stays in memory while this screen is open and is not saved."
        }
        page.addView(editor, LinearLayout.LayoutParams(-1, dp(210)).apply { topMargin = dp(10) })

        val count = text("0 words  •  0 characters", 14, mint, true, top = 12)
        page.addView(count)
        editor.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, countBefore: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, countAfter: Int) {
                val value = s?.toString().orEmpty()
                val words = value.trim().split(Regex("\\s+")).count { it.isNotEmpty() }
                count.text = "$words words  •  ${value.length} characters"
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })

        val clear = Button(this).apply {
            text = "Clear scratchpad"
            isAllCaps = false
            setTextColor(bgColor)
            setBackgroundColor(mint)
            minHeight = dp(48)
            contentDescription = "Clear all text from the temporary scratchpad"
            setOnClickListener {
                editor.text?.clear()
                editor.requestFocus()
            }
        }
        page.addView(clear, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(14) })
        page.addView(text("Privacy note: leaving this screen discards the scratchpad text. It is not written to SharedPreferences, files, backups or a server.", 13, muted, false, top = 18))
        page.addView(text("NarsingOS Companion • Local assistant preview", 12, muted, false, top = 24))
        setContentView(scroll)
    }

    private fun confirmLocalReset() {
        android.app.AlertDialog.Builder(this)
            .setTitle("Reset local preferences?")
            .setMessage("This clears the remote-AI preference stored by NarsingOS Companion. No other app data or Android settings will be changed.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Reset") { _, _ ->
                prefs.edit().clear().apply()
                renderDashboard()
            }
            .show()
    }

    private fun sectionTitle(value: String): TextView =
        text(value, 20, Color.WHITE, true, top = 24).apply {
            setPadding(2, dp(4), 0, dp(4))
        }

    private fun actionCard(title: String, description: String, action: String, onClick: () -> Unit): LinearLayout {
        val box = card()
        box.addView(text(title, 18, Color.WHITE, true))
        box.addView(text(description, 14, muted, false, top = 7))
        val button = Button(this).apply {
            text = action
            isAllCaps = false
            setTextColor(bgColor)
            setBackgroundColor(mint)
            contentDescription = "$action. $title. $description"
            minHeight = dp(48)
            setOnClickListener { onClick() }
        }
        box.addView(button, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(12) })
        return box
    }

    private fun card() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(17), dp(17), dp(17), dp(17))
        background = GradientDrawable().apply {
            setColor(surface)
            cornerRadius = dp(20).toFloat()
        }
        val params = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(14) }
        layoutParams = params
    }

    private fun text(value: String, size: Int, color: Int, bold: Boolean, top: Int = 0) =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.START
            setLineSpacing(dp(2).toFloat(), 1f)
            if (top > 0) setPadding(0, dp(top), 0, 0)
        }

    private fun openIntent(intent: Intent) {
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        } catch (_: SecurityException) {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        }
    }

    private fun showDataDetails() {
        android.app.AlertDialog.Builder(this)
            .setTitle("Data and permissions")
            .setMessage(
                "This prototype declares no Android runtime permissions and no INTERNET permission.\n\n" +
                "It stores one local preference: whether you have enabled the future remote-AI preference switch. " +
                "That switch does not connect to a provider.\n\n" +
                "No analytics, advertising SDK, account, cloud sync or background service is included. " +
                "Use Reset local preferences to clear the stored preference, or uninstall the app to remove its private app data."
            )
            .setPositiveButton("Got it", null)
            .show()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
