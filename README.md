# Citampi Stories Mod Menu

Simple Android overlay mod menu for Citampi Stories RPG Love Life game.

## Features

### 💰 Money Editor
- Set custom money amount (0 - 999,999,999)
- Instant apply to game

### 📊 Stats Editor
- Adjust player statistics with sliders:
  - Energy (0-100)
  - Hunger (0-100)
  - Social (0-100)
- Real-time preview

### ⏱️ Time Control
- Modify game speed:
  - 1x (Normal)
  - 2x (Fast)
  - 5x (Very Fast)
  - 10x (Blazing)
  - 50x (Insane)

## Installation

1. Build the APK:
   ```bash
   ./gradlew assembleDebug
   ```

2. Install on device:
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

3. Grant overlay permission when prompted

4. Launch the app and the floating button will appear over the game

## Usage

1. Start Citampi Stories game
2. Tap the floating 🎮 button to open mod menu
3. Use the controls to modify game values
4. Tap the button again to close the menu

## Technical Details

- **Min SDK:** 29 (Android 10)
- **Target SDK:** 36
- **Language:** Java
- **Architecture:** ARM64 (matches game)

## Memory Offsets

The mod menu needs to locate these in the game's memory:
- `player_money` - Current money value
- `player_energy` - Energy stat
- `player_hunger` - Hunger stat
- `player_social` - Social stat
- `Time.timeScale` - Unity time scale

These offsets need to be found by reverse engineering `libil2cpp.so`.

## Notes

- Requires `SYSTEM_ALERT_WINDOW` permission
- Works as overlay service (foreground service)
- No root required (uses standard Android APIs)
- Compatible with Citampi Stories 1.90.0

## Building

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Clean build
./gradlew clean build
```

## License

MIT License - Free to use and modify