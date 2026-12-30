<div align="center">

<img src="fastlane/metadata/android/en-US/images/icon.png" width="120" alt="Derafsh VPN icon">

# Derafsh VPN 🚩 | درفش

**One-tap Android VPN — the fastest available server, no technical complexity.**
**VPN اندرویدی با یک لمس — سریع‌ترین سرور در دسترس، بدون پیچیدگی فنی.**

> Derafsh (درفش کاویانی) — the legendary flag of freedom.

[![Release](https://img.shields.io/github/v/release/CheginiSoroush/Derafsh-Vpn)](https://github.com/CheginiSoroush/Derafsh-Vpn/releases)
[![License: GPL-3.0](https://img.shields.io/badge/license-GPL--3.0-blue.svg)](LICENSE)
[![Android](https://img.shields.io/badge/Android-7.0%2B-green.svg)](#build)
[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-purple.svg)](#tech-stack)

[Download](#download) · [Features](#features) · [Security & Privacy](#security--privacy) · [Build](#build) · [فارسی](#فارسی)

</div>

---

## Contents

- [About](#about)
- [Features](#features)
- [Security & Privacy](#security--privacy)
- [Download](#download)
- [Tech Stack](#tech-stack)
- [Build](#build)
- [License & Attribution](#license--attribution)
- [فارسی](#فارسی)

## About

**Derafsh** is a simple, fast, ad-supported VPN client for Android, built for people who just want a **one-tap connection** to the fastest available server. It fetches free public configuration lists, tests them automatically, and connects to the fastest one — no account, no sign-up, no manual setup. If you prefer, you can also add your own configs and use only those.

Current release: **v1.2.67** (versionCode 71), Xray core **v26.12.22**.

## Features

- 🖐️ **One-tap connect** — press the big button, the app does the rest
- ⚡ **Auto fastest server** — configs are tested automatically; the app connects to the fastest one
- 🔄 **Auto-updating configs** — free configuration lists are fetched from public sources and kept fresh
- 🧩 **Your own configs too** — add your own servers (including QR scan) and skip the free pool entirely
- 🌍 **Bilingual** — English & فارسی
- 📺 **Ad-supported** — free to use, supported by ads (see [PRIVACY.md](PRIVACY.md))
- 📦 **Two flavors** — Play Store and F-Droid (`com.derafsh.vpn.fdroid`) builds

**Protocols:** VMess, VLESS (Reality), Trojan, Shadowsocks — via Xray-core.

## Security & Privacy

Honest version, no marketing. Full policy: [PRIVACY.md](PRIVACY.md).

- **Free servers are third-party servers.** By default Derafsh downloads free public config lists and connects to the fastest available server. Those servers are operated by **unknown third parties, not the Derafsh team**. Their operator can see your traffic metadata (your IP address, connection times and volumes, and connection destinations), though encrypted content such as HTTPS stays unreadable. If you don't want your traffic passing through third-party servers, remove the free subscription in settings and use only configs you added yourself or from a provider you trust.
- **No account, no traffic logs by us.** Derafsh has no sign-up and the team operates no servers for your traffic; the Xray core runs on your device. Settings and configs stay on your device.
- **Import confirmation.** Deep links (`v2rayng://install-config…`) and shared text never import silently: a confirmation dialog shows the source first, and cancelling imports nothing. Full config URIs (which contain credentials) are not written to logs.
- **Other apps can't toggle your VPN.** The widget and Tasker receivers require a signature-level `CONTROL_VPN` permission, so another app cannot switch the VPN off (or on) behind your back. Trade-off: Tasker itself can no longer control the VPN until a user-consented automation path is designed.
- **No cloud backup of app data.** `allowBackup` is disabled, so configs are not swept into Android cloud backups.
- **Core updates are reviewed, not auto-shipped.** The daily Xray-core updater opens a **pull request** instead of pushing to `main`, and the `libv2ray.aar` is verified by **SHA-256 checksum** before anything is proposed; the build workflow re-verifies it. A human merges every core bump.
- **Ads:** depending on flavor and country, Google AdMob or Tapsell may process an advertising ID and basic device info; the F-Droid/house-ads variant sends no data to third parties. Details and opt-out in [PRIVACY.md](PRIVACY.md).

## Download

Grab the latest APK from [Releases](https://github.com/CheginiSoroush/Derafsh-Vpn/releases), or build it yourself with GitHub Actions (`Actions → Build Derafsh APK`).

## Tech Stack

- **Core**: [Xray-core](https://github.com/XTLS/Xray-core) via [AndroidLibXrayLite](https://github.com/2dust/AndroidLibXrayLite)
- **UI**: Kotlin + Jetpack Compose (Material 3)
- **Protocols**: VMess, VLESS (Reality), Trojan, Shadowsocks
- **Min Android**: 7.0 (API 24)

## Build

```bash
git clone --recurse-submodules https://github.com/CheginiSoroush/Derafsh-Vpn.git
cd Derafsh-Vpn
# open the V2rayNG/ folder in Android Studio, or:
cd V2rayNG && ./gradlew assembleRelease
```

CI builds are signed automatically if you provide the `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD` repository secrets to sign with your own release key; without them the workflow still succeeds and produces an **unsigned** release APK.

## License & Attribution

This project is licensed under the **GNU General Public License v3.0** — see [LICENSE](LICENSE).

Derafsh is based on [v2rayNG](https://github.com/2dust/v2rayNG) by 2dust, licensed under GPL-3.0. All modifications are documented in this repository and released under the same license.

---

## فارسی

**درفش** یک کلاینت VPN ساده، سریع و تبلیغ‌محور برای اندروید است؛ برای کسانی که فقط یک **اتصال با یک لمس** به سریع‌ترین سرور در دسترس می‌خواهند، بدون هیچ پیچیدگی فنی. فهرست کانفیگ‌های رایگان عمومی را می‌گیرد، خودکار تست می‌کند و به سریع‌ترین وصل می‌شود — بدون حساب کاربری و ثبت‌نام. اگر ترجیح می‌دهید، کانفیگ‌های خودتان را اضافه کنید و فقط از همان‌ها استفاده کنید.

نسخه فعلی: **v1.2.67** — هسته Xray نسخه **v26.12.22**.

### ویژگی‌ها

- 🖐️ **اتصال با یک لمس** — دکمه بزرگ را بزنید، بقیه‌اش با اپ است
- ⚡ **سریع‌ترین سرور خودکار** — کانفیگ‌ها خودکار تست و سریع‌ترین انتخاب می‌شود
- 🔄 **به‌روزرسانی خودکار کانفیگ‌ها** از منابع عمومی رایگان
- 🧩 **کانفیگ شخصی** — سرورهای خودتان را هم می‌توانید اضافه کنید (از جمله با اسکن QR)
- 🌍 **دوزبانه** — فارسی و English
- 📺 **رایگان با تبلیغات** — جزئیات در [PRIVACY.md](PRIVACY.md)

### امنیت و حریم خصوصی

نسخه صادقانه‌اش، بدون تبلیغات. سیاست کامل: [PRIVACY.md](PRIVACY.md).

- **سرورهای رایگان، سرور شخص ثالث‌اند.** درفش به‌صورت پیش‌فرض کانفیگ‌های عمومی رایگان را دانلود و به سریع‌ترین سرور وصل می‌شود. این سرورها را **اشخاص ثالث ناشناس اداره می‌کنند، نه تیم درفش**؛ اپراتورشان می‌تواند فراداده ترافیک شما (IP، زمان و حجم اتصال و مقصدها) را ببیند، هرچند محتوای رمزنگاری‌شده مثل HTTPS خوانا نیست. اگر نمی‌خواهید ترافیکتان از سرور شخص ثالث بگذرد، اشتراک رایگان را در تنظیمات حذف کنید و فقط از کانفیگ‌های خودتان یا ارائه‌دهنده مورد اعتمادتان استفاده کنید.
- **بدون حساب و بدون لاگ ترافیک از طرف ما**؛ هسته Xray روی دستگاه خودتان اجرا می‌شود و تنظیمات و کانفیگ‌ها روی دستگاه می‌مانند.
- **تأیید قبل از ایمپورت:** دیپ‌لینک و متن اشتراک‌گذاری‌شده هرگز بی‌صدا ایمپورت نمی‌شوند؛ اول دیالوگ تأیید با نام منبع نشان داده می‌شود و لغو یعنی هیچ ایمپورتی انجام نمی‌شود. URI کامل کانفیگ (که اعتبارنامه دارد) در لاگ نوشته نمی‌شود.
- **اپ‌های دیگر نمی‌توانند VPN شما را خاموش/روشن کنند**؛ receiverهای ویجت و Tasker مجوز سطح امضای `CONTROL_VPN` می‌خواهند. مصالحه‌اش این است که فعلاً خود Tasker هم نمی‌تواند VPN را کنترل کند.
- **بکاپ ابری داده اپ خاموش است** (`allowBackup=false`) تا کانفیگ‌ها وارد بکاپ ابری اندروید نشوند.
- **آپدیت هسته با بازبینی انسانی است:** آپدیتر روزانه هسته Xray به‌جای پوش مستقیم روی main، **PR** باز می‌کند و فایل هسته با **چک‌سام SHA-256** بررسی می‌شود.

### دانلود و بیلد

آخرین APK را از [Releases](https://github.com/CheginiSoroush/Derafsh-Vpn/releases) بگیرید یا خودتان بیلد کنید (بخش [Build](#build) بالا).

### لایسنس

تحت **GPL-3.0** — فایل [LICENSE](LICENSE). درفش بر پایه [v2rayNG](https://github.com/2dust/v2rayNG) ساخته شده و همه تغییراتش در همین ریپو مستند و با همان لایسنس منتشر می‌شود.
