# Biblioteca Lucas Mateo (Android)

**Idiomas / Languages:** [Español](README.md) · [English](README.en.md) · [中文（简体）](README.zh-CN.md) · [Português](README.pt.md) · [Français](README.fr.md) · [Deutsch](README.de.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md)

Aplicativo Android de Lucas Mateo Tabares Franco para consultar seu catálogo público de livros e uma foto datada da sua fila de missões, sem depender da Play Store.

## O que faz

- Catálogo ao vivo do GitHub (`iglm/lucas-mateo-books-catalog`) com backup incorporado de 115 livros se não houver conexão.
- Busca em tempo real por título, tema, DOI ou missão.
- Ficha de detalhe por livro e abertura segura no Zenodo / doi.org.
- Aba Fila com foto datada de missões (não é tempo real).
- Botões Recarregar catálogo e lucasmateo.cloud.
- Apenas permissão `INTERNET`; `minSdk 26`, `targetSdk 35`, pacote `cloud.lucasmateo.companion`.

## Estado

Versão 2.3 (`versionCode 5`), confirmada funcionando no celular de Lucas em 2026-12-13. APK dessa versão: 78760 bytes, sha256 `f0020883f501041b00d4c0105c969635e487bb35a38980febce4b5dead4ce942`.

As versões 2.0 a 2.2 fechavam ao abrir. A causa raiz e a lição completa estão em [docs/errores-y-lecciones.md](docs/errores-y-lecciones.md) e no repo irmão `metodo-creacion-apps`.

## Estrutura

```text
AndroidManifest.xml
src/cloud/lucasmateo/companion/MainActivity.java  # una sola Activity, Java puro
res/mipmap-*/ic_launcher.png                      # icono en 5 densidades
assets/catalog.json                               # respaldo publico de 115 libros
assets/cola.json                                  # EJEMPLO sanitizado; reemplazar localmente
build.sh                                          # aapt2 + javac Java 8 + d8 + zipalign + apksigner
```

## Compilar

Sem Gradle. Requer JDK 17 e Android SDK (build-tools 35, platform android-35). A chave de assinatura vai pelo ambiente, nunca no repo:

```bash
export ANDROID_SDK=$HOME/Android/Sdk
export KEYSTORE=$HOME/.android/lucas-companion.jks
export KS_PASS='tu-clave' KEY_PASS='tu-clave'
./build.sh
```

## Privacidade

Este repo público não contém a foto real da fila, chaves de assinatura nem dados pessoais. `assets/cola.json` é um exemplo; a versão pessoal é gerada localmente antes de compilar.

## Autor e licença

Lucas Mateo Tabares Franco. Licença MIT.


---

<!-- m374-mapa-visual -->
## 🗺️ Mapa visual do repositório

[![Last commit](https://img.shields.io/github/last-commit/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo/commits) [![Repo size](https://img.shields.io/github/repo-size/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![Top language](https://img.shields.io/github/languages/top/iglm/biblioteca-lucas-mateo?style=flat-square)](https://github.com/iglm/biblioteca-lucas-mateo) [![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](LICENSE)

Este mapa resume só o que o repositório contém de verdade hoje: 44 arquivos na árvore, linguagem principal Java e licença MIT. Os selos acima são dinâmicos do GitHub (último commit, tamanho e linguagem), não números escritos à mão; se o repo mudar, o selo muda sozinho.

### Arquitetura e fluxo, num relance

```mermaid
flowchart LR
  U["Usuário"]
  CA["Catálogo de livros"]
  S["Busca e ficha de detalhe"]
  Q["Fila de missões (foto datada)"]
  A["Resposta com evidência"]
  U --> S
  S --> CA
  CA --> A
  U --> Q
```

| O que você quer | Onde está | Como usar / entrar |
|---|---|---|
| `AndroidManifest.xml` | [`AndroidManifest.xml`](AndroidManifest.xml) | Abra a pasta ou arquivo ligado e siga o seu README ou guia. |
| Recursos e ícones (assets/) | [`assets/`](assets/) | Abra a pasta ou arquivo ligado e siga o seu README ou guia. |
| `build.sh` | [`build.sh`](build.sh) | Abra a pasta ou arquivo ligado e siga o seu README ou guia. |
| Documentação (docs/) | [`docs/`](docs/) | Abra a pasta ou arquivo ligado e siga o seu README ou guia. |
| Catálogo de livros | [`res/`](res/) | Abra a pasta ou arquivo ligado e siga o seu README ou guia. |
| Código-fonte | [`src/`](src/) | Abra a pasta ou arquivo ligado e siga o seu README ou guia. |

### Formas, plataformas e versões reais

| Forma / plataforma | Onde está | Nota honesta |
|---|---|---|
| Android (Java puro, sin Gradle) | [src/](src/) | Detalhe passo a passo nas seções acima deste README. |
| Compilar con build.sh | [build.sh](build.sh) | Detalhe passo a passo nas seções acima deste README. |

Autor: **Lucas Mateo Tabares Franco** · Licença MIT · Repositório: [`iglm/biblioteca-lucas-mateo`](https://github.com/iglm/biblioteca-lucas-mateo)

<!-- donaciones-lucas-mateo -->
## Apoie este projeto

Este projeto é gratuito e de código aberto sob a sua licença, e continuará sendo. Se ele for útil para você e quiser apoiar o trabalho de Lucas Mateo Tabares Franco, pode fazer uma doação voluntária. Doar não é requisito para usá-lo, não compra recursos nem suporte, e não muda a licença.

- **Binance Pay ID (UID da Binance):** `73300140`

<details>
<summary>Doação com criptomoedas</summary>

- **USDT (rede BEP20 / BNB Smart Chain):** `0x21a82b85832c9bd69f09481ade36322aff25d125`
- **BTC (rede Bitcoin):** `16QGQmpUQBnkSLtwcQQk8oYvLP9Er6EJQT`
- **TRX (rede Tron / TRC20; depósito mínimo >0,99 TRX):** `TT3zts896npdPcZgv8wTtJRQV7TJzSxaxv`

Use apenas a rede indicada para cada ativo; enviar por outra rede pode causar a perda dos fundos.
</details>
