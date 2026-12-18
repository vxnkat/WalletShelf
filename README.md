<div align="center">

<img src="docs/icon.png" width="120" alt="WalletShelf icon">

# WalletShelf

**Your private, offline wallet for accounts, income and spending, in a fast, native Android app.**  
No account. No ads. No internet permission. One APK.

<p><img src="https://img.shields.io/badge/release-v1.0.0-0D0D0D?style=flat-square&labelColor=6B7280" alt="release v1.0.0"> <img src="https://img.shields.io/badge/platform-Android%209.0%2B-0D0D0D?style=flat-square&labelColor=6B7280" alt="platform Android 9.0+"> <img src="https://img.shields.io/badge/internet-not%20needed-0D0D0D?style=flat-square&labelColor=6B7280" alt="internet not needed"> <img src="https://img.shields.io/badge/license-GPL--3.0-0D0D0D?style=flat-square&labelColor=6B7280" alt="license GPL-3.0"> <img src="https://img.shields.io/badge/built%20with-Kotlin%20%2B%20Compose-0D0D0D?style=flat-square&labelColor=6B7280" alt="built with Kotlin + Compose"></p>

</div>

---

<!--
Add your screenshots here. Put the images in the docs folder, then uncomment:

<p align="center">
  <img src="docs/screenshot-home.png" width="230">
  <img src="docs/screenshot-analytics.png" width="230">
  <img src="docs/screenshot-settings.png" width="230">
</p>
-->

## What is WalletShelf?

WalletShelf keeps track of your money in one place on your phone. Create your bank, cash and card accounts, add your income and expenses, and see your balances and spending at a glance. Everything stays on the phone until you decide to export it. It works completely offline.

## What is new in v1.0.0

- **First release.** WalletShelf is based on the open-source Ivy Wallet and rebuilt as its own app, with a black and lime look.
- **Analytics tab.** A new tab in the bottom bar shows your spending by category and over time, for 7 days, 30 days, 90 days or 12 months.
- **Export the last 30 days.** One tap in *Settings > Data* saves your last 30 days of records as a CSV file.
- **New Settings.** The app icon, the name and an **Offline** badge sit at the top, with a Dark, Light or System theme selector right below.
- **Offline for real.** The internet permission, analytics and crash reporting of the original app are gone.

## Features

| | |
| --- | --- |
| **Private by design** | Your data lives inside the app's own hidden storage. Nothing is uploaded, and the app has **no internet permission**. |
| **Accounts and balances** | Create bank, cash and card accounts in any currency and follow every balance. Adjust a balance, transfer money between accounts and see the totals on Home. |
| **Income, expenses and transfers** | Add a transaction in a few taps, with a category, a note, a date and an account. |
| **Analytics** | The new Analytics tab shows what you spent, your income, the average per day, a chart over time and a breakdown by category. |
| **Categories** | Make your own categories with their own colours and icons. |
| **Budgets, planned payments and loans** | Set budgets, schedule payments that repeat, and keep track of money you lent or borrowed. |
| **Export to CSV** | Export the **last 30 days** or **everything** from Settings, and share the file wherever you like. |
| **Backup and import** | Back up all your data to one ZIP and import it later, or import a CSV file. |
| **Dark, Light and System themes** | Pick a theme in Settings. The default look is black with a lime accent. |
| **App lock** | Lock the app with your fingerprint or the phone's screen lock. |
| **Hide amounts** | Hide your balance or your income, and tap to reveal them for a few seconds. |
| **Home screen widgets** | Add a transaction or see your balance from the home screen. |
| **Settings like Cove Up** | The same boxes and menu: About this app, Source code, Check for updates, App tour and Buy me a coffee. |
| **Check for updates** | A row in Settings and About that opens the Releases page. |
| **App tour** | A short guide, with a Skip button, any time you want it again. |

## Install

1. Open the **Releases** page of this repository and download **WalletShelf-v1.0.0.apk** (or the newest version).
2. Open the file on your phone. If Android asks, allow installs from your browser or file manager.
3. Open **WalletShelf**, create your first account and start adding transactions.

> **Updating?** Just open the new APK. It installs over the old app and keeps all your data, because every release is signed with the same key and has a higher version number.

## Build it yourself

You need JDK 17 and the Android SDK, or just open the folder in Android Studio.

```bash
./gradlew :app:assembleRelease
# APK: app/build/outputs/apk/release/app-release.apk
```

Without your own signing key the release APK is signed with the debug key so you can still install it. Use a real key for anything you publish (see *Signing* below).

## Signing

Every release **must** be signed with the same key, otherwise Android will not install it over the old one.

1. Create the key once and keep the file safe (back it up, if you lose it you cannot update the app):

   ```bash
   keytool -genkeypair -v -keystore walletshelf.jks -alias walletshelf -keyalg RSA -keysize 2048 -validity 36500
   ```

2. Turn it into text. Windows: `powershell -Command "[Convert]::ToBase64String([IO.File]::ReadAllBytes('walletshelf.jks')) | Set-Clipboard"` (copies it to the clipboard). Linux/macOS: `base64 -w 0 walletshelf.jks`.
3. Add four repository secrets (*Settings > Secrets and variables > Actions*): `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`.

## Publish a release

**Every commit** pushed to `main` builds a signed APK and refreshes the **Latest build** pre-release (`WalletShelf-latest.apk`).  
**Every version tag** builds the signed APK and publishes a colour-coded release as `WalletShelf-<tag>.apk`:

```bash
git tag v1.0.1
git push origin v1.0.1
```

The tag sets the version name (`v1.2.3` becomes `1.2.3`). The version code is the workflow run number, so it goes up with every build and each APK installs over the one before it.

## Privacy

WalletShelf has no internet permission, no analytics, no crash reporting and no accounts. Your data stays in the app's private storage on your phone. Exports, backups and shared files go only where you send them.

## Support the project

If WalletShelf is useful to you, you can buy me a coffee from *Settings > Buy me a coffee* inside the app. It shows a QR you can scan with any UPI app.

## Credits & license

Designed and developed by **Vxnkat** ([@vxnkat](https://github.com/vxnkat)).  
Released under the **GNU GPL v3** (see `LICENSE`).

WalletShelf is a modified version of the open-source [Ivy Wallet](https://github.com/Ivy-Apps/ivy-wallet), which is also GPL-3.0. See `NOTICE.md`.

Built with Jetpack Compose and Material 3 and [ZXing](https://github.com/zxing/zxing) (Apache 2.0).
