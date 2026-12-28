# Upstream assessment

## Confirmed starting points

- Core emulator: https://github.com/melonDS-emu/melonDS
- Android application: https://github.com/rafaelvcaetano/melonDS-android
- Both upstream repositories publish their code under GPL-3.0.
- The Android port README currently lists **Local Multiplayer** under missing features.
- The Android project uses Git submodules, including its native emulator library and ENet. A recursive checkout is required for a complete build.

## What the first CI workflow does

The workflow in `.github/workflows/android-baseline.yml` builds the unmodified upstream Android project and uploads its debug APK as a short-lived GitHub Actions artifact.

This is deliberately a **baseline build**, not a Drastic Requiem APK. It lets us check the build toolchain and test the upstream emulator on a device before we begin changing its UI and networking code.

## Requiem implementation plan

1. Establish a repeatable Android build in GitHub Actions.
2. Map the upstream native/JNI bridge and the existing ENet dependency.
3. Trace how the melonDS core represents local wireless communication and determine what is still missing.
4. Implement a compatible local multiplayer session layer and connect it to the emulator core.
5. Add a distinct Requiem interface and settings without copying DraStic's proprietary assets or source.
6. Test with two devices and compatible games; only then describe multiplayer as working.

## Device compatibility caution

The upstream Android README warns that performance on older 32-bit devices can be poor because JIT support is unavailable. The GitHub build flavor includes 32-bit ARM support, but producing an APK does not guarantee acceptable speed on every phone. We must test on the target device.

## Legal and project boundaries

Drastic Requiem is an independent project. It is not an official DraStic fork and is not affiliated with the DraStic developers. Do not add DraStic binaries, source code, artwork, branding, or other proprietary assets. Preserve required notices and comply with GPL-3.0 for code derived from melonDS and its Android port.
