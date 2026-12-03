package com.example.latihanmandiri

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
