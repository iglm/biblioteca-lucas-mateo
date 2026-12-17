# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Play Store에 의존하지 않고 공개 도서 카탈로그와 날짜가 표시된 미션 대기열 스냅샷을 조회하기 위한 Lucas Mateo Tabares Franco의 Android 앱입니다.

## 기능

- GitHub의 실시간 카탈로그(`iglm/lucas-mateo-books-catalog`), 연결이 없을 때를 위한 115권의 내장 백업 포함.
- 제목, 주제, DOI 또는 미션으로 실시간 검색.
- 도서별 상세 카드와 Zenodo / doi.org에서 안전하게 열기.
- 날짜가 표시된 미션 스냅샷이 있는 대기열 탭(실시간 아님).
- 카탈로그 다시 불러오기 및 lucasmateo.cloud 버튼.
- `INTERNET` 권한만; `minSdk 26`, `targetSdk 35`, 패키지 `cloud.lucasmateo.companion`.

## 상태

버전 2.3(`versionCode 5`), 2026-12-13 Lucas의 휴대전화에서 작동 확인. 해당 버전 APK: 78760 바이트, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

버전 2.0~2.2는 열면 닫혔습니다. 근본 원인과 전체 교훈은 [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md)와 자매 저장소 `metodo-creacion-apps`에 있습니다.

## 구조

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## 빌드

Gradle 없이. JDK 17과 Android SDK(build-tools 35, platform android-35)가 필요합니다. 서명 키는 환경으로 전달하며 저장소에 절대 넣지 않습니다:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## 개인정보

이 공개 저장소에는 실제 대기열 스냅샷, 서명 키, 개인 데이터가 없습니다. `assets/cola.json`은 예시이며, 개인 버전은 빌드 전에 로컬에서 생성됩니다.

## 작성자와 라이선스

Lucas Mateo Tabares Franco. MIT 라이선스.

<!-- donaciones-lucas-mateo -->
## 이 프로젝트 후원하기

이 프로젝트는 라이선스에 따라 무료 오픈 소스이며 앞으로도 그럴 것입니다. 유용하다고 느끼고 Lucas Mateo Tabares Franco의 작업을 후원하고 싶다면 자발적으로 기부할 수 있습니다. 기부는 사용 요건이 아니며, 기능이나 지원을 구매하지 않고, 라이선스를 변경하지 않습니다.

- **Binance Pay ID (Binance UID):** `73300140`

<details>
<summary>암호화폐 기부</summary>

- **USDT (BEP20 / BNB Smart Chain 네트워크):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (Bitcoin 네트워크):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (Tron / TRC20 네트워크; 최소 입금 >0.99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

각 자산에 표시된 네트워크만 사용하세요. 다른 네트워크로 보내면 자금을 잃을 수 있습니다.
</details>
