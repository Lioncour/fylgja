# Fylgja on the App Store (iOS)

## Release history

| Version | Build | Submitted | Status |
|---|---|---|---|
| 1.0.25 | 88 | 2026-12-01 | Approved and released (first App Store release) |

The first release was archived and uploaded from Xcode on a Mac, not from CI.

## App Store Connect facts

| | |
|---|---|
| App name | Fylgja |
| Apple ID (App Store Connect) | 6817084619 |
| Bundle ID | `no.janandersekroll.fylgja` |
| Apple Developer team | `YQ3BBCJN97` |
| Primary language | Norwegian |
| Devices | iPhone only (`TARGETED_DEVICE_FAMILY = 1`); Mac and Vision Pro availability turned off |
| Category | Utilities (secondary: Navigation) |
| Age rating | 4+ (every questionnaire answer is No/None) |
| Price | Free |
| Availability | 174 countries/regions. China mainland is left out, because it needs a Security Assessment and an AIGC declaration |
| Privacy policy | https://janandersekroll.no/privacy |
| App Privacy label | Data Not Collected |
| Support URL | https://github.com/Lioncour/fylgja |

## Keep these in sync

Apple reviews these against each other. When the app's behaviour changes, update all of them:

- **Privacy policy** at janandersekroll.no/privacy (hosted outside this repo). It says:
  - location is used only during a search;
  - the GPS position where coverage was found is saved on the device only;
  - the app sends an empty connectivity check to `https://www.google.com/generate_204`.
- **`ios/Runner/PrivacyInfo.xcprivacy`**: collects no data types.
- **App Privacy** in App Store Connect: Data Not Collected.
- **Location usage strings** in `ios/Runner/Info.plist`.
- **`UIBackgroundModes`** in `Info.plist`:
  - `location` keeps a search running with the screen locked.
  - `audio` plays the audible coverage alert while locked.
  - Apple rejects apps that play silent audio just to stay alive. Never use `audio` for that.
- **Notes for App Review** on the version page. They explain both background modes, say that no sign-in is needed, and describe how to test: start a search in Airplane Mode, lock the screen, then turn Wi-Fi back on.

## Releasing a new version

1. **Bump the version** in `pubspec.yaml`. The part before `+` is the App Store version.
2. **Use a new build number.** It must be higher than any build already uploaded (88 so far).
3. **Build and upload.** Either way works:
   - **From Xcode:**
     1. Open `ios/Runner.xcworkspace`.
     2. Choose Product → Archive.
     3. In Organizer, choose Distribute App → App Store Connect.
     4. Let Xcode manage signing and build numbers.
   - **From CI:** run the **iOS App Store** workflow (`.github/workflows/ios-app-store.yml`) from the Actions tab:
     - Start it with `gh workflow run ios-app-store.yml --ref <branch>`.
     - The workflow signs with Apple's cloud signing and uses `100 + run number` as the build number.
     - It needs the repository secrets `ASC_KEY_ID`, `ASC_ISSUER_ID` and `ASC_PRIVATE_KEY`, all from one App Store Connect API key with the **Admin** role.
     - Only the repo owner can add secrets, because this is a personal-account repo.
4. **Create a new version in App Store Connect** and attach the build. Check that it is the newest build: App Store Connect warns if a newer one exists.
5. **Update "What's New"** (required for updates). Change screenshots and description only if the app changed.
6. **Submit.** Click Add for Review, then Submit for Review. Review usually takes up to 48 hours.

## Screenshots

- **Slot:** "iPhone with Dynamic Island (medium display)" accepts 1206×2622 or 1179×2556. App Store Connect scales them down for smaller iPhones.
- **Sizes that fail:** the iPhone 17 Pro Max simulator saves 1320×2868, which this slot rejects with "File dimensions are invalid".
- **Make them fit:** resize and drop the alpha channel:
  `sips -z 2622 1206 -s format jpeg in.png --out out.jpg`
- **Current set, in order:**
  1. main screen
  2. welcome onboarding page
  3. "Klar til å starte" onboarding page
  4. settings
  5. about
