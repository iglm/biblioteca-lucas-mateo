# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Application Android de Lucas Mateo Tabares Franco pour consulter son catalogue public de livres et une photo datée de sa file de missions, sans dépendre du Play Store.

## Ce qu'elle fait

- Catalogue en direct depuis GitHub (`iglm/lucas-mateo-books-catalog`) avec sauvegarde intégrée de 115 livres s'il n'y a pas de connexion.
- Recherche en temps réel par titre, thème, DOI ou mission.
- Fiche détaillée par livre et ouverture sûre dans Zenodo / doi.org.
- Onglet File avec photo datée des missions (ce n'est pas du temps réel).
- Boutons Recharger le catalogue et lucasmateo.cloud.
- Seule permission `INTERNET` ; `minSdk 26`, `targetSdk 35`, paquet `cloud.lucasmateo.companion`.

## État

Version 2.3 (`versionCode 5`), confirmée fonctionnelle sur le téléphone de Lucas le 2026-12-13. APK de cette version : 78760 octets, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

Les versions 2.0 à 2.2 se fermaient à l'ouverture. La cause racine et la leçon complète sont dans [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) et dans le repo frère `metodo-creacion-apps`.

## Structure

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## Compiler

Sans Gradle. Requiert JDK 17 et Android SDK (build-tools 35, platform android-35). La clé de signature passe par l'environnement, jamais dans le repo :

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## Confidentialité

Ce repo public ne contient ni la photo réelle de la file, ni clés de signature, ni données personnelles. `assets/cola.json` est un exemple ; la version personnelle est générée localement avant de compiler.

## Auteur et licence

Lucas Mateo Tabares Franco. Licence MIT.

<!-- donaciones-lucas-mateo -->
## Soutenir ce projet

Ce projet est gratuit et open source sous sa licence, et il le restera. Si vous le trouvez utile et souhaitez soutenir le travail de Lucas Mateo Tabares Franco, vous pouvez faire un don volontaire. Le don n'est pas requis pour l'utiliser, n'achète ni fonctionnalités ni support, et ne change pas la licence.

- **Binance Pay ID (UID Binance):** `73300140`

<details>
<summary>Don en cryptomonnaies</summary>

- **USDT (réseau BEP20 / BNB Smart Chain):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (réseau Bitcoin):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (réseau Tron / TRC20 ; dépôt minimum >0,99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

Utilisez uniquement le réseau indiqué pour chaque actif ; un envoi sur un autre réseau peut entraîner la perte des fonds.
</details>
