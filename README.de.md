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


---

<!-- m374-mapa-visual -->
## 🗺️ Visuelle Karte des Repositorys

[![Last commit](https://img.shields.io/github/last-commit/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo/commits) [![Repo size](https://img.shields.io/github/repo-size/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![Top language](https://img.shields.io/github/languages/top/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

Diese Karte fasst nur zusammen, was das Repository heute wirklich enthält: 44 Dateien im Baum, Hauptsprache Java und Lizenz MIT. Die Badges oben sind dynamische GitHub-Badges (letzter Commit, Größe und Sprache), keine handgeschriebenen Zahlen; ändert sich das Repo, ändert sich das Badge von selbst.

### Architektur und Ablauf auf einen Blick

```mermaid
flowchart LR
  U["Benutzer"]
  CA["Bücherkatalog"]
  S["Suche und Detailansicht"]
  Q["Missionswarteschlange (datierte Momentaufnahme)"]
  A["Antwort mit Belegen"]
  U --> S
  S --> CA
  CA --> A
  U --> Q
```

| Was du suchst | Wo es ist | Wie man es nutzt / hineinkommt |
|---|---|---|
| `AndroidManifest.xml` | [`AndroidManifest.xml`](AndroidManifest.xml) | Öffne den verlinkten Ordner oder die Datei und folge der eigenen README oder Anleitung. |
| Ressourcen und Icons (assets/) | [`assets/`](assets/) | Öffne den verlinkten Ordner oder die Datei und folge der eigenen README oder Anleitung. |
| `build.sh` | [`build.sh`](build.sh) | Öffne den verlinkten Ordner oder die Datei und folge der eigenen README oder Anleitung. |
| Dokumentation (docs/) | [`docs/`](docs/) | Öffne den verlinkten Ordner oder die Datei und folge der eigenen README oder Anleitung. |
| Bücherkatalog | [`res/`](res/) | Öffne den verlinkten Ordner oder die Datei und folge der eigenen README oder Anleitung. |
| Quellcode | [`src/`](src/) | Öffne den verlinkten Ordner oder die Datei und folge der eigenen README oder Anleitung. |

### Echte Formen, Plattformen und Versionen

| Form / Plattform | Wo es ist | Ehrliche Notiz |
|---|---|---|
| Android (Java puro, sin Gradle) | [src/](src/) | Schritt-für-Schritt-Details in den Abschnitten oben in dieser README. |
| Compilar con build.sh | [build.sh](build.sh) | Schritt-für-Schritt-Details in den Abschnitten oben in dieser README. |

Autor: **Lucas Mateo Tabares Franco** · Lizenz MIT · Repository: [`iglm/biblioteca-lucas-mateo`](https://github.com/iglm/biblioteca-lucas-mateo)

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
