package app.mondoyot.scan

/** Switches for features that are built but not offered yet. */
object Features {
    /**
     * Pair with and send to the desktop app over Wi-Fi. Off because Mondoyot PDF does not have the
     * receiving side (pairing QR, /v1/upload, Bonjour service); turn on once it does.
     */
    const val MAC_LINK = false
}
