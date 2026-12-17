package me.capcom.smsgateway.modules.localserver.auth

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** ZSMS : la clé de l'API locale ne se devine pas en essayant au hasard. */
class LoginGuardTest {
    private var now = 1_000_000L
    private val guard = LoginGuard(maxFailures = 5, windowMs = 300_000L, blockMs = 300_000L) { now }

    private fun tryLogin(host: String, password: String) =
        guard.check(host, "sms", password, "sms", "le-bon-mot-de-passe-zsms")

    @Test
    fun `le bon mot de passe ouvre`() {
        assertTrue(tryLogin("192.168.1.20", "le-bon-mot-de-passe-zsms"))
    }

    @Test
    fun `un mauvais mot de passe ou identifiant est refuse`() {
        assertFalse(tryLogin("192.168.1.20", "faux"))
        assertFalse(guard.check("192.168.1.20", "admin", "le-bon-mot-de-passe-zsms", "sms", "le-bon-mot-de-passe-zsms"))
    }

    @Test
    fun `cinq essais rates bloquent l'adresse meme avec le bon mot de passe`() {
        repeat(5) { assertFalse(tryLogin("192.168.1.66", "essai$it")) }

        assertTrue(guard.isBlocked("192.168.1.66"))
        assertFalse(tryLogin("192.168.1.66", "le-bon-mot-de-passe-zsms"))
    }

    @Test
    fun `le blocage ne touche pas les autres appareils`() {
        repeat(5) { tryLogin("192.168.1.66", "essai$it") }

        assertTrue(tryLogin("192.168.1.20", "le-bon-mot-de-passe-zsms"))
    }

    @Test
    fun `le blocage se leve apres cinq minutes`() {
        repeat(5) { tryLogin("192.168.1.66", "essai$it") }
        now += 300_001L

        assertFalse(guard.isBlocked("192.168.1.66"))
        assertTrue(tryLogin("192.168.1.66", "le-bon-mot-de-passe-zsms"))
    }

    @Test
    fun `des erreurs espacees ne bloquent pas`() {
        repeat(4) { tryLogin("192.168.1.30", "essai$it") }
        now += 300_001L
        repeat(4) { tryLogin("192.168.1.30", "essai$it") }

        assertFalse(guard.isBlocked("192.168.1.30"))
    }

    @Test
    fun `une connexion reussie remet le compteur a zero`() {
        repeat(4) { tryLogin("192.168.1.30", "essai$it") }
        assertTrue(tryLogin("192.168.1.30", "le-bon-mot-de-passe-zsms"))
        repeat(4) { tryLogin("192.168.1.30", "essai$it") }

        assertFalse(guard.isBlocked("192.168.1.30"))
    }
}
