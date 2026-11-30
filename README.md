<div align="center">

<img src="src/main/resources/icon.png" width="128" alt="Locator Faces icon">

# Locator Faces

**A small client-side addon for [VanillaBackport](https://github.com/ItsBlackGear/VanillaBackport)'s Locator Bar.**

[![Minecraft 1.21.1](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=for-the-badge)](https://www.minecraft.net)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1-E0732C?style=for-the-badge)](https://neoforged.net)
[![Requires VanillaBackport](https://img.shields.io/badge/Requires-VanillaBackport-5B6EE1?style=for-the-badge)](https://modrinth.com/mod/vanillabackport)
<br>
[![Release](https://img.shields.io/github/v/release/SantiYami/LocatorFaces?style=flat-square)](https://github.com/SantiYami/LocatorFaces/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/SantiYami/LocatorFaces/total?style=flat-square)](https://github.com/SantiYami/LocatorFaces/releases)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](LICENSE)

**[⬇ Download the latest release](https://github.com/SantiYami/LocatorFaces/releases/latest)**

</div>

---

## ✨ Features

### 🩹 Locator Bar render fix
Applies the fix from [VanillaBackport PR #541](https://github.com/ItsBlackGear/VanillaBackport/pull/541) (issue [#531](https://github.com/ItsBlackGear/VanillaBackport/issues/531)) **now**, without waiting for an official build:

- Waypoint icons render **above** the experience bar, the locator bar background and the hotbar instead of behind them.
- The locator bar is **hidden with F1** together with the rest of the HUD.

## 📦 Installation

1. Install [NeoForge](https://neoforged.net) for Minecraft **1.21.1**.
2. Install **[VanillaBackport](https://modrinth.com/mod/vanillabackport)** and its dependency **[Platform](https://modrinth.com/mod/platform)** from their official pages.
3. Drop `locatorfaces-neoforge-1.21.1-<version>.jar` into your `mods` folder.

Client-side only: you do not need it on the server.

> [!NOTE]
> Tested with **VanillaBackport 1.2.2** and **Platform 1.4.2**. Once VanillaBackport ships the official fix, you can remove this mod.

## 🛠 Building

```sh
./gradlew build      # jar in build/libs/
./gradlew runClient  # dev client with VanillaBackport + Platform from Modrinth
```

## 🙏 Credits

This is not original work: it builds on other people's projects.

| | |
|---|---|
| **[VanillaBackport](https://github.com/ItsBlackGear/VanillaBackport)** by [ItsBlackGear](https://github.com/ItsBlackGear) | The mod this addon extends. All the Locator Bar backport is theirs. |
| **[PR #541](https://github.com/ItsBlackGear/VanillaBackport/pull/541)** by [Aracon3](https://github.com/Aracon3) | The render fix, applied here as a mixin. |

## 📄 License

The code in this repository is under the [MIT License](LICENSE).
Locator Faces **does not include or redistribute** VanillaBackport. You need the official VanillaBackport jar, which is covered by [its own license](https://github.com/ItsBlackGear/VanillaBackport/blob/1.21.1/LICENSE.txt).
Not affiliated with VanillaBackport, Mojang Studios or Microsoft.

---

<details>
<summary>🇪🇸 Español</summary>

**Locator Faces** es un addon de cliente para el Locator Bar de [VanillaBackport](https://github.com/ItsBlackGear/VanillaBackport) en NeoForge 1.21.1.

- **Fix de renderizado:** aplica ya el [PR #541](https://github.com/ItsBlackGear/VanillaBackport/pull/541) de Aracon3. Los iconos se dibujan encima de la barra de XP y la hotbar, y el locator bar se oculta con F1.

**Instalación:** NeoForge 1.21.1 + [VanillaBackport](https://modrinth.com/mod/vanillabackport) + [Platform](https://modrinth.com/mod/platform) desde sus páginas oficiales. Luego copia el jar de [Releases](https://github.com/SantiYami/LocatorFaces/releases/latest) en tu carpeta `mods`. Solo hace falta en el cliente.

Cuando VanillaBackport publique el fix oficial, puedes quitar este mod.

</details>
