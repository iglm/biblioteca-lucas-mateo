# Biblioteca Lucas Mateo (Android)

Aplicacion Android de Lucas Mateo Tabares Franco para consultar su catalogo publico de libros y una foto fechada de su cola de misiones, sin depender de Play Store.

## Que hace

- Catalogo en vivo desde GitHub (`iglm/lucas-mateo-books-catalog`) con respaldo embebido de 115 libros si no hay conexion.
- Buscador en tiempo real por titulo, tema, DOI o mision.
- Ficha de detalle por libro y apertura segura en Zenodo / doi.org.
- Pestana Cola con foto fechada de misiones (no es tiempo real).
- Botones Recargar catalogo y lucasmateo.cloud.
- Solo permiso `INTERNET`; `minSdk 26`, `targetSdk 35`, paquete `cloud.lucasmateo.companion`.

## Estado

Version 2.3 (`versionCode 5`), confirmada funcionando en el celular de Lucas el 2026-12-13. APK de esa version: 78760 bytes, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

Las versiones 2.0 a 2.2 se cerraban al abrir. La causa raiz y la leccion completa estan en [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) y en el repo hermano `metodo-creacion-apps`.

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

Este repo publico no contiene la foto real de la cola, claves de firma ni datos personales. `assets/cola.json` es un ejemplo; la version personal se genera localmente antes de compilar.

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
