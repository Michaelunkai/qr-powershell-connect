# PowerShell Connect 2.1.0 upgrade - working plan and state

Branch: `upgrade/2.1.0` (pushed, verified). This document is the continuity record for the upgrade lane.

## Commits on the branch (on top of 69f6ad9 recovery)

- `8579c6c` Snapshot of the uncommitted recovery-window Kotlin port (2026-12-09 20:04-22:33), verbatim. NEVER amend or force-push this commit.
- `b23cb63` Unwrap hook wired (`PubkeyUtils.decodePrivate` -> `BridgeKeyVault.unwrapIfNeeded`, 12-04 dex parity) + Start-Pairing port fallback (8443 -> 9443-9452, `-Port` override) + Configure-NativeApp adb path fix.
- `b320c8d` README: key material map + recovery steps + portable build command.

## Hard acceptance criteria

1. Same signer as installed 2.0.11: `C:\ProgramData\QrPowerShellConnect\android-release.p12` (SHA-256 c58d3d58582a080da7aea1bc9e6edd849c6ab7184d61e15a7b333646e060d420, verified == installed APK signer). Never regenerate. NOTE: a phone-lane label "signer 4a3e53c7" matches none of the cert digests; reconcile at install time.
2. versionCode strictly > 20011 (target 20100, versionName 2.1.0). Fixed versioning lives in `android-app/app/build.gradle.kts`.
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
- [x] Versioning: `1a32c843` sets versionCode 20100 / versionName 2.1.0 with the executor's host-recovery fallback. The build script reads the version for the APK name and requires both original signing files. A release build and APK signer check remain pending.
- [ ] Boot restore: static review found that `BootReceiver` reads `host` as `Long`, but the app stores a UUID string. The receiver also requests `RESTORE_BRIDGE`, which `TerminalManager` does not handle. A boot or package-update start must promote the foreground service promptly or stop it; validate behavior before claiming automatic restore.
- [ ] Stage 6 (DEFERRED per Michael 2026-12-10 02:33, after the sandbox sprint): one-tap "copy entire terminal" button. A beautiful button next to the existing copy button in the console that copies the WHOLE terminal content - beginning to end of the scrollback - to the clipboard on a single press. ConnectBot already has copy/paste internals (selectionController); the working tree already has a Copy-All IconButton from the recovery port (ConsoleScreen.kt, copyAllTerminalContent via selectAll + copySelection) - stage 6 verifies it truly covers the full scrollback (not only the visible buffer), polishes the UI, and keeps the confirmation snackbar.
- [ ] Verification: targeted unit suite including `BridgeUpgradeMigrationTest` (synthetic schema 20 preserving host/key/PSKEY1 ciphertext into schema 22) and `PubkeyUtilsTest` (plain and corrupt input). On a test device, run `BridgeKeyVaultDeviceTest` (independently assembled legacy envelope with the shipped alias). Neither proves installed-to-updated Keystore survival: on-device acceptance requires in-place update, existing auth without re-pairing, and fresh enrollment where separately authorized. Verify terminal bytes, battery allowlist, signer, and boot behavior. Do not install directly on Michael's phone: use the runtime executor and asleep gate.

## Build environment (Android Studio is GONE from this PC)

Working toolchains:
- F:\AndroidStack (jdk 17.0.21.1, sdk with build-tools 35+36, gradle caches, maestro) - likely what built 2.0.11; preferred.
- scoop temurin17-jdk + android-clt (also complete; a debug build reached Kotlin compile stage with these before being paused).

Build: `windows\Build-NativeApp.ps1 -Action <Debug|Release> -JavaHome F:\AndroidStack\jdk -SdkRoot F:\AndroidStack\sdk -GradleHome F:\AndroidStack\gradle`. Release signs with the p12 from the state root automatically. NOTE: the relay poller may run pc_run as SYSTEM - always pass the GradleHome override.

## Ground rules

Never reboot the PC, never touch Claude processes, installs only on F:, no popups on his screens, no host-heavy work while a game session is live (main signals resume), truthful reporting, never push force, never amend the snapshot commit.
