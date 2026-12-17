// Modifié par ZSMS (2026), basé sur SMS Gate (capcom6/android-sms-gateway, Apache 2.0). Voir MODIFICATIONS.md.
package me.capcom.smsgateway.modules.orchestrator

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val orchestratorModule = module {
    singleOf(::OrchestratorService)
}

val MODULE_NAME = "orchestrator"
