Night Clock - Android (Kotlin + WebView).
Build: open this folder in Android Studio (Build > Build APK) or push to GitHub and run the "Build APK" workflow.
Screensaver fallback (adb): adb shell settings put secure screensaver_components com.nightclock.app/.ClockDreamService ; adb shell settings put secure screensaver_enabled 1 ; adb shell settings put secure screensaver_activate_on_sleep 1
