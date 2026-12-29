package com.snapfriends.manager

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * Safe starter only: observes foreground window changes for accessibility setup/testing.
 * It intentionally does not inspect Snapchat friend data, click Snapchat controls,
 * or perform bulk removals. Those actions are not supported by an official Snapchat API.
 */
class SnapAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Reserved for transparent, user-initiated accessibility assistance.
    }

    override fun onInterrupt() = Unit
}
