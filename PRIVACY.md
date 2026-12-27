# سیاست حریم خصوصی درفش (Derafsh VPN Privacy Policy)

**تاریخ اثرگذاری:** ۳۰ اکتبر ۲۰۲۶ — **به‌روزرسانی:** ۳۱ اکتبر ۲۰۲۶ — **اپلیکیشن:** درفش (`com.derafsh.vpn`)

---

## فارسی

اپلیکیشن «درفش» (به‌همراه نسخه فدورای آن `com.derafsh.vpn.fdroid`) توسط تیم درفش توسعه داده می‌شود. حریم خصوصی شما برای ما جدی است؛ این سند به زبان ساده توضیح می‌دهد چه اطلاعاتی پردازش می‌شود و چه اطلاعاتی **هرگز** جمع نمی‌شود.

### ۱. اطلاعاتی که جمع نمی‌کنیم

- ❌ حساب کاربری، نام، ایمیل یا شماره تلفن — درفش **ثبت‌نام ندارد**.
- ❌ محتوای ترافیک اینترنت شما — هستهٔ VPN (Xray) روی دستگاه خودتان اجرا می‌شود و تیم درفش سروری برای ترافیک شما اداره نمی‌کند؛ اما اگر از کانفیگ‌های رایگان پیش‌فرض استفاده کنید، ترافیک شما از سرورهای شخص ثالث عبور می‌کند (بخش ۳ را ببینید).
- ❌ لاگ سایت‌های بازدیدشده، تاریخچه مرور یا موقعیت دقیق.

### ۲. اطلاعاتی که روی دستگاه شما می‌ماند

- تنظیمات و کانفیگ‌های VPN که خودتان اضافه می‌کنید یا از اشتراک عمومی رایگان دریافت می‌کنید.
- شناسه تصادفی اتصال‌ها و آمار مصرف، فقط به‌صورت محلی.

### ۳. اشتراک کانفیگ رایگان

درفش به‌صورت پیش‌فرض، فهرست کانفیگ‌های عمومی و رایگان را از منابع عمومی شخص ثالث (از جمله مخزن‌های عمومی گیت‌هاب) دانلود می‌کند و برای اتصال، سریع‌ترین سرور در دسترس از میان آن‌ها را انتخاب می‌کند. نکتهٔ مهم: این سرورهای رایگان را **اشخاص ثالث ناشناس اداره می‌کنند، نه تیم درفش**. وقتی به یکی از آن‌ها وصل می‌شوید، اپراتور آن سرور می‌تواند فرادادهٔ ترافیک شما را ببیند (نشانی IP شما، زمان و حجم اتصال و مقصدهای اتصال)، هرچند محتوای رمزنگاری‌شدهٔ ترافیک (مثل HTTPS) برای او خوانا نیست. خود درخواست دانلود فهرست، دادهٔ شخصی نمی‌فرستد. اگر نمی‌خواهید ترافیکتان از سرورهای شخص ثالث بگذرد، اشتراک رایگان را در تنظیمات حذف کنید و فقط از کانفیگ‌هایی استفاده کنید که خودتان اضافه کرده‌اید یا به ارائه‌دهنده‌اش اعتماد دارید.

### ۴. تبلیغات (Google AdMob و Tapsell)

برای تأمین هزینه‌ها، درفش تبلیغ نمایش می‌دهد. بسته به نسخه و کشور شما، این شبکه‌ها ممکن است فعال باشند:

**Google AdMob** — به‌عنوان یک پردازشگر مستقل، ممکن است موارد زیر را پردازش کند:

- **شناسه تبلیغات دستگاه** (Advertising ID)
- اطلاعات فنی دستگاه (مدل، نسخه سیستم‌عامل، زبان)
- موقعیت تقریبی (سطح کشور/شهر، براساس IP)

این داده‌ها توسط گوگل طبق [سیاست حریم خصوصی گوگل](https://policies.google.com/privacy) مدیریت می‌شود. درفش **شناسه تبلیغات را ذخیره یا منتقل نمی‌کند** و از آن برای هدف‌گیری شخصی استفاده نمی‌نماید.

**Tapsell (شبکه تبلیغاتی ایرانی)** — ممکن است شناسه تبلیغات و اطلاعات فنی دستگاه را برای نمایش تبلیغات پردازش کند؛ طبق [سیاست حریم خصوصی تپسل](https://tapsell.ir/privacy-policy).

**تبلیغ خانگی (House Ads):** اگر هیچ‌کدام از شبکه‌های بالا در نسخه شما فعال نباشند، فقط «تبلیغ خانگی» درفش نمایش داده می‌شود که کاملاً اول‌شخص است و **هیچ داده‌ای** برای شخص ثالث ارسال نمی‌کند.

**حق انصراف:** می‌توانید شخصی‌سازی تبلیغات را در تنظیمات اندروید (Privacy → Ads → Delete advertising ID) غیرفعال کنید؛ تبلیغات همچنان نمایش داده می‌شود ولی شخصی‌سازی نمی‌شود.

### ۵. دسترسی‌های اپ

| دسترسی | دلیل |
|---|---|
| `INTERNET` / `FOREGROUND_SERVICE` | برقراری تونل VPN |
| `VPN Service` | ایجاد رابط تونل محلی |
| `POST_NOTIFICATIONS` | نمایش وضعیت اتصال پایدار |
| `AD_ID` (فقط نسخه Play) | نمایش تبلیغات AdMob |
| `RECEIVE_BOOT_COMPLETED` | شروع خودکار در صورت فعال بودن تنظیم |
| دوربین (اختیاری) | فقط برای اسکن QR کانفیگ با انتخاب خودتان |
| حافظه (اختیاری) | فقط برای وارد/خروج کردن فایل کانفیگ با انتخاب خودتان |

### ۶. کودکان

درفش برای کودکان زیر ۱۳ سال هدف‌گذاری نشده و عمداً داده‌ای از آن‌ها جمع نمی‌کند.

### ۷. تغییرات این سند

اگر این سیاست تغییر کند، نسخه جدید در همین آدرس منتشر و شماره نسخه اپلیکیشن به‌روزرسانی می‌شود. در صورت تغییرات مهم، هنگام باز شدن برنامه تأیید دوبارهٔ شما گرفته می‌شود (صفحهٔ «حریم خصوصی و شرایط» در اولین اجرا).

### ۸. تماس

هر پرسشی درباره حریم خصوصی دارید، از طریق بات تلگرام [@PDerafshVpnbot](https://t.me/PDerafshVpnbot) بپرسید.

---

## English

The **Derafsh** app (`com.derafsh.vpn`, plus its F-Droid flavor `com.derafsh.vpn.fdroid`) is developed by the Derafsh team. We take your privacy seriously. This policy explains, in plain language, what is processed and what is **never** collected.

### 1. What we do NOT collect

- ❌ No account, name, email, or phone number — Derafsh has **no sign-up**.
- ❌ No internet traffic content — the VPN core (Xray) runs on your device and the Derafsh team operates no servers for your traffic; however, if you use the default free configs, your traffic passes through third-party servers (see section 3).
- ❌ No browsing history, visited-site logs, or precise location.

### 2. What stays on your device

- VPN profiles/configs you add or fetch from the built-in free subscription.
- Connection identifiers and usage counters, stored locally only.

### 3. Free config subscription

By default, Derafsh downloads public, community-maintained lists of free configs from third-party public sources (including public GitHub repositories) and connects to the fastest available server among them. Important: these free servers are **operated by unknown third parties, not by the Derafsh team**. When you connect through one, its operator can see your traffic metadata (your IP address, connection timing and volume, and connection destinations), although encrypted content such as HTTPS remains unreadable to them. The list download itself sends no personal data. If you do not want your traffic to pass through third-party servers, remove the free subscription in settings and use only configs you added yourself or whose provider you trust.

### 4. Advertising (Google AdMob & Tapsell)

To fund development, Derafsh shows ads. Depending on your app version and country, these networks may be active:

**Google AdMob** — as an independent controller, Google may process:

- Your device's **Advertising ID**
- Technical device info (model, OS version, language)
- Approximate location (country/city level, IP-based)

Google handles this data under the [Google Privacy Policy](https://policies.google.com/privacy). Derafsh itself **never stores or shares** your advertising ID and does not build personal profiles.

**Tapsell (Iranian ad network)** — may process your Advertising ID and technical device info to serve ads, under the [Tapsell Privacy Policy](https://tapsell.ir/privacy-policy).

**House ads:** if none of the networks above are active in your build, you will only see Derafsh "house ads" — strictly first-party, sharing **no data** with third parties.

**Opt-out:** disable ad personalization in Android settings (Privacy → Ads → Delete advertising ID). Ads may still appear, but they will not be personalized.

### 5. App permissions

| Permission | Purpose |
|---|---|
| `INTERNET` / `FOREGROUND_SERVICE` | Establishing the VPN tunnel |
| `VPN Service` | Creating the local tunnel interface |
| `POST_NOTIFICATIONS` | Persistent connection status |
| `AD_ID` (Play flavor only) | Serving AdMob ads |
| `RECEIVE_BOOT_COMPLETED` | Optional start-on-boot when enabled in settings |
| Camera (optional) | Only if you choose to scan a config QR code |
| Storage (optional) | Only to import/export a config file you select |

### 6. Children

Derafsh is not directed at children under 13 and we do not knowingly collect their data.

### 7. Changes to this policy

If this policy changes, the new version is published at this address and the app version is updated. For material changes, we ask for your consent again the next time you open the app (the "Privacy & terms" step of first-run onboarding).

### 8. Contact

For any privacy question, please contact the Telegram bot [@PDerafshVpnbot](https://t.me/PDerafshVpnbot).
