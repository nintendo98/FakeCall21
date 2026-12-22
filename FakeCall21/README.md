# Fake Call 21

A native Java Android application designed for Android 5.0 / API 21 and newer. This is a clean-room recreation of the core fake incoming-call workflow, not a binary downgrade of the uploaded APK.

## Included
- Caller name and phone number customization
- Start a simulated incoming call immediately
- Schedule a simulated call with AlarmManager
- Cancel a scheduled call
- Full-screen incoming-call-style UI and simulated answer/end flow
- Restore a pending scheduled call after reboot

## Deliberate limits
- Does not place or receive real telephone calls.
- Does not record calls or capture microphone audio.
- Does not use Android Telecom ConnectionService, Compose, AndroidX, or API 23+ runtime permission APIs.
- Android 5.0 has no Quick Settings TileService API; a Quick Settings tile is therefore not included.

## Build
Requires JDK 17, Android SDK Platform 35, and Android Gradle Plugin 8.6.1 (Gradle 8.7).

```bash
gradle assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

`minSdk 21` and `targetSdk 28` are set in `app/build.gradle`. The app uses only platform APIs available on API 21. The build has not been executed in this environment because an Android SDK/Gradle installation is not present; build and device testing remain necessary before treating it as release-ready.
