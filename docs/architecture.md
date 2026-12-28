# Initial architecture

## Principles

- Build an independent Android emulator; do not depend on DraStic's unavailable proprietary source.
- Prefer the upstream melonDS core and preserve all applicable license notices.
- Keep the Android UI, emulation core, and networking integration as separate modules.
- Do not claim multiplayer support until it has been tested between two real devices.

## Proposed modules

| Module | Responsibility |
| --- | --- |
| Android app | Lifecycle, permissions, controller input, display |
| Emulator bridge | JNI boundary and core lifecycle |
| DS core | CPU, memory, graphics, audio, timing |
| Wireless layer | DS local wireless protocol emulation |
| Transport | Local device discovery and packet transport |
| Test harness | Deterministic protocol and two-instance tests |

## Multiplayer investigation

The first research task is to establish which local wireless modes are supported by the selected melonDS core and which are missing from its Android front end.

Do not assume that ordinary network sockets or generic emulator netplay are equivalent to Nintendo DS local wireless. The DS wireless protocol, timing, packet delivery, and game-specific expectations must be handled by the emulation layer.

## First technical checkpoint

Before writing the Android app:

1. Record the exact upstream melonDS revision and license.
2. Inspect the core's wireless implementation and existing tests.
3. Identify Android-specific gaps in the upstream port.
4. Choose a minimal supported game/test case.
5. Define measurable two-device acceptance tests.
