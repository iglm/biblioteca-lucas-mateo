# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Lucas Mateo Tabares Franco 的 Android 应用，用于查看他的公开图书目录和带日期的任务队列快照，无需依赖 Play Store。

## 功能

- 来自 GitHub 的实时目录（`iglm/lucas-mateo-books-catalog`），无连接时有内嵌的 115 本书备份。
- 按标题、主题、DOI 或任务实时搜索。
- 每本书的详情卡，并在 Zenodo / doi.org 中安全打开。
- 队列选项卡，带日期的任务快照（非实时）。
- 重新加载目录和 lucasmateo.cloud 按钮。
- 仅 `INTERNET` 权限；`minSdk 26`、`targetSdk 35`，包名 `cloud.lucasmateo.companion`。

## 状态

版本 2.3（`versionCode 5`），2026-12-13 已确认在 Lucas 的手机上运行。该版本 APK：78760 字节，sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`。

2.0 到 2.2 版本打开即关闭。根本原因和完整教训在 [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) 和兄弟仓库 `metodo-creacion-apps` 中。

## 结构

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## 构建

不用 Gradle。需要 JDK 17 和 Android SDK（build-tools 35，platform android-35）。签名密钥通过环境传递，绝不放在仓库中：

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## 隐私

这个公开仓库不包含真实的队列快照、签名密钥或个人数据。`assets/cola.json` 是一个示例；个人版本在构建前本地生成。

## 作者和许可证

Lucas Mateo Tabares Franco。MIT 许可证。


---

<!-- m374-mapa-visual -->
## 🗺️ 仓库可视化地图

[![Last commit](https://img.shields.io/github/last-commit/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo/commits) [![Repo size](https://img.shields.io/github/repo-size/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![Top language](https://img.shields.io/github/languages/top/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

这张地图只总结仓库今天真实包含的内容：树中 44 个文件、主要语言 Java、许可证 MIT。上方徽章是 GitHub 动态徽章（最后提交、大小和语言），不是手写数字；仓库变化时徽章会自动变化。

### 架构与流程一览

```mermaid
flowchart LR
  U["用户"]
  CA["图书目录"]
  S["搜索与详情页"]
  Q["任务队列（带日期快照）"]
  A["带证据的回答"]
  U --> S
  S --> CA
  CA --> A
  U --> Q
```

| 你想找什么 | 在哪里 | 如何使用／进入 |
|---|---|---|
| `AndroidManifest.xml` | [`AndroidManifest.xml`](AndroidManifest.xml) | 打开链接的文件夹或文件，并按其 README 或指南操作。 |
| 资源与图标（assets/） | [`assets/`](assets/) | 打开链接的文件夹或文件，并按其 README 或指南操作。 |
| `build.sh` | [`build.sh`](build.sh) | 打开链接的文件夹或文件，并按其 README 或指南操作。 |
| 文档（docs/） | [`docs/`](docs/) | 打开链接的文件夹或文件，并按其 README 或指南操作。 |
| 图书目录 | [`res/`](res/) | 打开链接的文件夹或文件，并按其 README 或指南操作。 |
| 源代码 | [`src/`](src/) | 打开链接的文件夹或文件，并按其 README 或指南操作。 |

### 真实的形态、平台与版本

| 形态／平台 | 在哪里 | 诚实说明 |
|---|---|---|
| Android (Java puro, sin Gradle) | [src/](src/) | 本 README 上方章节有逐步详情。 |
| Compilar con build.sh | [build.sh](build.sh) | 本 README 上方章节有逐步详情。 |

作者：**Lucas Mateo Tabares Franco** · 许可证 MIT · 仓库：[`iglm/biblioteca-lucas-mateo`](https://github.com/iglm/biblioteca-lucas-mateo)

<!-- donaciones-lucas-mateo -->
## 支持这个项目

本项目在其许可证下免费且开源，并将一直如此。如果你觉得它有用，并想支持 Lucas Mateo Tabares Franco 的工作，可以自愿捐赠。捐赠不是使用它的必要条件，不会购买功能或支持，也不会改变许可证。

- **Binance Pay ID（Binance UID）:** `73300140`

<details>
<summary>加密货币捐赠</summary>

- **USDT（BEP20 / BNB Smart Chain 网络）:** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC（Bitcoin 网络）:** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX（Tron / TRC20 网络；最低存款 >0.99 TRX）:** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

请仅使用每个资产所示的网络；通过其他网络发送可能导致资金损失。
</details>
