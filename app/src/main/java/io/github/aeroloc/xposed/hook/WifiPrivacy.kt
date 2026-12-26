package io.github.aeroloc.xposed.hook

/**
 * Rewrites Wi-Fi identifiers so target apps still see a live scan / connection,
 * without exposing the real BSSID that network-location SDKs can geolocate.
 */
internal object WifiPrivacy {
    const val SANITIZED_SSID = "WLAN"
    const val SANITIZED_BSSID = "02:00:00:00:00:01"
    const val SANITIZED_RSSI = -55
    const val SANITIZED_NETWORK_ID = 0
    const val SANITIZED_LINK_SPEED_MBPS = 72
    const val SANITIZED_FREQUENCY_MHZ = 2412

    fun sanitizedBssid(index: Int): String {
        val suffix = ((index.coerceAtLeast(0) + 1) and 0xFF).toString(16).padStart(2, '0')
        return "02:00:00:00:00:$suffix"
    }

    fun sanitizedSsid(index: Int): String {
        return if (index <= 0) SANITIZED_SSID else "$SANITIZED_SSID-${index + 1}"
    }
}
