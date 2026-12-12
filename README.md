# Raven Gamepad

<img src="docs/images/icon.png" alt="Raven Gamepad" width="112">

**Your controller. Your games.**

Virtual DualShock 4 controls for your handheld, with app selection, controller mapping and diagnostics in one APK.

**Current release: 1.7.7** · Package: `com.odin2.ds4bridgehelper` · Version code: `76` · License: **GPL-3.0-only**

Previously named DS4 Bridge; the package and signing identity remain unchanged, so the official APK can update an existing installation.

## Features

- Name the virtual Sony controller Raven Gamepad and retain correct Odin/Xbox face-button positions.
- Use the Raven Gamepad Quick Settings tile: Odin/Xbox for selected apps, Raven for all apps, Disconnected to pause controller input while keeping the bridge running. Tile mode switching is currently verified only on Odin 2 / Android 13.
- Forward the built-in controller to selected installed apps. Switch apps on or off to save immediately, and use the Enabled filter to review your selections. Search by name or package ID and show system apps with the switch beside search.
- Handle Odin and Xbox controller modes with the correct physical face-button positions.
- Learn button mappings, record/invert axes, and apply saved mappings with a bridge restart.
- Show live physical-controller buttons, sticks and triggers, with technical checks kept separate.
- Start the bridge after reboot and the first unlock when enabled.
- Use a persistent Raven sidebar, light/dark/system themes, a color wheel, RGB sliders, hex input and Raven-family color presets.
- Open Settings, About and Report an issue from the three-dot menu. Apps, Bridge controls, Controller mapping and Diagnostics are always visible in the sidebar; Settings opens appearance controls without an Appearance sidebar tab. Advanced component actions are collapsed by default.

## Device support

**Odin 2 and Odin 3 are hardware-tested. Retroid support remains diagnostic-only and untested.**

The standalone bridge was tested on Odin 2 stock 1.0.0.318 / Android 13 and a stock-318-based custom build. Odin 2 tests confirmed Remote Play buttons, D-pad, both sticks and triggers worked in-game before and after reboot; automatic bridge startup after first unlock was observed without opening Raven Gamepad.

Known Odin 2 and inspected Odin 3 Touch Mapping interfaces are detected automatically. Odin 3 / Android 15 with Touch Mapping `3.0(20260429_153600)` passed Remote Play gameplay and automatic startup after reboot/first unlock. Raven firmware mapping `3.0-raven.197.correction-api.1` also passed controls and automatic startup after reboot on Odin 3. The older inspected Odin 3 mapping version remains untested on hardware. The inspected Retroid Pocket 6 integration has read-only diagnostics only: component setup, bridge startup and exclusion changes remain disabled. Unknown mapping versions are reported rather than sent guessed commands. See [Compatibility](docs/USAGE.md#compatibility).

This is **not an ordinary unprivileged APK**. On the tested Odin 2 and Odin 3, AYN's `PServerBinder` service provides permitted root execution, Linux input access and `/dev/uinput`; no Magisk installation or firmware flash was required. A similarly named Run as root option or the same processor on another device does not establish compatibility. Android API 26 is the declared minimum, not a claim that every Android 8+ device works.

The bridge does not change firmware, device fingerprints or Play Integrity, and it cannot guarantee that another app accepts a virtual controller. It is not affiliated with AYN, Sony or PlayStation.

## Getting started

- [Install and update](docs/INSTALL.md)
- [Usage, mapping, appearance and troubleshooting](docs/USAGE.md)
- [Complete removal](docs/UNINSTALL.md) — remove bridge components **before** uninstalling the APK.
- [Testing and hardware limits](docs/TESTING.md)

Automatic startup waits for the first unlock after reboot. On Odin 3 the virtual controller registers only while forwarding. On Odin 2 it stays registered while the bridge runs. Battery impact has not been quantified.

## Build and verification

The app uses Java and Android framework APIs plus a small native C bridge, without Gradle dependencies. [Build instructions](docs/BUILD.md) cover Windows PowerShell, JDK, Android SDK/NDK and signing. SDK tools and private signing keys are not included.

- `src/`, `res/`, `AndroidManifest.xml`: app source, resources and declarations.
- `native/`: native controller reader and virtual gamepad.
- `runtime/`: privileged launcher, supervisor and stop scripts.
- `build.ps1`: portable signed-APK build; `scripts/`: final-APK publishing helper.
- `tests/`: host checks, native tests and Android instrumentation source.
- GitHub Releases contains the signed APK, source archive and SHA-256 checksums.
- `docs/`: install, removal, usage, build, architecture and validation notes.

See [Architecture](docs/ARCHITECTURE.md) and [Release status](RELEASE-STATUS.md). Source corresponding to the official APK is available at the `v1.7.7` tag.

## License and contributions

Copyright (C) 2026 Raven Gamepad contributors. Original app source, scripts and project artwork are licensed under **GNU GPL version 3 only**; see [LICENSE](LICENSE). Distributed modified builds must comply with the GPL and provide corresponding source; private modifications do not have to be published.

See [CONTRIBUTING.md](CONTRIBUTING.md), [SECURITY.md](SECURITY.md), [CHANGELOG.md](CHANGELOG.md) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
