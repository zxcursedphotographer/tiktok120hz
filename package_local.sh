#!/bin/sh
# Run after building the APK locally and copying it to magisk-module/system/priv-app/TikTok120Hz/TikTok120Hz.apk
cd magisk-module
zip -r ../tiktok120hz-magisk.zip .
echo Created ../tiktok120hz-magisk.zip
