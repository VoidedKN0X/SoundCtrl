# Changelog

What changed in each SoundCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/SoundCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.14.4 (2027-01-01)

Checked before this release was published, without headphones or a speaker, with builds that can't use the network and are shrunk like the released one, and without a crash. **On a Samsung Galaxy S9:** updated from 0.14.3 with the app lock on, where a wrong PIN was refused and the right one opened the app. Also there: the list "Lock again" of the app lock, in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. Not tried: real headphones and a real fingerprint.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. SoundCtrl has the same kind of panel; a narrow strip above it stays free now.

## v0.14.3 (2026-12-31)

Checked before this release was published, with builds shrunk like the released one, without network permission, with made-up headphones, and without a crash. **On a Samsung Galaxy S9:** updated from 0.14.2 with the app lock on, where a wrong PIN was refused and the PIN and the list of devices stayed; "Forgot PIN?" read to its end in German with the largest text, upright and on its side, and left with "Cancel"; the app lock turned off and on again, with a restart after each. **On an Android emulator:** the same question in German, English, Dutch and French with the largest text, upright and on its side, to its last word, where 0.14.2 cut it off on its side. **Not tried:** real headphones or speakers.

### Fixed
- **With large text or the phone on its side, a question uses more of the screen and scrolls as a whole,** so that a long one can be read to its end. Buttons that don't fit beside each other stand under each other.
- With large text, titles get more lines instead of ending in dots.
- While a list is open at the bottom of the screen, the letters of the status bar follow a change between light and dark.

## v0.14.2 (2026-12-27)

Checked before this release was published. On a Samsung Galaxy S9 with a build like the released one: updated from 0.14.1 with the app lock on, where the PIN and the settings were kept and a wrong PIN was refused; Back pressed twice while a new PIN was being saved; the lock turned off, and on again after a restart; the PIN page on its side in German at the largest text, also turned in the middle of a PIN; the main pages opened; the settings saved to a file and taken back. On an Android emulator with a test build: settings saved after Android had ended SoundCtrl behind its file page; settings that can't be read, where no file was written and an earlier one stayed as it was; damaged settings with "Try again" and "Start over"; a damaged lock file, where the PIN still worked, and its copy damaged as well, where SoundCtrl stayed locked; a setting that couldn't be saved; a pretended fingerprint in Android's own prompt, where the switch asked for the PIN first; and "Forgot PIN?" with a real screen lock, which changed nothing until the screen lock was given. **Not tried:** a real finger, "Forgot PIN?" on a phone with a screen lock, a phone with full storage.

### Changed
- **Turning on fingerprint unlock asks for your PIN first.** That way nobody can add their own finger while the app happens to be open. If it is on already, nothing changes.

### Fixed
- A setting that can't be saved, for example because the phone's storage is full, says so. Before, the switch only jumped back.
- Turning the lock off is refused when the app locks at that same moment.
- Back and Cancel no longer leave a PIN page while your PIN is being checked or saved. The page says "Saving…" meanwhile.
- The PIN keys no longer move when a longer message comes or goes.
- After a wrong PIN, some of the keys you had pressed lost their background.
- With the phone on its side, the PIN keys were below the edge of the screen. They now stand beside the dots.
- When your settings can't be read, saving them to a file leaves no empty file behind.

## v0.14.1 (2026-12-25)

Some phones no longer give apps the keys they keep in the phone's separate security chip after a system update. SoundCtrl then forgot your headphones.

Checked before this release was published, on a Samsung Galaxy S9 with test builds shrunk like the released ones, made-up headphones, and stand-ins for a busy and a lost key and for the fingerprint, without internet and without a crash: updating from 0.14.0 with the app lock on, where the remembered headphones stayed, and a list that 0.14.0 had put aside while the key was busy came back; turning the lock off and on again; a busy key, after which the headphones were back; a lost key, where a new list started beside the old one, and both were joined when the key worked again; the way back in with a fingerprint when the PIN's key was lost; damaged settings, which 0.14.0 silently replaced by the standard ones and this version says and keeps, with "Try again" and "Start over"; a damaged lock file, where the PIN still worked; and "Forgot PIN?" to the end. **Only in automatic tests:** a full storage, a lock that can't be turned off or reset because nothing can be saved, and both lock files damaged. **Not tried:** anything with real headphones, the message on Devices that the list can't be opened, because the page asked for a permission first, a phone that really lost its keys and a real fingerprint.

### Fixed
- **Your PIN works again after a phone update that broke its key.** Some phones lose the key behind the PIN when the system is updated, and then refuse the right PIN. SoundCtrl now says so, and lets you in with your fingerprint or by resetting the lock with your phone's screen lock. What the app keeps stays.
- **Remembered headphones that can't be opened are kept.** SoundCtrl says so on Devices and keeps trying. When you connect headphones after the key was really lost, a new list starts beside the old one, which stays on the phone.
- The list of remembered headphones is never saved unencrypted.
- **A damaged settings file no longer silently turns your settings back to the standard ones.** SoundCtrl now says that it can't read them, with "Try again" and "Start over", and changes nothing meanwhile. Until then what hides something is on and SoundCtrl doesn't connect by itself.
- **A save that can't be put in its place no longer removes the copy that was there.**
- "Forgot PIN?" only turns the app lock off once everything it deletes is gone from the phone. When something can't be deleted, the lock stays on and SoundCtrl says so.
- Turning the app lock off only counts once that is saved. When it can't be, the lock stays on, your PIN keeps working and SoundCtrl says so.

### Changed
- What can still be opened moves by itself to a new key that isn't in the separate security chip, one step per start, so another system update can't lock it the same way.

### Good to know
- What was encrypted with a key the phone really lost can't be opened by any version of SoundCtrl. It is kept on the phone in case the key comes back.

## v0.14.0 (2026-12-23)

Seen on a Galaxy S9 with the code of this version, without headphones and without the Nearby devices permission: the update from 0.13.1 with a changed setting kept, the Noise control tile added and tapped (it opens the app, as it should while that permission is missing), and the Settings page in English dark, German light, French large text and Dutch landscape. Not tried: anything with real headphones, so also not the tile changing the noise control mode.

### Added
- **A Noise control tile for Quick Settings**, if you add it: each tap goes to the next mode on your last headphones or earbuds (noise cancelling, Ambient Aware, TalkThru; on and off for older headphones). SoundCtrl connects only when you tap and lets go again afterwards, so nothing runs in the background. With the app lock on, the tile opens the app instead. **Needs confirming on real headphones:** it uses the same commands as the app's own noise control.

### Fixed
- **Largest text sizes:** the names of settings are no longer cut after two lines.
- **Settings rows:** a switch's icon has the same tile as the rows around it, and rows that only tell you something show their whole text.
- Text fields ask the keyboard not to learn from what you type.

### Behind the scenes
- Releases are now signed with APK Signature Scheme v3 as well as v2 (same key: installs as an update). Every release build is checked for unexpected permissions, libraries with known vulnerabilities and logging, and the unit tests run before a release is built.

## v0.13.1 (2026-12-15)

Checked on a phone with a debug build before this release was published: Back, landscape, large text, Dutch and scrolling the empty screen. The settings switch change is checked in code only.

### Fixed
- **Back tapped twice quickly** on a screen could also close the screen under it and leave an empty screen. Back is now ignored while a screen is still closing, and never closes the first screen.
- **Landscape:** screens keep clear of the navigation buttons and the camera cutout at the side of the screen; the background still runs edge to edge.
- **Empty and error messages** scroll when large text or landscape doesn't fit them on screen, so their button is always reachable.
- **Settings switches** show their whole explanation instead of cutting it after three lines.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.

## v0.13.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** There is no volume dial to turn up to 11, so tap the battery ring 11 times instead.

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.12.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons** use the accent: main buttons are filled with it instead of white (or black).
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.11.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn pair of headphones on orange on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own orange, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.

## v0.10.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.10.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar is no longer black.** The app asked Android to paint the status bar (and the navigation bar) a solid colour, which your phone draws over the app. Both are now see-through, so the accent glow carries on behind the clock and icons, and the gesture bar sits over the app instead of a black strip.
- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.10.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The Pulse ring on the main screen.** The device screen now shows the battery inside a glowing ring, with the left, right and case batteries under it and the firmware details below.
- **The status bar follows the theme.** The strip behind the clock and icons now shows the app's soft accent glow over its background instead of plain black (or white), and lists scroll softly under it instead of stopping at a hard edge.

## v0.9.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "SoundCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.8.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in SoundCtrl's own colour.

## v0.8.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets SoundCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "SoundCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.7.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** SoundCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** SoundCtrl's accent is now orange instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.6.1 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. Tour Pro 3 controls, the order of connection attempts and auto reconnect are unchanged.

### Fixed

- **Cancelling a connection no longer leaves the earbuds' control channel open.** If you tapped Disconnect on the "Reconnecting" screen, opened another device or used "Forgot PIN?" while SoundCtrl was still connecting to earbuds over classic Bluetooth (Tour Pro 3 and other Airoha earbuds), the connection that was being set up could still complete in the background and then stay open with nobody reading it. The earbuds kept that channel busy, so the next connection (from SoundCtrl or the JBL app) could fail until Android cleaned it up. SoundCtrl now closes a connection that is still being set up when the device session ends.

### Security

- **"Forgot PIN?" now asks for your phone's screen lock first.** Before, anyone holding your unlocked phone could tap "Forgot PIN?" on SoundCtrl's lock screen and reset it. Now the reset first asks for your phone's own PIN, pattern, password or fingerprint. If you cancel or it fails, nothing is reset. If your phone has no screen lock at all, the reset works as before.

### Project

- CI now runs the unit tests on every build (`:app:testDebugUnitTest`), with a new check that both clean-up guards stay in place.

## v0.6.0 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

**Not tried on a Tour Pro 3 yet:** every new setting below comes from reading the JBL Headphones app (5.38.2) for this model. Please test them one by one (see the test list in PROTOCOL.md §7.4) and report what the earbuds do.

### New (JBL Tour Pro 3 only)

These appear only for the Tour Pro 3 (product id 20f2, and 20fd for its case) with the AB158x chip SoundCtrl reads from the earbuds. Other Airoha models (Live Buds 3, Tune 770NC, …) don't get them, because the JBL app may use other commands or tables for those. Each one is read from the earbuds when you open the device or tap **Refresh**, so the device page shows the earbuds' current setting; a change that the earbuds don't accept shows the reason line (no answer, refused with status, or unexpected answer), the same way as the other Airoha settings since 0.5.1.

- **Touch controls per earbud:** for each earbud you pick one of the four controls the JBL app offers for the Tour Pro 3: **Ambient sound** (tap: noise cancelling/Ambient Aware, double tap: TalkThru, hold: voice assistant), **Volume** (tap: louder, double tap: softer, hold: voice assistant), **Playback** (tap: play/pause, double tap: next, triple tap: previous, hold: voice assistant) or **None**. If the earbuds hold something else, the row says **Custom**. SoundCtrl writes the controls the way the JBL app does: both earbuds' key maps on the earbud your phone talks to, then the same on the other earbud through it. That's why this needs both earbuds connected and read first; otherwise the row asks you to put both in and tap Refresh.
- **Voice prompts:** Off, Tones only or Spoken. "Off" switches the prompts off; "Tones only" and "Spoken" set the prompt type. Note: the JBL app never sends an explicit "prompts on" command, it only sets the type, so after choosing Tones or Spoken SoundCtrl reads the on/off state back and shows what the earbuds report. "Spoken" uses the first language stored on the earbuds; changing the prompt language (which downloads a language file in the JBL app) isn't offered.
- **Adaptive noise cancelling** on/off.
- **Spatial sound:** Off, Fixed or Head tracking.
- **Hi-Res audio (LDAC)** on/off.
- **Voice Aware** (hear your own voice during calls) on/off, with Low, Medium or High.
- **Smart Talk:** Off, or on with 5, 15 or 20 seconds.
- All new texts in English, Dutch, French and German.

### Not included (still "Needs confirming" or not offered)

- **EQ presets and custom EQ** stay switched off: the JBL app sends EQ to these earbuds as a full band curve through Airoha's PEQ functions, calculated from its own EQ model, and that wasn't pinned down byte for byte.
- **Noise-cancelling and Ambient Aware levels**, auto compensation, ear-tip fit test and "check my best fit" (they need sound measurements), smart audio and video / low-latency mode (it uses a per-model bitrate table and makes the earbuds reconnect), the smart case's own settings (screen, wallpapers, notifications, Auracast from the case), Silent Now, left/right balance, volume limiter, PersoniFi, rename and multipoint: not in this version. The Tour Pro 3 page in the JBL app has no rename or multipoint setting.
- **Firmware writing** stays check-only for Airoha earbuds.

## v0.5.2 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Tour Pro 3: Ambient Aware and TalkThru were swapped.** On a real Tour Pro 3, choosing Ambient Aware in SoundCtrl 0.5.1 turned on TalkThru on the earbuds, and choosing TalkThru turned on Ambient Aware. The numbers SoundCtrl sends for these two modes came from reading the JBL app's code, and that reading turned out to be the wrong way round for this model. For the Tour Pro 3 SoundCtrl now sends them the other way round, and reads the current mode back the same way, so the selected mode on the device page matches what you hear (also when the earbuds report a change themselves, for example after you use the touch controls). Other Airoha models (Live Buds 3, Tune 770NC, …) keep the old order, because it hasn't been checked on them yet; please report it if those are swapped too.

### New

- **SoundCtrl reconnects by itself.** Until now, if the connection dropped (earbuds back in the case and out again, Bluetooth switched off and on, phone out of range), the device stayed disconnected until you opened it again, and "Reconnect to the last device" tried only once when SoundCtrl started. Now:
  - While a device page is open and the connection drops, the page shows **Reconnecting…** instead of an error, and SoundCtrl tries again after 2, 5 and 10 seconds and then every 30 seconds. As soon as your phone itself connects to the device again (Android reports it), SoundCtrl connects at once instead of waiting for the next try. A **Disconnect** button on that page stops it.
  - If the device can't be reached when you open it (for example the earbuds are still in the case), the "Couldn't connect" page now says SoundCtrl will connect by itself, and it does so as soon as your phone connects to the device. **Try again** still tries at once. This also covers **Reconnect to the last device** when SoundCtrl starts.
  - Each reconnection starts a completely new connection and reads everything again (for Airoha earbuds: the chip, the status updates and all settings), the same as when you open the device. It works for every kind of device: earbuds and headphones over classic Bluetooth, and speakers and headphones over Bluetooth Low Energy.
  - It only happens while SoundCtrl is open on screen. There is no background service, no new permission (the existing "Nearby devices" permission is enough, still no location), and SoundCtrl stops listening for Bluetooth connections when you leave the app. Coming back to SoundCtrl tries again at once.
  - Not while a firmware update is being sent: then SoundCtrl waits until the update is over before reconnecting. **Disconnect** (and Forget) still ends the connection for good.
  - Translated into Dutch, French and German.

## v0.5.1 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Airoha earbuds (Tour Pro 3): settings weren't accepted.** On a real Tour Pro 3, SoundCtrl 0.5.0 showed battery and firmware correctly, but the current noise-control mode stayed empty and every change (noise control, auto power-off, auto play/pause, find my buds) ended in "The device didn't accept that". The exact cause isn't known yet. This version makes three changes that follow the official JBL app more closely:
  - Right after connecting it now turns on the earbuds' status updates, the first thing the JBL app does once it is connected and the one step SoundCtrl 0.5.0 left out.
  - It waits up to 4 seconds (was 3) for the earbuds to answer a change, and 3 seconds (was 2.5) when reading.
  - For noise control, a status update from the earbuds showing the mode you picked now also counts as done.
- **The error message now says why.** When an Airoha setting fails, the message under "The device didn't accept that" tells which case it was: it couldn't be sent, there was no answer (and which other messages came in meanwhile), the earbuds refused it (with their status code), or the earbuds answered in a way SoundCtrl didn't expect (with the first bytes of that answer). The command is named by its number, for example "RACE 0x0E06" for noise control. Please send a screenshot of that message if it still happens. Translated into Dutch, French and German.
- Still not tested on a real device by the developer; this release is meant to find out what the Tour Pro 3 answers.

## v0.5.0 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Real control of the JBL Tour Pro 3 and other Airoha earbuds and headphones.** Until now SoundCtrl could only read the firmware version of these models and every setting showed "Needs confirming on your device". It now talks to them the way the official JBL Headphones app does: over classic Bluetooth, through Airoha's own serial (RFCOMM) channel, instead of only Bluetooth Low Energy. When you open a device whose model is an Airoha model, or a paired JBL device whose model isn't known yet, SoundCtrl first tries that channel and falls back to Bluetooth Low Energy if the device doesn't offer it. No new permission is needed: the existing "Nearby devices" permission covers it, and there is still no location permission.
- **The chip inside decides what you get.** Right after connecting, SoundCtrl reads the chip name and model from the device, as the JBL app does, and only shows controls whose commands were established for that chip:
  - **Battery:** left and right earbud (with a charging mark) and the charging case, on Airoha models except those with an AB1562 chip and the Quantum 910 family.
  - **Noise control:** off, noise cancelling, Ambient Aware and TalkThru, on AB1568 and AB158x chips (the Tour Pro 3's family; SoundCtrl reads which chip your model has when it connects).
  - **Auto power-off:** 30 minutes, 1 hour, 2 hours or never, the same choices the JBL app offers for earbuds (AB1568 and AB158x chips).
  - **Auto play/pause:** pauses when you take an earbud out and plays again when you put it back (AB1568 and AB158x chips).
  - **Find my buds:** two switches to make the left or right earbud play a loud sound, and to stop it. Take the earbuds out of your ears first. If only one earbud is connected, only that one is offered.
- Touch gestures, voice prompts, EQ, spatial sound, Hi-Res/LDAC, low latency, adaptive noise cancelling levels and the smart case settings are not established yet for these models and stay "Needs confirming on your device". Firmware updates for Airoha models are still "check only".
- **Not tested on a real device yet.** The commands come from reading the JBL app's code. A Bluetooth log from a real Tour Pro 3 confirmed that the JBL app uses this classic Bluetooth channel and that the earbuds answer in the formats SoundCtrl expects, but SoundCtrl itself hasn't been run against the earbuds. Please report what works and what doesn't.

## v0.4.2 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Removed

- **Protocol log.** The Troubleshooting group in Settings is gone, with its "Protocol log" switch and the "Open protocol log" screen (the list of Bluetooth messages, Copy, Share and Clear log). SoundCtrl no longer keeps any record of the messages it sends to or receives from your devices, not even in memory. If you had the switch on, the saved setting is dropped the next time a setting changes; a settings file exported by an earlier version that still contains it imports without an error and the entry is ignored. Nothing else changes: connecting, device controls, firmware updates, the app lock and the settings file work as before.
- **Leftover log lines stripped from release builds.** The release build now also removes warning, error and other system-log calls from the code it ships (SoundCtrl itself had none), so nothing ends up in the phone's system log.

## v0.4.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Footer badges translated.** The "Google-free · Telemetry-free · arm64" line at the bottom of the You page was still in English in Dutch, French and German; it now reads "Google-vrij · Zonder telemetrie", "Sans Google · Sans télémétrie" and "Google-frei · Ohne Telemetrie", like the other Ctrl apps.

## v0.4.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **SoundCtrl in French and German, following the phone's language.** With your phone set to French, SoundCtrl is now in French (formal "vous", as Android itself uses); set to German, it is in German (informal "du", as modern Android apps use). Every screen, message and the app lock are translated. Product and feature names (JBL, PartyBoost, Auracast, Ambient Aware, TalkThru, PersoniFi), units and technical terms (MD5, MTU, EQ) are not, and like the Dutch version the brand line, badges, licence name and source link stay in English. Android's per-app language setting (Settings > Apps > SoundCtrl > Language) now offers English, Dutch, French and German, so you can also pick one for SoundCtrl alone.

## v0.3.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Protocol log you can share by hand.** Settings has a new Troubleshooting section with a **Protocol log** switch (off by default). While it's on, every Bluetooth message SoundCtrl sends to your device and gets back is kept, as hex with the time and direction, in memory only: nothing is written to the phone's storage and the log is gone when SoundCtrl closes, when you clear it or when you turn the switch off. **Open protocol log** shows the newest first, and **Share** or **Copy** hands the text (with SoundCtrl's version, the Android version and the device's model, product id and firmware at the top) to an app you choose. SoundCtrl never sends it anywhere itself. Long messages (firmware data) are cut after 48 bytes with their full length noted, and the newest 1,500 messages are kept.
- **Firmware downloads resume.** When the connection to Harman's file server drops during a firmware download, SoundCtrl now tries again by itself up to three times (after 2, 4 and 6 seconds), each time asking the server only for the part that is still missing (an HTTP `Range` request with `If-Range`, so a file that changed on the server in the meantime is fetched whole rather than glued onto the old part). If it still can't finish, the update page says where it stopped and offers **Resume download**. If the server doesn't support partial downloads, it simply starts over. The part already received stays in memory only (firmware is still never written to disk), so closing SoundCtrl means starting again, and the MD5 check on the finished file is unchanged.
- **Export and import settings.** Settings has a new Settings file section: **Export settings** saves SoundCtrl's settings (reconnect to the last device, lock timing, hide in screenshots and recent apps, protocol log) as a small JSON file wherever you choose; **Import settings** reads one back, shows exactly which settings will change (old → new) and asks before replacing them. The file never holds your devices, Bluetooth addresses or anything of the app lock. An import can turn Hide in screenshots and Hide in recent apps on but never off, and can make the lock ask sooner but never later.

- **SoundCtrl in Dutch.** With your phone set to Dutch, SoundCtrl is now in Dutch (written for Flanders, informal "je"): every screen, message, notification and the app lock. It follows the phone's language, so there's no language setting in the app; otherwise it stays in English. Model names, units, product ids and technical terms (MD5, MTU, PartyBoost, Auracast) are not translated. The reasons a firmware transfer stops ("the speaker stopped answering" and so on) used to be English text inside the code; they are now translated like everything else.

### Not built

- **Equaliser:** still off. Its commands for your models haven't been confirmed on a real device (see PROTOCOL.md: the EQ structure is known, but presets are sent as a full band curve from per-model tables, plus a calibration value whose formula wasn't pinned). SoundCtrl doesn't send guessed bytes, so the EQ rows keep showing "Needs confirming on your device".

## v0.2.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there. It has also never been tried with a real JBL device.

### Changed

- **Newer build tools; nothing changes in how SoundCtrl looks or works.** SoundCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.13.2 → 9.5.1, Gradle 8.14.3 → 9.9.2 and Compose BOM 2026.06.01 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). Kotlin stays at 2.4.21 (with its Compose and serialization compiler plugins) and the other libraries were already on the versions the newest Ctrl apps use, so none of them changed. No library was added, and the app is still Google-free (CI checks it).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions SoundCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4. SoundCtrl's own keep rules are unchanged.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

### Security

- **The signing key is no longer available to the build.** Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. Builds are signed with the same key and the same signature scheme (v2) as before, so updates install as usual. Nothing in the app itself changed for this.
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.

### Project

- **Builds no longer use a saved Gradle cache.** Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause, reproduced on DateCtrl: with a restored cache Gradle still fetches the plugin files from Maven Central on every build; when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the Gradle plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the code scan start from a clean Gradle home, and the plugin portal is no longer a plugin source at all (`settings.gradle.kts`): everything the build needs is on Maven Central and Google's Maven. Dependency verification itself is unchanged and as strict as before.
- The new build-and-sign path has run for ordinary builds only. SoundCtrl's release job (publishing) has not run with it yet; the next real release is its first use here.

## v0.2.0 (2026-11-20)

**This release encrypts some of what the app stores on the phone. An older version cannot read it afterwards, so export or back up anything you need before you update (details below).** Built and checked by CI only: nothing in this release had been run on a phone when it was published. It has also never been tried with a real JBL device.

### Privacy

- **The list of your devices is now encrypted on the phone.** The devices SoundCtrl remembers (name, Bluetooth address, model, last firmware and battery levels) used to sit as readable text in the settings file. They now live in their own file, `devices.json` in SoundCtrl's private storage, sealed with AES-256-GCM under a random 256-bit data key. The data key is stored next to it in `data.key`, itself encrypted by a key in the phone's secure hardware (Android Keystore, StrongBox when the phone has it) that can't be exported and needs no fingerprint or PIN. This protects the list in a copy of SoundCtrl's files taken off the phone; it does not protect against someone who can run code as SoundCtrl on the unlocked phone, and it is independent of the app lock.
- **Your existing list is moved, not rebuilt.** The first time this version starts, the list is copied from the settings file into the new file, read back from storage, decrypted and compared; only when it matches is the old readable copy removed from the settings file. If anything in that fails, the old copy stays and SoundCtrl tries again at the next start. If the phone has no usable secure hardware key, the list is kept as an ordinary file instead and is sealed once a key is available.
- **If the encrypted list can't be opened** (for example the secure hardware key is gone), SoundCtrl shows an empty device list, as on a new install, and leaves the file alone. When you connect a device again, the unreadable file is renamed to `devices.json.unreadable` (not deleted) and a new list is started. Nothing about a device is lost: the list only holds what the device itself reports, so **Look for devices** and connecting bring it back.
- **Not encrypted, on purpose:** the settings (open the last device, app lock timing, hide in screenshots and recents) are plain preferences with nothing about your devices in them. The app lock's own storage was already protected and is unchanged. Firmware images are never stored: a downloaded or picked image is held in memory only for the transfer.
- **No going back to an older version with the list intact:** SoundCtrl 0.1.3 and older look for the list in the settings file and will show no remembered devices. Connecting a device again adds it back.
- Nothing about Bluetooth, the device protocols or firmware updates was changed.

### Changed

- The device list is read on a background thread when SoundCtrl starts. The first screen waits for it before it decides there are no remembered devices, so it no longer starts a scan or shows "No devices" for a moment while the list is still loading.
- Saving the list is skipped when nothing in it changed.

## v0.1.3 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It has also never been tried with a real JBL device.

### Performance

- **A downloaded firmware file is no longer held in memory twice.** When Harman's server says how big the file is, SoundCtrl now reads it into a buffer of exactly that size and uses that buffer as it is, instead of copying it once more when the download ends (up to 64 MB less memory at that moment). The downloaded bytes, the MD5 check and the transfer are unchanged.
- **The update notification is refreshed only when the percentage changes.** During a transfer the device asks for data many times a second, and the notification was posted again for every request. It now changes once per whole percent, which is all it ever showed.
- **Scanning redraws less.** While looking for devices, an advert that only differs in signal strength (which SoundCtrl doesn't show) no longer rebuilds and re-sorts the list of nearby devices.

## v0.1.2 (2026-11-13)

A security and maintenance release. Nothing changes in how you use SoundCtrl.

### Security

- **Stricter handling of what a headphone or speaker sends.** Packets that don't belong together (a piece of another reply, or one whose first part went missing) are now thrown away instead of being glued into one message, so a garbled Bluetooth connection can't make SoundCtrl misread a setting or an update notice.
- The build tool download is now checked against its published checksum.

### Performance

- Updated Jetpack Compose, AndroidX and Kotlin libraries to their current versions.
- Release builds drop debug logging.
## v0.1.1 (2026-11-12)

### Fixed

- **The Devices screen no longer sits under the status bar**, so the profile picture (and Settings behind it) can be tapped again.

## v0.1.0 (2026-11-12)

The first release of SoundCtrl: one private app for JBL headphones, earbuds and speakers, in place of JBL Headphones and JBL Portable. Not tested on a real JBL device yet; reports are welcome.

### New

- **Your devices in one list**, with model, firmware and last battery level, and **Look for devices** to find JBL devices nearby or already paired.
- **Battery** of the speaker, or of each earbud and the case where the device reports them, with a charging mark.
- **Headphones and earbuds (2024-2025 models):** noise control (off, noise cancelling, Ambient Aware, TalkThru), touch gestures, auto power-off and voice prompts.
- **Older headphones:** battery, firmware and noise cancelling on/off.
- **Speakers:** rename, feedback tones, PartyBoost, Auracast on/off, stereo channel, Find, and Indoor/Outdoor sound on the BoomBox.
- **Firmware update:** Check for update asks Harman's public file server for your model (only the product id is sent); the download must match its MD5. You can also install your own file with its MD5 and version. Only newer firmware, on a device charged to 50 % or more and idle, with progress, Stop and continuing where it stopped. Supported for speakers and 2024-2025 headphones; other models get the version check only. Firmware writing has not been tested on a real device yet.
- **Needs confirming on your device:** settings whose exact commands couldn't be established for a model are shown switched off; SoundCtrl never sends guessed commands.
- **Privacy:** no account, no JBL cloud, no analytics; online only when you tap Check for update; no location permission; app lock, Hide in screenshots and Hide in recent apps.
