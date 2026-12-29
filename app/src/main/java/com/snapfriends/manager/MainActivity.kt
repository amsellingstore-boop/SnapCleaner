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
            setPadding(28, 48, 28, 28)
            setBackgroundColor(0xFF101114.toInt())
        }
        fun text(value: String, size: Float, color: Int = 0xFFFFFFFF.toInt()): TextView =
            TextView(this).apply { text = value; textSize = size; setTextColor(color); setPadding(0, 12, 0, 12) }
        root.addView(text("SNAP CLEANER", 27f, 0xFFF5C400.toInt()))
        root.addView(text("Friends Manager · Android", 15f, 0xFFB8BAC2.toInt()))
        root.addView(text("This starter app can host user-controlled accessibility assistance. Snapchat does not provide third-party apps with complete friend relationship data or an official bulk-remove API.", 16f))
        root.addView(text("Friend status: Not connected", 16f, 0xFFB8BAC2.toInt()))
        val setup = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        root.addView(setup)
        root.addView(text("No Snapchat password is requested or stored. No friends are scanned or removed by this starter build.", 13f, 0xFFB8BAC2.toInt()))
        setContentView(root)
    }
}
