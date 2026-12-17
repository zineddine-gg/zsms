package me.capcom.smsgateway.modules.localserver.auth

import java.security.MessageDigest

/**
 * ZSMS : protège l'identifiant et le mot de passe de l'API locale.
 *
 * - La comparaison du mot de passe prend toujours le même temps, pour ne pas
 *   laisser deviner le mot de passe lettre par lettre.
 * - Après [maxFailures] mauvais essais en [windowMs] depuis une même adresse,
 *   cette adresse est bloquée pendant [blockMs] : un autre appareil du Wi-Fi
 *   ne peut pas essayer des milliers de mots de passe.
 *
 * Ajouté par ZSMS (basé sur SMS Gate, Apache 2.0). Pur Kotlin, testable sans Android.
 */
class LoginGuard(
    private val maxFailures: Int = 5,
    private val windowMs: Long = 5 * 60_000L,
    private val blockMs: Long = 5 * 60_000L,
    private val maxTrackedHosts: Int = 1_000,
    private val clock: () -> Long = System::currentTimeMillis,
) {
    private class Entry(var firstFailureAt: Long, var failures: Int, var blockedUntil: Long)

    private val entries = LinkedHashMap<String, Entry>()

    /**
     * Vérifie un identifiant et un mot de passe venus de l'adresse [host].
     * Renvoie vrai seulement si l'adresse n'est pas bloquée et que les deux sont bons.
     */
    @Synchronized
    fun check(host: String, username: String, password: String, expectedUsername: String, expectedPassword: String): Boolean {
        val now = clock()
        val entry = entries[host]
        if (entry != null && entry.blockedUntil > now) {
            return false
        }

        // Les deux comparaisons sont toujours faites, même si la première échoue.
        val usernameOk = constantTimeEquals(username, expectedUsername)
        val passwordOk = constantTimeEquals(password, expectedPassword)
        if (usernameOk && passwordOk) {
            entries.remove(host)
            return true
        }

        recordFailure(host, now)
        return false
    }

    @Synchronized
    fun isBlocked(host: String): Boolean = (entries[host]?.blockedUntil ?: 0L) > clock()

    private fun recordFailure(host: String, now: Long) {
        val entry = entries[host]
        if (entry == null || now - entry.firstFailureAt > windowMs) {
            if (entry == null && entries.size >= maxTrackedHosts) {
                // On oublie l'adresse la plus ancienne pour ne pas grossir sans fin.
                entries.remove(entries.keys.first())
            }
            entries[host] = Entry(firstFailureAt = now, failures = 1, blockedUntil = 0L)
            if (maxFailures <= 1) entries[host]?.blockedUntil = now + blockMs
            return
        }

        entry.failures++
        if (entry.failures >= maxFailures) {
            entry.blockedUntil = now + blockMs
            entry.failures = 0
            entry.firstFailureAt = now
        }
    }

    companion object {
        fun constantTimeEquals(a: String, b: String): Boolean =
            MessageDigest.isEqual(a.toByteArray(Charsets.UTF_8), b.toByteArray(Charsets.UTF_8))
    }
}
