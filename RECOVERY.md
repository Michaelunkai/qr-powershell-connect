# RECOVERY: PowerShell Connect 2.0.11 source recovery (2026-12-09)

## What happened

Development from 2.0.3 through 2.0.11 happened in a working clone on the E:
drive (E:\study-relocated\projects\automation\remote\terminal\qr_powershell_connect)
which was lost. GitHub HEAD still pointed at 2.0.2 (commit 0285082). The
installed APK survived at C:\ProgramData\QrPowerShellConnect\PowerShell-Connect-2.0.11.apk
(built 2026-12-04 04:09 by windows\Build-NativeApp.ps1, Gradle ossRelease, R8
minify). This commit reconstructs the 2.0.11 source tree from that APK.

## APK ground truth (from decompilation)

- package: org.qrbridge.powershell
- versionCode 20011, versionName 2.0.11-oss, compileSdk 37
- app_name: "PowerShell Connect", launcher icon @mipmap/icon
- R8 minified but did NOT obfuscate app classes (real names survive)

## How it was reconstructed

1. Decompiled the APK with jadx 1.5.3 (3271 classes, 25 decompile errors -
   normal for R8 output).
2. Name-level analysis: 305 hand-written (non-generated) classes in the APK.
   286 of them match upstream connectbot main @ 38d6d452 (2026-12-03 22:08 IST,
   the last upstream commit before the 2.0.11 build) plus termlib (upstream
   catalog pins org.connectbot:termlib:0.3.15) by class/file-stem name.
3. android-app/ was replaced with upstream connectbot @ 38d6d452, then
   re-branded to PowerShell Connect: applicationId org.qrbridge.powershell,
   fixed versionCode 20011 / versionName 2.0.11 (replacing upstream's
   git-tag app-versioning), app_name "PowerShell Connect", launcher icons and
   bridge_icon drawables from the 2.0.2 fork, oss/google flavors kept.
4. The 19 custom PowerShell-Connect classes were copied from the decompiled
   output into app/src/main/java/org/connectbot/... with a
   RECONSTRUCTED-FROM-APK header in every file. Hilt/KSP-generated classes
   were excluded.

## The 19 reconstructed custom classes

org.connectbot.bridge: BootReceiver, BridgeActivity (+BridgeActivityKt),
  BridgeEnrollment, BridgeKeyboardKt, BridgeKeyVault, BridgePortProbe,
  BridgeTicket, ReconnectDelay, TailscaleStartup
org.connectbot.service: FontSizeChangedListener, KeyDispatcher
org.connectbot.di: IoDispatcher
org.connectbot.transport: JumpHostProxyData, StreamSocket, TrackingProxyData
org.connectbot.logging: LogcatTree
org.connectbot.simplesocks: Socks5Server
org.connectbot.ui: PreviewScreen
org.connectbot.ui.screens.portforwardlist: PortForwardEditorDialogKt

## Marking (per Michael's instruction)

Every file reconstructed from the APK carries this header:
"RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3
DECOMPILATION ... This file is decompiled Java output, NOT the original
source." Decompiled output is never presented as the original source.

## Known gaps and caveats

- The 286 upstream-matched classes are matched by NAME only. Hand edits made
  inside upstream files between 2.0.2 and 2.0.11, if any existed, are not
  recoverable by this method; this tree assumes upstream content for them.
- The 19 reconstructed classes are decompiled Java. They faithfully document
  the recovered logic but are not guaranteed to compile as-is; porting them
  to clean Kotlin is follow-up work.
- The base APK contains no mosh classes (mosh is an upstream dynamic feature,
  delivered outside the base APK) and no ctap2 classes (R8 stripping vs
  deliberate exclusion cannot be distinguished from the APK alone). Upstream
  module wiring was kept.
- Phone-side verification via ADB was unavailable (no device route);
  the APK manifest and build-2.0.11.log are the version evidence.
- Intermediate states 2.0.3-2.0.10 are unrecoverable; only the 2.0.11
  endpoint was reconstructed.

Build evidence: C:\ProgramData\QrPowerShellConnect\build-2.0.11.log,
build-2011.cmd on the build host. Working files: F:\qpc-recovery\ (jadx-out,
upstream clones, analysis lists).
