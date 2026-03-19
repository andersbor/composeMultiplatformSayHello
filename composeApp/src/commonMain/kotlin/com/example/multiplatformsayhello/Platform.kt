package com.example.multiplatformsayhello

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform