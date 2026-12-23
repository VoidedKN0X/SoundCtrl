# SoundCtrl

**One private app for your JBL headphones, earbuds and speakers, in place of JBL Headphones and JBL Portable.**

[![Latest release](https://img.shields.io/github/v/release/VoidedKN0X/SoundCtrl?label=download)](https://github.com/VoidedKN0X/SoundCtrl/releases/latest) ![Android 15+](https://img.shields.io/badge/Android-15%2B-3DDC84?logo=android&logoColor=white) [![License: GPL-3.0](https://img.shields.io/badge/license-GPL--3.0-blue)](LICENSE) ![Telemetry-free](https://img.shields.io/badge/telemetry-none-brightgreen) [![Sponsor](https://img.shields.io/badge/sponsor-GitHub-ea4aaa?logo=githubsponsors&logoColor=white)](https://github.com/sponsors/VoidedKN0X)

SoundCtrl finds your JBL devices over Bluetooth, shows their battery and firmware, and changes their settings: noise cancelling, Ambient Aware and TalkThru, touch gestures, auto power-off, voice prompts and feedback tones, PartyBoost and Auracast. It can check Harman's public file server for new firmware and install it on supported models. No account, no JBL cloud, no analytics, and it goes online only when you tap **Check for update**.

Part of the [Ctrl series](#the-ctrl-series) by VKNXWorks.

> **Status: early.** SoundCtrl was built from how the official JBL apps talk to the devices, and has only been tried on one real device so far (Tested on: JBL Tour Pro 3, for connecting and reconnecting, battery, firmware version, noise control, auto power-off, auto play/pause and find my buds). Everything else, including the newer Tour Pro 3 settings and firmware writing, is untested. Please report what works and what doesn't on your model.

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/VoidedKN0X/SoundCtrl"><img src=".github/assets/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a>

## Screenshots

<p>
<img src=".github/assets/screenshots/1-earbuds.png" width="200" alt="Earbuds">
<img src=".github/assets/screenshots/2-earbuds-settings.png" width="200" alt="Earbuds settings">
<img src=".github/assets/screenshots/3-speaker.png" width="200" alt="Speaker">
<img src=".github/assets/screenshots/4-devices-light.png" width="200" alt="Devices light">
</p>

## Features

- **Your devices in one list:** headphones, earbuds and speakers, remembered on this phone with their model, firmware and last battery level. **Look for devices** finds JBL devices nearby.
- **Battery:** the speaker's level, or left and right earbud and the case where the device reports them, with a charging mark.
- **Headphones and earbuds (2024-2025 models, "protocol 4"):** noise control (off, noise cancelling, Ambient Aware, TalkThru), touch gestures for each tap and swipe the device reports, auto power-off and voice prompts.
- **Airoha earbuds and headphones (Tour Pro 3, Live Buds 3, Tune 770NC, Live Free 2, …):** connected over classic Bluetooth like the JBL app does. Battery of each earbud and the case with a charging mark, noise control (off, noise cancelling, Ambient Aware, TalkThru), auto power-off, auto play/pause when you take an earbud out, and ringing a lost earbud. Which of these show depends on the chip inside; the rest stays **Needs confirming**.
- **JBL Tour Pro 3, extra:** touch controls per earbud (Ambient sound, Volume, Playback or None, as in the JBL app), voice prompts (off, tones or spoken), adaptive noise cancelling, spatial sound (off, fixed, head tracking), Hi-Res audio (LDAC), Voice Aware with its level, and Smart Talk. Read from the earbuds and not tested on a real Tour Pro 3 yet. EQ stays **Needs confirming**.
- **Older headphones:** battery, firmware and noise cancelling on/off.
- **Speakers:** rename, feedback tones, PartyBoost, Auracast on/off, stereo channel (left, right or both), Find (plays a sound), and Indoor/Outdoor sound on the BoomBox.
- **Firmware update:** **Check for update** asks Harman's public file server for your model; the download is checked against its MD5. You can also install a file you have, if you give its MD5 and version. Only newer firmware is installed, on a charged (50 % or more) and idle device, with progress, Stop and continuing where it stopped. A download that breaks off is retried by itself and can be resumed: only the missing part is fetched again.
- **Noise control tile** for Quick Settings, if you add it (edit your Quick Settings and drag it in): each tap goes to the next mode on your last headphones: noise cancelling, Ambient Aware, TalkThru. SoundCtrl connects only when you tap and lets go again afterwards; with the app lock on, the tile opens the app instead.
- **Settings file:** export SoundCtrl's settings to a file and import them again (no devices, no addresses, nothing of the app lock).
- **Honest about gaps:** anything whose exact commands couldn't be established for your model shows as **Needs confirming on your device** and is switched off. SoundCtrl never sends guessed commands.
- **App lock** with its own PIN and optional fingerprint unlock, and **Hide in screenshots** / **Hide in recent apps** (all off until you turn them on).
- **In English, Dutch, French or German:** SoundCtrl follows your phone's language. With the phone set to Dutch it is in Dutch (written for Flanders, informal "je"), set to French it is in French (formal "vous", as Android itself), set to German it is in German (informal "du"); otherwise English. You can also pick one of these for SoundCtrl alone under Android's Settings > Apps > SoundCtrl > Language. Model names, units and technical terms stay as they are.
- **Ctrl / Pulse look**, shared by every Ctrl app: dark and light, high contrast, one accent colour per app (or your wallpaper's), your phone's own font and JetBrains Mono.

Not part of SoundCtrl: PersoniFi, JBL or Harman accounts and cloud features, product pictures, Spotify and light-show features, and per-app EQ.

## Which devices

SoundCtrl knows every model in the JBL apps' own lists (about 160). What it can do depends on how the device is controlled:

| Devices | Settings | Firmware update |
| --- | --- | --- |
| Speakers on the older protocol (Flip 5/6, Charge 5/6, Pulse 4/5, Xtreme 3/4, BoomBox 2/3, GO 4, Clip 5, …) | Rename, feedback tones, PartyBoost or Auracast, channel, Find | Check and install (untested) |
| Newer speakers (GO 5, Xtreme 5, Grip, BoomBox 4, Pulse 6, Clip 6, Charge/Flip Essential 3 SE) | Rename, feedback tones, Auracast | Check and install (untested) |
| Older speakers (Charge 3/4, Flip 4, Pulse 3, Xtreme 2, BoomBox 1, Flip 3, Xtreme) | As above where the protocol matches | Check only: "Update from this app isn't available for this model yet" |
| 2024-2025 headphones and earbuds (Tour One M3/M4, Tour Pro 4, Live 680NC/780NC, Live Buds/Beam/Flex 4, Tune 530BT, Tune/Wave/Vibe 3, Endurance, …) | Noise control, gestures, auto-off, voice prompts | Check and install (untested) |
| Airoha earbuds and headphones (Tour Pro 3, Live Buds 3, Tune 770NC, Live Free 2, Reflect Aero, …) | Depends on the chip SoundCtrl reads from the device. AB1568/AB158x chips (the Tour Pro 3's family): battery (left, right, case), noise control, auto power-off, auto play/pause, find my buds. Tour Pro 3 also: touch controls, voice prompts, adaptive noise cancelling, spatial sound, Hi-Res (LDAC), Voice Aware, Smart Talk (untested); EQ needs confirming. AB155x chips: battery and find my buds. AB1562 chips and the Quantum 910 family: firmware only. Only the Tour Pro 3's basics were confirmed on a real device; the rest is untested | Check only: not available yet |
| Other BES and Realtek headphones and earbuds | Battery, firmware; ANC on/off on some | Check only: not available yet |
| Everest / Reflect Aware (Avnera) | Not available | Not available |

[PROTOCOL.md](PROTOCOL.md) has the details, model by model and feature by feature, and marks what was verified in the JBL apps' code and what is inferred.

## Requirements

- Android 15 or newer, on a 64-bit ARM phone (nearly every phone from the last several years), with Bluetooth Low Energy.
- Works on any Android ROM as a normal app: stock Android, LineageOS, GrapheneOS, CalyxOS, /e/OS and the phone makers' own systems. It doesn't need root.
- **Google-free and de-Googled:** no Google Play services, Firebase or other Google libraries, and the app never contacts Google.

## Install

1. Open the [latest release](https://github.com/VoidedKN0X/SoundCtrl/releases/latest) on your phone, scroll down to **Assets** and tap the file that ends in `.apk` (for example `SoundCtrl-v0.1.0.apk`). The "Source code" zip and tar.gz files are not the app; you don't need them.
2. Open it on your phone. Android may ask you to allow installing apps from your browser or file manager.
3. Updates install over the old version. Your settings and device list are kept.

**Automatic updates:** on your phone, tap the Obtainium button above. Install [Obtainium](https://github.com/ImranR98/Obtainium) first; the button adds SoundCtrl and installs every new release for you. If the button doesn't open the app, add `https://github.com/VoidedKN0X/SoundCtrl` in Obtainium by hand.

## Is it safe to install?

- **Open source.** All of SoundCtrl's code is in this repo, under the GPL-3.0 licence. Anyone can read it.
- **Built by GitHub, not on a personal computer.** Every release on the Releases page is built by [the build workflow](.github/workflows/build.yml) on GitHub Actions, straight from the code in this repo. Each build also checks the app's permissions and that it has no Google libraries. The signing key is kept away from the build: one job builds the APK without any secrets, and a separate job that runs no code from this repo signs it and checks the signature against the fingerprint below.
- **Always signed with the same key.** Android refuses to install an update signed with a different key over SoundCtrl. The SHA-256 fingerprint of SoundCtrl's signing certificate is:

  ```
  C2:16:33:34:A0:D0:CB:B4:EA:DA:35:AF:5B:FD:0D:6B:BB:16:DB:C1:2D:6B:FD:21:75:C3:54:A9:25:75:08:33
  ```

  Advanced users can check it with [AppVerifier](https://github.com/soupslurpr/AppVerifier).

**Check a download.** Every release is built and published by GitHub Actions, never on a personal computer:

- The release notes end with the APK's **SHA-256** checksum. Compare it with `sha256sum SoundCtrl-vX.Y.Z.apk` (or `Get-FileHash` on Windows).
- Each release APK has a signed **build provenance attestation**. With the [GitHub CLI](https://cli.github.com/), `gh attestation verify SoundCtrl-vX.Y.Z.apk -R VoidedKN0X/SoundCtrl` proves it was built by this repo's workflow from the tagged commit.
- The signing-certificate fingerprint above stays the same for every release.

**Permissions.** SoundCtrl has **no location permission**.

| Permission | What SoundCtrl uses it for |
| --- | --- |
| Nearby devices (Bluetooth scan, flagged "never for location") | Finding JBL devices. Android can't use it to work out where you are. |
| Nearby devices (Bluetooth connect) | Talking to your JBL devices, over Bluetooth Low Energy or, for Airoha earbuds such as the Tour Pro 3, over classic Bluetooth (the same permission covers both). |
| Internet | Only **Check for update** and the firmware download, from Harman's public file server, when you tap them. Every other address is refused in the code. |
| Foreground service (connected device) | Keeping a firmware update going, with its notification. Only during an update. |
| Notifications | The update progress notification. |
| Use biometric hardware | Optional fingerprint unlock for the app lock. |
| Hide other apps' floating windows over the PIN screen | While the lock or PIN screen is showing, other apps' floating windows are hidden over it. |
| App-internal broadcasts (`com.vknxworks.soundctrl.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`) | Added by AndroidX so that only SoundCtrl itself can send to its own internal receivers. |

See [Privacy](#privacy) for what happens to your data.

## Getting started

- **Allow nearby devices** when asked, and turn Bluetooth on.
- **Look for devices:** switch your JBL device on. Headphones already paired with the phone show up straight away. Tap one to connect.
- **A device:** battery and firmware at the top, then its settings. **Refresh** reads everything again, **Disconnect** frees it for another phone.
- **Reconnecting:** while SoundCtrl is open it stays with the device you opened. If the connection drops (earbuds back in the case, Bluetooth switched off, out of range), the device page shows **Reconnecting…** and SoundCtrl tries again after 2, 5 and 10 seconds and then every 30 seconds, and at once when your phone connects to the device again. If a device can't be reached when you open it, SoundCtrl waits and connects as soon as your phone connects to it. Only **Disconnect** stops this. Nothing runs in the background: when SoundCtrl is closed it doesn't try.
- **Firmware update** (on the device page): **Check for update**, then **Download**, then **Install**. Read the warning first: firmware writing has not been tested on a real device yet.
- **Settings** (profile picture): **Reconnect to the last device** opens the last device when SoundCtrl starts, and waits for it if it isn't connected to your phone yet (for earbuds: take them out of the case); forget devices, privacy and the settings file.

Close the JBL app on other phones first: a device usually talks to one app at a time.

## Firmware updates

- **Check for update** sends one anonymous HTTPS request to Harman's public file server (`storage.harman.com` or `appstorage.onecloud.harman.com`). The address contains only your model's product id (for example `…/ota/2101/ota_config.json`). Nothing else about you, your phone or the device is sent.
- The image is downloaded from the same server and must match the MD5 the server gives. If the connection drops, SoundCtrl tries again by itself up to three times, each time asking only for the part that's still missing (an HTTP range request, with `If-Range` so a file that changed on the server is fetched whole). After that, **Resume download** carries on from where it stopped. The part already received is kept in memory only, never on disk, so closing SoundCtrl starts the download over. A file you load yourself must match the MD5 you type in, and you give its version, so SoundCtrl can refuse anything that isn't newer.
- Before sending, SoundCtrl checks: the version is newer than the device's, every battery is at 50 % or more, and (speakers) nothing is playing and the speaker isn't in a PartyBoost, Auracast or stereo group.
- The transfer runs with a notification and can be stopped. The device decides what to ask for next, so after a stop or a dropped connection the next attempt continues where it stopped. The device checks the image (CRC or signature) before it switches to it.
- **Not tested on a real device yet.** The confirm dialog says so too. If in doubt, use the JBL app for updates until someone has confirmed your model.
- Some chip families (Airoha, the BES update library, Harman's older update manager, Avnera) aren't supported for writing: SoundCtrl shows "Update from this app isn't available for this model yet" and only checks the version.

## App lock

Turn the app lock on under **Settings > Privacy and security > App lock**. It's off until you turn it on.

- **Its own app PIN** of at least 6 digits, separate from your phone's screen lock. Very obvious PINs such as 111111 or 123456 are refused.
- **Unlock with fingerprint** (optional) only accepts strong biometrics, checked by the phone's secure hardware. The PIN is still needed after the phone restarts and at least every 72 hours.
- **The PIN is never stored.** It's stretched with 600,000 rounds of PBKDF2 and mixed with a key held in the phone's secure hardware.
- **Wrong PINs:** after 5 tries you wait 30 seconds, doubling up to 15 minutes. Restarting the app or the phone, or changing the clock, doesn't skip the wait.
- **Forgot your PIN?** It can't be recovered. The lock screen offers to forget SoundCtrl's device list, reset its settings and turn the lock off, after you confirm with your phone's own screen lock (PIN, pattern, password or fingerprint) if it has one, so someone holding your unlocked phone can't simply reset it. Nothing on your devices changes.
- **A firmware update keeps going** when the app locks.

## Privacy

**Telemetry-free.** SoundCtrl has no analytics, crash reporting, usage stats or tracking of any kind, and no account.

- **Online only on request.** The only network traffic is **Check for update** and the firmware download, both when you tap them, both to Harman's public file server over HTTPS. The request contains only the model's product id. In code, SoundCtrl refuses every host except `storage.harman.com` and `appstorage.onecloud.harman.com`, allows HTTPS only, trusts only the phone's system certificates and follows redirects only within those two hosts. CI checks that the APK has no other network or location permission.
- **Bluetooth only for your devices.** Scanning looks only for JBL adverts (Harman's Bluetooth company ids and service data) and paired devices whose name contains "JBL". The scan permission is flagged "never for location".
- **Stays on the phone:** the list of your devices (name, Bluetooth address, model, last firmware and battery) and the settings live in SoundCtrl's private storage. The device list is also encrypted there (AES-256-GCM, with a key protected by the phone's secure hardware); the settings are not. Android backups don't include them, and SoundCtrl is left out of Android's cloud backup and its phone-to-phone transfer.
- **No JBL cloud:** no sign-in, no PersoniFi, no product pictures, no app configuration downloaded from Harman.
- **Settings file:** holds only SoundCtrl's settings. Importing one can make SoundCtrl stricter (hide switches on, a shorter lock time) but never less private, and it never touches the app lock.
- The Support, Report a bug, Source code and Licence links on the You page open in your browser, only when you tap them.

## Security

Found a security problem? Please don't open a public issue: [report it privately](https://github.com/VoidedKN0X/SoundCtrl/security/advisories/new). [SECURITY.md](SECURITY.md) says what counts, which versions get fixes and how releases are built and protected.

## How SoundCtrl is made

SoundCtrl is a one-person project by VoidedKN0X (VKNXWorks). Much of the code is written with the help of AI (Claude, by Anthropic). I decide what the app does, review the changes and use the app myself. Every change is listed in the [changelog](CHANGELOG.md), and you can read every line of code here.

How the devices are controlled was worked out from the official JBL apps, for compatibility with devices you own; SoundCtrl contains no code or assets from them. [PROTOCOL.md](PROTOCOL.md) documents it. JBL and Harman are trademarks of their owners; SoundCtrl is not made or endorsed by them.

## Build from source

You need [Android Studio](https://developer.android.com/studio), or JDK 17 or newer and the Android SDK.

1. Clone the repo:
   ```bash
   git clone https://github.com/VoidedKN0X/SoundCtrl.git
   cd SoundCtrl
   ```
2. Build the app:
   ```bash
   ./gradlew assembleDebug
   ```
   On Windows, use `gradlew.bat assembleDebug`. `./gradlew testDebugUnitTest` runs the protocol tests.
3. The APK is in `app/build/outputs/apk/debug/`. Copy it to your phone and install it.

**Dependency verification.** Every library and build plugin download is checked against the sha256 checksums in `gradle/verification-metadata.xml`, and the build fails on any mismatch. When you change a dependency, a plugin or the Gradle version, run the **Dependency verification metadata** workflow (Actions tab, *Run workflow*), check the diff of the file it prints and commit it in the same push.

## Support the project

SoundCtrl is free and open source. If it's useful to you, you can support development on [GitHub Sponsors](https://github.com/sponsors/VoidedKN0X). Please report bugs and ideas with the [bug report and feature request forms](https://github.com/VoidedKN0X/SoundCtrl/issues/new/choose); reports of what works on your model are especially welcome. Starring the repo helps too.

Found a security problem? Please don't open a public issue; see [SECURITY.md](SECURITY.md).

## The Ctrl series

Native apps for self-hosted services and everyday tools, all with the same design. Most of them exist for Android and for Linux phones (postmarketOS / Phosh). The Android apps install from their Releases page or the [CtrlF-Droid](https://github.com/VoidedKN0X/CtrlF-Droid) F-Droid repo, the Linux apps with apk from the [Ctrl apk repository](https://github.com/VoidedKN0X/ctrl-apk).

| App | What it's for | Android | Linux |
| --- | --- | --- | --- |
| AdCtrl | Control your AdGuard Home DNS server | [AdCtrl](https://github.com/VoidedKN0X/AdCtrl) | [AdCtrl-Linux](https://github.com/VoidedKN0X/AdCtrl-Linux) |
| ArrCtrl | Radarr, Sonarr, Prowlarr, Bazarr, qBittorrent, autobrr and Cleanuparr in one app | [ArrCtrl](https://github.com/VoidedKN0X/ArrCtrl) | [ArrCtrl-Linux](https://github.com/VoidedKN0X/ArrCtrl-Linux) |
| AskCtrl | Chat with Claude, OpenAI and your own AI servers, with your own keys | [AskCtrl](https://github.com/VoidedKN0X/AskCtrl) | [AskCtrl-Linux](https://github.com/VoidedKN0X/AskCtrl-Linux) |
| AuthCtrl | Offline two-factor authenticator with an encrypted vault | [AuthCtrl](https://github.com/VoidedKN0X/AuthCtrl) | [AuthCtrl-Linux](https://github.com/VoidedKN0X/AuthCtrl-Linux) |
| BeamCtrl | TV remote for phones with an IR blaster | [BeamCtrl](https://github.com/VoidedKN0X/BeamCtrl) | – |
| BinCtrl | Waste collection calendar for Belgium, with reminders | [BinCtrl](https://github.com/VoidedKN0X/BinCtrl) | [BinCtrl-Linux](https://github.com/VoidedKN0X/BinCtrl-Linux) |
| CallCtrl | Phone app: dialer, call history and in-call screen | [CallCtrl](https://github.com/VoidedKN0X/CallCtrl) | – |
| CameraCtrl | Private camera with RAW (DNG) on every lens | [CameraCtrl](https://github.com/VoidedKN0X/CameraCtrl) | [CameraCtrl-Linux](https://github.com/VoidedKN0X/CameraCtrl-Linux) |
| ChatCtrl | Matrix chat client for matrix.org and self-hosted Synapse | [ChatCtrl](https://github.com/VoidedKN0X/ChatCtrl) | [ChatCtrl-Linux](https://github.com/VoidedKN0X/ChatCtrl-Linux) |
| ClockCtrl | Alarms, timers, stopwatch and world clock | [ClockCtrl](https://github.com/VoidedKN0X/ClockCtrl) | [ClockCtrl-Linux](https://github.com/VoidedKN0X/ClockCtrl-Linux) |
| ContactCtrl | Contacts: browse, edit, import and export | [ContactCtrl](https://github.com/VoidedKN0X/ContactCtrl) | – |
| CordCtrl | Unofficial, native Discord client | [CordCtrl](https://github.com/VoidedKN0X/CordCtrl) | [CordCtrl-Linux](https://github.com/VoidedKN0X/CordCtrl-Linux) |
| CraftyCtrl | Manage Minecraft servers on Crafty Controller | [CraftyCtrl](https://github.com/VoidedKN0X/CraftyCtrl) | [CraftyCtrl-Linux](https://github.com/VoidedKN0X/CraftyCtrl-Linux) |
| DateCtrl | Calendar for the calendars on your phone and your accounts | [DateCtrl](https://github.com/VoidedKN0X/DateCtrl) | [DateCtrl-Linux](https://github.com/VoidedKN0X/DateCtrl-Linux) |
| DiagCtrl | Offline phone tests and reports | [DiagCtrl](https://github.com/VoidedKN0X/DiagCtrl) | – |
| DocCtrl | Private, offline viewer for PDFs, e-books and comics | [DocCtrl](https://github.com/VoidedKN0X/DocCtrl) | [DocCtrl-Linux](https://github.com/VoidedKN0X/DocCtrl-Linux) |
| FilesCtrl | File manager with NFS, SMB, SFTP, FTP and WebDAV | [FilesCtrl](https://github.com/VoidedKN0X/FilesCtrl) | [FilesCtrl-Linux](https://github.com/VoidedKN0X/FilesCtrl-Linux) |
| FluxCtrl | Native Fluxer chat client with voice and video calls | [FluxCtrl](https://github.com/VoidedKN0X/FluxCtrl) | [FluxCtrl-Linux](https://github.com/VoidedKN0X/FluxCtrl-Linux) |
| FrigateCtrl | Watch and review your Frigate NVR cameras | [FrigateCtrl](https://github.com/VoidedKN0X/FrigateCtrl) | [FrigateCtrl-Linux](https://github.com/VoidedKN0X/FrigateCtrl-Linux) |
| GalleryCtrl | Private, offline gallery with an encrypted vault | [GalleryCtrl](https://github.com/VoidedKN0X/GalleryCtrl) | [GalleryCtrl-Linux](https://github.com/VoidedKN0X/GalleryCtrl-Linux) |
| HomeCtrl | Native app for your Home Assistant | [HomeCtrl](https://github.com/VoidedKN0X/HomeCtrl) | [HomeCtrl-Linux](https://github.com/VoidedKN0X/HomeCtrl-Linux) |
| ImmichCtrl | Photos and backup for your Immich server | [ImmichCtrl](https://github.com/VoidedKN0X/ImmichCtrl) | [ImmichCtrl-Linux](https://github.com/VoidedKN0X/ImmichCtrl-Linux) |
| JellyCtrl | Movies, shows, music and Live TV from Jellyfin | [JellyCtrl](https://github.com/VoidedKN0X/JellyCtrl) | [JellyCtrl-Linux](https://github.com/VoidedKN0X/JellyCtrl-Linux) |
| LijnCtrl | Live De Lijn bus and tram departures | [LijnCtrl](https://github.com/VoidedKN0X/LijnCtrl) | [LijnCtrl-Linux](https://github.com/VoidedKN0X/LijnCtrl-Linux) |
| LinkCtrl | Connect your phone and computer (KDE Connect) | [LinkCtrl](https://github.com/VoidedKN0X/LinkCtrl) | [LinkCtrl-Linux](https://github.com/VoidedKN0X/LinkCtrl-Linux) |
| LumenCtrl | Private, offline photo and video editor | [LumenCtrl](https://github.com/VoidedKN0X/LumenCtrl) | [LumenCtrl-Linux](https://github.com/VoidedKN0X/LumenCtrl-Linux) |
| MailCtrl | Email for Gmail and Proton Mail | [MailCtrl](https://github.com/VoidedKN0X/MailCtrl) | [MailCtrl-Linux](https://github.com/VoidedKN0X/MailCtrl-Linux) |
| MapsCtrl | Private, offline maps and navigation | [MapsCtrl](https://github.com/VoidedKN0X/MapsCtrl) | [MapsCtrl-Linux](https://github.com/VoidedKN0X/MapsCtrl-Linux) |
| MemoCtrl | Notes on your Memos server | [MemoCtrl](https://github.com/VoidedKN0X/MemoCtrl) | [MemoCtrl-Linux](https://github.com/VoidedKN0X/MemoCtrl-Linux) |
| NaviCtrl | Music player for Navidrome servers | [NaviCtrl](https://github.com/VoidedKN0X/NaviCtrl) | [NaviCtrl-Linux](https://github.com/VoidedKN0X/NaviCtrl-Linux) |
| NtfyCtrl | Shared ntfy push service for the Ctrl apps, with topics and history | – | [NtfyCtrl-Linux](https://github.com/VoidedKN0X/NtfyCtrl-Linux) |
| PaperCtrl | Scan and browse documents on Paperless-ngx | [PaperCtrl](https://github.com/VoidedKN0X/PaperCtrl) | [PaperCtrl-Linux](https://github.com/VoidedKN0X/PaperCtrl-Linux) |
| PrintCtrl | Bambu Lab printers through Bambuddy, and Spoolman spools | [PrintCtrl](https://github.com/VoidedKN0X/PrintCtrl) | [PrintCtrl-Linux](https://github.com/VoidedKN0X/PrintCtrl-Linux) |
| ProxCtrl | Manage your Proxmox VE server | [ProxCtrl](https://github.com/VoidedKN0X/ProxCtrl) | [ProxCtrl-Linux](https://github.com/VoidedKN0X/ProxCtrl-Linux) |
| RecorderCtrl | Private, offline voice recorder | [RecorderCtrl](https://github.com/VoidedKN0X/RecorderCtrl) | [RecorderCtrl-Linux](https://github.com/VoidedKN0X/RecorderCtrl-Linux) |
| ReelCtrl | Video and music player for the files on your phone and network streams | [ReelCtrl](https://github.com/VoidedKN0X/ReelCtrl) | [ReelCtrl-Linux](https://github.com/VoidedKN0X/ReelCtrl-Linux) |
| RideCtrl | Offline maintenance, fuel and mod log for your vehicles | [RideCtrl](https://github.com/VoidedKN0X/RideCtrl) | [RideCtrl-Linux](https://github.com/VoidedKN0X/RideCtrl-Linux) |
| SeerrCtrl | Request movies and shows on Seerr / Jellyseerr | [SeerrCtrl](https://github.com/VoidedKN0X/SeerrCtrl) | [SeerrCtrl-Linux](https://github.com/VoidedKN0X/SeerrCtrl-Linux) |
| SendCtrl | Send files and text to nearby devices with LocalSend | [SendCtrl](https://github.com/VoidedKN0X/SendCtrl) | [SendCtrl-Linux](https://github.com/VoidedKN0X/SendCtrl-Linux) |
| ShutterCtrl | Remote control and photo transfer for Canon cameras | [ShutterCtrl](https://github.com/VoidedKN0X/ShutterCtrl) | – |
| SkyCtrl | Weather, air quality, pollen and warnings for your places | [SkyCtrl](https://github.com/VoidedKN0X/SkyCtrl) | [SkyCtrl-Linux](https://github.com/VoidedKN0X/SkyCtrl-Linux) |
| **SoundCtrl** (this app) | JBL headphones and speakers, without the account | [SoundCtrl](https://github.com/VoidedKN0X/SoundCtrl) | – |
| SumCtrl | Offline calculator, unit converter and work tools | [SumCtrl](https://github.com/VoidedKN0X/SumCtrl) | [SumCtrl-Linux](https://github.com/VoidedKN0X/SumCtrl-Linux) |
| SynapseCtrl | Administer your Matrix Synapse server | [SynapseCtrl](https://github.com/VoidedKN0X/SynapseCtrl) | [SynapseCtrl-Linux](https://github.com/VoidedKN0X/SynapseCtrl-Linux) |
| TalkCtrl | Cardo intercom settings, radio and updates | [TalkCtrl](https://github.com/VoidedKN0X/TalkCtrl) | – |
| TapoCtrl | Tapo plugs, bulbs and cameras on your home network | [TapoCtrl](https://github.com/VoidedKN0X/TapoCtrl) | [TapoCtrl-Linux](https://github.com/VoidedKN0X/TapoCtrl-Linux) |
| TextCtrl | Private SMS and MMS messaging | [TextCtrl](https://github.com/VoidedKN0X/TextCtrl) | – |
| TrueCtrl | Monitor and manage your TrueNAS server | [TrueCtrl](https://github.com/VoidedKN0X/TrueCtrl) | [TrueCtrl-Linux](https://github.com/VoidedKN0X/TrueCtrl-Linux) |
| TubeCtrl | YouTube without ads, with SponsorBlock, Return YouTube Dislike and DeArrow | [TubeCtrl](https://github.com/VoidedKN0X/TubeCtrl) | [TubeCtrl-Linux](https://github.com/VoidedKN0X/TubeCtrl-Linux) |
| VaultCtrl | Bitwarden and Vaultwarden password manager | [VaultCtrl](https://github.com/VoidedKN0X/VaultCtrl) | [VaultCtrl-Linux](https://github.com/VoidedKN0X/VaultCtrl-Linux) |
| WakeCtrl | Keep the screen awake, per app or while charging | [WakeCtrl](https://github.com/VoidedKN0X/WakeCtrl) | – |
| WrtCtrl | Manage your OpenWrt router | [WrtCtrl](https://github.com/VoidedKN0X/WrtCtrl) | [WrtCtrl-Linux](https://github.com/VoidedKN0X/WrtCtrl-Linux) |

## License

SoundCtrl is licensed under the [GNU General Public License v3.0](LICENSE). © VKNXWorks

Font, bundled in the app (nothing is downloaded): [JetBrains Mono](https://github.com/JetBrains/JetBrainsMono), under the SIL Open Font License 1.1 ([FONT-LICENSE-JetBrainsMono.txt](FONT-LICENSE-JetBrainsMono.txt)). Everything else uses your phone's own font.
