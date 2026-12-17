# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Lucas Mateo Tabares Franco の Android アプリ。Play Store に依存せず、公開書籍カタログと日付付きミッションキュー のスナップショットを閲覧できます。

## 機能

- GitHub からのライブカタログ（`iglm/lucas-mateo-books-catalog`）。接続がない場合は115冊の埋め込みバックアップがあります。
- タイトル、テーマ、DOI、ミッションによるリアルタイム検索。
- 書籍ごとの詳細カードと、Zenodo / doi.org での安全な表示。
- 日付付きミッションのスナップショットを持つキュータブ（リアルタイムではありません）。
- カタログ再読み込みと lucasmateo.cloud のボタン。
- 権限は `INTERNET` のみ。`minSdk 26`、`targetSdk 35`、パッケージ `cloud.lucasmateo.companion`。

## 状態

バージョン 2.3（`versionCode 5`）。2026-12-13 に Lucas のスマートフォンで動作確認済み。そのバージョンの APK：78760 バイト、sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`。

バージョン 2.0 から 2.2 は開くと閉じていました。根本原因と完全な教訓は [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) と姉妹リポジトリ `metodo-creacion-apps` にあります。

## 構造

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## ビルド

Gradle なし。JDK 17 と Android SDK（build-tools 35、platform android-35）が必要です。署名キーは環境経由で渡し、リポジトリには決して入れません：

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## プライバシー

この公開リポジトリには実際のキューのスナップショット、署名キー、個人データは含まれていません。`assets/cola.json` は例です。個人版はビルド前にローカルで生成されます。

## 著者とライセンス

Lucas Mateo Tabares Franco。MIT ライセンス。

<!-- donaciones-lucas-mateo -->
## このプロジェクトを支援する

このプロジェクトはそのライセンスの下で無料かつオープンソースであり、今後もそうあり続けます。役に立つと感じ、Lucas Mateo Tabares Franco の仕事を支援したい場合は、任意で寄付できます。寄付は使用の要件ではなく、機能やサポートを購入するものでもなく、ライセンスを変更するものでもありません。

- **Binance Pay ID（Binance UID）:** `73300140`

<details>
<summary>暗号資産による寄付</summary>

- **USDT（BEP20 / BNB Smart Chain ネットワーク）:** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC（Bitcoin ネットワーク）:** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX（Tron / TRC20 ネットワーク；最低入金 >0.99 TRX）:** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

各資産に示されたネットワークのみを使用してください。別のネットワークで送ると資金を失う可能性があります。
</details>
