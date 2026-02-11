package anisah.octa.tugas1

class JVMPlatform : Platform {
    override val name: String = "Desktop PC"
}

actual fun getPlatform(): Platform = JVMPlatform()