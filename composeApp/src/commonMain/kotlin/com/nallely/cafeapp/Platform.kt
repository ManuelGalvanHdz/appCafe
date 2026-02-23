package com.nallely.cafeapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform