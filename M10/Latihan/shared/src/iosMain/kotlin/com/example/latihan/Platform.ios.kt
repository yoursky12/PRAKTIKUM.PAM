package com.example.latihan

import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual fun vibrate() {
    // Getaran iOS dijalankan melalui UIImpactFeedbackGenerator / AudioServicesPlaySystemSound
}
