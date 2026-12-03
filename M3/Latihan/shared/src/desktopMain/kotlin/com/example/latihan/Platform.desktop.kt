package com.example.latihan

actual fun getPlatform(): Platform = object : Platform {
    override val name: String = "Desktop"
}
