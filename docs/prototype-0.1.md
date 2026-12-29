# Drastic Requiem — prototype 0.1

## What this milestone is

The first installable prototype is built from the open-source melonDS Android project. The build applies a distinct Android application ID and launcher name so it can be installed alongside the upstream app.

This is an **identity/build prototype**, not yet a separate implementation of the emulator UI or multiplayer. Most screens and emulator behavior still come from the upstream project.

## Upstream and licensing

- Android foundation: https://github.com/rafaelvcaetano/melonDS-android
- Emulator core: https://github.com/melonDS-emu/melonDS
- The upstream Android project is GPL-3.0. Keep its license and required notices with redistributed builds, and publish corresponding source for distributed modified versions as required by that license.
- Drastic Requiem is an independent community project and is not affiliated with or endorsed by the DraStic developers.

## Prototype build

GitHub Actions checks out the Android foundation with its submodules, changes only the launcher label and application ID, then builds the GitHub debug variant.

Artifact: `drastic-requiem-android-prototype`

## Next engineering milestones

1. Bring the upstream Android source into this repository in a traceable way, retaining license notices and attribution.
2. Replace the launcher/library experience with an original Requiem interface.
3. Map the native core's existing networking hooks and ENet integration.
4. Design and test a local multiplayer session flow on two devices.

No multiplayer capability is claimed in this prototype.
