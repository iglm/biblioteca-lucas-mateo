# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Lucas Mateo Tabares Franco का Android ऐप, Play Store पर निर्भर हुए बिना उनके सार्वजनिक पुस्तक कैटलॉग और मिशन कतार के दिनांकित स्नैपशॉट को देखने के लिए।

## यह क्या करता है

- GitHub से लाइव कैटलॉग (`iglm/lucas-mateo-books-catalog`), कनेक्शन न होने पर 115 पुस्तकों का एम्बेडेड बैकअप।
- शीर्षक, विषय, DOI या मिशन द्वारा रीयल-टाइम खोज।
- प्रत्येक पुस्तक का विवरण कार्ड और Zenodo / doi.org में सुरक्षित खोलना।
- मिशनों के दिनांकित स्नैपशॉट वाला कतार टैब (रीयल-टाइम नहीं)।
- कैटलॉग पुनः लोड करें और lucasmateo.cloud बटन।
- केवल `INTERNET` अनुमति; `minSdk 26`, `targetSdk 35`, पैकेज `cloud.lucasmateo.companion`।

## स्थिति

संस्करण 2.3 (`versionCode 5`), 2026-12-13 को Lucas के फोन पर काम करता पुष्ट। उस संस्करण का APK: 78760 बाइट, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`।

संस्करण 2.0 से 2.2 खुलते ही बंद हो जाते थे। मूल कारण और पूरा पाठ [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) और सहोदर रिपॉज़िटरी `metodo-creacion-apps` में है।

## संरचना

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## बिल्ड करें

Gradle के बिना। JDK 17 और Android SDK (build-tools 35, platform android-35) आवश्यक है। साइनिंग कुंजी वातावरण से जाती है, कभी रिपॉज़िटरी में नहीं:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## गोपनीयता

इस सार्वजनिक रिपॉज़िटरी में कतार का असली स्नैपशॉट, साइनिंग कुंजियाँ या व्यक्तिगत डेटा नहीं है। `assets/cola.json` एक उदाहरण है; व्यक्तिगत संस्करण बिल्ड से पहले स्थानीय रूप से बनाया जाता है।

## लेखक और लाइसेंस

Lucas Mateo Tabares Franco। MIT लाइसेंस।


---

<!-- m374-mapa-visual -->
## 🗺️ रिपॉज़िटरी का दृश्य मानचित्र

[![Last commit](https://img.shields.io/github/last-commit/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo/commits) [![Repo size](https://img.shields.io/github/repo-size/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![Top language](https://img.shields.io/github/languages/top/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

यह मानचित्र केवल वही सारांशित करता है जो रिपॉज़िटरी में आज सचमुच है: ट्री में 44 फ़ाइलें, मुख्य भाषा Java और लाइसेंस MIT। ऊपर के बैज GitHub के गतिशील बैज हैं (अंतिम कमिट, आकार और भाषा), हाथ से लिखे आंकड़े नहीं; रिपॉज़िटरी बदले तो बैज अपने आप बदलता है।

### एक नज़र में आर्किटेक्चर और प्रवाह

```mermaid
flowchart LR
  U["उपयोगकर्ता"]
  CA["पुस्तक कैटलॉग"]
  S["खोज और विवरण"]
  Q["मिशन कतार (दिनांकित स्नैपशॉट)"]
  A["प्रमाण सहित उत्तर"]
  U --> S
  S --> CA
  CA --> A
  U --> Q
```

| आप क्या चाहते हैं | कहाँ है | कैसे उपयोग करें / प्रवेश करें |
|---|---|---|
| `AndroidManifest.xml` | [`AndroidManifest.xml`](AndroidManifest.xml) | लिंक किया फ़ोल्डर या फ़ाइल खोलें और उसके README या गाइड का पालन करें। |
| संसाधन और आइकन (assets/) | [`assets/`](assets/) | लिंक किया फ़ोल्डर या फ़ाइल खोलें और उसके README या गाइड का पालन करें। |
| `build.sh` | [`build.sh`](build.sh) | लिंक किया फ़ोल्डर या फ़ाइल खोलें और उसके README या गाइड का पालन करें। |
| दस्तावेज़ (docs/) | [`docs/`](docs/) | लिंक किया फ़ोल्डर या फ़ाइल खोलें और उसके README या गाइड का पालन करें। |
| पुस्तक कैटलॉग | [`res/`](res/) | लिंक किया फ़ोल्डर या फ़ाइल खोलें और उसके README या गाइड का पालन करें। |
| स्रोत कोड | [`src/`](src/) | लिंक किया फ़ोल्डर या फ़ाइल खोलें और उसके README या गाइड का पालन करें। |

### वास्तविक रूप, प्लेटफ़ॉर्म और संस्करण

| रूप / प्लेटफ़ॉर्म | कहाँ है | ईमानदार टिप्पणी |
|---|---|---|
| Android (Java puro, sin Gradle) | [src/](src/) | इस README के ऊपर के खंडों में चरण-दर-चरण विवरण है। |
| Compilar con build.sh | [build.sh](build.sh) | इस README के ऊपर के खंडों में चरण-दर-चरण विवरण है। |

लेखक: **Lucas Mateo Tabares Franco** · लाइसेंस MIT · रिपॉज़िटरी: [`iglm/biblioteca-lucas-mateo`](https://github.com/iglm/biblioteca-lucas-mateo)

<!-- donaciones-lucas-mateo -->
## इस परियोजना का समर्थन करें

यह परियोजना अपने लाइसेंस के तहत मुफ़्त और ओपन सोर्स है, और ऐसी ही रहेगी। यदि यह आपको उपयोगी लगे और आप Lucas Mateo Tabares Franco के काम का समर्थन करना चाहें, तो आप स्वैच्छिक दान कर सकते हैं। दान करना इसके उपयोग की शर्त नहीं है, इससे सुविधाएँ या सहायता नहीं मिलती, और लाइसेंस नहीं बदलता।

- **Binance Pay ID (Binance UID):** `73300140`

<details>
<summary>क्रिप्टोकरेंसी दान</summary>

- **USDT (BEP20 / BNB Smart Chain नेटवर्क):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (Bitcoin नेटवर्क):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (Tron / TRC20 नेटवर्क; न्यूनतम जमा >0.99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

प्रत्येक संपत्ति के लिए दिखाए गए नेटवर्क का ही उपयोग करें; किसी अन्य नेटवर्क से भेजने पर धन खो सकता है।
</details>
