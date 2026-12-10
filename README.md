<div align="center">

<img src="docs/images/logo.png" alt="PowerShell Connect icon" width="128" height="128">

# PowerShell Connect

**Your PC's real Administrator PowerShell, in your pocket.**

A native Android terminal that opens straight into Windows PowerShell 5.1 on your PC, with your own profile loaded, from any network in the world, and reconnects by itself.

[![Latest release](https://img.shields.io/github/v/release/Michaelunkai/qr-powershell-connect?label=release&color=1f6feb)](https://github.com/Michaelunkai/qr-powershell-connect/releases/latest)
[![Download APK](https://img.shields.io/badge/download-APK-2ea043?logo=android&logoColor=white)](https://github.com/Michaelunkai/qr-powershell-connect/releases/latest/download/PowerShell-Connect-2.2.0.apk)
[![Windows 11](https://img.shields.io/badge/Windows-10%20%7C%2011-0078d4?logo=windows&logoColor=white)](#1-set-up-the-pc)
[![Android 7+](https://img.shields.io/badge/Android-7.0%2B-3ddc84?logo=android&logoColor=white)](#3-set-up-the-phone)
[![CI](https://github.com/Michaelunkai/qr-powershell-connect/actions/workflows/ci.yml/badge.svg)](https://github.com/Michaelunkai/qr-powershell-connect/actions/workflows/ci.yml)
[![License](https://img.shields.io/badge/license-MIT%20%2B%20Apache--2.0-blue)](#license)

[Download](#download) · [What's new in 2.2.0](#whats-new-in-220) · [What's new in 2.1.0](#whats-new-in-210) · [Quick start](#quick-start) · [Using it](#using-it) · [Troubleshooting](#troubleshooting) · [How it works](#how-it-works)

</div>

---

<table>
<tr>
<td width="33%" align="center"><img src="docs/images/terminal.png" alt="PowerShell prompt on the phone" width="260"><br><sub><b>Straight into your profile</b><br>Elevated PowerShell 5.1, profile loaded</sub></td>
<td width="33%" align="center"><img src="docs/images/nano.png" alt="nano running on the phone" width="260"><br><sub><b>Full-screen editors</b><br>nano with ^S / ^X one tap away</sub></td>
<td width="33%" align="center"><img src="docs/images/icons.png" alt="App icon in every Android shape" width="260"><br><sub><b>Adaptive icon</b><br>Every launcher shape, light and dark</sub></td>
</tr>
</table>

## What's new in 2.2.0

**Version 2.2.0** (versionCode 20200) is the current release. It keeps everything from 2.1.0 and adds five independent terminals - five sessions inside the one app, not five apps:

| | |
|---|---|
| **Five terminals** | The app now has **five terminals** - "Windows" (your original, terminal #1) plus "Windows 2", "Windows 3", "Windows 4", "Windows 5" - all connected to the same PC. Tap any of the five in the host list to use it. Each one is a fully independent SSH session (its own connection, screen, and scrollback), so you can use them separately or all at once without them overlapping. Switch between them by going back to the host list and tapping another - the ones you left stay connected in the background. |
| **Works from anywhere** | All five terminals connect over Tailscale to the same PC, so they work from any country, on any network, as long as Tailscale is connected on both the PC and the phone. No extra setup - they use the same connection your first terminal already uses. |
| **Light on resources** | The four extra terminals are just four small host records created once when the app opens (plus their saved server keys). No extra keys, no background work, no polling. A terminal only uses resources when you open and use it. |

The four extra terminals are created automatically the first time 2.2.0 opens - only if they are not already there - by duplicating your "Windows" host. Your original "Windows" terminal is untouched, and nothing about how you connect changes. The Copy All button and the custom keyboard work in every terminal, exactly as before.

## What's new in 2.1.0

**Version 2.1.0** (versionCode 20100) was the previous release. It kept everything from 2.0.11 and added three things:

| | |
|---|---|
| 📋 **Copy All button** | One tap in the top bar copies the **entire terminal** — beginning to end of the scrollback — to the Android clipboard, and shows "Terminal copied to clipboard". No more selecting text by hand. (The paste button is still right next to it.) |
| 🔁 **Already connected after updating** | The app recovers its saved connection automatically. After an in-place update, it opens straight into your terminal — no re-pairing, no QR, no link. The pairing screen only appears if the phone genuinely has no saved host. |
| ⌨️ **Full custom keyboard, restored** | The two-row key bar is the custom BridgeKeyboard again — Esc, Tab, Ctrl, Alt, Shift, ^C/^S/^X, arrows, Home/End, PgUp/PgDn, and the more-keys sheet (nano, PowerShell, F1–F12, symbols). It works exactly like the 2.0.11 key bar. |

## Why

Remote desktop apps are heavy, and generic SSH clients need setup, port forwarding and passwords. PowerShell Connect is built for a single job: **tap the icon and you're at your PC's admin prompt**.

| | |
|---|---|
| ⚡ **One tap** | Opens directly into the PC's shell. No host list, no login screen. |
| 🛡️ **Real admin shell** | Windows PowerShell 5.1 with a full Administrator token and your normal `$PROFILE`, not a restricted remote session. |
| 🌍 **Works anywhere** | Wi-Fi, mobile data, hotel networks. Traffic goes through your private [Tailscale](https://tailscale.com) network, with no ports opened on your router. |
| 🔁 **Heals itself** | Spots a dead connection within seconds and reconnects. The PC side repairs its own SSH listener and Tailscale every minute. |
| 📱 **Made for phones** | A two-row key bar (Esc, Tab, Ctrl, Alt, Shift, arrows, ^C/^S/^X) and a sheet of nano, PSReadLine and F-keys. |
| 🔐 **Paired with one QR** | The phone makes its own key inside Android Keystore. The PC's host key is pinned. Pairing QR codes expire and work only once. |

## Download

| Component | Get it |
|---|---|
| 📱 **Android app** (signed APK, 2.2.0) | [`PowerShell-Connect-2.2.0.apk`](https://github.com/Michaelunkai/qr-powershell-connect/releases/latest/download/PowerShell-Connect-2.2.0.apk) |
| 🔎 **APK SHA-256** | `1F1D93BDCEF4C44AEC853B3390665003C957D5AEE012D293371200D887E11C21` |
| 🖥️ **PC setup** (scripts) | In this repo: [`Setup.ps1`](Setup.ps1) and [`windows/`](windows/) |

All versions are on the [releases page](https://github.com/Michaelunkai/qr-powershell-connect/releases).

## Quick start

You need a Windows 10/11 PC, an Android phone (7.0 or newer) and a free [Tailscale](https://tailscale.com) account. Setup takes about ten minutes, once.

### 1. Set up the PC

Download this repo (on GitHub: **Code → Download ZIP**, or `git clone`) and open **Windows PowerShell as Administrator** in the repo folder, then run:

```powershell
Set-ExecutionPolicy -Scope Process Bypass -Force
.\Setup.ps1 -Distribution GitHubZipPreview -IngressPolicy MeshBind
```

This will:

- install Tailscale (if needed) and ask you to sign in once;
- install a Microsoft-signed OpenSSH server on port 2222, listening **only** on Tailscale and localhost;
- make Windows PowerShell the SSH shell, with key-only login for your account;
- register a hidden SYSTEM recovery task that keeps everything running after reboots and network changes;
- run a real loopback login and confirm it gets an Administrator token.

> [!TIP]
> On a healthy Windows install, plain `.\Setup.ps1` uses the built-in OpenSSH feature and a Tailscale-only firewall rule. The `GitHubZipPreview` + `MeshBind` mode shown above is the most robust option: it needs no Windows feature servicing and no firewall changes.

### 2. Make it last forever (two Tailscale settings)

These two settings are what keep it working after months away. Only you can change them.

1. **Turn off key expiry for the PC.** In the [Tailscale admin console → Machines](https://login.tailscale.com/admin/machines), open your PC's `⋯` menu and choose **Disable key expiry**. Otherwise the PC drops off your network when its key expires (about every 180 days).
2. **Make Tailscale an Always-on VPN on the phone.** Go to Android **Settings → Network & internet → VPN → Tailscale ⚙ → Always-on VPN: On**. Android can then never quietly stop Tailscale in the background.

### 3. Set up the phone

1. Install **Tailscale** from Google Play and sign in with the **same account** as the PC.
2. Download and install [`PowerShell-Connect-2.2.0.apk`](https://github.com/Michaelunkai/qr-powershell-connect/releases/latest/download/PowerShell-Connect-2.2.0.apk). Allow the install from your browser if Android asks.
3. Allow notifications when the app first opens. A small notification keeps your session alive in the background.

### 4. Pair once

On the PC (elevated):

```powershell
.\windows\Start-Pairing.ps1
```

In the app, tap **Scan QR** and point it at the code. That's it. From now on, the home-screen icon opens your PowerShell directly.

> **Updating?** Just install the new APK over the old one (`adb install -r`, or tap the downloaded APK). It is signed with the same key, so Android updates it in place and keeps your app data and pairing. Since 2.1.0, the app also recovers its saved connection on its own — you do **not** need to pair again after an update. Since 2.2.0, the update also creates your five terminals (Windows + Windows 2-5) automatically the first time the app opens.

## Using it

### The key bar

```
┌─────┬─────┬──────┬─────┬───────┬────┬────┬────┬───┐
│ Esc │ Tab │ Ctrl │ Alt │ Shift │ ^C │ ^S │ ^X │ ⌨ │
├─────┼─────┼──────┼─────┼───────┼────┼────┼────┼───┤
│  ←  │  ↓  │  ↑   │  →  │ Home  │End │PgUp│PgDn│ ⋯ │
└─────┴─────┴──────┴─────┴───────┴────┴────┴────┴───┘
```

- **Ctrl / Alt / Shift:** tap once for the next key only, or hold to lock (shown with `•`). Tap again to release.
- **^C** interrupts, and **^S / ^X** save and exit in nano.
- **⌨** shows or hides the phone keyboard.
- **⋯** opens the full key sheet:

| Section | Keys |
|---|---|
| **nano** | ^O Write · ^W Find · ^\ Replace · ^_ Go to line · ^K Cut · ^U Paste · M-U Undo · M-E Redo · M-A Mark · M-6 Copy · ^G Help · M-# Line numbers |
| **PowerShell** | ^R History search · ^L Clear · ⇧Tab Previous completion · ^Space Completion menu · ^D End of input · ^Z Undo · Ins · Del |
| **Function keys** | F1 – F12 |
| **Symbols** | <code>&#124; \\ / ~ - $ &#96; { } @ [ ] ' \" # &lt; &gt; &amp; ; %</code> |

### Everyday tips

- **Copy everything:** tap **Copy All** in the top bar to copy the whole terminal — scrollback included — to the clipboard. The paste button next to it pastes from the clipboard. (Ctrl+C sends an interrupt, not a copy.)
- Select terminal text to copy just that selection.
- Pair once with **Scan QR**, or paste a pairing link if the camera isn't handy.
- Leave the app whenever you like. The session keeps running in the background with a notification, and you come back to the same prompt.
- Run anything you would run at your desk: `nano`, `winget`, `git`, `Get-Service`, `Restart-Computer`, your own profile functions.

### Five terminals

The host list has five terminals, all connected to the same PC - five sessions inside the one app, not five apps:

- **Windows** - your original terminal (terminal #1).
- **Windows 2**, **Windows 3**, **Windows 4**, **Windows 5** - created automatically by 2.2.0.

Tap any one to open it. Each terminal is independent - its own connection, prompt, and scrollback - so a command you run in one never appears in another. To switch, go back to the host list and tap a different terminal; the ones you left stay connected in the background (with the usual notification) and you come back to exactly where you left them. You can have all five connected at once.

They all use the same connection your first terminal already uses (SSH over Tailscale to the same PC), so they work from anywhere - another country, another Wi-Fi network, mobile data - as long as Tailscale is connected on both devices. They are cheap: the extra terminals are just saved host records, created once, and a terminal only uses resources while you have it open. The Copy All button and the custom key bar work in every terminal.

## Reliability by design

```mermaid
flowchart LR
    subgraph Phone["📱 Phone"]
        A[PowerShell Connect] -->|liveness probe<br/>on open + every 45 s| A
    end
    subgraph Mesh["🔒 Tailscale (WireGuard)"]
        T((direct or<br/>relayed path))
    end
    subgraph PC["🖥️ Windows PC"]
        S[sshd :2222<br/>Tailscale + localhost only] --> P[powershell.exe<br/>Admin token + $PROFILE]
        R[Recovery task<br/>SYSTEM, boot + every minute] -.repairs.-> S
        R -.restarts.-> TS[Tailscale service]
    end
    A <-->|SSH, ED25519 key,<br/>pinned host key| T <--> S
```

| Failure | What happens automatically |
|---|---|
| Phone changes network (Wi-Fi ↔ mobile) | Tailscale moves the path and the app reconnects after a short grace period. |
| PC stops answering but TCP still looks open | The app's probe gets no reply within 10 s, drops the link and redials. Tested at about 25 s from freeze to fresh prompt. |
| PC reboots | The SSH service starts at boot with no user logged in. The recovery task re-binds the listener once Tailscale has its address. |
| Tailscale or sshd stopped or disabled | The recovery task re-enables and restarts them within a minute. |
| sshd crashes | Windows Service Control Manager restarts it after 5, 15 and 60 seconds. |
| App killed by Android | Opening the icon starts a fresh session with your profile. It even asks Tailscale to connect if the VPN is down. |

## Troubleshooting

| Symptom | Fix |
|---|---|
| `ECONNREFUSED` / "connection refused" | The PC's listener is down. Wait a minute for the recovery task, or run `.\windows\Repair-Bridge.ps1` as Administrator. Check with `.\windows\Test-Bridge.ps1 -Loopback`. |
| Connection times out | Make sure Tailscale is connected on **both** devices with the same account, and that the PC is awake (Settings → Power → Sleep: Never while plugged in). |
| Worked for months, then stopped | The PC's Tailscale key probably expired. Run `tailscale up` on the PC, then turn off key expiry (step 2 above). |
| Stops working when the phone is idle | Turn on Always-on VPN for Tailscale, and set both apps' Battery usage to **Unrestricted**. |
| "Host key changed" warning | The PC's SSH host key changed (for example after a reinstall). Pair again with `Start-Pairing.ps1`. |
| After updating, the app shows the pairing screen | This should not happen — the update keeps your saved connection. If it does, the saved host is genuinely gone; pair again with `Start-Pairing.ps1` (step 4). |
| The key bar looks wrong or keys are missing | Make sure you are on 2.1.0 (the custom key bar was restored in 2.1.0). Reinstall the 2.1.0 APK from the releases page. |
| Need to remove a phone | `.\windows\Revoke-Key.ps1 -PublicKey '<the phone key>'` |
| Uninstall everything from the PC | `.\windows\Uninstall-Bridge.ps1` rolls back exactly what setup changed. |

| Only one terminal in the host list | Make sure you are on 2.2.0 - the extra terminals (Windows 2-5) are created automatically the first time 2.2.0 opens. If they are still missing, reinstall the 2.2.0 APK from the releases page. |
Logs are in `%ProgramData%\QrPowerShellConnect\` (`operations.log`, `recovery.log`, `sshd.log`) and in `%ProgramData%\ssh\logs\`.

## How it works

```mermaid
sequenceDiagram
    autonumber
    participant W as Windows (Start-Pairing)
    participant Q as QR code
    participant A as Android app
    W->>Q: One-time enrollment link + TLS pin (15 min)
    A->>Q: Scan
    A->>A: Generate ED25519 key in Android Keystore
    A->>W: Send public key over pinned TLS (Tailscale only)
    W->>W: Add key, delete QR, close listener
    A->>W: SSH :2222, pinned host key
    W-->>A: Administrator PowerShell with $PROFILE
```

| Part | Technology |
|---|---|
| Android app | Kotlin + Jetpack Compose, based on [ConnectBot](https://github.com/connectbot/connectbot) (Apache-2.0), sshlib/trilead SSH, Android Keystore |
| Transport | [Tailscale](https://tailscale.com) WireGuard mesh, direct or DERP-relayed |
| PC server | Microsoft Win32-OpenSSH (signature- and hash-verified), `DefaultShell` = Windows PowerShell 5.1 |
| Pairing | Python (`qrbridge.py`): single-use token, certificate-pinned TLS, bound to the Tailscale IP only |
| Self-healing | `Repair-Bridge.ps1` as a SYSTEM scheduled task, plus SCM failure actions |

### Repository layout

```
android-app/        Native Android app (Gradle, Kotlin/Compose)
windows/            PC install, pairing, repair, test, revoke and uninstall scripts
qrbridge.py         Pairing server and QR generator
Setup.ps1           One-command PC setup
android/            Legacy Termux client (optional)
docs/               Architecture, Android guide and validation records
tests/              Python unit tests
```

More detail: [architecture](docs/architecture.md) · [native Android guide](docs/NATIVE-ANDROID.md) · [validation records](docs/NATIVE-VALIDATION.md) · [security boundary](SECURITY.md) · [for agents / maintainers](docs/AGENTS.md)

## Build from source

```powershell
# Android APK (JDK 17 + Android SDK). Signing key is read from %ProgramData%, never from the repo.
windows\Build-NativeApp.ps1 -Action Release `
  -JavaHome  F:\backup\windowsapps\installed\scoop\apps\temurin17-jdk\current `
  -SdkRoot   F:\backup\windowsapps\installed\scoop\apps\android-clt\current `
  -GradleHome F:\backup\java\gradle-home
# -> dist\PowerShell-Connect-<version>.apk

windows\Build-NativeApp.ps1 -Action Test

# Python pairing tools
py -3 -m venv .venv; .\.venv\Scripts\python.exe -m pip install -e .
.\.venv\Scripts\python.exe -m unittest discover -s tests -v
```

## Security

- SSH accepts **public keys only** for one named Administrators account, on port 2222, bound to Tailscale and localhost. Nothing is exposed to the internet or your LAN.
- The phone's private key never leaves Android Keystore. The PC's host key is pinned during pairing.
- Pairing QR codes are single-use administrator capabilities that expire. Treat one like a password until it's used.
- Agent, TCP and X11 forwarding are disabled. There is no password or keyboard-interactive login.

See [SECURITY.md](SECURITY.md) for the full boundary and how to report issues.

## License

Host tools: [MIT](LICENSE). Android app: Apache-2.0 (ConnectBot-derived). See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

<div align="center"><sub>Made for people who want their own PC's shell, everywhere.</sub></div>

---

## Key material map (where everything lives and how to restore)

All of the connection and signing material lives in one folder on the PC:
**`C:\ProgramData\QrPowerShellConnect`** (the \"state root\"). Nothing here is in the git repo, by design - the repo documents locations, never secret contents.

| What | Where | Notes |
|---|---|---|
| Phone's public key (copy) | `native-device-public-key.txt` in the state root | Public half of the phone's Ed25519 key. The private half never leaves the phone: it is wrapped by Android Keystore alias `powershell-connect-wrapping-v1` inside the app. |
| `authorized_keys` | `authorized_keys` in the state root | Which phone keys the bridge sshd accepts. The sshd is `C:\Program Files\QrPowerShellConnect\OpenSSH-Win64\sshd.exe`, port **2222**, user `Admin`. Pairing (qrbridge.py) appends the phone's key here automatically. |
| Connection metadata | `native-connection.json` in the state root | Host/port/user the phone connects with. Also pushed onto the phone by `windows\Configure-NativeApp.ps1`. |
| App signing key | `android-release.p12` + `android-signing.json` (its password) in the state root | Signs every release APK. **Back these two files up somewhere off this PC.** Without them, Android refuses updates over the installed app; every phone must uninstall (losing its key) and re-pair. Never regenerate this key. |
| Last known-good APK | `PowerShell-Connect-2.2.0.apk` in the state root | The build that is installed and working. |
| Bridge install state | `installation.json` in the state root | Port 2222, user Admin, Tailscale mesh IP, ingress policy. |
| Active pairing QR | `pairing.txt` + `pairing.png` in the state root | Exists only while a pairing window is open. |
| Source code | `github.com/Michaelunkai/qr-powershell-connect` | Active work branch: `upgrade/2.1.0`. |

### Reconnect a phone (the whole recovery, start to finish)

1. On the PC, run `windows\Start-Pairing.ps1` as Administrator from this repo. It prints a QR (PNG at `C:\ProgramData\QrPowerShellConnect\pairing.png`). If port 8443 is busy (for example tailscaled holds it), the script automatically falls back to a free port in 9443-9452, or pass `-Port <port>`.
2. On the phone, install the APK from the state root if needed, open PowerShell Connect, and scan the QR.
3. Pairing generates a fresh key on the phone, sends its public half to the PC, and the bridge adds it to `authorized_keys` by itself. No manual key copying is ever needed.
4. If pairing fails, check `enrollment.log` and `pairing-error.log` in the state root.

> **Note:** you only need this flow for a **new** phone or if the saved host is genuinely gone. After an ordinary update (2.1.0+), the app recovers its saved connection on its own — see [What's new in 2.2.0](#whats-new-in-220) · [What's new in 2.1.0](#whats-new-in-210).

### Build an update APK

Android Studio is no longer installed; the working toolchain is the portable one:

```powershell
windows\Build-NativeApp.ps1 -Action Release `
  -JavaHome  F:\backup\windowsapps\installed\scoop\apps\temurin17-jdk\current `
  -SdkRoot   F:\backup\windowsapps\installed\scoop\apps\android-clt\current `
  -GradleHome F:\backup\java\gradle-home
```

The script uses the existing `android-release.p12` from the state root. If the key or its password file is missing, restore them from the protected backup. The script does not generate replacements. Keep `versionCode` increasing (2.1.0 = 20100); Android rejects a lower version as an ordinary in-place update. Do not uninstall to work around an update failure, since uninstalling removes the app data and its Keystore key.
