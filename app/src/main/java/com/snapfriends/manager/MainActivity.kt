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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(0xFF101114.toInt())
        }

        fun addText(value: String, size: Float, color: Int = 0xFFFFFFFF.toInt()) {
            root.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                setPadding(0, 12, 0, 12)
            })
        }

        addText("SNAP CLEANER", 28f, 0xFFF5C400.toInt())
        addText("FRIENDS MANAGER", 15f, 0xFFB8BAC2.toInt())

        addText("ACCESSIBILITY", 18f, 0xFFF5C400.toInt())

        addText(
            "Connection status: Check in Settings",
            15f,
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

        val snapchatButton = Button(this).apply {
            text = "OPEN SNAPCHAT"
            setOnClickListener {
                val launchIntent =
                    packageManager.getLaunchIntentForPackage("com.snapchat.android")

                if (launchIntent != null) {
                    startActivity(launchIntent)
                } else {
                    addText("Snapchat is not installed.", 14f, 0xFFFF7777.toInt())
                }
            }
        }
        root.addView(snapchatButton)

        addText("FRIEND MANAGEMENT", 18f, 0xFFF5C400.toInt())

        addText(
            "Friend scanning is not available yet. " +
            "Snapchat does not provide third-party apps with complete friend relationship data.",
            15f,
            0xFFB8BAC2.toInt()
        )

        addText(
            "No password collection. No automatic friend removal.",
            13f,
            0xFFB8BAC2.toInt()
        )

        setContentView(root)
    }
}
