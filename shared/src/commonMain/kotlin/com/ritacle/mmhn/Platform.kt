package com.ritacle.mmhn

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform