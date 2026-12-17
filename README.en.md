# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Android app by Lucas Mateo Tabares Franco to browse his public book catalog and a dated snapshot of his mission queue, without depending on the Play Store.

## What it does

- Live catalog from GitHub (`iglm/lucas-mateo-books-catalog`) with an embedded backup of 115 books if there is no connection.
- Real-time search by title, topic, DOI or mission.
- Detail card per book and safe opening in Zenodo / doi.org.
- Queue tab with a dated snapshot of missions (not real time).
- Reload catalog and lucasmateo.cloud buttons.
- Only `INTERNET` permission; `minSdk 26`, `targetSdk 35`, package `cloud.lucasmateo.companion`.

## Status

Version 2.3 (`versionCode 5`), confirmed working on Lucas's phone on 2026-12-13. APK of that version: 78760 bytes, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

Versions 2.0 to 2.2 crashed on opening. The root cause and the full lesson are in [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) and in the sibling repo `metodo-creacion-apps`.

## Structure

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## Build

Without Gradle. Requires JDK 17 and Android SDK (build-tools 35, platform android-35). The signing key goes through the environment, never in the repo:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## Privacy

This public repo does not contain the real queue snapshot, signing keys or personal data. `assets/cola.json` is an example; the personal version is generated locally before building.

## Author and license

Lucas Mateo Tabares Franco. MIT license.

<!-- donaciones-lucas-mateo -->
## Support this project

This project is free and open source under its license, and it will stay that way. If you find it useful and want to support the work of Lucas Mateo Tabares Franco, you may make a voluntary donation. Donating is not required to use it, does not buy features or support, and does not change the license.

- **Binance Pay ID (Binance UID):** `73300140`

<details>
<summary>Cryptocurrency donation</summary>

- **USDT (BEP20 / BNB Smart Chain network):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (Bitcoin network):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (Tron / TRC20 network; minimum deposit >0.99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

Use only the network shown for each asset; sending on another network may cause loss of funds.
</details>
