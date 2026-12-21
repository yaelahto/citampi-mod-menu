# Citampi Mod Menu - Manual Build Guide

## Current Status

✅ Project structure created
✅ Java source code written  
✅ Android resources (layouts, strings, themes) created
✅ AndroidManifest.xml configured
❌ APK not yet built (needs Android SDK build-tools)

## What You Have

```
CitampiModMenu/
├── app/
│   ├── src/main/
│   │   ├── java/com/citampi/modmenu/
│   │   │   ├── MainActivity.java
│   │   │   └── ModMenuService.java
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── floating_button.xml
│   │   │   │   └── overlay_menu.xml
│   │   │   └── values/
│   │   │       ├── strings.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
├── README.md
├── MEMORY_ACCESS_GUIDE.md
└── QUICK_START.md
```

## Features Implemented

### 💰 Money Editor
- Input field for custom money amount (0-999,999,999)
- "Set Money" button to apply

### 📊 Stats Editor  
- Sliders for Energy, Hunger, Social (0-100)
- Real-time label updates
- "Apply Stats" button

### ⏱️ Time Control
- Spinner with speed options: 1x, 2x, 5x, 10x, 50x
- "Set Speed" button

### 🎨 UI
- Floating overlay button (draggable 🎮 emoji)
- Semi-transparent overlay menu panel
- Material Design styling

## How to Build APK

### Option 1: Android Studio (Recommended)

1. **Download Android Studio:**
   - Go to: https://developer.android.com/studio
   - Download and install

2. **Open Project:**
   - Launch Android Studio
   - File → Open
   - Select: `C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu`
   - Wait for Gradle sync (first time may take 5-10 minutes)

3. **Build APK:**
   - Build → Make Project (or Ctrl+F9)
   - Or: Build → Build Bundle(s) / APK(s) → Build APK(s)

4. **Find APK:**
   - Location: `app/build/outputs/apk/debug/app-debug.apk`
   - Or: `app/build/outputs/apk/release/app-release.apk`

### Option 2: Command Line with Gradle

If you have Gradle installed:

```bash
cd "C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu"
gradle assembleDebug
```

APK will be at: `app/build/outputs/apk/debug/app-debug.apk`

### Option 3: Manual Build (Advanced)

If you want to build without Android Studio:

1. **Install Android SDK Build Tools:**
   - Use SDK Manager to install:
     - build-tools;34.0.0
     - platforms;android-34
     - platform-tools

2. **Compile and Package Manually:**
   ```bash
   # Compile Java
   javac -d build/classes -source 1.8 -target 1.8 app/src/main/java/com/citampi/modmenu/*.java
   
   # Compile resources with aapt2
   aapt2 compile --dir app/src/main/res -o build/res.zip
   
   # Link resources
   aapt2 link -o build/app.apk --manifest app/src/main/AndroidManifest.xml -I android.jar build/res.zip
   
   # Add classes
   d8 --lib android.jar --output build/ build/classes/com/citampi/modmenu/*.class
   
   # Add dex to APK
   zip -u build/app.apk build/classes.dex
   ```

## Installation

Once you have the APK:

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

Or drag and drop the APK file to your Android device.

## Usage

1. **Launch the app** - it will request overlay permission
2. **Grant permission** when prompted
3. **Start Citampi Stories game**
4. **Tap the floating 🎮 button** to open mod menu
5. **Use the controls:**
   - Enter money amount and tap "Set Money"
   - Adjust stat sliders and tap "Apply Stats"  
   - Select speed from dropdown and tap "Set Speed"
6. **Tap 🎮 button again** to close menu

## Technical Details

- **Package:** com.citampi.modmenu
- **Min SDK:** 29 (Android 10)
- **Target SDK:** 36
- **Language:** Java
- **Permissions:** SYSTEM_ALERT_WINDOW (overlay)

## Memory Access Note

The current implementation shows Toast messages when you use the mod menu features. To actually modify the game:

1. **Find memory offsets** using GameGuardian or Frida (see MEMORY_ACCESS_GUIDE.md)
2. **Update the offset constants** in ModMenuService.java:
   ```java
   private static final long MONEY_OFFSET = 0x12345678; // Replace with real offset
   private static final long ENERGY_OFFSET = 0x12345680;
   // etc.
   ```
3. **Implement actual memory writes** in setMoney(), setStats(), setTimeScale()

## Troubleshooting

**Build fails?**
- Make sure Android SDK is installed
- Check that you have the right build-tools version
- Try: `gradle clean build`

**App doesn't show overlay?**
- Grant "Display over other apps" permission in Settings
- Check: Settings → Apps → Citampi Mod Menu → Permissions

**Can't find the APK?**
- Look in: `app/build/outputs/apk/debug/`
- Or: `app/build/outputs/apk/release/`

## Next Steps

1. Build the APK using one of the methods above
2. Install on your Android device
3. Test with Citampi Stories game
4. Find actual memory offsets and update the code
5. Rebuild and test the modded functionality

Enjoy your modded Citampi Stories! 🎮✨