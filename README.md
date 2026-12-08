<div align="center">
  <img src="AssetIcon.png" alt="Soduto for Android logo" width="200"/>
  <h1 style="font-weight: 700; font-size: 4em; margin: 0; padding-top: 0;">Soduto for Android</h1>
  <p><b>Tuned for <a href="https://github.com/sannidhyaroy/Soduto">Soduto</a>. Fluent in KDE Connect.</b></p>
  <div style="margin-bottom: 1em">
  <a href="https://github.com/sannidhyaroy/soduto-android/blob/main/COPYING"><img alt="GPL Licensed" src="https://img.shields.io/github/license/sannidhyaroy/soduto-android?style=flat-square&logo=spdx&logoColor=white&color=B0BB88"></a>
  <a href="https://github.com/sannidhyaroy/soduto-android/commits/main"><img alt="GitHub last commit" src="https://img.shields.io/github/last-commit/sannidhyaroy/soduto-android?style=flat-square&logo=sourcetree&logoColor=white&color=B0BB88"></a>
  <a href="https://github.com/sannidhyaroy/soduto-android/releases/latest"><img alt="GitHub Release Date" src="https://img.shields.io/github/release-date/sannidhyaroy/soduto-android?style=flat-square&logo=docsdotrs&logoColor=white&color=B0BB88"></a>
  <a href="https://github.com/sannidhyaroy/soduto-android/releases"><img alt="GitHub Release Downloads" src="https://img.shields.io/github/downloads/sannidhyaroy/soduto-android/total?style=flat-square&logo=icloud&logoColor=white&color=B0BB88"></a>
  <a href="https://discord.gg/CEWxVVNHAe"><img alt="Soduto Labs Discord Server" src="https://img.shields.io/discord/1475760167197868123?style=flat-square&logo=discord&logoColor=white&label=Soduto%20Labs&color=B0BB88"></a>
  </div>
</div>

---
## **Navigation**
- [Installation](#installation)
- [Features](#features)
  - [Protocol Coverage](#protocol-coverage)
  - [Quality of Life](#quality-of-life)
  - [Beyond the Protocol](#beyond-the-protocol)
- [Verifying Downloads](#verifying-downloads)
  - [Signing Identity](#-signing-identity)
  - [Verification Steps](#verification-steps)
- [Play Protect and Payment Apps](#play-protect-and-payment-apps)
  - [1. Play Protect calls it harmful](#1-play-protect-calls-it-harmful)
  - [2. Payment apps refuse to pay](#2-payment-apps-refuse-to-pay)
  - [Seen Something?](#-seen-something-please-tell-me)
- [Limitations](#limitations)
  - [Clipboard Sync (Android 10+)](#clipboard-sync-android-10)
  - [Storage Access (Android 11+)](#storage-access-android-11)
  - [Sensitive Notification Content (Android 15+)](#sensitive-notification-content-android-15)
- [Workarounds](#workarounds)
  - [Clipboard Sync (Android 10+)](#clipboard-sync-android-10-1)
  - [Storage Access (Android 11+)](#storage-access-android-11-1)
  - [Sensitive Notification Content (Android 15+)](#sensitive-notification-content-android-15-1)
- [Documentation & Resources](#documentation--resources)
- [Get in touch](#get-in-touch)
- [Star History](#star-history)
- [FAQ](#faq)
- [License](#license)
---

## Installation

> [!IMPORTANT]
> Soduto for Android requires **Android 6.0 or later**.

<p align="center"><a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.thenoton.soduto%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fsannidhyaroy%2Fsoduto-android%22%2C%22author%22%3A%22sannidhyaroy%22%2C%22name%22%3A%22Soduto%22%7D"><img src=".github/assets/obtainium-badge.png" alt="Get it on Obtainium" width="220"></a></p>

To install Soduto for Android, set it up in [one tap with Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.thenoton.soduto%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fsannidhyaroy%2Fsoduto-android%22%2C%22author%22%3A%22sannidhyaroy%22%2C%22name%22%3A%22Soduto%22%7D), which also keeps it updated, or head to the [Releases Page](https://github.com/sannidhyaroy/soduto-android/releases/latest) and download the latest [`.apk`](https://github.com/sannidhyaroy/soduto-android/releases/latest/download/Soduto.apk) file. As an optional step, you may head over to the [Verifying Downloads](#verifying-downloads) section if you wish to verify its signature. If you do, it's best done before your first install, since Android trusts that key for every update after. Open it on your phone, and Android may ask you to allow installing apps from your browser or file manager first. Since it doesn't come from Google Play, Play Protect may then show **App scan recommended**. Pick any one of these to continue:
- Tap `Scan app` to let Google check it first, then install.
- Tap `More details`, then `Install without scanning`.

If the scan answers **Harmful app blocked**, read [Play Protect and Payment Apps](#play-protect-and-payment-apps) before you decide. `Install anyway` installs it.

Then open Soduto and pair it with [Soduto for Mac](https://github.com/sannidhyaroy/Soduto) or any other KDE Connect compatible app on your desktop.

> [!TIP]
> **Coming from KDE Connect? 👋**
>
> Soduto installs next to it instead of replacing it, so pair your devices with Soduto once, fresh. If both run at the same time, your other devices see your phone twice, so keep just one of them on.

<details><summary>🔧 <b>Setting it up</b> (click to expand)</summary>

A few features need a permission, and each lives in a different place:
- **Device Admin** (to lock your phone from your desktop) shows up on your device's page in Soduto, with the other missing permissions, as *Enable Device Admin*
- **Persistent Background Access** (to stay connected while your phone sleeps) is in Soduto's **Settings**
- **Full-screen alerts** for Find My Phone (Android 14 and later) are in the **Find My Phone** plugin's settings, as *Show ring screen over lock screen*

Want to control an extra volume your phone maker added, like Bixby's on Samsung phones? Android only knows it by a number, so open the **Device Volume Provider** plugin's settings, find it under *Additional Streams*, and give it a name.

</details>

The only source for builds is the [Releases Page](https://github.com/sannidhyaroy/soduto-android/releases/latest) of this repository, and [Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.thenoton.soduto%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fsannidhyaroy%2Fsoduto-android%22%2C%22author%22%3A%22sannidhyaroy%22%2C%22name%22%3A%22Soduto%22%7D) can keep it updated for you.

---

## Features

### Protocol Coverage

Soduto for Android implements the following KDE Connect plugin features, compatible with any device running a KDE Connect compatible app.

#### Notifications
- [x] Receive: Mirror remote device notifications on android
- [x] Send: Send android notifications to remote devices

#### Clipboard
- [x] Receive: Receive clipboard content from remote devices
- [x] Send: Send android clipboard content to remote devices (needs manual action)

#### File Sharing
- [x] Receive: Receive shared files, links, and text from remote devices
- [x] Send: Share files, links, and text to remote devices
- [x] Browse storage: Let remote devices browse android storage via SFTP

#### SMS
- [x] Send: Read and send SMS and MMS conversations from remote devices

#### Battery Status
- [x] Receive: View remote device battery level and charging status
- [x] Send: Send android battery status to remote devices

#### Media Control (MPRIS)
- [x] Receive: Control remote device music/video playback
- [x] Send: Control android music/video playback from remote devices, including seek and volume

#### System Volume
- [x] Receive: View and Control audio streams on remote device from android
- [x] Send: View and Control audio streams on android from remote device

#### Lock
- [x] Receive: Lock android from remote devices (needs Device Admin)
- [x] Send: View and change the lock state of remote devices

#### Telephony
- [x] Send: View incoming call and SMS notifications on android from remote devices

#### Remote Input
- [x] Receive: Use remote device as keyboard and touchpad for android
- [x] Send: Use android to control remote device input

#### Ping
- [x] Receive: Receive ping messages from remote devices
- [x] Send: Send ping messages to remote devices

#### Run Commands
- [x] Receive: Execute android commands from remote devices
- [x] Send: Execute predefined commands on remote devices

#### Find My Device
- [x] Receive: Make android ring right away, even with the screen off, to locate it. Silence it with the power button, or it stops by itself after 5 minutes, and on Android 14 and later it can show a full-screen alert over the lock screen
- [x] Send: Make remote device play an alarm sound to locate it

#### Connectivity Report
- [x] Send: Monitor android's network connectivity status on remote device

#### Presentation Remote
- [x] Send: Use android as presentation remote for remote device

#### Contacts
- [x] Send: Synchronize contacts between android and remote devices

#### Digitizer
- [x] Send: Use android as pressure-sensitive drawing tablets to draw on remote device

### Quality of Life

These work with any KDE Connect compatible app, with nothing extra needed on the other side.

- [x] Colourful Notification Icons: Send each app's colourful icon, or the contact photo or album art, instead of a plain white silhouette, with settings to choose which icon is sent
- [x] Messages While Asleep: Load conversations even while the phone is asleep, instead of stalling until it's woken
- [x] Persistent Background Access: Stay connected while the phone sleeps, by exempting Soduto from battery optimisation
- [x] Stream Names: Name or hide the volume streams your phone maker adds, like Bixby on Samsung phones

### Beyond the Protocol

These use Soduto's [protocol extensions](protocol-extensions.md). [Soduto for Mac](https://github.com/sannidhyaroy/Soduto) speaks them, and any KDE Connect compatible app can adopt them.

- [x] Identity: Tell the other side which app, version, platform and OS version it is, and read the same back
- [x] SMS Pagination: Load long conversation lists a page at a time, newest first
- [x] Media Loop & Shuffle: Loop and shuffle android players from remote devices
- [x] Lock Capabilities: Tell remote devices whether android can be locked, so they only offer what works
- [x] Remote Input Actions: Long press, and the volume and power buttons, from remote devices
- [x] Remote Keyboard Shift: Type shifted keys sent as a separate modifier
- [x] Webcam (experimental): Stream android's camera and microphone to remote devices

For the complete list of KDE Connect features and documentation, visit the [official KDE Connect Wiki](https://userbase.kde.org/KDEConnect).

---

## Verifying Downloads
All releases published in this repository are cryptographically signed.
This allows you to verify that a downloaded release was published by the Soduto project and was not modified after publication.

This step is **optional** and intended for users who want additional security guarantees. If you verify, the time to do it is **before your first install**.

- The signing key is **not stored in this repository**.
- The APK itself is signed with the Soduto release key, using Android's APK signature schemes, so the signature covers the whole file.
- Android remembers that key from your first install and only accepts updates signed with the same key, so checking it once, on your first install, is enough.
- Updates through Obtainium are checked by Android the same way.
- Most users do not need to perform these steps, unless they wish to manually verify downloads.


### 🔑 Signing Identity
**Signed by**: _Soduto Releases (Soduto for Android)_ _`CN=Soduto Releases, OU=Soduto for Android, O=Soduto`_

**Certificate fingerprint (SHA-256):** _`62:4B:A5:AC:BB:5F:62:37:7D:8E:AD:4F:BE:3D:CC:C2:79:E5:49:C8:82:01:FB:55:F6:F9:1B:21:4E:91:98:4B`_

You can use the fingerprint above to manually verify that a downloaded APK was signed with the Soduto release key.

### Verification steps:
- The easiest way is on your phone, with [AppVerifier](https://github.com/soupslurpr/AppVerifier). Check the installed Soduto, and compare its fingerprint with the one above.
- On a computer, download the [`.apk`](https://github.com/sannidhyaroy/soduto-android/releases/latest/download/Soduto.apk) file, open the directory where you downloaded it, and run the following command with the Android SDK's build tools:
  ```bash
  apksigner verify --print-certs Soduto.apk  # Enter correct path to the .apk file
  ```

  <details><summary>Not Working? 🥲</summary>

  #### Don't have the Android SDK?

  - Java's `keytool` can read the certificate too, and prints the fingerprint in the same format as above:
    ```bash
    keytool -printcert -jarfile Soduto.apk  # Enter correct path to the .apk file
    ```
  - `keytool` only reads the certificate. Unlike `apksigner` or AppVerifier, it doesn't check that the signature is valid, so it can't tell you whether the file was modified.

  </details>

  Expected output includes:
  ```
  certificate SHA-256 digest: 624ba5acbb5f62377d8ead4fbe3dccc279e549c88201fb55f6f91b214e91984b
  ```
  This confirms that:
  - The `.apk` was signed by the Soduto release key.
  - The `.apk` hasn't been modified since it was signed.

> [!NOTE]
> `apksigner` also prints a long list of `WARNING` lines about files in `META-INF/` not being protected. That's normal for Android apps. The warnings come from the older v1 signature scheme, while the v2 signature covers the whole file, those entries included.

---

## Play Protect and Payment Apps

Two Google systems treat Soduto for Android with suspicion:

1. **Play Protect** may call it harmful when you install it.
2. **Payment apps** may refuse to pay while its remote control is on.

As far as I can tell, neither is caused by something Soduto does wrong. But both are about trust, so here is everything I know, including what I don't.

#### 1. Play Protect calls it harmful

If you tap `Scan app` while installing, Play Protect may answer **"Harmful app blocked: This app may be harmful"** and offer `Install anyway` or `OK`.

- **Google doesn't say why.** Play Protect gives developers no reason, so what follows is my best reading, not a confirmed cause.
- **Automated scans judge permissions, not what an app does with them.** To do its job, Soduto for Android needs many of the permissions that spyware abuses. It's KDE Connect plus extensions, so it asks for what KDE Connect asks for: reading and sending SMS, your call log, contacts, notifications, all files, location, and an accessibility service for remote control. Soduto adds three of its own:
  - Device Admin, limited to locking the screen; [`force-lock`](https://github.com/sannidhyaroy/soduto-android/blob/main/src/main/res/xml/device_admin.xml) is its only policy;
  - camera and microphone access in the background, used only while the Webcam stream runs;
  - a request to be exempt from battery optimisation, so it stays connected.
- **The signing key is new.** Releases are signed with a key made for the first public release, so Google has little history for it.
- **A second opinion:** each release's notes link a VirusTotal scan of its APK. A clean scan means it matches no known malware. It doesn't prove the app is safe.

<details><summary>🔬 <b>What the sensitive permissions are for</b> (click to expand)</summary>

Malware scanners list these as risky behaviours. Each one is a feature:

- **Sends SMS, reads contacts and the call log:** texting from your desktop, and showing who's calling.
- **Checks location:** Android only reveals Wi-Fi network names to apps with location permission, and *Trusted networks* needs those names. Nothing else uses it.
- **Records audio:** the Webcam stream's microphone, only while it runs.
- **Reads the clipboard and device logs:** clipboard sync. Since Android 10, apps can't see clipboard changes in the background, so KDE Connect watches the system log for them. That only works if you grant log access over ADB yourself ([see Clipboard Sync](#clipboard-sync-android-10)).
- **Lists installed apps:** the notification filter, where you choose which apps' notifications reach your desktop.
- **Talks over encrypted connections:** TLS to your paired devices.

Soduto itself goes online in exactly two cases:
- **First launch:** it downloads Google's public list of phone models from `storage.googleapis.com`, once, to name your phone, as KDE Connect does.
- **Album art:** it downloads cover images from links the music player on your desktop shares.

</details>

**What you can do:** Before you tap `Install anyway`, check the signing fingerprint ([Verifying Downloads](#verifying-downloads)). That proves the APK is the one I signed, not that it's harmless; for that, you're taking my word for it or reading the code. Not installing is a perfectly reasonable choice too.

#### 2. Payment apps refuse to pay

Google Pay blocks payments while Soduto's remote control is on. It shows **"Payments blocked for safety. No money was debited."** only at the very end, after you've entered your PIN.

- **Why:** Google Play gives apps a check called [app access risk](https://developer.android.com/google/play/integrity/app-access-risk). An app can ask whether anything that could control the phone is running, and whether it came from Google Play or the phone's maker (`KNOWN_CONTROLLING`) or from anywhere else (`UNKNOWN_CONTROLLING`). Soduto's remote control is an accessibility service, which is exactly what "could control the phone" means, so installed from GitHub or Obtainium it always counts as unknown. Google Pay refuses to pay when it sees one.
- **It depends on where the app came from, not on what it does.** I tested both on the same phone: KDE Connect from Google Play isn't blocked, and Soduto is, even though KDE Connect's current accessibility service can do more than Soduto's (it also takes keyboard input and watches window changes).
- **The check is reasonable.** Scammers do talk people into installing remote-control apps and then pay from their phones. Soduto's remote control only acts on commands from desktops you've paired, but Google Pay can't know that. Anyone in control of one of your paired desktops could tap around your phone while remote control is on.
- **Who's affected:** I've seen it with Google Pay in India. Any app can use the same check, so other payment and banking apps may do the same, and the behaviour may differ by region and app version.

<details><summary>🔍 <b>What the remote control can and can't do</b> (click to expand)</summary>

Its [accessibility settings](https://github.com/sannidhyaroy/soduto-android/blob/main/src/main/res/xml/mouse_receiver_service.xml) are unchanged from KDE Connect Android 1.35.5, which Soduto for Android is built on. [The code](https://github.com/sannidhyaroy/soduto-android/blob/main/src/main/java/org/kde/kdeconnect/plugins/mousereceiver/MouseReceiverService.java) acts only when a paired desktop sends a command, and does four things:

- taps, long presses, swipes and drags at the pointer;
- presses Back, Home and Recents, locks the screen, and changes media volume;
- draws the pointer on screen;
- when you scroll from your desktop, looks through the current screen's layout for something scrollable and scrolls it.

It receives no accessibility events, so it doesn't follow what you open or type, and nothing it reads is sent anywhere. Typing from your desktop goes through Soduto's keyboard, a separate input method you switch to yourself. It's off until you turn it on in Android's settings.

</details>

**What you can do:** Keep remote control off unless you're using it. When a payment is blocked, tap *Accessibility* on Google Pay's screen, turn Soduto off, then go back and retry. If it's still blocked, restart your phone.

#### 🙋 Seen something? Please tell me

This section is only as honest as what I know, and I only know what happens on my own phone.

- **Another app blocks or warns about Soduto**, or Play Protect tells you something different: [open an issue](https://github.com/sannidhyaroy/soduto-android/issues/new) or say it in [Soduto Labs](https://discord.gg/CEWxVVNHAe). Please include the app, its version, your country and a screenshot.
- **You've found a security problem**, whether in the code, in how the app behaves, or something you're unsure about: [report it privately](https://github.com/sannidhyaroy/soduto-android/security/advisories/new) instead of opening a public issue, so it can be fixed before it's public.
- **You'd like to check it yourself:** every claim above about the code links to it. Go ahead, and tell me if I got anything wrong.

---

## Limitations

#### Clipboard Sync (Android 10+)
Google introduced privacy restrictions on Android 10 and higher that prevent apps from accessing clipboard data unless the app is the default input method editor (IME) or is currently in focus. This affects seamless clipboard sync between Soduto for Android and remote devices. Your clipboard will automatically sync to your other devices when you copy something on desktop platforms, however you will have to manually tap on `Send Clipboard` in Soduto for Android every time you want to sync your Android's clipboard to remote devices ([see the workaround](#clipboard-sync-android-10-1)).

#### Storage Access (Android 11+)
On Android 11 and higher, you may not be able to add the root location of your Internal Storage or your Download folder to Soduto for Android's `Filesystem expose` locations due to Google's privacy changes ([see the workaround](#storage-access-android-11-1)).

#### Sensitive Notification Content (Android 15+)
On Android 15 and higher, the system hides sensitive notification content (such as passwords, OTPs, and other sensitive information) from applications by default. This means remote devices will display "Sensitive notification content hidden" instead of the actual content. This restriction also affects automatic OTP copying in [Soduto for Mac](https://github.com/sannidhyaroy/Soduto). Soduto for Android will not receive sensitive notifications unless you explicitly grant the `RECEIVE_SENSITIVE_NOTIFICATIONS` permission ([see the workaround](#sensitive-notification-content-android-15-1)).

---

## Workarounds

#### Clipboard Sync (Android 10+)
If you have `Riru` or `Zygisk`, you can bypass the clipboard restriction on Android 10 or higher by using [Kr328's Clipboard Whitelist](https://github.com/Kr328/Riru-ClipboardWhitelist) module and then tick `Soduto` from the `Clipboard Whitelist` app. If you're on Android 13 and the module isn't working for you, try [Xposed Clipboard Whitelist](https://github.com/GamerGirlandCo/xposed-clipboard-whitelist) (remember to select `System Framework` for the module scope). You need to have `Xposed Framework` for the `Xposed Clipboard Whitelist` module to work.

#### Storage Access (Android 11+)
[NoStorageRestrict](https://github.com/Xposed-Modules-Repo/com.github.dan.nostoragerestrict) is an `Xposed Module` that removes the restriction when selecting folders(like Internal Storage, Android, Download, data, obb) through file manager on Android 11 and higher. There is a [Magisk module](https://github.com/DanGLES3/NoStorageRestrict) for this as well but I haven't tested the Magisk Module version yet, so use it at your own risk ⚠️.

#### Sensitive Notification Content (Android 15+)
The recommended approach is to grant Soduto for Android the `RECEIVE_SENSITIVE_NOTIFICATIONS` permission using ADB (Android Debug Bridge). This will allow sensitive notifications to be delivered normally and enable automatic OTP copying.

- **Set up ADB**: Follow the [official Android ADB setup guide](https://developer.android.com/tools/adb).

- **Connect your device**: Connect your phone via USB or wireless ADB.

- **Grant the permission**: Run the following command
  ```bash
  adb shell cmd appops set --user 0 com.thenoton.soduto RECEIVE_SENSITIVE_NOTIFICATIONS allow
  ```

- **If permission monitoring error occurs**: If you see this error, follow these steps:
  ```
  java.lang.SecurityException: uid 2000 does not have android.permission.MANAGE_APP_OPS_MODES
  ```
   - Go to Developer Options and enable "Disable permission monitoring"
   - Reboot your phone
   - Run the ADB command again

- **Reboot**: Reboot your phone for the changes to take effect.

After completing these steps, sensitive notifications (including OTPs) will be delivered to remote devices, and automatic OTP copying will work as expected.

---

## Documentation & Resources

For comprehensive information about KDE Connect features, limitations, configuration, and troubleshooting across all platforms, visit the [official KDE Connect Wiki](https://userbase.kde.org/KDEConnect). While the wiki primarily focuses on Linux environments, a lot of the information will still be useful for macOS and Android.

For the protocol itself, see the KDE Connect [protocol reference](protocol.md) and Soduto's [protocol extensions](protocol-extensions.md).

---

## Get in touch
To ask a question, offer suggestions or share an idea, come hang out at [Soduto Labs](https://discord.gg/CEWxVVNHAe), the Discord server for both Soduto apps.

If you spot any bugs, please [create an issue](https://github.com/sannidhyaroy/soduto-android/issues/). It's always a good idea to make sure there aren't any similar issues open, before creating a new one! For security vulnerabilities, please [report them privately](https://github.com/sannidhyaroy/soduto-android/security/advisories/new) instead.

Soduto for Android is translated into German, French, Japanese, Korean, Russian and Chinese (Simplified), and shows English in other languages. The translations were machine-assisted, so if you're a native speaker and something reads off, please [open an issue](https://github.com/sannidhyaroy/soduto-android/issues/). KDE Connect's own translations are handled by its [localization team](https://l10n.kde.org/).

---

### Contributors

Soduto for Android exists thanks to [everyone who built KDE Connect Android](https://invent.kde.org/network/kdeconnect-android/-/graphs/master), and [everyone who has contributed since](https://github.com/sannidhyaroy/soduto-android/graphs/contributors).

<a href="https://github.com/sannidhyaroy/soduto-android/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=sannidhyaroy/soduto-android" />
</a>

---

## Star History

<a href="https://www.star-history.com/?repos=sannidhyaroy%2Fsoduto-android&type=date&legend=bottom-right">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/chart?repos=sannidhyaroy/soduto-android&type=date&theme=dark&legend=bottom-right" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/chart?repos=sannidhyaroy/soduto-android&type=date&legend=bottom-right" />
   <img alt="Star History Chart" src="https://api.star-history.com/chart?repos=sannidhyaroy/soduto-android&type=date&legend=bottom-right" />
 </picture>
</a>

---

## FAQ

<details><summary><b>Is Soduto for Android a fork of KDE Connect?</b></summary>

Yes. It's built on [KDE Connect Android](https://invent.kde.org/network/kdeconnect-android) and stays close to it on purpose. Every change is kept small and apart from KDE's code, so it can keep following KDE instead of drifting away. Thank you to everyone at KDE who built what it stands on. 💕

</details>

<details><summary><b>Why does it exist?</b></summary>

While building [Soduto for Mac](https://github.com/sannidhyaroy/Soduto), I kept running into the same wall. The KDE Connect protocol often left it guessing. Which app is on the other side, and what can it do? Can this phone be locked, or unlocked? Did the phone just send its last page of conversations, or only fewer than asked for? Guessing means timeouts and heuristics, and features that quietly misbehave when a guess is wrong. Some of that can only be answered from the phone's side, so Soduto for Android is where it happens.

Owning both ends allows a closer experience, but never a walled garden. Wherever possible, changes help every KDE Connect compatible app, like colourful notification icons, a Find My Phone that rings right away, or texts that load while the phone sleeps. Where the protocol needed something new, it was extended in the open. Every extension is [documented](protocol-extensions.md) and optional, and nothing ever waits for one. With any KDE Connect compatible app, Soduto sticks to plain KDE Connect and covers what the protocol doesn't say with heuristics. When the other side shows it speaks an extension, through the identity it announces or the fields it sends, Soduto stops inferring and simply asks, and the extras switch on. Any KDE Connect compatible app, KDE Connect itself included, is free to adopt them or borrow the ideas.

</details>

<details><summary><b>Do I need Soduto for Mac?</b></summary>

No. Soduto for Android is a KDE Connect app at heart, so it works with any KDE Connect compatible app on your desktop. Features listed under [Beyond the Protocol](#beyond-the-protocol) need a desktop that speaks Soduto's extensions, and so far that's [Soduto for Mac](https://github.com/sannidhyaroy/Soduto).

That said, it's tuned for [Soduto for Mac](https://github.com/sannidhyaroy/Soduto), and that's what drives its development. Improvements that help everyone are always the goal, but when priorities compete, [Soduto for Mac](https://github.com/sannidhyaroy/Soduto)'s needs usually come first.

</details>

<details><summary><b>Can I keep KDE Connect installed?</b></summary>

Yes, they install side by side. Just keep only one of them on, or your other devices see your phone twice.

</details>

<details><summary><b>Is this app safe? Why does Play Protect warn about it?</b></summary>

It's a fair question, and one every open-source app gets asked. A common answer is "the code is public, so check it yourself." I used to answer that way too, but I don't think it's honest anymore. Hardly anyone reads a codebase before installing an app, not everyone can, and pointing at the source quietly hands the responsibility back to you. There's a reason independent auditors exist.

So here's my honest answer. "You're taking my word for it." Soduto for Android hasn't had an independent audit, and I won't pretend that being open source is the same as being checked.

What I can offer is transparency. Every change is public, so the choice to audit it is yours, whether you read it yourself, ask someone you trust, or have an AI assistant walk you through the code. An AI review won't replace a real audit and can miss things, but it's a genuine start. Every release is signed with one key you can [check](#verifying-downloads), and security issues can be [reported privately](https://github.com/sannidhyaroy/soduto-android/security/advisories/new) and are fixed before they're made public.

Play Protect warns about any app it hasn't seen before, which is how it treats apps installed from outside Google Play. If its scan calls Soduto harmful, [Play Protect and Payment Apps](#play-protect-and-payment-apps) explains what I know about why.

</details>

<details><summary><b>Does Soduto send my data anywhere?</b></summary>

Only to devices you've paired, directly over your local network and encrypted. To be found, it also announces your phone's name and type on the network, like any KDE Connect compatible app. There are no accounts, no servers and no analytics. The app itself goes online in exactly two cases: on first launch, it downloads Google's public list of phone models once, to name your phone, and it downloads album art from links your desktop's music player shares.

</details>

<details><summary><b>Why does my payment or banking app refuse to work?</b></summary>

Because Soduto's remote control is on. Payment apps like Google Pay can refuse to pay while an app from outside Google Play could control your phone. Turn remote control off before paying. [Play Protect and Payment Apps](#play-protect-and-payment-apps) explains why.

</details>

<details><summary><b>Why is this not on Google Play or F-Droid?</b></summary>

I planned to put it on both, but I couldn't make it happen yet, and I'd rather not promise anything before it does. F-Droid or [IzzyOnDroid](https://apt.izzysoft.de/fdroid/) are what I'd try first. Google Play is another story. I haven't ruled it out, but like many FOSS developers, I'm uneasy with Google's plan to make every Android developer register with it, with a fee and a government ID, before their apps can be installed anywhere, even outside its store. [Keep Android Open](https://keepandroidopen.org), a campaign KDE also supports, explains why that matters.

There are practical hurdles too, and for a one-person hobby project they're real ones. A new developer account has to run a closed test with a group of testers for two weeks before it can publish anything, and finding those testers is a hurdle of its own. Almost every permission Soduto needs, from SMS to accessibility, also needs its own declaration and forms, often a demo video, and then a review, with days of waiting each round and another round whenever something is rejected. On top of that come a store listing with screenshots and graphics, a privacy policy, and forms on data safety and content rating. That's time I'd rather spend on Soduto itself. Being on Google Play would have one real benefit, though: [payment apps](#play-protect-and-payment-apps) don't object to remote control in apps installed from there.

Until then, Soduto for Android is released here, on this repository's [Releases Page](https://github.com/sannidhyaroy/soduto-android/releases/latest), and [Obtainium](https://github.com/ImranR98/Obtainium) can keep it updated for you.

</details>

---

## License

Soduto is licensed under the [GNU General Public License v3.0](https://github.com/sannidhyaroy/soduto-android/blob/main/COPYING).
