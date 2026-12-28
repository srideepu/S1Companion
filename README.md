# S1 Companion (phone edition) — v0.1.0

An unofficial Android phone companion prototype for Ola S1 owners.

## Included
- Dark dashboard UI
- Editable demo battery percentage and estimated range
- Google Maps search shortcut
- Music app launch shortcut (YouTube Music, then Spotify)

## Important limitations
This build does **not** connect to the scooter or read live vehicle telemetry. Battery/range values are manually entered demo values. It does not modify the scooter, bypass security, or claim compatibility with Ola's internal interfaces.

## Build in Android Studio
1. Open this folder (`S1Companion`) in Android Studio.
2. Allow Gradle sync and install the requested Android SDK (compile SDK 35).
3. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

Application ID: `com.s1companion.app`  
Minimum Android: 8.0 (API 26)
