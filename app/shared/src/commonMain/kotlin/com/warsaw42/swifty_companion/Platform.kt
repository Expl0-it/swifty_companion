package com.warsaw42.swifty_companion

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform