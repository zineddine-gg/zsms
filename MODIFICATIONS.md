# Modifications de ZSMS par rapport à SMS Gate

ZSMS est basé sur SMS Gate (https://github.com/capcom6/android-sms-gateway),
version v1.80.1, commit d157f33, sous licence Apache 2.0 (voir `LICENSE` et `NOTICE`).
Ce fichier liste ce que ZSMS a changé, comme le demande la licence (section 4.b).
Chaque fichier modifié porte aussi la mention « Modifié par ZSMS » en tête
(sauf `swagger.json`, le format JSON n'acceptant pas de commentaire).

## Ce qui change

1. **Tout en local** : le mode cloud, Firebase et le certificat du serveur SMS Gate
   sont retirés. L'appli ne contacte plus aucun serveur de SMS Gate.
2. **File d'attente** : les SMS partent dans l'ordre d'arrivée, avec une limite de
   10 SMS par minute par défaut. Sans réseau mobile, les SMS restent dans la file et
   l'appli réessaie toutes les minutes.
3. **Accusés vers CADM** : les webhooks (parti, reçu, échoué) peuvent aller en http
   vers une adresse du réseau local ou du réseau privé Headscale (100.64.0.0/10),
   sans connexion Internet.
4. **Clé de l'API locale** : mot de passe de 24 caractères (16 minimum), comparaison
   à temps constant, et blocage d'une adresse 5 minutes après 5 essais ratés.
5. **Nom et icône** : ZSMS, nouvelle icône, identifiant `dz.zineddine.zsms`,
   et la mention « Basé sur SMS Gate » dans l'écran Informations.

## Fichiers modifiés

- `README.md`
- `app/build.gradle`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/assets/api/swagger.json`
- `app/src/main/java/me/capcom/smsgateway/App.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/GatewaySettings.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/localserver/LocalServerSettings.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/localserver/WebService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/messages/MessagesService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/messages/MessagesSettings.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/orchestrator/Module.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/orchestrator/OrchestratorService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/receiver/EventsReceiver.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/receiver/ReceiverService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/webhooks/WebHooksService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/webhooks/WebhooksSettings.kt`
- `app/src/main/java/me/capcom/smsgateway/providers/PublicIPProvider.kt`
- `app/src/main/java/me/capcom/smsgateway/ui/HomeFragment.kt`
- `app/src/main/java/me/capcom/smsgateway/ui/settings/LocalServerSettingsFragment.kt`
- `app/src/main/res/layout/fragment_home.xml`
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml`
- `app/src/main/res/values-ar/strings.xml`
- `app/src/main/res/values-ru/strings.xml`
- `app/src/main/res/values-zh/strings.xml`
- `app/src/main/res/values/ic_launcher_background.xml`
- `app/src/main/res/values/strings.xml`
- `app/src/main/res/xml/messages_preferences.xml`
- `app/src/main/res/xml/network_security_config.xml`
- `app/src/main/res/xml/network_security_config_insecure.xml`
- `app/src/main/res/xml/root_preferences.xml`
- `app/src/main/res/xml/webhooks_preferences.xml`
- `app/src/test/java/me/capcom/smsgateway/modules/messages/MessagesServiceSendRaceTest.kt`
- `build.gradle`
- `settings.gradle`

## Fichiers ajoutés

- `.github/workflows/zsms.yml`
- `NOTICE`
- `app/src/main/java/me/capcom/smsgateway/modules/localserver/auth/LoginGuard.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/messages/CellService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/webhooks/WebhookUrlPolicy.kt`
- `app/src/main/res/drawable/ic_launcher_zsms_foreground.xml`
- `app/src/main/res/mipmap/ic_launcher.xml`
- `app/src/main/res/mipmap/ic_launcher_round.xml`
- `app/src/test/java/me/capcom/smsgateway/modules/localserver/auth/LoginGuardTest.kt`
- `app/src/test/java/me/capcom/smsgateway/modules/messages/ZsmsMessagesDefaultsTest.kt`
- `app/src/test/java/me/capcom/smsgateway/modules/webhooks/WebhookUrlPolicyTest.kt`
- `docs/README-SMS-Gate-origine.md` (le README d'origine de SMS Gate, déplacé ici)
- `MODIFICATIONS.md`

## Fichiers retirés

- `.github/ISSUE_TEMPLATE/bug_report.md`
- `.github/ISSUE_TEMPLATE/feature_request.md`
- `.github/workflows/build-apk.yml`
- `.github/workflows/close-issues-prs.yml`
- `.github/workflows/discord-release-notify.yml`
- `.github/workflows/docs-publish.yml`
- `.github/workflows/instrumented-tests.yml`
- `.github/workflows/pr-build.yml`
- `.github/workflows/pr-labels.yml`
- `.github/workflows/release-build.yml`
- `app/src/main/java/me/capcom/smsgateway/helpers/SSEManager.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/EventsReceiver.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/GatewayApi.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/GatewayService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/Module.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/events/DeviceRegisteredEvent.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/events/MessageCancelledEvent.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/events/MessageEnqueuedEvent.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/events/SettingsUpdatedEvent.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/events/WebhooksUpdatedEvent.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/inbox/InboxUploadRepository.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/inbox/InboxUploadService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/inbox/InboxUploadWorker.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/services/SSEForegroundService.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/workers/PullMessagesWorker.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/workers/RegistrationWorker.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/workers/SendStateWorker.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/workers/SettingsUpdateWorker.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/gateway/workers/WebhooksUpdateWorker.kt`
- `app/src/main/java/me/capcom/smsgateway/modules/orchestrator/EventsRouter.kt`
- `app/src/main/java/me/capcom/smsgateway/services/PushService.kt`
- `app/src/main/java/me/capcom/smsgateway/ui/dialogs/FirstStartDialogFragment.kt`
- `app/src/main/java/me/capcom/smsgateway/ui/settings/CloudServerSettingsFragment.kt`
- `app/src/main/res/layout/dialog_first_start.xml`
- `app/src/main/res/mipmap-hdpi/ic_launcher.webp`
- `app/src/main/res/mipmap-hdpi/ic_launcher_foreground.webp`
- `app/src/main/res/mipmap-hdpi/ic_launcher_round.webp`
- `app/src/main/res/mipmap-mdpi/ic_launcher.webp`
- `app/src/main/res/mipmap-mdpi/ic_launcher_foreground.webp`
- `app/src/main/res/mipmap-mdpi/ic_launcher_round.webp`
- `app/src/main/res/mipmap-xhdpi/ic_launcher.webp`
- `app/src/main/res/mipmap-xhdpi/ic_launcher_foreground.webp`
- `app/src/main/res/mipmap-xhdpi/ic_launcher_round.webp`
- `app/src/main/res/mipmap-xxhdpi/ic_launcher.webp`
- `app/src/main/res/mipmap-xxhdpi/ic_launcher_foreground.webp`
- `app/src/main/res/mipmap-xxhdpi/ic_launcher_round.webp`
- `app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp`
- `app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.webp`
- `app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp`
- `app/src/main/res/raw/ca`
- `app/src/main/res/xml/cloud_server_preferences.xml`
- `app/src/test/java/me/capcom/smsgateway/modules/gateway/CancelEntryPointsParityTest.kt`
- `app/src/test/java/me/capcom/smsgateway/modules/gateway/GatewayWireStateTest.kt`
- `app/src/test/java/me/capcom/smsgateway/modules/gateway/workers/PullTriggerGateTest.kt`
- `assets/cloud-server.png`
- `assets/local-server.png`
- `assets/logo.png`
- `assets/screenshot.png`
