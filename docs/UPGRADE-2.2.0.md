# PowerShell Connect 2.2.0 upgrade - working plan and state

Branch: `upgrade/2.1.0` (pushed, verified). This document is the continuity record for the 2.2.0 five-terminals work. For the 2.1.0 record, see [UPGRADE-2.1.0.md](UPGRADE-2.1.0.md). For the day-to-day maintainer guide, see [AGENTS.md](AGENTS.md).

## Current state (2026-12-10)

- **Version:** 2.2.0, versionCode 20200, versionName `2.2.0-oss`.
- **Installed on Michael's phone:** 2.1.0-oss is currently installed and already connected. The 2.2.0 install is in progress (the Build agent is building/signing it; the Install agent installs it).
- **Signed APK:** `dist\PowerShell-Connect-2.2.0.apk` (SHA-256 to be filled in from the built APK).
- **GitHub Release:** v2.2.0 (to be created by the GitHub agent), asset `PowerShell-Connect-2.2.0.apk`. v2.1.0 is already live.
- **HEAD:** `419fe450` was the branch HEAD before the 2.2.0 work (2.1.0 release point). Update this line when the 2.2.0 commits land.

## What 2.2.0 adds: five terminals

- The app has five independent terminals: "Windows" (the original, terminal #1) plus "Windows 2", "Windows 3", "Windows 4", "Windows 5". All point at the same PC (100.76.198.53:2222 over Tailscale) with the same key.
- Each is a fully independent SSH session (own connection, screen, scrollback). They can be used separately or simultaneously without overlap.
- **Implementation** — `BridgeActivity.kt` (only file changed, 257 -> 280 lines, +23). Call site (line ~137, in `lifecycleScope.launch` in `onCreate`): `if (host != null) { ensureFiveTerminals(); migrateLayout(host); open(host) }` — duplication runs on launch after the host is loaded/recovered, before `open(host)`. New function `ensureFiveTerminals()` (lines 234-255): gets all hosts, finds the source nicknamed "Windows" (returns if none), gets its KnownHosts, then for n in 2..5 creates "Windows N" via `hosts.duplicateHostSettings(source.id, source.copy(nickname = "Windows N"))` ONLY if that nickname does not already exist (idempotent), and copies the source's KnownHost entries via `saveKnownHost` (so no host-key verification prompt). Uses only existing `HostRepository` methods (`getHosts`, `duplicateHostSettings`, `getKnownHostsForHost`, `saveKnownHost`). The original "Windows" host is **never renamed** (the Room host-recovery fallback in `BridgeActivity.kt` prefers a host nicknamed "Windows"; renaming it would break the recovery path) and is never modified. Five sessions inside the one app, not five apps - the Copy All button and the custom keyboard work in every terminal.
- **Connection method unchanged** — still SSH over Tailscale to the same PC. The terminals work from any country as long as Tailscale is connected on both the PC and the phone. No extra setup, no new ports, no new keys.
- **Resource-efficient** — at most four small Host rows plus their KnownHost rows, created once on first launch of 2.2.0. No extra keys, no background work, no polling. A terminal only uses resources (an SSH session, memory, CPU) when it is opened and used.

## Hard acceptance criteria

1. Same signer as installed 2.1.0: `C:\ProgramData\QrPowerShellConnect\android-release.p12` (SHA-256 c58d3d58582a080da7aea1bc9e6edd849c6ab7184d61e15a7b333646e060d420, verified == installed APK signer). Never regenerate.
2. versionCode strictly > 20100 (target 20200, versionName 2.2.0). Fixed versioning lives in `android-app/app/build.gradle.kts`.
3. The original "Windows" host is untouched (same ID, same nickname). The five terminals appear in the host list.
4. Each of the five terminals opens an independent terminal (own prompt/scollback); a command run in one does not appear in another. All five can be connected at once.
5. All changes pushed to GitHub and verified (ls-remote). GitHub Release v2.2.0 with the downloadable APK.

## Verification (pending - the Verify agent's job)

- Host list shows five terminals (Windows + Windows 2-5).
- Each terminal opens on its own; run a distinct command in each and switch back to confirm no output leaks between them.
- All five connected at once; switching between them keeps each session intact.
- No host-key prompt appears when opening Windows 2-5 for the first time.

## Build / sign / install

Same as 2.1.0 (see [AGENTS.md](AGENTS.md)): `windows\Build-NativeApp.ps1 -Action Release` with explicit `-JavaHome` (scoop Temurin 17), `-SdkRoot` (scoop android-clt), `-GradleHome` (`F:\backup\java\gradle-home`). Release signs with the p12 from the state root automatically. Verify the signature BEFORE installing (`apksigner verify --print-certs`: DN `CN=PowerShell Connect, OU=Local Open Source Build`, SHA-256 `c58d3d58...`; `aapt2` package `org.qrbridge.powershell`, versionCode 20200, versionName 2.2.0-oss). Install with `adb install -r` (same-signature in-place update preserves app data and pairing - do not uninstall).

## Ground rules

Never reboot the PC, never touch Claude processes, installs only on F:, no popups on his screens, no host-heavy work while a game session is live, truthful reporting, never push force, never amend the snapshot commit (`8579c6c`).
