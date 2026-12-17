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
