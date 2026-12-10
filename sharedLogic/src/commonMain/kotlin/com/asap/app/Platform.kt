package com.asap.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
