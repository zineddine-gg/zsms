package me.capcom.smsgateway.providers

/**
 * ZSMS : l'adresse IP publique était demandée au serveur cloud de SMS Gate.
 * ZSMS ne parle à aucun serveur extérieur, donc il n'y a pas d'IP publique à afficher.
 * Modifié par ZSMS (basé sur SMS Gate, Apache 2.0).
 */
class PublicIPProvider: IPProvider {
    override suspend fun getIP(): String? = null
}
