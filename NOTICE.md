# Notice

WalletShelf is a modified version of **Ivy Wallet** (https://github.com/Ivy-Apps/ivy-wallet),
an open-source app released under the **GNU General Public License v3.0**.
The original license text is in the `LICENSE` file, and WalletShelf is released under the same license.

## Changes made for WalletShelf (2026, by Vxnkat - https://github.com/vxnkat)

- Renamed to WalletShelf, new package name (`com.vxnkat.walletshelf`), new icon and a black + lime theme.
- Added an Analytics tab to the bottom navigation.
- Added export of the last 30 days of records.
- New Settings screen with a Dark / Light / System theme selector and an Offline badge.
- Removed the internet and location permissions, Firebase (analytics, crash reporting, polls),
  Google Play review prompts and the contributors / releases screens.
- New release setup: signing, version numbers from Git tags and a GitHub Actions workflow.

Open-source libraries used by the app are listed inside the app and in `gradle/libs.versions.toml`.
