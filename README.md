# ZSMS

**Basé sur SMS Gate** ([capcom6/android-sms-gateway](https://github.com/capcom6/android-sms-gateway), licence Apache 2.0).

ZSMS transforme un téléphone Android en passerelle SMS **100 % locale** :
un programme sur le même réseau Wi-Fi (par exemple CADM) demande l'envoi
d'un SMS au téléphone, et le téléphone l'envoie avec sa propre carte SIM.

Rien ne passe par Internet ni par un serveur extérieur.

## Ce qui change par rapport à SMS Gate

1. **Local uniquement** : le mode « serveur cloud », Firebase et tout appel
   vers les serveurs de SMS Gate sont retirés.
2. **File d'attente** : les SMS sont gardés et envoyés dans leur ordre
   d'arrivée, avec une limite de débit active par défaut pour ne pas
   faire bloquer la ligne par l'opérateur.
3. **Accusés vers le réseau local** : les webhooks « parti / reçu / échoué »
   peuvent aller vers un ordinateur du réseau local en `http://` (adresses
   privées seulement), par exemple CADM sur `http://192.168.x.x:8000`.
4. **Clé obligatoire plus solide** : mot de passe de l'API locale long et
   aléatoire, comparaison à temps constant, et blocage temporaire après
   plusieurs mauvais essais.

Le détail fichier par fichier est dans [MODIFICATIONS.md](MODIFICATIONS.md).

## Installer

Chaque envoi sur GitHub lance le workflow « ZSMS » (onglet *Actions*).
L'APK se trouve dans les *Artifacts* du run, sous le nom `ZSMS-apk`.

L'APK n'est pas signée pour le Play Store : il faut autoriser
l'installation d'applications de source inconnue sur le téléphone.

## Utiliser avec CADM

Dans ZSMS : activer « Local server », puis noter l'adresse, l'identifiant
et le mot de passe affichés sur l'écran d'accueil.

Dans le `.env` de CADM :

```
SMS_GATE_ACTIF=true
SMS_GATE_URL=http://<ip-du-téléphone>:8080
SMS_GATE_UTILISATEUR=sms
SMS_GATE_MOT_DE_PASSE=<mot de passe affiché dans ZSMS>
SMS_GATE_CLE_SIGNATURE=<clé de signature des webhooks, écran Webhooks de ZSMS>
SMS_GATE_URL_RETOUR=http://<ip-du-pc-CADM>:8000/api/sms/etat
```

## Licence

Apache License 2.0, comme le projet d'origine : voir [LICENSE](LICENSE)
et [NOTICE](NOTICE). Le README d'origine de SMS Gate est gardé dans
[docs/README-SMS-Gate-origine.md](docs/README-SMS-Gate-origine.md).
