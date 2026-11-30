# DoubleTap Screen — OPPO A3s

This project builds a debug APK using GitHub Actions. A build starts after each push to main, or can be started manually from the Actions tab.

## Features
- Double-tap on the app's home screen to lock the phone after enabling Android Device Administrator permission.
- Can be selected as the default Home app.
- Provides instructions for enabling OPPO's built-in double-tap-to-wake gesture, if supported by the phone's ColorOS firmware.

## Important wake limitation
This app does not independently wake a fully sleeping display. Ordinary third-party Android apps cannot reliably do that on stock Android. For wake, check:
**Settings → Gesture & Motion → Screen-off Gesture → Double-tap to Turn Screen On** (menu names may vary).

## Build from GitHub on your phone
1. Open the repository's Actions tab.
2. Select **Build Android APK** and tap **Run workflow** if no build has started automatically.
3. Wait for the run to finish successfully.
4. Open the completed run and download the **DoubleTapScreen-debug-apk** artifact.
5. Extract the downloaded ZIP and install the app-debug.apk file. Android may ask you to allow installs from Chrome or Files.

## First use
1. Open DoubleTap Screen.
2. Tap **Enable screen lock permission** and approve the Device Administrator request.
3. Set DoubleTap Screen as the default Home app when Android asks, or choose it in Settings → Apps → Default apps → Home app.
4. Double-tap an empty area of the app's home screen to lock.

## Remove the app
First disable DoubleTap Screen under Settings → Security → Device admin apps, then uninstall it.

This starter build has not been verified on a physical OPPO A3s.
