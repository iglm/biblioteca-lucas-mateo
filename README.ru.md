# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Android-приложение Lucas Mateo Tabares Franco для просмотра его публичного каталога книг и датированного снимка его очереди миссий, без зависимости от Play Store.

## Что оно делает

- Живой каталог с GitHub (`iglm/lucas-mateo-books-catalog`) со встроенной резервной копией из 115 книг, если нет соединения.
- Поиск в реальном времени по названию, теме, DOI или миссии.
- Карточка деталей по каждой книге и безопасное открытие в Zenodo / doi.org.
- Вкладка Очередь с датированным снимком миссий (не в реальном времени).
- Кнопки Перезагрузить каталог и lucasmateo.cloud.
- Только разрешение `INTERNET`; `minSdk 26`, `targetSdk 35`, пакет `cloud.lucasmateo.companion`.

## Состояние

Версия 2.3 (`versionCode 5`), подтверждена работающей на телефоне Lucas 2026-12-13. APK этой версии: 78760 байт, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

Версии 2.0–2.2 закрывались при открытии. Корневая причина и полный урок — в [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) и в братском репозитории `metodo-creacion-apps`.

## Структура

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## Сборка

Без Gradle. Требуются JDK 17 и Android SDK (build-tools 35, platform android-35). Ключ подписи передаётся через окружение, никогда не в репозитории:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## Конфиденциальность

Этот публичный репозиторий не содержит реального снимка очереди, ключей подписи или личных данных. `assets/cola.json` — пример; личная версия генерируется локально перед сборкой.

## Автор и лицензия

Lucas Mateo Tabares Franco. Лицензия MIT.


---

<!-- m374-mapa-visual -->
## 🗺️ Визуальная карта репозитория

[![Last commit](https://img.shields.io/github/last-commit/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo/commits) [![Repo size](https://img.shields.io/github/repo-size/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![Top language](https://img.shields.io/github/languages/top/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

Эта карта суммирует только то, что репозиторий действительно содержит сегодня: 44 файлов в дереве, основной язык Java и лицензию MIT. Значки выше — динамические значки GitHub (последний коммит, размер и язык), а не цифры, написанные вручную; если репозиторий изменится, значок изменится сам.

### Архитектура и поток одним взглядом

```mermaid
flowchart LR
  U["Пользователь"]
  CA["Каталог книг"]
  S["Поиск и карточка"]
  Q["Очередь миссий (датированный снимок)"]
  A["Ответ с доказательствами"]
  U --> S
  S --> CA
  CA --> A
  U --> Q
```

| Что вы ищете | Где это | Как пользоваться / войти |
|---|---|---|
| `AndroidManifest.xml` | [`AndroidManifest.xml`](AndroidManifest.xml) | Откройте связанную папку или файл и следуйте его README или руководству. |
| Ресурсы и иконки (assets/) | [`assets/`](assets/) | Откройте связанную папку или файл и следуйте его README или руководству. |
| `build.sh` | [`build.sh`](build.sh) | Откройте связанную папку или файл и следуйте его README или руководству. |
| Документация (docs/) | [`docs/`](docs/) | Откройте связанную папку или файл и следуйте его README или руководству. |
| Каталог книг | [`res/`](res/) | Откройте связанную папку или файл и следуйте его README или руководству. |
| Исходный код | [`src/`](src/) | Откройте связанную папку или файл и следуйте его README или руководству. |

### Реальные формы, платформы и версии

| Форма / платформа | Где это | Честная заметка |
|---|---|---|
| Android (Java puro, sin Gradle) | [src/](src/) | Пошаговые подробности — в разделах выше этого README. |
| Compilar con build.sh | [build.sh](build.sh) | Пошаговые подробности — в разделах выше этого README. |

Автор: **Lucas Mateo Tabares Franco** · Лицензия MIT · Репозиторий: [`iglm/biblioteca-lucas-mateo`](https://github.com/iglm/biblioteca-lucas-mateo)

<!-- donaciones-lucas-mateo -->
## Поддержать этот проект

Этот проект бесплатен и имеет открытый исходный код по своей лицензии и останется таким. Если он полезен вам и вы хотите поддержать работу Lucas Mateo Tabares Franco, вы можете сделать добровольное пожертвование. Пожертвование не требуется для использования, не покупает функции или поддержку и не меняет лицензию.

- **Binance Pay ID (UID Binance):** `73300140`

<details>
<summary>Пожертвование криптовалютой</summary>

- **USDT (сеть BEP20 / BNB Smart Chain):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (сеть Bitcoin):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (сеть Tron / TRC20; минимальный депозит >0,99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

Используйте только сеть, указанную для каждого актива; отправка по другой сети может привести к потере средств.
</details>
