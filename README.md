# HubChat Android SDK

ویجت چت پشتیبانی هاب‌چت برای اپ‌های اندروید (Kotlin/Java)، با همان ظاهر و امکانات ویجت سایت. حداقل `minSdk 21`.

## امکانات
- دکمه‌ی شناور با رنگ، آیکن، متن و جایگاهی که در پنل هاب‌چت تنظیم کرده‌اید
- پنل گفتگو با همان ظاهر و امکانات ویجت سایت: ارسال فایل و عکس، پایگاه دانش، ساعات کاری و نظرسنجی رضایت
- شمارنده‌ی پیام‌های خوانده‌نشده روی دکمه، حتی وقتی پنل بسته است
- تغییر ظاهر از پنل، بدون نیاز به انتشار نسخه‌ی جدید اپ
- پیام‌های کاربران در صندوق ورودی هاب‌چت، کنار تلگرام، بله، روبیکا و بقیه‌ی کانال‌ها

## کلید کانال
کلید را از پنل هاب‌چت بگیرید: «تنظیمات > کانال‌ها > افزودن کانال > اپلیکیشن موبایل». کلید با `hc_` شروع می‌شود و در صفحه‌ی همان کانال، کنار نمونه‌کد نصب، نمایش داده می‌شود.

## نصب
از JitPack:

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

// app/build.gradle.kts
implementation("com.github.HubChat-ai:HubChat-android:1.1.0")
```

## استفاده
```kotlin
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        HubChat.init(this, "hc_xxxxxxxxxxxxxxxxxxxxxxxx")
    }
}

// دکمه‌ی شناور روی صفحه:
HubChatLauncher.attach(this)            // در onCreate اکتیویتی
// یا در XML: <ir.hubchat.sdk.HubChatLauncher android:layout_gravity="bottom|start" ... />

// باز کردن از دکمه‌ی خودتان:
HubChat.open(context)

// تعداد خوانده‌نشده:
HubChat.addListener(object : HubChatListener { override fun onUnreadChanged(count: Int) { } })
```


### صفحه‌ی فعلی کاربر

اپراتور کنار گفتگو می‌بیند کاربر الان در کدام صفحه‌ی اپ است:

```kotlin
HubChat.setScreen("checkout", "تکمیل خرید")
```

### معرفی کاربر لاگین‌کرده

```kotlin
HubChat.identify(mapOf(
    "user_id" to user.id,
    "name" to user.fullName,
    "mobile" to user.mobile,
    "custom" to mapOf("plan" to "VIP"),
    "signature" to signatureFromYourServer, // HMAC-SHA256 شناسه با کلید مخفی، روی سرور
))

HubChat.logout() // هنگام خروج از حساب
```

همه‌ی فیلدها و روش ساخت امضا: https://hubchat.ir/docs/widget-identify

## پشتیبانی
- مستندات: https://hubchat.ir/docs/connect-channel/mobile_sdk
- گزارش مشکل: بخش Issues همین مخزن
- وب‌سایت: https://hubchat.ir

## مجوز
Copyright 2026 HubChat

این SDK تحت مجوز [Apache License 2.0](LICENSE) منتشر می‌شود. نسخه‌های 1.1.0 و قبل از آن تحت مجوز MIT هستند.
