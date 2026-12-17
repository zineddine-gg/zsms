package me.capcom.smsgateway.modules.receiver

import android.util.Log
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import me.capcom.smsgateway.modules.events.EventBus
import me.capcom.smsgateway.modules.events.EventsReceiver
import me.capcom.smsgateway.modules.receiver.events.MessagesExportRequestedEvent

/**
 * ZSMS : cet export était commandé par le serveur cloud de SMS Gate, qui n'existe plus
 * dans ZSMS. Toute demande qui arriverait encore est ignorée.
 * Modifié par ZSMS (basé sur SMS Gate, Apache 2.0).
 */
class EventsReceiver : EventsReceiver() {
    override suspend fun collect(eventBus: EventBus) {
        coroutineScope {
            launch {
                eventBus.collect<MessagesExportRequestedEvent> { event ->
                    Log.d("EventsReceiver", "Export request ignored (no cloud in ZSMS): $event")
                }
            }
        }
    }
}
