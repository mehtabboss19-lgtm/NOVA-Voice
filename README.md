# NOVA Voice

A new Android voice-room app prototype built with Kotlin and Jetpack Compose.

## Step 1

Includes a two-second splash screen, local-demo login choices, Home/Popular Rooms, Moment and Message placeholders, Mine profile screen, and a nine-seat room UI with chat and voice/gift controls. Authentication, live audio, chat, and payments are not connected in this UI prototype.

## Build

Open this project in Android Studio and run the `app` configuration, or build a debug APK with Gradle:

```sh
gradle :app:assembleDebug
```

The GitHub Actions workflow at `.github/workflows/build-apk.yml` builds on pushes and pull requests and publishes `NOVA-Voice-Step1.apk` as a downloadable workflow artifact.
