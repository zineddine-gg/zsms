package me.capcom.smsgateway.modules.webhooks

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** ZSMS : les accusés peuvent aller vers CADM sur le réseau local, jamais en clair vers Internet. */
class WebhookUrlPolicyTest {
    @Test
    fun `https est accepte partout`() {
        assertTrue(WebhookUrlPolicy.isAllowed("https://example.com/hook"))
    }

    @Test
    fun `http vers CADM sur le reseau local est accepte`() {
        assertTrue(WebhookUrlPolicy.isAllowed("http://192.168.1.20:8000/api/sms/etat"))
        assertTrue(WebhookUrlPolicy.isAllowed("http://10.0.0.5:8000/api/sms/etat"))
        assertTrue(WebhookUrlPolicy.isAllowed("http://172.16.0.1/x"))
        assertTrue(WebhookUrlPolicy.isAllowed("http://172.31.255.254/x"))
        assertTrue(WebhookUrlPolicy.isAllowed("http://127.0.0.1:9000/x"))
        assertTrue(WebhookUrlPolicy.isAllowed("http://localhost:9000/x"))
    }

    @Test
    fun `http vers internet est refuse`() {
        assertFalse(WebhookUrlPolicy.isAllowed("http://example.com/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://8.8.8.8/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://172.32.0.1/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://172.15.0.1/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://192.169.1.1/hook"))
    }

    @Test
    fun `adresses trompeuses refusees`() {
        assertFalse(WebhookUrlPolicy.isAllowed("http://192.168.1.20.evil.com/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://192.168.1.256/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://user@192.168.1.20/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("ftp://192.168.1.20/hook"))
        assertFalse(WebhookUrlPolicy.isAllowed("pas une adresse"))
        assertFalse(WebhookUrlPolicy.isAllowed(""))
    }

    @Test
    fun `version insecure accepte tout http comme SMS Gate`() {
        assertTrue(WebhookUrlPolicy.isAllowed("http://example.com/hook", insecureBuild = true))
    }

    @Test
    fun `http vers CADM par le tunnel Headscale est accepte, pas au dela`() {
        assertTrue(WebhookUrlPolicy.isAllowed("http://100.64.0.1:8000/api/sms/etat"))
        assertTrue(WebhookUrlPolicy.isAllowed("http://100.127.255.254:8000/api/sms/etat"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://100.63.255.255:8000/api/sms/etat"))
        assertFalse(WebhookUrlPolicy.isAllowed("http://100.128.0.1:8000/api/sms/etat"))
    }
}
