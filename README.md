TikTok 120Hz LSPosed Module - Auto-build repo
---------------------------------------------
This repo contains:
- Android app module with LSPosed hook (app/)
- Magisk module skeleton (magisk-module/)
- GitHub Actions workflow (.github/workflows/build.yml) that builds APK and packages magisk zip.

How to use:
1) Push this repo to GitHub (private is fine).
2) On GitHub, Actions will start, build the APK, and create an artifact `tiktok120hz-magisk.zip`.
3) Download the artifact from the Actions run and flash via Magisk Manager.

Or build locally:
- Open `app` in Android Studio and build APK. Copy APK to magisk-module/system/priv-app/TikTok120Hz/TikTok120Hz.apk
- From magisk-module folder run: zip -r ../tiktok120hz-magisk.zip .

IMPORTANT: Modifying apps may violate Terms of Service. Use at your own risk.
