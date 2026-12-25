package com.partygame.sciencefair.tv

/**
 * Turns what someone types with a TV remote into the game server's address.
 *
 * - At home: `192.168.1.20`, `my-pc` or `my-pc.local` → plain http on port 3000.
 * - Hosted online: `play.example.com` → https on its normal port.
 * - A typed `https://` or port is always kept.
 */
object ServerAddress {
    private const val HOME_PORT = 3000
    private val homeSuffixes = listOf(".local", ".lan", ".home", ".internal", ".home.arpa")

    fun normalize(raw: String): String {
        val typed = raw.trim()
        val typedHttps = typed.startsWith("https://", ignoreCase = true)
        // Only the server matters: drop a pasted path such as /tv or /room/ABC123.
        val host = typed.substringAfter("://").substringBefore('/').substringBefore('?').lowercase()
        val hasPort = host.substringAfterLast(']').contains(':')
        return when {
            // The box starts out with "http://", so that alone isn't a choice.
            typedHttps || (!hasPort && isPublicName(host)) -> "https://$host"
            hasPort -> "http://$host"
            else -> "http://$host:$HOME_PORT"
        }
    }

    fun isHosted(server: String) = server.startsWith("https://")

    /** A name like play.example.com, not an IP address or a computer at home. */
    private fun isPublicName(host: String): Boolean =
        host.contains('.') &&
            host.substringAfterLast('.').any { it.isLetter() } &&
            homeSuffixes.none { host.endsWith(it) }
}
