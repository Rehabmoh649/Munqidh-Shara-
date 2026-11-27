# Munqidh — Android build

The app UI lives in one file: `app/src/main/assets/index.html`.
`MainActivity.java` is a thin WebView shell around it, plus a small
`AndroidStorage` bridge that saves profiles and the login session in
SharedPreferences, so records survive restarts.

## Build the APK with Android Studio (easiest)

1. Install Android Studio: https://developer.android.com/studio
2. Open Android Studio → **Open** → select this `munqidh-android` folder.
3. Let Gradle sync finish (it downloads the build tools on first run).
4. Menu **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
5. The APK appears at
   `app/build/outputs/apk/debug/app-debug.apk`.
   Rename it `Munqidh.apk` if you like.

## Install on a phone

1. Copy `app-debug.apk` to the phone.
2. Tap it; allow "Install unknown apps" for the file manager when asked.
3. Open **Munqidh** from the launcher.

Requires Android 7.0 (API 24) or newer. No special permissions are needed.

## Build from the command line (optional)

Needs JDK 17 and Gradle 8.7+ (`brew install gradle` / `sdk install gradle`):

```
cd munqidh-android
gradle assembleDebug
# output: app/build/outputs/apk/debug/app-debug.apk
```

## Editing the app

Change anything in `app/src/main/assets/index.html` and rebuild — the whole
interface (login, patient pass, doctor portal) is that single file. For a
signed release APK, use **Build → Generate Signed App Bundle / APK** in
Android Studio and create a keystore when prompted.

## Going further

- Real camera QR scanning: add a scanner library (e.g. ML Kit Barcode
  Scanning) in `MainActivity` and pass scanned text to the web app through
  another `@JavascriptInterface` method.
- Shared cloud records: replace the local bridge with Firebase Realtime
  Database or Supabase, keyed by the Munqidh ID, so doctors see patient
  records across devices.
