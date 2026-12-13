# Testing

## 1.7.9 shared sidebar update — 2026-12-13

Built, signed, aligned and installed in place on Odin 3 as code 78. The change is limited to sidebar layout and version metadata. The owner authorized rebuild/install/publication for the shared visual update; no gameplay or reboot test was performed. At publication time another Raven app was using the device UI, so Gamepad did not take control for an orientation/theme test.

The implemented shared dimensions are 168 dp before safe edge inset, a 40 dp transparent icon left of an 8 dp gap and 96 dp title column, 18 sp bold sans-serif/Roboto title with explicit Raven / Gamepad breaks, 24 sp line height and minimum 72 dp brand row. Accessibility sizing follows the common maximum-line formula rather than measuring only Gamepad's name. Full-height background and system-bar/cutout/IME insets remain. Actual Android title fit, Light/Dark and portrait/landscape visual inspection are recorded as **not checked** for this exact build. No blanket shared-checklist compliance is claimed.

Publication uses the owner's visual-only testing waiver. Existing controller acceptance is historical, not newly established by this install. Touchpad remains paused and excluded.

## 1.7.7 visual acceptance — 2026-12-12

The exact signed 1.7.7 APK (code 76, SHA256 FD41CDCFC3C5484DF4A4FAF72F548803FE64E7B17E072C5DF8E0548B9257E6EF) was installed in place and opened on Odin 3. The owner accepted it for publication after visual review. The icon follows the approved shared master: all pixels outside the feather and central symbol area match the approved preview, corner alpha is unchanged, and packaged visible pixels/alpha match the source. Sidebar, About, launcher and README use the same identity.

The 1.7.6/1.7.7 changes are presentation and list-filter changes. Per the owner's direction, gameplay and reboot tests were not repeated. Existing controller code/runtime retains the 0.17.5 baseline, whose Remote Play controls and automatic startup after reboot passed on Odin 3. This release does not claim fresh Odin 2, Retroid, portrait-device or full shared-checklist acceptance. Touchpad work remains paused and excluded.

## 0.17.5 acceptance — 2026-12-12

The owner accepted 0.17.5-test5 (code 70) on Odin 3 / Android 15 / Raven firmware 1.0.0.197 with mapping 3.0-raven.197.correction-api.1. All Remote Play controls worked before and after reboot. Without opening Gamepad after unlock, startup logs confirmed the boot launcher and verified mapping exclusion; the supervisor and managed native bridge were running. Opening Remote Play created Raven Gamepad with Sony 054c:09cc identity. Startup was enabled, Xbox physical mode was selected, and Remote Play was the selected target.

The final 0.17.5 (code 71) was installed in place. Every ZIP payload entry except AndroidManifest.xml and signature metadata is byte-identical to the accepted test APK. The bridge PID survived this update. No test suffix remains. This is equivalence-based gameplay acceptance plus a final-install smoke check, not a second full final-version gameplay run.

The candidate passed 94 scoped UI assertions covering Light/Dark and portrait/landscape, restored tracks including disabled samples, themed System apps background, sidebar/card dimensions, About/license geometry and outside dismissal, RGB validation and draft/apply behavior. Original appearance preferences and controller/profile/targets files were restored and checked. Host adapter tests passed 33 checks, including existing profiles, Raven-version transitions, unknown versions and endpoint separation. This is not a claim that every shared visual requirement or every device has been retested.

Odin 2 has prior hardware acceptance; this release was not re-run on Odin 2. Retroid remains diagnostic-only. Stock-mode Quick Settings writes remain Odin 2-only. Touchpad work remains paused and is absent from this release. Raw device logs and identifying screenshots are not public release assets.

## 0.16.4 hardware acceptance - 2026-11-05

The same signed preview APK passed Remote Play gameplay and automatic startup after reboot/first unlock on Odin 2 / Android 13 / Touch Mapping 2.0(20240724_155618), and Odin 3 / Android 15 / Touch Mapping 3.0(20260429_153600). The user tested face buttons, D-pad, both sticks, shoulders and triggers. Native startup and the virtual Sony controller were observed after unlocking without opening the app. The user confirmed controls worked afterward on both devices.

Host checks verify exact versions, descriptors and command tables. Final payload is compared with the accepted preview. Quick Settings stock-mode switching remains Odin 2 only. Retroid is diagnostic-only and untested; touchpad support is not included.

## Historical validation

# Validation

## 0.16.3 rename and controller-style tile - 2026-10-30

Odin 2 component-upgrade checks passed current/legacy/duplicate exclusion cleanup, unchanged Sony IDs, virtual-input filtering and native start/stop/restart while retaining mappings, app targets, preferences and unrelated exclusions. Four-mode instrumentation checked real stock Odin/Xbox identity, selected-app enable for Remote Play and disable outside selections, all-app forwarding, Disconnected pause and reconnect. The native PID remained constant across the complete mode cycle. Actual Quick Settings tile taps independently verified the cycle and the same running PID.

The user confirmed all four modes work. A subsequent reboot was followed by first unlock without opening Raven Gamepad: a new bridge process, Raven Gamepad virtual controller and verified OEM exclusion appeared automatically, retaining Odin/per-app mode. The user confirmed all Remote Play controls still worked after reboot. Global/disconnected policy and settings were exercised live; reboot was specifically tested from Odin/per-app mode, not every tile mode separately.

Final publication compares native/resources/runtime against the accepted test and rebuilds the public source independently. Build/version metadata can differ from the preview. No raw device logs or identifying screenshots are published. Odin 3 and Retroid still need hardware testing; the tile's stock style writes are restricted to Odin 2 / API 33. Touchpad support is not included.

## 0.16.2 UI and mapping update — 2026-10-29

The preview builds passed Odin 2 mapping learning and exclusive assignment, section grouping/collapse, D-pad key and HAT handling, draft recreation, installed-app filtering/search/selection and diagnostics/root-check feedback. The controller-refresh popup was captured and inspected. Light/dark landscape/portrait screenshots confirmed the right-aligned chevron, centered dots and exact Backup palette. Saved mappings, targets, boot preferences and runtime PID were preserved by UI acceptance checks.

The final build is compared with 0.16.2-test2 outside version metadata/signature, and independently rebuilt through the portable public build. Native/runtime assets remain unchanged from 0.16.1. No fresh in-game/reboot acceptance is claimed for this UI-only update. Touchpad support is not included; Odin 3 and Retroid still require hardware testing.

## 0.16.1 icon correction — 2026-10-26

The approved flattened PNG replaces the original shaded backdrop and black corners with Backup's exact solid #1F2228 background and rounded-corner alpha. Pixel checks preserved the original raven/controller/arrow artwork and verified the APK-packed visible pixels and alpha. The icon-only preview installed over the official 0.16.0 APK, preserving the running bridge process.

This patch changes the icon and build/version metadata only. Final-to-preview payload and public-layout rebuild comparisons are required for publication. No additional gameplay, reboot or new-model acceptance is claimed beyond the working 0.16.0 milestone below.

## 0.16.0 milestone — 2026-10-25

The tested 0.16.0-test1 preview ran on the owner's Odin 2. The final 0.16.0 APK changes version metadata only; every payload entry outside the manifest/signature matched the accepted preview. The source was then organized into the public flat layout and rebuilt separately.

- Passed signed-APK build, app search/installed-only selection/system filter, theme recreation and unchanged saved app choices.
- Passed both themes and landscape/portrait layouts; only Apps is visible initially. Settings reveals Appearance first and the other three tools, keeping the same sidebar/header while replacing the right pane.
- Passed embedded controller button delivery to Diagnostics and mapping, Cancel without edits, unsaved-navigation prompts and mapping-draft recreation. The pane-state issue found during testing was fixed before acceptance.
- Passed initially collapsed Advanced, expansion/collapse, equal rounded buttons, descriptions and accessible lower rows.
- Passed six circular presets, RGB/hex synchronization, Cancel/Apply/Default, About and offline license.
- User confirmed all Remote Play face buttons, D-pad, both sticks and triggers in a game before reboot.
- After reboot/first unlock, the boot launcher, new native process and virtual Sony 054c:09cc controller were observed without opening Raven Gamepad. User confirmed all controls still worked in-game.

Automated UI checks preserved app selection, mapping files, startup setting and native process. Original Follow system appearance was restored after testing. Device logs, serials, private reports and account information are intentionally excluded.

## Hardware limits

Odin 3 has hardware acceptance on the pinned April 2026 stock mapping and the Raven 197 mapping version; the older November 2025 mapping remains inspection-only. Retroid Pocket 6 has only pinned read-only diagnostics and still needs hardware testing; component setup/start/exclusion writes remain disabled. RP5 and other manufacturers/versions are not claimed supported. See [Usage](USAGE.md#compatibility).

## Future release checks

Run host adapter tests, build/signature/alignment checks, UI checks in both orientations/themes, input/mapping/draft checks, install/update/removal checks on a supported spare device, then target-game controls before and after reboot. Preserve original user files and restore test preferences. Never claim a new model works from firmware inspection alone. Battery cost of the once-per-second watcher remains unmeasured.
