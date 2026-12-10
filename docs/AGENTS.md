# For agents / maintainers

This is the continuity note for anyone (human or agent) who picks up this project later. Read this first, then the README.

## Current state (2026-12-10)

- **Branch:** `upgrade/2.1.0` (pushed to GitHub). `main` is still the old reconstructed 2.0.11 source — do not build from `main`.
- **HEAD:** `419fe450` (2.1.0 release point; 2.2.0 work in progress on this branch - see UPGRADE-2.2.0.md).
- **Version:** `versionCode = 20200`, `versionName = "2.2.0"` (+ `-oss` suffix -> `2.2.0-oss`), in `android-app/app/build.gradle.kts`. Keep `versionCode` increasing; Android rejects a lower version as an in-place update. (The bump from 20100/2.1.0 is part of the 2.2.0 work - the Build agent owns it.)
- **Installed on Michael's phone:** 2.1.0-oss (2.2.0 install in progress - see UPGRADE-2.2.0.md), signed, opens straight to the terminal (already connected).
- **Signed APK:** `dist/PowerShell-Connect-2.2.0.apk` (16,416,789 bytes, SHA-256 `1F1D93BDCEF4C44AEC853B3390665003C957D5AEE012D293371200D887E11C21`).
- **GitHub Release:** v2.1.0 is live; v2.2.0 (asset `PowerShell-Connect-2.2.0.apk`) is being created by the GitHub agent.

## What 2.2.0 contains

1. **Copy All button** — `ConsoleScreen.kt`: `copyAllTerminalContent()` calls `selectionController.selectAll()` + `copySelection()`, puts the text in the Android clipboard via `ClipboardManager`, shows a "Terminal copied to clipboard" Snackbar. A `ContentCopy` IconButton in the TopAppBar (after Paste), strings `console_menu_copy_all` ("Copy all") / `console_terminal_copied` ("Terminal copied to clipboard") in `strings.xml`. Present in the installed APK (method + strings verified in classes.dex / resources.arsc) and in the UI. **Runtime full-scrollback coverage has NOT been verified on the device** (the runtime test was stopped at Michael's request while he checks the app himself — he can test it, or retry later when he is not using the phone).
2. **Already connected (Room host recovery)** — `BridgeActivity.kt` (lines ~117–130): reads the `host` preference as a UUID, looks it up via `HostRepository.findHostById`; if null, calls `hosts.getHosts()` (prefers a host nicknamed `"Windows"`, else the first host), saves the recovered ID back into the preference, and opens it. The destructive `remove("host")` is gone. The pairing screen (`checkProvisioning()`) is reached only if **no** Host exists in Room. Verified: the installed app opens directly to the terminal, no pairing screen. Known edge case (not a blocker): `checkProvisioning()` still does `require(prefs.getLong("host", 0) == 0L)`; since `host` is a UUID String, `getLong` would throw `ClassCastException` if called while a stale UUID string is in the preference — only reachable when no host is in Room.
3. **Full custom keyboard restored** — `BridgeKeyboard.kt` is the complete 2.0.11 key bar (Row 1: Esc, Tab, Ctrl, Alt, Shift, ^C, ^S, ^X, IME toggle; Row 2: arrows, Home, End, PgUp, PgDn, more-keys sheet; expanded sheet: nano keys, PowerShell keys, F1–F12, symbols). The wiring fix is in `TerminalKeyboard.kt`: it calls `BridgeKeyboard(...)` (2.0.11 behavior) instead of the upstream `ConfigurableTerminalKeyboard(...)` that the upstream delta import (commit `9427e49b`) introduced. `ConsoleScreen.kt` renders `TerminalKeyboard`. Present in the installed APK (BridgeKeyboard in classes.dex). **Runtime key behavior has NOT been verified on the device** (same reason as the button — Michael is testing it himself).

4. **Five terminals (2.2.0)** - `BridgeActivity.kt`: `ensureFiveTerminals()` (lines 234-255), called from `lifecycleScope.launch` in `onCreate` (line ~137) after the host is loaded/recovered: it finds the source host nicknamed "Windows", then for n in 2..5 creates "Windows N" via `HostRepository.duplicateHostSettings` ONLY if that nickname does not already exist (idempotent), and copies the source's KnownHost entries via `saveKnownHost` so no host-key prompt appears. The original "Windows" host is untouched (never renamed - the Room fallback prefers nickname "Windows"). Each terminal is a fully independent SSH session (own connection, screen, scrollback) - five sessions inside the one app, not five apps. They all use the same SSH-over-Tailscale connection to the same PC, so they work from any country as long as Tailscale is connected on both devices. Resource-efficient: at most four small Host rows + KnownHost rows created once, no extra keys, no background work, no polling. **Runtime behavior (five terminals independent/simultaneous) has NOT been verified on the device yet** - the Install & Verify agent is testing it.

## Build / sign / install

```powershell
windows\Build-NativeApp.ps1 -Action Release `
  -JavaHome  F:\backup\windowsapps\installed\scoop\apps\temurin17-jdk\current `
  -SdkRoot   F:\backup\windowsapps\installed\scoop\apps\android-clt\current `
  -GradleHome F:\backup\java\gradle-home
# -> dist\PowerShell-Connect-<version>.apk
```

- Android Studio is **not** installed; use the portable toolchain above (scoop Temurin 17 + android-clt). `F:\AndroidStack` (jdk 17, sdk, gradle) is an alternative that also exists.
- Run the build synchronously via `pc_run_as` with a long timeout. If the MCP connection drops mid-build, do **not** re-run blindly — check whether the signed APK was produced (by timestamp) and resume from there.
- If the JVM `Picked up JAVA_TOOL_OPTIONS` stderr line is treated as a terminating error (`$ErrorActionPreference='Stop'`), run the build in a separate `powershell.exe` via `Start-Process` with stdout/stderr redirected to files.
- **Verify the signature BEFORE installing:** `apksigner verify --print-certs` must show DN `CN=PowerShell Connect, OU=Local Open Source Build` and SHA-256 `c58d3d58...` (exact match to the installed app). Also verify with `aapt2` that the package is `org.qrbridge.powershell`, versionCode 20200, versionName 2.2.0-oss. If the signature does not match, **stop and report — do not install a differently signed APK**.
- **Install:** `adb install -r <signed-apk>` (full adb path: `F:\backup\windowsapps\installed\adb\adb.exe` — `pc_run_as` sessions do not see bare `adb`). Verify with `adb shell dumpsys package org.qrbridge.powershell` and `adb shell pm list packages`. Same-signature in-place update preserves app data and pairing. **Do not uninstall** to work around an update failure (uninstalling deletes the app data and its Keystore key).
- **Verify the app opens already connected:** launch it and dump the UI — it must show the terminal, not the pairing screen. Do **not** generate a pairing link or type one into the app. If it shows the pairing screen, the saved host is genuinely gone; report that honestly.

## Signing — the one rule that matters most

- The release key is `android-release.p12` + `android-signing.json` (its password) in `C:\ProgramData\QrPowerShellConnect` (the "state root"). It **is** the original release key (signature `c58d3d58...` matches the installed app exactly).
- **Never regenerate it.** Without it, Android refuses updates over the installed app; every phone must uninstall (losing its key) and re-pair.
- **Never search for, read, copy, or print the keystore or password file.** The build script reads them itself. Back the two files up somewhere off this PC.
- Keystore alias `powershell-connect-wrapping-v1` is unchanged. `BridgeKeyVault.unwrapIfNeeded` must unwrap `PSKEY1`-marked blobs from the 12-04 build.

## PC rules (hard boundaries)

- **Never** reboot, shut down, or sign out the PC. **Never** change Defender exclusions, firewall rules, Tailscale settings/auth/Funnel, BlackCinema Funnel, sshd, watchdogs, or anything named `QrMcp*` or `pc-mcp`. Install software only on `F:`, never `C:`.
- **Never** run two MCP-direct calls in parallel (they share `/tmp/mcp_args.json`). All MCP calls strictly sequential.
- **Never** use `$_` or any `$var` in a `pc_run_as` command string — the server expands it. Use `$`-free cmdlets or write a `.ps1` file by path and run it.
- Keep every `.ps1` file uploaded to the PC **pure ASCII**. Write a `.ps1` file, read it back, and verify its contents before running it.
- A detached `Start-Process` child launched from `pc_run_as` does not survive — run long scripts synchronously via `pc_run_as` with a long timeout, then poll the log/output if the call times out.
- `pc_run_as` uses `run_as: "Admin"` and its command parameter is named `cmd`. The PC MCP connector is `custom.michael-pc-mcp`; the helper is `~/workspace/custom-connectors/custom.michael-pc-mcp/bin/mcp_direct.py`.
- Do not delete user files. Do not expose secrets. Do not print a pairing link in any report, file, or log (it is a credential).

## History (why things are the way they are)

- The original 2.0.3–2.0.11 source was lost with an E: drive clone; 2.0.11 was reconstructed by decompiling the installed APK (see `RECOVERY.md`). The 19 decompiled classes were ported to clean Kotlin; 11 original `.kt` files were restored from commit `0285082` (Release 2.0.2). GitHub Actions does **not** work for Michael, and bathysign is GitHub-Actions-only — signing is local only, via `Build-NativeApp.ps1`.
- The 2.0.11 reinstall lost the saved connection because `BridgeActivity` deleted the `host` preference when it could not parse it as a UUID. The 2.1.0 Room fallback fixes that.
- The 2.1.0 keyboard "deletion" was the upstream delta import switching `TerminalKeyboard` to the upstream configurable keyboard; the fix restores the `BridgeKeyboard` call.
- Known open issue: `TerminalManager.kt` has no handler for `org.connectbot.action.RESTORE_BRIDGE` (boot restore is a no-op). Also `BootReceiver` reads `host` as `Long` while the app stores a UUID string — validate boot behavior before claiming automatic restore.
- The copy-all button was deferred in the upgrade plan (Stage 6, per Michael 2026-12-10 02:33) but is implemented in the code and present in the installed 2.1.0 APK; only its runtime full-scrollback coverage remains unverified on the device.
