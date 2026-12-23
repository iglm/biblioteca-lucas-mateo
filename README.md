# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Aplicación Android de Lucas Mateo Tabares Franco para consultar su catálogo público de libros y una foto fechada de su cola de misiones, sin depender de Play Store.

## Qué hace

- Catálogo en vivo desde GitHub (`iglm/lucas-mateo-books-catalog`) con respaldo embebido de 115 libros si no hay conexión.
- Buscador en tiempo real por título, tema, DOI o misión.
- Ficha de detalle por libro y apertura segura en Zenodo / doi.org.
- Pestaña Cola con foto fechada de misiones (no es tiempo real).
- Botones Recargar catálogo y lucasmateo.cloud.
- Solo permiso `INTERNET`; `minSdk 26`, `targetSdk 35`, paquete `cloud.lucasmateo.companion`.

## Estado

Versión 2.3 (`versionCode 5`), confirmada funcionando en el celular de Lucas el 2026-12-13. APK de esa versión: 78760 bytes, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

Las versiones 2.0 a 2.2 se cerraban al abrir. La causa raíz y la lección completa están en [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) y en el repo hermano `metodo-creacion-apps`.

## Estructura

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## Compilar

Sin Gradle. Requiere JDK 17 y Android SDK (build-tools 35, platform android-35). La clave de firma va por entorno, nunca en el repo:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## Privacidad

Este repo público no contiene la foto real de la cola, claves de firma ni datos personales. `assets/cola.json` es un ejemplo; la versión personal se genera localmente antes de compilar.

## Autor y licencia

Lucas Mateo Tabares Franco. Licencia MIT.


---

<!-- m374-mapa-visual -->
## 🗺️ Mapa visual del repositorio

[![Last commit](https://img.shields.io/github/last-commit/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo/commits) [![Repo size](https://img.shields.io/github/repo-size/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![Top language](https://img.shields.io/github/languages/top/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

Este mapa resume solo lo que el repositorio contiene de verdad hoy: 44 archivos en el árbol, lenguaje principal Java y licencia MIT. Los distintivos de arriba son dinámicos de GitHub (último commit, tamaño y lenguaje), no cifras escritas a mano; si algo cambia en el repo, el distintivo cambia solo.

### Arquitectura y flujo, de un vistazo

```mermaid
flowchart LR
  U["Usuario"]
  CA["Catálogo de libros"]
  S["Buscador y ficha de detalle"]
  Q["Cola de misiones (foto fechada)"]
  A["Respuesta con evidencia"]
  U --> S
  S --> CA
  CA --> A
  U --> Q
```

| Qué quieres | Dónde está | Cómo se usa / cómo entrar |
|---|---|---|
| `AndroidManifest.xml` | [`AndroidManifest.xml`](AndroidManifest.xml) | Abrir la carpeta o archivo enlazado y seguir su propio README o guía. |
| Recursos e iconos (assets/) | [`assets/`](assets/) | Abrir la carpeta o archivo enlazado y seguir su propio README o guía. |
| `build.sh` | [`build.sh`](build.sh) | Abrir la carpeta o archivo enlazado y seguir su propio README o guía. |
| Documentación (docs/) | [`docs/`](docs/) | Abrir la carpeta o archivo enlazado y seguir su propio README o guía. |
| Catálogo de libros | [`res/`](res/) | Abrir la carpeta o archivo enlazado y seguir su propio README o guía. |
| Código fuente | [`src/`](src/) | Abrir la carpeta o archivo enlazado y seguir su propio README o guía. |

### Formas, plataformas y versiones reales

| Forma / plataforma | Dónde está | Nota honesta |
|---|---|---|
| Android (Java puro, sin Gradle) | [src/](src/) | Detalle paso a paso en las secciones de arriba de este README. |
| Compilar con build.sh | [build.sh](build.sh) | Detalle paso a paso en las secciones de arriba de este README. |

Autor: **Lucas Mateo Tabares Franco** · Licencia MIT · Repositorio: [`iglm/biblioteca-lucas-mateo`](https://github.com/iglm/biblioteca-lucas-mateo)

<!-- donaciones-lucas-mateo -->
## Apoya este proyecto

Este proyecto es gratuito y de código abierto bajo su licencia, y seguirá siéndolo. Si te resulta útil y quieres apoyar el trabajo de Lucas Mateo Tabares Franco, puedes hacer una donación voluntaria. Donar no es requisito para usarlo, no compra funciones ni soporte, y no cambia la licencia.

- **Binance Pay ID (UID de Binance):** `73300140`

<details>
<summary>Donación con criptomonedas</summary>

- **USDT (red BEP20 / BNB Smart Chain):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (red Bitcoin):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (red Tron / TRC20; depósito mínimo >0,99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

Usa únicamente la red indicada para cada activo; enviar por otra red puede causar la pérdida de los fondos.
</details>
