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

- Waypoint icons render **above** the locator bar background and the hotbar instead of behind them, and **behind the experience level number**, like the vanilla locator bar. This works **in big modpacks too**: the depth is worked out from NeoForge's HUD layers, not a fixed amount, so mods adding HUD layers can't hide the icons again.
- The locator bar is **hidden with F1** together with the rest of the HUD.

### 🙂 Player faces that scale with distance
Inspired by [headlocatorbar](https://github.com/MCRcortex/headlocatorbar). Each player's **skin face** replaces their colored marker **at every distance**:

- **Near:** the face is full icon size (9 px).
- **Far:** it smoothly shrinks to 5 px.
- The hat layer is drawn, and Dinnerbone/Grumm faces are upside down, as in VanillaBackport.
- Non-player waypoints keep their normal icons.

VanillaBackport's own option only shows a small bordered head when the player is close; this replaces it.

#### Enabling it
Faces use VanillaBackport's existing option, which is **off by default**. In `config/vanillabackport-client.toml`:

```toml
["Chase the Skies"]
	locator_display_player_heads = true
```

Edit the file with the game closed, or the change may be overwritten. Set it to `false` to get the original markers back.

## 📦 Installation

1. Install [NeoForge](https://neoforged.net) for Minecraft **1.21.1**.
2. Install **[VanillaBackport](https://modrinth.com/mod/vanillabackport)** and its dependency **[Platform](https://modrinth.com/mod/platform)** from their official pages.
3. Drop `locatorfaces-neoforge-1.21.1-<version>.jar` into your `mods` folder.

Client-side only: you do not need it on the server.

> [!NOTE]
> Tested with **VanillaBackport 1.2.2** and **Platform 1.4.2**. If a future VanillaBackport version changes its internals, the faces feature turns itself off and you get the normal markers instead of a crash.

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
| **[headlocatorbar](https://github.com/MCRcortex/headlocatorbar)** by [MCRcortex](https://github.com/MCRcortex) | The idea of distance-scaled player faces (Fabric, vanilla Locator Bar). Reimplemented from scratch for VanillaBackport; no code copied. |

## 📄 License

The code in this repository is under the [MIT License](LICENSE).
Locator Faces **does not include or redistribute** VanillaBackport. You need the official VanillaBackport jar, which is covered by [its own license](https://github.com/ItsBlackGear/VanillaBackport/blob/1.21.1/LICENSE.txt).
Not affiliated with VanillaBackport, Mojang Studios or Microsoft.

---

<details>
<summary>🇪🇸 Español</summary>

**Locator Faces** es un addon de cliente para el Locator Bar de [VanillaBackport](https://github.com/ItsBlackGear/VanillaBackport) en NeoForge 1.21.1.

- **Fix de renderizado:** aplica ya el [PR #541](https://github.com/ItsBlackGear/VanillaBackport/pull/541) de Aracon3. Los iconos se dibujan encima del fondo del locator bar y la hotbar, pero detrás del número de nivel de experiencia, como en vanilla. Funciona también en modpacks grandes (la profundidad se calcula a partir de las capas del HUD de NeoForge, no es una cantidad fija), y el locator bar se oculta con F1.
- **Caras de jugador:** inspirado en [headlocatorbar](https://github.com/MCRcortex/headlocatorbar) de MCRcortex. La cara de cada jugador reemplaza su marcador a cualquier distancia: mide 9 px cerca y se encoge hasta 5 px lejos. Se activa con `locator_display_player_heads = true` en `config/vanillabackport-client.toml` (viene en `false`).

**Instalación:** NeoForge 1.21.1 + [VanillaBackport](https://modrinth.com/mod/vanillabackport) + [Platform](https://modrinth.com/mod/platform) desde sus páginas oficiales. Luego copia el jar de [Releases](https://github.com/SantiYami/LocatorFaces/releases/latest) en tu carpeta `mods`. Solo hace falta en el cliente.


</details>
