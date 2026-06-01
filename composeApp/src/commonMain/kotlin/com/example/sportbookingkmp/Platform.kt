package com.example.sportbookingkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
