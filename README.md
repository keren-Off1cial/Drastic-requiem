# Drastic Requiem

**Drastic Requiem** is an experimental Android Nintendo DS emulator project exploring local multiplayer support, with an interface inspired by classic dual-screen handheld emulators.

> This is an independent project. It is not affiliated with, endorsed by, or a modified build of DraStic. DraStic is proprietary; its source code and assets are not included or assumed to be available.

## Project direction

The initial technical direction is to evaluate the open-source [melonDS](https://github.com/melonDS-emu/melonDS) core and its local wireless emulation capabilities, then build an Android application around a legally compatible implementation.

The Android melonDS port and the desktop/core project do not necessarily expose the same networking features. Local multiplayer is therefore a development goal, **not a currently working feature**.

## Goals

- Android application with a dual-screen Nintendo DS layout.
- Touch controls and configurable screen arrangement.
- Research and implement Nintendo DS local wireless communication.
- Explore device-to-device connectivity on a local network.
- Automated Android builds with GitHub Actions once the Android project scaffold is in place.

## Development milestones

1. **Repository bootstrap** — documentation, licensing plan, and CI foundation.
2. **Core evaluation** — inspect melonDS core, Android port, build requirements, and license obligations.
3. **Android shell** — create an independent app and verify a reproducible debug APK build.
4. **Emulation integration** — integrate a compatible core and basic game execution.
5. **Local multiplayer research** — identify the required DS wireless modes and implement/test synchronization and transport.
6. **Device testing** — test on real Android devices and document compatibility.

## Legal and licensing notes

DraStic is proprietary. This repository does not contain DraStic source code, binaries, assets, or reverse-engineered proprietary implementation. Do not upload proprietary files or code without permission.

melonDS is distributed under GPL-3.0. Any code derived from or linked in a way that creates a derivative work must comply with the applicable license. The final application will document third-party components and their licenses before distribution.

## Status

**Prototype planning stage.** No playable emulator or multiplayer implementation is available yet.

## Contributing

Please open an issue before making large changes. Keep third-party code attribution and license notices intact.
