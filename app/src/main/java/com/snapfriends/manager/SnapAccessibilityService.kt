package com.snapfriends.manager

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class SnapAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val packageName = event?.packageName?.toString() ?: return

        if (packageName == "com.snapchat.android") {
            getSharedPreferences("SnapCleaner", MODE_PRIVATE)
                .edit()
                .putBoolean("snapchat_open", true)
                .apply()
        }
    }

    override fun onInterrupt() {
    }
}
