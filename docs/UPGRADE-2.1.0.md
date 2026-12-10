# PowerShell Connect 2.1.0 upgrade - working plan and state

> **2.2.0:** the five-terminals work is documented in [UPGRADE-2.2.0.md](UPGRADE-2.2.0.md).

Branch: `upgrade/2.1.0` (pushed, verified). This document is the continuity record for the upgrade lane. For the day-to-day maintainer guide, see [AGENTS.md](AGENTS.md).

## Current state (2026-12-10)

- **Version:** 2.1.0, versionCode 20100, versionName `2.1.0-oss`.
- **Installed on Michael's phone:** 2.1.0-oss, signed, opens straight to the terminal (already connected, no pairing screen).
- **Signed APK:** `dist\PowerShell-Connect-2.1.0.apk` (16,416,881 bytes, SHA-256 `67DE08C79DE147C02FCE156F69D81875E1AAC0C8556C12E97E6C633A40E4F8D7`). Same file as `android-app/app/build/outputs/apk/oss/release/app-oss-release.apk`.
- **GitHub Release:** v2.1.0, asset `PowerShell-Connect-2.1.0.apk`.
- **HEAD:** `eebb9328` ("Protect the release signer and add bridge upgrade checks").

## Commits on the branch (on top of 69f6ad9 recovery)

- `8579c6c` Snapshot of the uncommitted recovery-window Kotlin port (2026-12-09 20:04-22:33), verbatim. NEVER amend or force-push this commit.
- `b23cb63` Unwrap hook wired (`PubkeyUtils.decodePrivate` -> `BridgeKeyVault.unwrapIfNeeded`, 12-04 dex parity) + Start-Pairing port fallback (8443 -> 9443-9452, `-Port` override) + Configure-NativeApp adb path fix.
- `b320c8d` README: key material map + recovery steps + portable build command.
- `9427e49b` Upstream delta import: applies upstream `38d6d452..9038b92` under `android-app/`. (This import switched `TerminalKeyboard` to the upstream configurable keyboard; the 2.1.0 keyboard fix restores the `BridgeKeyboard` call — see below.)
- `1a32c843` Host-recovery fallback + version bump (2.1.0 / 20100). `BridgeActivity.kt`: if the `host` preference is missing/unparseable, query Room for Host records (prefer nickname `"Windows"`, else first), save the recovered ID back to the preference, and open it. The destructive `remove("host")` is gone.
- `eebb9328` Protect the release signer and add bridge upgrade checks.

## Hard acceptance criteria

1. Same signer as installed 2.0.11: `C:\ProgramData\QrPowerShellConnect\android-release.p12` (SHA-256 c58d3d58582a080da7aea1bc9e6edd849c6ab7184d61e15a7b333646e060d420, verified == installed APK signer). Never regenerate. NOTE: a phone-lane label "signer 4a3e53c7" matches none of the cert digests; reconcile at install time.
2. versionCode strictly > 20011 (target 20100, versionName 2.1.0). Fixed versioning lives in `android-app/app/build.gradle.kts`. **Done: 20100 / 2.1.0-oss.**
3. Keystore alias `powershell-connect-wrapping-v1` unchanged; `unwrapIfNeeded` must unwrap `PSKEY1`-marked blobs produced by the 12-04 build (AES-256-GCM, IV = bytes[6..18), tag 128).
4. Enrollment flow must keep working end to end (QR scan -> ticket parse -> pair -> provisioning -> console).
5. All changes pushed to GitHub and verified (ls-remote).

## Stage status

- [x] Stage 0: branch + snapshot. The 3 "missing" port classes turned out to exist inside sibling files (IoDispatcher in di/DispatcherModule.kt, PreviewScreen in ui/Previews.kt, KeyDispatcher fun interface in service/TerminalKeyListener.kt). Port is structurally complete.
- [x] Stage 1: the pre-import recovery-port `ossDebug` build passed. This does not verify the post-import tree or the release signer. Log: `.stage1-build.log`.
- [x] Stage 2 source import: `9427e49b` applies upstream `38d6d452..9038b92` under `android-app/`. Use `git diff --binary --full-index --no-renames --output=.upstream-delta.patch 38d6d452 9038b92 -- app gradle translations` and `git apply --directory=android-app --3way .upstream-delta.patch` to reproduce on the pre-import branch. The dependency catalog now matches upstream plus the four fork entries for ZXing and Trilead. Post-import compile and migrations are still unverified.
- [x] Stage 3 static check: termlib 0.4.0 is in the catalog. The actual Maven AAR declares `FUNCTION_0 = 256` and `FUNCTION_1 = 257`, so the existing bridge F-key formula equals upstream's for F1 through F12. Terminal-byte checks remain part of device verification.
- [ ] Stage 4: extra-keys redesign. Keep the ported BridgeKeyboard bar. Row 1: Esc Tab Ctrl Alt Shift Win ^C IME; Row 2: arrows, Home End PgUp PgDn, More. More-sheet: F1-F12, Ins Del Pause/Break ScrollLock PrintScreen Menu, PowerShell block, nano block, symbols, optional numpad (upstream KP_* codes). Win/Super/PrintScreen/ScrollLock/Menu: no standard terminal escape - send via Kitty keyboard protocol (super = modifier bit 8) where negotiated; real OS-level Win shortcuts would need a qrbridge.py SendInput extension = PHASE 2, parked (do not build without Michael's OK).
- [ ] Stage 5: modern-Android verification - edge-to-edge insets around the key bar, predictive back (manifest flag present), 16 KB page-size (mosh/conscrypt natives), R8 keep rules for the new Kotlin bridge classes.
- [x] Versioning: `1a32c843` sets versionCode 20100 / versionName 2.1.0 with the executor's host-recovery fallback. The build script reads the version for the APK name and requires both original signing files. **Release build done and signer verified (apksigner exit 0, SHA-256 c58d3d58... exact match).**
- [x] Connection recovery: the Room host-lookup fallback (`BridgeActivity.kt`, commit `1a32c843`) is in the installed 2.1.0 APK and verified on the device — the app opens directly to the terminal, no pairing screen, no re-pairing after the update.
- [x] Keyboard wiring: `TerminalKeyboard.kt` now calls `BridgeKeyboard(...)` (2.0.11 behavior) instead of the upstream `ConfigurableTerminalKeyboard(...)`. The custom key bar (Esc, Tab, Ctrl, Alt, Shift, ^C/^S/^X, arrows, Home/End, PgUp/PgDn, more-keys sheet) is back. Present in the installed APK (BridgeKeyboard in classes.dex). Runtime key behavior not yet verified on the device.
- [x] Copy-all button: implemented in `ConsoleScreen.kt` (`copyAllTerminalContent` via `selectAll()` + `copySelection()`, ContentCopy IconButton, strings "Copy all" / "Terminal copied to clipboard"). Present in the installed 2.1.0 APK (method + strings verified in classes.dex / resources.arsc) and in the running UI. **Runtime full-scrollback coverage has NOT been verified on the device** (the runtime test was stopped at Michael's request while he checks the app himself; he can test it, or retry later when he is not using the phone).
- [ ] Boot restore: static review found that `BootReceiver` reads `host` as `Long`, but the app stores a UUID string. The receiver also requests `RESTORE_BRIDGE`, which `TerminalManager` does not handle. A boot or package-update start must promote the foreground service promptly or stop it; validate behavior before claiming automatic restore.
- [ ] Verification: targeted unit suite including `BridgeUpgradeMigrationTest` (synthetic schema 20 preserving host/key/PSKEY1 ciphertext into schema 22) and `PubkeyUtilsTest` (plain and corrupt input). On a test device, run `BridgeKeyVaultDeviceTest` (independently assembled legacy envelope with the shipped alias). Neither proves installed-to-updated Keystore survival: on-device acceptance requires in-place update, existing auth without re-pairing, and fresh enrollment where separately authorized. Verify terminal bytes, battery allowlist, signer, and boot behavior. Do not install directly on Michael's phone: use the runtime executor and asleep gate.

## Build environment (Android Studio is GONE from this PC)

Working toolchains:
- F:\AndroidStack (jdk 17.0.21.1, sdk with build-tools 35+36, gradle caches, maestro) - likely what built 2.0.11; preferred.
- scoop temurin17-jdk + android-clt (also complete; the 2.1.0 release build used these).

Build: `windows\Build-NativeApp.ps1 -Action <Debug|Release> -JavaHome F:\backup\windowsapps\installed\scoop\apps\temurin17-jdk\current -SdkRoot F:\backup\windowsapps\installed\scoop\apps\android-clt\current -GradleHome F:\backup\java\gradle-home`. Release signs with the p12 from the state root automatically. NOTE: the relay poller may run pc_run as SYSTEM - always pass the GradleHome override.

Build notes from the 2.1.0 build: Gradle had already compiled the source, so the release build took seconds (only changed parts rebuilt). The first attempt failed fast because the JVM `Picked up JAVA_TOOL_OPTIONS` stderr line was treated as a terminating error (`$ErrorActionPreference='Stop'`); the workaround was running the build in a separate `powershell.exe` via `Start-Process` with stdout/stderr redirected to files. If the MCP connection drops mid-build, do not re-run blindly — check whether the signed APK was produced (by timestamp) and resume from there.

## Ground rules

Never reboot the PC, never touch Claude processes, installs only on F:, no popups on his screens, no host-heavy work while a game session is live (main signals resume), truthful reporting, never push force, never amend the snapshot commit.
