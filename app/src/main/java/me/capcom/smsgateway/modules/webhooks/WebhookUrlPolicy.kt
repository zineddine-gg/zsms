package me.capcom.smsgateway.modules.webhooks

import java.net.URI

/**
 * ZSMS : quelles adresses de webhook sont acceptées.
 *
 * - https:// : toujours accepté, comme dans SMS Gate.
 * - http:// : accepté seulement vers une adresse IPv4 privée du réseau local
 *   (10.x.x.x, 172.16.x.x à 172.31.x.x, 192.168.x.x) ou vers le téléphone
 *   lui-même (127.x.x.x, localhost), ou vers une adresse 100.64.x.x à 100.127.x.x
 *   (réseau privé Headscale/Tailscale, 100.64.0.0/10), pour joindre CADM à distance
 *   par un tunnel chiffré. C'est ce qui permet d'envoyer l'état
 *   des SMS à CADM sur le Wi-Fi, par exemple http://192.168.1.20:8000/api/sms/etat,
 *   sans jamais envoyer un webhook en clair vers Internet.
 * - Les versions « insecure » acceptent tout http://, comme dans SMS Gate.
 *
 * Ajouté par ZSMS (basé sur SMS Gate, Apache 2.0). Pur Kotlin, testable sans Android.
 */
object WebhookUrlPolicy {
    const val ERROR_MESSAGE =
        "url must start with https:// or be http:// to a private local address " +
                "(10.x.x.x, 172.16-31.x.x, 192.168.x.x, 100.64-127.x.x, 127.0.0.1)"

    fun isAllowed(url: String, insecureBuild: Boolean = false): Boolean {
        val uri = try {
            URI(url.trim())
        } catch (e: Exception) {
            return false
        }

        val scheme = uri.scheme?.lowercase() ?: return false
        val host = uri.host?.lowercase()?.takeIf { it.isNotEmpty() } ?: return false
        if (uri.rawUserInfo != null) return false

        return when (scheme) {
            "https" -> true
            "http" -> insecureBuild || isPrivateOrLoopback(host)
            else -> false
        }
    }

    fun isPrivateOrLoopback(host: String): Boolean {
        if (host == "localhost") return true

        val parts = host.split(".")
        if (parts.size != 4) return false
        val octets = parts.map { part ->
            if (part.isEmpty() || part.length > 3 || !part.all { it in '0'..'9' }) return false
            part.toInt().also { if (it > 255) return false }
        }

        val (a, b) = octets
        return when {
            a == 127 -> true
            a == 10 -> true
            a == 172 && b in 16..31 -> true
            a == 192 && b == 168 -> true
            a == 100 && b in 64..127 -> true // Headscale / Tailscale (100.64.0.0/10)
            else -> false
        }
    }
}
