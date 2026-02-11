package anisah.octa.tugas1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform