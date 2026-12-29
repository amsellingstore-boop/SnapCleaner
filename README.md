# Snap Cleaner Android starter project

Package: `com.snapfriends.manager`  
Target device: Tecno Spark 7 Pro / Android 11 (minimum SDK 23)

## What is included
- Kotlin Android starter project
- Dark Snap Cleaner home screen
- Accessibility-service declaration and settings shortcut
- GitHub Actions workflow to build a debug APK in the cloud (no Android Studio required)

## Build an APK without Android Studio
1. Create a GitHub account if you do not already have one.
2. Create a **public or private** repository named `SnapCleaner`.
3. Upload the contents of this project ZIP to the repository (the `.github/workflows/build-apk.yml` file must be included).
4. Open the repository's **Actions** tab and select **Build Snap Cleaner APK**.
5. Press **Run workflow**. Wait for the workflow to finish successfully.
6. Open the completed workflow run and download the `SnapCleaner-debug-apk` artifact.
7. Extract the downloaded artifact ZIP. It contains `app-debug.apk`. Transfer it to your Tecno phone and install it. You may need to allow installation from that file manager/browser.

## Important limitations
This is a starter project, not a finished Snapchat manager. It does not connect to Snapchat, read a user's friend list, identify non-mutual friends, or remove anyone. Snapchat does not provide a public third-party API for complete friend-list relationship data or bulk friend removal. An accessibility service cannot reliably infer hidden relationship state from the screen. Do not enter Snapchat credentials into third-party apps.

The APK produced by this workflow is a **debug build**, suitable for initial device testing, not a signed release for public distribution.
