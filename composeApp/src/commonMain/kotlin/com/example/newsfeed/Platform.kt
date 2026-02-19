package com.example.newsfeed

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform