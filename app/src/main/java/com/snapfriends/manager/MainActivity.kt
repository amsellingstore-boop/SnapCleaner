package com.snapfriends.manager

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(0xFF101114.toInt())
        }

        fun addText(
            value: String,
            size: Float,
            color: Int = 0xFFFFFFFF.toInt()
        ): TextView {
            val view = TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                setPadding(0, 12, 0, 12)
            }
            root.addView(view)
            return view
        }

        addText("SNAP CLEANER", 28f, 0xFFF5C400.toInt())
        addText("FRIENDS MANAGER", 15f, 0xFFB8BAC2.toInt())

        addText("ACCESSIBILITY", 18f, 0xFFF5C400.toInt())

        addText(
            "Enable the accessibility helper to detect Snapchat activity.",
            14f,
            0xFFB8BAC2.toInt()
        )

        val settingsButton = Button(this).apply {
            text = "OPEN ACCESSIBILITY SETTINGS"
            setOnClickListener {
                startActivity(
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                )
            }
        }
        root.addView(settingsButton)

        addText("SNAPCHAT", 18f, 0xFFF5C400.toInt())

        statusText = addText(
            "Status: Not detected",
            16f,
            0xFFB8BAC2.toInt()
        )

        val snapchatButton = Button(this).apply {
            text = "OPEN SNAPCHAT"
            setOnClickListener {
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
        }
        root.addView(snapchatButton)

        addText("FRIEND MANAGEMENT", 18f, 0xFFF5C400.toInt())

        addText(
            "Friend scanning is not available yet. " +
            "Snapchat does not provide complete third-party friend relationship data.",
            14f,
            0xFFB8BAC2.toInt()
        )

        addText(
            "No password collection. No automatic friend removal.",
            13f,
            0xFFB8BAC2.toInt()
        )

        setContentView(root)
    }

    override fun onResume() {
        super.onResume()

        if (::statusText.isInitialized) {
            val preferences = getSharedPreferences(
                "SnapCleaner",
                MODE_PRIVATE
            )

            val detected = preferences.getBoolean(
                "snapchat_open",
                false
            )

            statusText.text = if (detected) {
                "Status: Snapchat detected"
            } else {
                "Status: Not detected"
            }
        }
    }
}
