<p align="center"><img src="assets/icon.png" width="128" height="128" alt="Twilight Sapling Lock icon"></p>

<h1 align="center">Twilight Sapling Lock</h1>

<p align="center">NeoForge 1.21.1 mod that lets Twilight Forest saplings grow only inside the Twilight Forest dimension.</p>

<p align="center">
  <a href="https://github.com/milkycloud-dev/twilight-sapling-lock/actions/workflows/build.yml"><img src="https://github.com/milkycloud-dev/twilight-sapling-lock/actions/workflows/build.yml/badge.svg" alt="Build"></a>
  <a href="https://github.com/milkycloud-dev/twilight-sapling-lock/releases/latest"><img src="https://img.shields.io/github/v/release/milkycloud-dev/twilight-sapling-lock" alt="Release"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-proprietary-lightgrey" alt="License: proprietary"></a>
</p>

<p align="center"><a href="#english">English</a> | <a href="#русский">Русский</a></p>

<a id="english"></a>

## English

### Overview

[The Twilight Forest](https://modrinth.com/mod/the-twilight-forest) saplings can be carried to any dimension. Several of them grow into trees that were designed for the Twilight Forest only: magic trees that keep changing blocks around them, and very large canopy and mangrove trees. Planted in a shared overworld or next to spawn, they change terrain nobody asked to change and put extra load on the server.

The mod keeps the saplings useful where they belong and inert everywhere else:

- bone meal on a Twilight Forest sapling outside the Twilight Forest does nothing;
- natural growth of such a sapling outside the Twilight Forest is cancelled;
- the sapling itself can still be placed, picked up and traded.

A sapling is any `twilightforest:` block whose id contains `sapling`, or any `SaplingBlock` from that mod. The dimension check is `twilightforest:twilight_forest`.

### Requirements

- Minecraft 1.21.1
- NeoForge 21.1 or newer, or a NeoForge-based hybrid core
- The Twilight Forest for 1.21.1
- Java 21

### Installation

Download `twilight-sapling-lock-<version>.jar` from [Releases](https://github.com/milkycloud-dev/twilight-sapling-lock/releases) and put it into `mods/` on the server. The mod is declared for both sides, so a client in single player can use it too. On start the log shows `TFSaplingDimLock loaded`.

There is no configuration.

### Releases

Every tag `v*` is built by GitHub Actions from this source and published in [Releases](../../releases). The build log of each release is public, so every jar can be traced to its commit.

### Source history

The original source of 1.0.0 was lost. The code here is reconstructed from the release jar and compared with it method by method, including string constants. The logic is unchanged; the jar now has a mod icon.

### Known limitations

- The lock is all or nothing: every Twilight Forest sapling is blocked outside the dimension, including plain ones such as the rainbow oak. There is no allow list.
- Trees placed by other means (structure blocks, WorldEdit, other mods' growth code that bypasses the NeoForge events) are not affected.
- Blocked growth is logged at `INFO` for natural growth and at `DEBUG` for bone meal. A busy farm can produce many lines.

### License

Proprietary, all rights reserved. Official release binaries may be run unmodified on servers you operate. Copying, modifying or redistributing the code or the binaries requires written permission. Full terms: [LICENSE](LICENSE).

<a id="русский"></a>

## Русский

### Обзор

Саженцы из [The Twilight Forest](https://modrinth.com/mod/the-twilight-forest) можно унести в любое измерение. Некоторые из них вырастают в деревья, рассчитанные только на Сумеречный лес: магические деревья, которые постоянно меняют блоки вокруг себя, и очень большие деревья вроде канопи и мангровых. Посаженные в общем верхнем мире или у спавна, они меняют рельеф, который никто не просил менять, и добавляют серверу нагрузки.

Мод оставляет саженцы полезными там, где им место, и бесполезными во всех остальных местах:

- костная мука на саженце из Twilight Forest вне Сумеречного леса ничего не делает;
- естественный рост такого саженца вне Сумеречного леса отменяется;
- сам саженец по-прежнему можно ставить, забирать и продавать.

Саженцем считается любой блок `twilightforest:` со словом `sapling` в id или любой `SaplingBlock` из этого мода. Измерение проверяется как `twilightforest:twilight_forest`.

### Требования

- Minecraft 1.21.1
- NeoForge 21.1 и новее или гибридное ядро на NeoForge
- The Twilight Forest для 1.21.1
- Java 21

### Установка

Скачать `twilight-sapling-lock-<версия>.jar` из [Releases](https://github.com/milkycloud-dev/twilight-sapling-lock/releases) и положить в `mods/` на сервере. Мод объявлен для обеих сторон, так что в одиночной игре он тоже работает. При запуске в логе появится `TFSaplingDimLock loaded`.

Настроек нет.

### Релизы

Каждый тег `v*` собирается из этих исходников в GitHub Actions и публикуется в [Releases](../../releases). Лог сборки каждого релиза открыт, так что любой jar можно сверить с его коммитом.

### История исходников

Исходники версии 1.0.0 были утеряны. Код здесь восстановлен по jar релиза и сверен с ним по каждому методу, включая строковые константы. Логика не изменилась; у jar появилась иконка мода.

### Известные ограничения

- Запрет полный: вне измерения блокируются все саженцы Twilight Forest, включая простые вроде радужного дуба. Белого списка нет.
- Деревья, поставленные другими способами (структурными блоками, WorldEdit, кодом других модов в обход событий NeoForge), не затрагиваются.
- Заблокированный естественный рост пишется в лог на уровне `INFO`, костная мука на уровне `DEBUG`. Активная ферма может дать много строк.

### Лицензия

Проприетарная, все права защищены. Официальные сборки из релизов можно запускать без изменений на своих серверах. Копировать, изменять и распространять код или сборки можно только с письменного разрешения. Полный текст: [LICENSE](LICENSE).
