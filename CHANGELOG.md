# Changelog

## 2.2.0 - 2026-12-10

- **Five terminals:** the app now has five independent terminals - "Windows" (the original) plus "Windows 2", "Windows 3", "Windows 4", "Windows 5" - all connected to the same PC over Tailscale. Each is a fully independent SSH session (own connection, screen, scrollback), so they can be used separately or all at once without overlapping. Switch between them from the host list; the ones left open stay connected in the background. Five sessions inside the one app, not five apps - the Copy All button and the custom keyboard work in every terminal.
- **Created automatically:** the four extra terminals are created once, the first time 2.2.0 opens, by duplicating the "Windows" host (`HostRepository.duplicateHostSettings`) and copying its saved server key, so no host-key prompt appears. Idempotent - existing terminals are never duplicated again, and the original "Windows" host is untouched.
- **Works from anywhere:** all five terminals use the same SSH-over-Tailscale connection as the first terminal, so they work from any country as long as Tailscale is connected on both the PC and the phone. No extra setup.
- **Resource-efficient:** at most four small host records (plus their saved server keys) created once; no extra keys, no background work, no polling. A terminal only uses resources when it is opened and used.
- Signed with the original release key (SHA-256 `c58d3d58...`), versionCode 20200, versionName 2.2.0-oss. Same-signature in-place update preserves app data and pairing.

## 2.1.0 - 2026-12-10

- **Copy All button:** one tap in the terminal top bar copies the entire terminal — beginning to end of the scrollback — to the Android clipboard, with a "Terminal copied to clipboard" confirmation. (`ConsoleScreen.kt`: `copyAllTerminalContent` via `selectAll()` + `copySelection()`.)
- **Already connected after updating:** the app recovers its saved connection automatically. If the `host` preference is missing or unparseable, it looks up the existing Host in the Room database (prefers a host nicknamed "Windows"), saves the ID back, and opens it. The pairing screen only appears if the phone genuinely has no saved host — no re-pairing after an in-place update.
- **Full custom keyboard restored:** `TerminalKeyboard` calls `BridgeKeyboard` again (2.0.11 behavior) instead of the upstream configurable keyboard grid, so the two-row key bar (Esc, Tab, Ctrl, Alt, Shift, ^C/^S/^X, arrows, Home/End, PgUp/PgDn, more-keys sheet with nano, PowerShell, F1–F12 and symbols) is back.
- Signed with the original release key (SHA-256 `c58d3d58...`), versionCode 20100, versionName 2.1.0-oss. Same-signature in-place update preserves app data and pairing.

## 2.0.2 - 2026-10-30

- SSH liveness probe: on open, on return to the app and every 45 s while visible, a request that gets no reply within 10 s drops a frozen or half-open link and redials automatically.
- Two-row key bar (Esc, Tab, Ctrl, Alt, Shift, ^C/^S/^X, arrows, Home/End, PgUp/PgDn), plus a `⋯` sheet with nano, PSReadLine, F1–F12 and symbol keys.
- Larger default font and terminal layout tuned for nano and full-screen tools.
- New adaptive icon (light/dark/monochrome, every launcher shape) and matching notification icon.
- `Repair-Bridge.ps1` now also re-enables and restarts a stopped or disabled Tailscale service, starts sshd after a mesh outage, and restarts sshd when its Tailscale listener is missing.
- sshd config: `AllowUsers` is written from a single normalised lowercase account name.
- Beautiful README, screenshots and release assets (APK, PC setup zip, SHA256 sums).

## 2.0.1 - 2026-09-22

- Opening the native app requests an already-approved Tailscale VPN when the mesh is absent.
- Bound SSH TCP connection and key-exchange waits so automatic reconnect can recover.
- Preserve device pairing, Administrator PowerShell, the phone key panel and visible background sessions.
- Update QR script instructions for the native app; retain the optional Termux client.
- Add automated CI, explicit build-toolchain overrides and a Gradle distribution checksum.
- Record owner-confirmed reboots and independent host, phone and relay-network checks.

## 2.0.0

Initial native Android terminal based on ConnectBot, with pinned QR enrollment, Android Keystore protection, a phone keyboard, home shortcut and foreground-service notification.
