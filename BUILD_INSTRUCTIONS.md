# Citampi Mod Menu - Build Instructions

## Option 1: Using Android Studio (Recommended)

1. **Open Android Studio**
2. **File → Open** → Select: `C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu`
3. **Wait for Gradle sync** (first time may take a few minutes)
4. **Build → Make Project** (or Ctrl+F9)
5. **APK location:** `app\build\outputs\apk\debug\app-debug.apk`

## Option 2: Using Command Line (If Gradle is installed)

\\\ash
cd "C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu"
gradle assembleDebug
\\\

## Option 3: Using Our Build Script

1. **Install Android SDK Build Tools** via Android Studio SDK Manager
2. **Run:** `build-apk.bat` in the project directory

## Installing the APK

\\\ash
adb install app\build\outputs\apk\debug\app-debug.apk
\\\

Or drag and drop the APK to your device.

## What You Get

- **File:** `app-debug.apk` (~2-5 MB)
- **Package:** `com.citampi.modmenu`
- **Min Android:** 10 (API 29)
- **Target Android:** 14 (API 36)

## Features Included

✓ Money Editor - Set custom money amounts
✓ Stats Editor - Adjust energy, hunger, social
✓ Time Control - Speed from 1x to 50x
✓ Floating overlay button
✓ Material Design UI

## After Installation

1. Open the app once to grant overlay permission
2. Start Citampi Stories game
3. Tap the floating 🎮 button
4. Use the mod menu!

## Troubleshooting

**Build fails?**
- Make sure Android SDK is installed
- Check that you have Android 10+ SDK selected
- Try: `gradle clean build`

**App doesn't show overlay?**
- Grant "Display over other apps" permission
- Check: Settings → Apps → Citampi Mod Menu → Permissions

**Can't find the APK?**
- Look in: `app\build\outputs\apk\debug\`
- Or: `app\build\outputs\apk\release\` for release build

## Project Structure

\\\
CitampiModMenu/
├── app/
│   ├── src/main/
│   │   ├── java/com/citampi/modmenu/
│   │   │   ├── MainActivity.java
│   │   │   └── ModMenuService.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   └── values/
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
\\\

## Next Steps After Build

1. **Test the mod menu** with the game
2. **Find memory offsets** (see MEMORY_ACCESS_GUIDE.md)
3. **Update offsets** in ModMenuService.java
4. **Rebuild and test**

Enjoy your modded Citampi Stories! 🎮
