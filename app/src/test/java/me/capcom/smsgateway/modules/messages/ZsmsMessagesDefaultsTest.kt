package me.capcom.smsgateway.modules.messages

import me.capcom.smsgateway.modules.messages.providers.fakeMessagesSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * ZSMS : sans aucun réglage, les SMS partent dans leur ordre d'arrivée
 * et la limite de débit est active.
 */
class ZsmsMessagesDefaultsTest {
    @Test
    fun `par defaut les SMS partent du plus ancien au plus recent`() {
        assertEquals(MessagesSettings.ProcessingOrder.FIFO, fakeMessagesSettings().processingOrder)
    }

    @Test
    fun `par defaut la limite de debit est active a 10 SMS par minute`() {
        val settings = fakeMessagesSettings()

        assertTrue(settings.limitEnabled)
        assertEquals(MessagesSettings.Period.PerMinute, settings.limitPeriod)
        assertEquals(10, settings.limitValue)
    }
}
