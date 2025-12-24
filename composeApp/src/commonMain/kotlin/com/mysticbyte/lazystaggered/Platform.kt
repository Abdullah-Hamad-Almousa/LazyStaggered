package com.mysticbyte.lazystaggered

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform