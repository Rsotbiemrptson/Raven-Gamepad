# Changelog

## 1.7.9 - 2026-12-13

- Use the shared 168 dp sidebar width in portrait and landscape.
- Put the transparent 40 dp icon left of the Raven / Gamepad title, with an 8 dp gap and 96 dp title column.
- Use bold 18 sp Roboto, 24 sp line height and a common 72 dp brand-row minimum.
- Apply the shared family-wide accessibility font-scaling formula and retain safe system-bar insets.
- Preserve controller behavior and settings; the separate touchpad experiment remains paused.

## 1.7.7 - 2026-12-12

- Adopt the approved shared Raven icon with the fixed solid rounded background, blue bottom feather and gamepad symbol.
- Keep Apps, Bridge controls, Controller mapping and Diagnostics visible in the sidebar; access Appearance only through Settings.
- Replace the Enabled tab with a filter. Landscape order is Search, Enabled, System apps; compact portrait wraps the filters below search.
- Show bare color preset circles and text-only Cancel, Default and Apply picker actions.
- Keep the existing bridge and controller integrations unchanged; touchpad work remains paused and excluded.

Version naming follows the owner's requested 1.7.x sequence. The earlier 1.7.6 visual previews were not published as GitHub releases.

## 0.17.5 - 2026-12-12

- Match the December Raven visual standard: full-height sidebar in both orientations, shared card surfaces, rounded overflow menu and compact About/license layouts.
- Restore visible themed toggle tracks and retain accent thumbs; give System apps its own rounded background.
- Add Dark mode plus Follow system, RGB numeric fields and the approved five-other-app color presets plus shared cyan.
- Keep picker edits as drafts until Apply, and preserve list/navigation state.
- Support the verified Raven 197 touch-mapping build alongside existing Odin 2 and stock Odin 3 profiles, including known-version updates on a saved endpoint.
- Verify Remote Play controls and automatic startup after reboot on Odin 3. Keep the touchpad experiment separate.

## 0.17.4 - 2026-12-11

- Keep Accent Default as a draft until Apply; Cancel retains the previous color.
- Match app-card backgrounds to the shared Raven light/dark palette.
- Match the full License popup width to About and fix its summary separator.
- Use the selected accent in component-removal and unsaved-mapping confirmations.
- Keep the touchpad experiment separate from the stable app.

## 0.17.3 - 2026-12-10

- Extend the sidebar background behind the status and gesture-navigation bars.
- Keep navigation buttons and page controls within safe system-bar insets.
- Retain keyboard space for app-list search.


## 0.17.2 - 2026-11-07

- Register the virtual controller on Odin 3 only while forwarding, so games outside the enabled list can use the built-in controller.
- Verified Dead Cells, Super Meat Boy, Remote Play and automatic startup after reboot on Odin 3.
- Update bridge components once on Odin 3 to apply this change.


## 0.17.1 - 2026-11-06

- Renumber the stable release to v0.17.1 (build 54).
- Verify Remote Play controls on Odin 3 after an in-place update.

## 0.16.7 - 2026-11-06

- Match the shared Raven About layout, including the adaptive width and centered 72 dp icon.
- Keep the About dialog stationary when swiped.


## 0.16.6 - 2026-11-06

- Refresh the APK path while the bridge runs so Odin 3 can resume forwarding after an APK update.
- Pause forwarding while the APK path or settings are temporarily unavailable.
- Install the updated bridge components once to enable this behavior for future APK updates.


## 0.16.5 - 2026-11-06

- Save app forwarding changes as soon as you flip a switch. Use Enabled to review and disable selected apps.
- Move System apps beside search and style switches with the selected accent color.
- Add Report an issue to the overflow menu.
- Compact the landscape About dialog and hide its scrollbar.


## 0.16.4 - 2026-11-05

- Support April 2026 Odin 3 Touch Mapping with its verified command table.
- Allow bridge startup on Odin 3 / Android 15, retaining Odin 2 / Android 13.
- Add a root-only read-only settings fallback for firmware without the content command.
- Confirm Remote Play controls and automatic startup after reboot on Odin 2 and Odin 3.
- Use Install/Update Components after updating. Quick Settings stock-mode switching remains Odin 2 only. Retroid stays diagnostic-only. Touchpad work is not included.


## 0.16.3 - 2026-10-30

- Rename the virtual Sony controller from Odin DS4 Bridge Test to Raven Gamepad, retaining Sony VID/PID and existing app/package identity.
- Update Touch Mapping exclusions and virtual-input filtering; clean up both current and legacy exclusion names, including duplicates, without changing unrelated exclusions.
- Add a Raven Gamepad Quick Settings tile cycling Odin, Xbox, Raven Gamepad and Disconnected. Odin/Xbox keep per-app forwarding; Raven forwards to all apps. Disconnected pauses forwarding and stock controller buttons without stopping the bridge; switching back reconnects automatically.
- Gate stock controller-style writes to the verified Odin 2 / Android 13 interface. Preserve saved app selections, mappings and boot preference.
- Add component revision 17 and the selected/all/off forwarding endpoint. Global/paused operation skips foreground-app queries; the supervisor still checks its mode every second.
- Wait for the old runtime and owned exclusions to stop before replacing components. Existing installations need Install/Update Components once for the new name and tile.
- Verify all four modes through instrumentation and actual tile taps, with the same native PID across the cycle. User confirmed all modes work, then automatic startup and all Remote Play controls after reboot.
- Keep Odin 3 hardware support unverified and Retroid bridging disabled pending hardware testing. The new tile's style switching is Odin 2 only. Touchpad emulation remains deferred.

## 0.16.2 — 2026-10-29

- Add larger, collapsible controller-mapping sections; preserve their state across recreation and pane navigation.
- Group analog triggers under Shoulders, stick clicks under Analog Sticks, and Share/Options/PS under Face buttons. Remove the separate Other buttons section and D-pad axis editor rows while retaining working D-pad handling.
- Label the Share input Select, matching the existing native mapping.
- Put Advanced's chevron on the right and center the three-dot menu artwork inside its button.
- Confirm exact Raven Backup sidebar/card colors and keep About focused on Raven Gamepad.
- Show a controller-count popup after Refresh controllers in Diagnostics.
- Treat Android Developer Verifier, SafetyCore and System Key Verifier as system components even when installed in the data partition.
- Verify mapping, app filtering, diagnostics and dark/light landscape/portrait UI on Odin 2; preserve saved mappings, app targets and automatic startup. Native/runtime payloads are unchanged. Gameplay/reboot acceptance is inherited from earlier runtime testing, not a fresh 0.16.2 gameplay test.
- Touchpad/DualSense overlay support is not included. Odin 3 and Retroid still require hardware testing; Retroid bridging remains disabled.

## 0.16.1 â€” 2026-10-26

- Replace the icon's shaded background and baked-in black corners with Raven Backup's exact solid #1F2228 background and rounded-corner transparency.
- Preserve the original raven, game controller and blue arrow artwork. The app uses a single flattened PNG, not separate artwork layers or regenerated artwork.
- Keep the package, signing identity, controller/runtime payloads, settings and UI behavior unchanged.
- Verify the packaged icon's visible pixels/alpha, matching public-source rebuild and icon-only preview installation. Existing Odin 2 gameplay/reboot acceptance remains applicable; no new Odin 3 or Retroid hardware claim is made.

## 0.16.0 â€” 2026-10-25

- Rename the app Raven Gamepad, with the blue Raven icon and solid background. Keep the package/signing identity and working bridge runtime unchanged.
- Add the Raven-family appearance card, light/dark/system theme, wheel/RGB/hex accent picker and six circular presets.
- Keep a persistent sidebar/header while switching the right pane. Apps is the only main tab; menu Settings reveals Appearance, Bridge controls, Controller mapping and Diagnostics.
- Move automatic startup into Bridge controls; make Advanced collapsible with themed buttons and individual explanations. Show actual Status: ... without routine status-check chatter.
- Accent mapping Cancel buttons and retain draft edits across screen rebuilds, including the embedded-pane restoration fix.
- Match the Raven About layout and provide the full GPL text offline.
- Verified Odin 2 UI, controller events, app selection and mapping draft handling. Remote Play controls worked before and after reboot; automatic startup after first unlock was observed without opening the app.
- Adopt Raven Backup's repository structure and separate installation, removal, usage, build and test guides. Odin 3/Retroid still need hardware tests; Retroid bridging remains disabled.

## 0.15.0 â€” 2026-10-24

- Detect known Odin 2 legacy/modern and inspected Odin 3 Touch Mapping services
  automatically; verify package/component, interface and applicable version.
- Remember the exclusion owner, verify removal explicitly and reject unknown
  protocols rather than guessing transaction codes.
- Diagnostics displays integration/version/action and can check the real
  read-only connection from the installed app UID.
- Add read-only diagnostics for the inspected RP6 June 2026 mapping version.
  **Odin 3 and Retroid still need hardware testing. Retroid setup/start/exclusion
  writes remain disabled; this is not a universal-device support announcement.**
- Odin 2 test1 passed detection, Remote Play gameplay and automatic startup plus
  gameplay after reboot/first unlock. Final version changes release metadata
  only relative to that tested APK. Existing readiness-15 runtime is unchanged.

## 0.14.5 â€” 2026-10-15

- Rename component actions to Install/Update Components and Uninstall Bridge
  Components; align the uninstall confirmation wording.
- Remote Play and reboot startup confirmed on a second Odin 2 after removal
  of its earlier firmware-baked bridge.

## 0.14.4

- Always-visible Advanced tools in two columns and three rows, equal rounded
  buttons and compact landscape layout.

## 0.14.3

- Main options: Show system apps, Start bridge after reboot, Settings.

## 0.14.2â€“0.14.0

- Consistent app-list styling, grouped Bridge controls, landscape sidebar,
  focused input mapping, themes and diagnostics layout.
- State-aware Start/Stop/Restart and Save and restart bridge.

## Earlier all-in-one development

- Bundled runtime installation and startup without a separate script kit.
- Odin/Xbox mode-aware labels, physical-input learning and exclusive assignment.
- Live input diagnostics and known AYN privileged-interface checks.

Older experimental APKs, script kits and firmware integrations are not supported
installation paths for this release and are not included in this repository.
