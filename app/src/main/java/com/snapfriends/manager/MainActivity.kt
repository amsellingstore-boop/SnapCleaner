package com.snapfriends.manager

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    private val yellow = Color.rgb(245, 196, 0)
    private val white = Color.WHITE
    private val grey = Color.rgb(184, 186, 194)
    private val background = Color.rgb(16, 17, 20)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 35, 24, 25)
            setBackgroundColor(background)
        }

        fun addText(value: String, size: Float, color: Int): TextView {
            val view = TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 12, 8, 12)
            }
            root.addView(view)
            return view
        }

        fun addButton(value: String, action: () -> Unit) {
            val button = Button(this).apply {
                text = value
                setOnClickListener { action() }
            }
            root.addView(button)
        }

        addText("SNAP CLEANER", 30f, yellow)
        addText("YOUR FRIENDS MANAGER", 14f, grey)

        addText("SNAPCHAT CONNECTION", 18f, yellow)

        statusText = addText("Checking status...", 16f, white)

        addButton("OPEN SNAPCHAT") {
            val launchIntent =
                packageManager.getLaunchIntentForPackage(
                    "com.snapchat.android"
                )

            if (launchIntent != null) {
                startActivity(launchIntent)
            } else {
                statusText.text = "Snapchat is not installed."
            }
        }

        addButton("ACCESSIBILITY SETTINGS") {
            startActivity(
                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
            )
        }

        addText("FRIENDS MANAGER", 22f, yellow)

        addText(
            "MUTUAL FRIENDS",
            18f,
            white
        )

        addText(
            "Friend list is not available yet.",
            14f,
            grey
        )

        addText(
            "NOT ADDED BACK",
            18f,
            white
        )

        addText(
            "No verified friend data available yet.",
            14f,
            grey
        )

        addText(
            "FRIEND MANAGEMENT",
            18f,
            yellow
        )

        addText(
            "Friend scanning is not implemented. " +
            "Snapchat does not provide complete third-party friend relationship data.",
            13f,
            grey
        )

        addText(
            "No password collection. No automatic removals.",
            12f,
            grey
        )

        setContentView(root)
        updateStatus()
    }

    override fun onResume() {
        super.onResume()
        if (::statusText.isInitialized) {
            updateStatus()
        }
    }

    private fun updateStatus() {
        val preferences = getSharedPreferences(
            "SnapCleaner",
            MODE_PRIVATE
        )

        val detected = preferences.getBoolean(
            "snapchat_open",
            false
        )

        statusText.text = if (detected) {
            "● Snapchat detected"
        } else {
            "● Snapchat not detected"
        }
    }
}
