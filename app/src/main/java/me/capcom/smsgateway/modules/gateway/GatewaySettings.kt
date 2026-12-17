package me.capcom.smsgateway.modules.gateway

import me.capcom.smsgateway.modules.settings.Exporter
import me.capcom.smsgateway.modules.settings.Importer
import me.capcom.smsgateway.modules.settings.KeyValueStorage

/**
 * ZSMS : le mode « serveur cloud » de SMS Gate est retiré. Cette classe reste seulement
 * pour que le reste de l'appli compile : le mode cloud est toujours éteint, il n'y a
 * jamais d'appareil inscrit, et aucun réglage cloud ne peut être importé.
 * Modifié par ZSMS (basé sur SMS Gate, Apache 2.0).
 */
@Suppress("UNUSED_PARAMETER")
class GatewaySettings(
    storage: KeyValueStorage,
) : Exporter, Importer {
    /** Toujours faux dans ZSMS : il n'y a plus de serveur cloud. */
    val enabled: Boolean
        get() = false

    /** Toujours vide dans ZSMS : aucun appareil n'est inscrit auprès d'un serveur. */
    val deviceId: String?
        get() = null

    override fun export(): Map<String, *> = emptyMap<String, Any?>()

    override fun import(data: Map<String, *>): Boolean = false
}
