package com.snapfriends.manager

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class SnapAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val packageName = event?.packageName?.toString() ?: return

        val isSnapchatOpen =
            packageName == "com.snapchat.android"

        getSharedPreferences("SnapCleaner", MODE_PRIVATE)
            .edit()
            .putBoolean("snapchat_open", isSnapchatOpen)
            .apply()
    }

    override fun onInterrupt() {
        getSharedPreferences("SnapCleaner", MODE_PRIVATE)
            .edit()
            .putBoolean("snapchat_open", false)
            .apply()
    }

    override fun onDestroy() {
        getSharedPreferences("SnapCleaner", MODE_PRIVATE)
            .edit()
            .putBoolean("snapchat_open", false)
            .apply()

        super.onDestroy()
    }
}
