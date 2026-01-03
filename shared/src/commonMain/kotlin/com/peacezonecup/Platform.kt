package com.peacezonecup

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform