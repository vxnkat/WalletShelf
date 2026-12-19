 <div align="center">

<img src="docs/icon.png" width="120" alt="WalletShelf icon">

# WalletShelf

### Your money. Your device. Your privacy.

**A private, offline-first wallet for managing accounts, income and expenses.**

No account. No ads. No tracking. No internet permission. Just one native Android app.

<p>
  <img src="https://img.shields.io/badge/version-1.0.2-0D0D0D?style=flat-square&labelColor=84CC16" alt="Version 1.0.2">
  <img src="https://img.shields.io/badge/Android-9.0%2B-0D0D0D?style=flat-square&labelColor=84CC16" alt="Android 9.0+">
  <img src="https://img.shields.io/badge/privacy-100%25%20offline-0D0D0D?style=flat-square&labelColor=84CC16" alt="Offline">
  <img src="https://img.shields.io/badge/license-GPL--3.0-0D0D0D?style=flat-square&labelColor=84CC16" alt="GPL 3.0">
  <img src="https://img.shields.io/badge/Kotlin-Jetpack%20Compose-0D0D0D?style=flat-square&labelColor=84CC16" alt="Kotlin and Compose">
</p>

**Designed & Developed by [VXNКAT](https://github.com/vxnkat)**

[Download](#install) · [Features](#features) · [Privacy](#privacy) · [Credits](#credits--license)

</div>

---

## Overview

WalletShelf is a privacy-focused personal finance application designed to keep your financial life organised without depending on cloud services, online accounts or unnecessary permissions.

Manage your bank accounts, cash, cards, income, expenses, budgets and transfers — all from one clean, native Android experience.

Your financial information stays on your device. You decide when and where to export or share it.

**Private by architecture. Simple by design.**

## What's new in v1.0.2

- **New theme:** a deep navy-and-blue look inspired by modern task apps, with a royal-blue brand colour, navy surfaces and clean contrast in both Light and Dark modes.
- **Floating dock:** the bottom bar is now a rounded dock that floats above the content, with a blue dot under the active tab, and the round blue **+** button sits beside it.
- **New icon:** a blue wallet on a shelf.

## What was new in v1.0.1

A complete visual refresh and a simpler way to get around.

- **New look:** a fresh "Ink & Volt" palette with ink-blue dark surfaces, a lime brand colour, mint for income, coral for expenses and violet as the second accent, reworked for both Light and Dark themes. Poppins is now the font everywhere.
- **New bottom bar:** four balanced tabs (Home, Analytics, Accounts, More) with clear active states and smooth transitions.
- **More tab:** the arrow menu in the top-right corner is gone. Settings, Categories, Planned payments, Budgets, Loans, Reports, Search, the Theme switch and Share now open from the More tab.
- **Compact "+" button:** it sits at the bottom-right above the bar and opens a labelled menu with Add income, Add expense and Account transfer.
- **Cleaner Home:** tonal income and expense cards, a friendly greeting, and the Savings goal card now lives on Home.
- **Unified cards:** account and transaction cards share the same shape, border and spacing.

## What was new in v1.0.0

The first official WalletShelf release introduces its own identity, refined interface and additional functionality.

- **New identity:** An independent WalletShelf application with a distinctive black-and-lime visual design.
- **Analytics dashboard:** A dedicated bottom-navigation tab for tracking spending patterns, income and category breakdowns.
- **Flexible reporting:** Export the last 30 days of financial records to CSV directly from Settings.
- **Refined Settings:** Redesigned app information, offline indicator and Dark, Light and System theme selection.
- **Privacy improvements:** Removed internet permission, analytics and crash-reporting integrations inherited from the original project.

## Features

| Feature | Description |
|:--|:--|
| **Private by design** | No internet permission, cloud syncing or analytics. Your data remains in local app storage. |
| **Accounts & balances** | Manage bank, cash and card accounts in different currencies. |
| **Transactions** | Record income, expenses and transfers with categories, notes and dates. |
| **Analytics** | Explore spending, income, daily averages, time-based charts and category breakdowns. |
| **Custom categories** | Create your own categories with individual colours and icons. |
| **Budgets & payments** | Manage budgets, recurring payments and planned expenses. |
| **Loans** | Keep track of money you lend and borrow. |
| **CSV export** | Export the last 30 days or your complete transaction history. |
| **Backup & restore** | Back up your information into a ZIP archive and import it later. |
| **Theme system** | Choose Dark, Light or System appearance. |
| **App lock** | Protect access using fingerprint authentication or your device's screen lock. |
| **Amount privacy** | Temporarily hide balances and income figures. |
| **Home screen widgets** | Access balance information and transaction shortcuts. |
| **App tour** | Explore the application's features with a guided introduction. |
| **Update access** | Open the project's GitHub Releases page directly from Settings. |

## Screenshots

<p align="center">
  <!-- Add your actual screenshots here -->
  <img src="docs/screenshot-home.png" width="230" alt="WalletShelf Home" />
  <img src="docs/screenshot-analytics.png" width="230" alt="WalletShelf Analytics" />
  <img src="docs/screenshot-settings.png" width="230" alt="WalletShelf Settings" />
</p>

## Install

1. Visit the [WalletShelf Releases](https://github.com/vxnkat/WalletShelf/releases) page.
2. Download the latest `WalletShelf` APK.
3. Open the downloaded APK on your Android device.
4. If prompted, allow installation from that source.
5. Launch WalletShelf and create your first account.

**Updating from an earlier version?**

Install the newer APK over your existing installation. Your existing app data should remain intact when the package identity and signing key remain unchanged and the new version code is higher.

## Build from source

WalletShelf is built using Kotlin, Jetpack Compose and Material 3.

**Requirements**
- JDK 17
- Android SDK
- Gradle Wrapper

Build the release APK:

```bash
./gradlew :app:assembleRelease
```

Output:

```text
app/build/outputs/apk/release/app-release.apk
```

A locally built release may use a debug signing key if no release signing configuration is supplied. For distributable releases, configure your own signing key.

## Release signing

All published versions must use the same signing identity to support normal in-place Android updates.

**Create your signing key once:**

```bash
keytool -genkeypair -v \
  -keystore walletshelf.jks \
  -alias walletshelf \
  -keyalg RSA \
  -keysize 2048 \
  -validity 36500
```

Keep your keystore and passwords securely backed up.

**GitHub Actions configuration**

Add the following repository secrets:

| Secret | Purpose |
|:--|:--|
| `KEYSTORE_BASE64` | Base64-encoded signing keystore |
| `KEYSTORE_PASSWORD` | Keystore password |
| `KEY_ALIAS` | Signing key alias |
| `KEY_PASSWORD` | Signing key password |

Never commit your keystore, passwords or signing credentials to the repository.

## Automated releases

WalletShelf uses GitHub Actions for automated Android builds.

- **Manual releases only:** nothing is built when you push code. Open **Actions → Build APK → Run workflow**, keep `main`, and enter a new version tag such as `v1.0.1`.
- **What it does:** the workflow builds a signed APK, creates the tag at that exact commit and publishes a GitHub Release with `WalletShelf-<tag>.apk` and colour-coded release notes.

Example version naming:

| Version | Purpose |
|:--|:--|
| `v1.0.0` | Initial release |
| `v1.0.1` | UI overhaul |
| `v1.1.0` | Feature updates |
| `v2.0.0` | Major release |

The workflow generates version names and version codes according to its configuration.

Find published builds here:

**[GitHub Releases →](https://github.com/vxnkat/WalletShelf/releases)**

## Privacy

Privacy isn't an optional feature of WalletShelf. It's a core design principle.

- No account registration.
- No cloud storage.
- No analytics.
- No crash reporting.
- No internet permission.
- No background data transmission.

Financial information stays inside the application's private storage on your device.

Exports, backups and shared files are handled only when you explicitly choose to create or share them.

**Your financial data belongs to you.**

## Project credits

WalletShelf is an independently branded and modified application based on the open-source **[Ivy Wallet](https://github.com/Ivy-Apps/ivy-wallet)** project.

The application has been adapted with its own visual identity, interface refinements, privacy-focused changes and additional functionality.

Original project contributors retain their respective credits.

## Developer

<div align="center">

<a href="https://github.com/vxnkat">
  <img src="https://github.com/vxnkat.png" width="110" alt="Vxnkat GitHub avatar">
</a>

### Vxnkat

**Independent Developer · Android & Full-Stack Development**

Building digital experiences with a focus on privacy, functionality and thoughtful design.

[GitHub Profile](https://github.com/vxnkat) · [GitHub Projects](https://github.com/vxnkat?tab=repositories)

*Designed, customised and maintained by Vxnkat.*

</div>

## Credits & license

- **Original project:** [Ivy Wallet](https://github.com/Ivy-Apps/ivy-wallet)
- **Developer:** [Vxnkat](https://github.com/vxnkat)
- **UI framework:** Jetpack Compose
- **Design system:** Material 3
- **Barcode library:** [ZXing](https://github.com/zxing/zxing)
- **License:** GNU General Public License v3.0

WalletShelf is distributed under the GPL-3.0 license. See [`LICENSE`](LICENSE) and [`NOTICE.md`](NOTICE.md) for licensing and attribution details.

---

<div align="center">

**WalletShelf**

*Less noise. More clarity. Complete privacy.*

Made with care by **[Vxnkat](https://github.com/vxnkat)**.

</div>
