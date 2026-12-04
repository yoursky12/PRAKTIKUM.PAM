package com.example.latihan

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()

actual fun vibrate() {
    // Desktop tidak memiliki motor getar (no-op)
}
