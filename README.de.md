# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Android-App von Lucas Mateo Tabares Franco zum Durchsuchen seines öffentlichen Buchkatalogs und eines datierten Schnappschusses seiner Missionswarteschlange, ohne vom Play Store abhängig zu sein.

## Was sie tut

- Live-Katalog von GitHub (`iglm/lucas-mateo-books-catalog`) mit eingebettetem Backup von 115 Büchern, wenn keine Verbindung besteht.
- Echtzeitsuche nach Titel, Thema, DOI oder Mission.
- Detailkarte pro Buch und sicheres Öffnen in Zenodo / doi.org.
- Warteschlangen-Tab mit datiertem Schnappschuss der Missionen (keine Echtzeit).
- Schaltflächen Katalog neu laden und lucasmateo.cloud.
- Nur `INTERNET`-Berechtigung; `minSdk 26`, `targetSdk 35`, Paket `cloud.lucasmateo.companion`.

## Status

Version 2.3 (`versionCode 5`), am 2026-12-13 auf Lucas' Telefon als funktionierend bestätigt. APK dieser Version: 78760 Bytes, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

Die Versionen 2.0 bis 2.2 schlossen sich beim Öffnen. Die Grundursache und die vollständige Lektion stehen in [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) und im Schwester-Repo `metodo-creacion-apps`.

## Struktur

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## Kompilieren

Ohne Gradle. Erfordert JDK 17 und Android SDK (build-tools 35, platform android-35). Der Signaturschlüssel kommt über die Umgebung, niemals ins Repo:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## Datenschutz

Dieses öffentliche Repo enthält weder den echten Schnappschuss der Warteschlange noch Signaturschlüssel oder persönliche Daten. `assets/cola.json` ist ein Beispiel; die persönliche Version wird vor dem Kompilieren lokal erzeugt.

## Autor und Lizenz

Lucas Mateo Tabares Franco. MIT-Lizenz.

<!-- donaciones-lucas-mateo -->
## Dieses Projekt unterstützen

Dieses Projekt ist unter seiner Lizenz kostenlos und Open Source und wird es bleiben. Wenn es dir nützlich ist und du die Arbeit von Lucas Mateo Tabares Franco unterstützen möchtest, kannst du freiwillig spenden. Eine Spende ist keine Voraussetzung für die Nutzung, kauft keine Funktionen oder keinen Support und ändert die Lizenz nicht.

- **Binance Pay ID (Binance-UID):** `73300140`

<details>
<summary>Kryptowährungs-Spende</summary>

- **USDT (BEP20- / BNB-Smart-Chain-Netzwerk):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (Bitcoin-Netzwerk):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (Tron- / TRC20-Netzwerk; Mindesteinzahlung >0,99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

Verwende nur das für jeden Vermögenswert angegebene Netzwerk; das Senden über ein anderes Netzwerk kann zum Verlust der Mittel führen.
</details>
