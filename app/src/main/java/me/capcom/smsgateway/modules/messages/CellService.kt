package me.capcom.smsgateway.modules.messages

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.telephony.ServiceState
import android.telephony.TelephonyManager

/**
 * ZSMS : dit si le téléphone a du réseau mobile pour envoyer un SMS.
 *
 * Sans réseau (pas de signal, mode avion), ZSMS garde les SMS dans la file
 * au lieu de les marquer « échoué », et réessaie un peu plus tard.
 * En cas de doute (ancien Android, permission refusée, info absente),
 * on répond « oui » pour garder le comportement d'origine de SMS Gate.
 *
 * Ajouté par ZSMS (basé sur SMS Gate, Apache 2.0).
 */
internal object CellService {
    /** Délai avant de réessayer quand il n'y a pas de réseau. */
    const val RETRY_DELAY_MS = 60_000L

    @SuppressLint("MissingPermission")
    fun isAvailable(context: Context?): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return true
        if (context == null) return true

        return try {
            val telephony = context.getSystemService(Context.TELEPHONY_SERVICE) as? TelephonyManager
                ?: return true
            val serviceState = telephony.serviceState ?: return true
            serviceState.state == ServiceState.STATE_IN_SERVICE
        } catch (e: SecurityException) {
            true
        } catch (e: RuntimeException) {
            true
        }
    }
}
