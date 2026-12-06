package com.itera.laporkampus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
