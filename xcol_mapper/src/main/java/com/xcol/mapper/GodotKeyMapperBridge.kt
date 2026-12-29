package com.xcol.mapper

object GodotKeyMapperBridge {

    fun isServiceActive(): Boolean = XcolAccessibilityService.instance != null

    fun dispatchTap(x: Float, y: Float): Boolean {
        return XcolAccessibilityService.instance?.tap(x, y) ?: false
    }

    fun dispatchSwipe(x1: Float, y1: Float, x2: Float, y2: Float, durationMs: Long = 180L): Boolean {
        return XcolAccessibilityService.instance?.swipe(x1, y1, x2, y2, durationMs) ?: false
    }
}
