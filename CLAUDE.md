# Fylgja

A Flutter app that watches for mobile and internet coverage in the background and alerts the user with sound and vibration when coverage is found. It is made for hikers and people outside coverage. The UI is in Norwegian.

## Status

- **Android:** released on Google Play (package `no.fylgja.app`). Maintained by Lioncour. See `UPLOAD_TO_PLAY_STORE.md` and `PLAY_STORE_SETUP.md`.
- **iOS:** released on the App Store. The first release was 1.0.25 (build 88), submitted 2026-12-01. Maintained by hakon0601. See `IOS_APP_STORE.md` for:
  - App Store Connect facts
  - the release steps
  - what must stay in sync with the privacy policy

## Layout

- `lib/pages/`: screens: main, onboarding, settings, statistics, about, developer settings.
- `lib/viewmodels/main_viewmodel.dart`: search state and the connectivity check against `https://www.google.com/generate_204`.
- `lib/services/`:
  - background search (`background_service.dart`)
  - native connectivity and notification bridges
  - permissions
  - coverage history (stored on the device only)
- `ios/Runner/`: iOS native code, `Info.plist` and `PrivacyInfo.xcprivacy`.
- `.github/workflows/ios-app-store.yml`: manual CI build and upload to App Store Connect with Apple cloud signing.

## Commands

```bash
flutter pub get
flutter analyze
flutter test
flutter run
```

## Things to keep in mind

- **Privacy.** The app collects no data. Location is used only while a search runs, and saved positions stay on the device. If that changes, update all of these together:
  - the privacy policy at https://janandersekroll.no/privacy (hosted outside this repo)
  - `PrivacyInfo.xcprivacy`
  - the App Privacy label in App Store Connect
- **iOS background modes.**
  - `location` keeps the search alive with the screen locked.
  - `audio` is only for the audible coverage alert. Never play silent audio to stay alive: App Review rejects it.
- **iOS is iPhone-only.** Adding iPad would need iPad screenshots and iPad review.
- **iOS build numbers** must keep increasing. The highest uploaded so far is 88.
