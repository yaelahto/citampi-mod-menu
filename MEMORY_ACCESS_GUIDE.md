# Memory Access Implementation Guide

## Finding Game Memory Offsets

To make the mod menu actually work, you need to find the real memory addresses in the game. Here's how:

### Method 1: Using GameGuardian (Easiest)

1. Install GameGuardian on rooted device
2. Start Citampi Stories game
3. Use GameGuardian to scan for values:
   - Search for current money amount
   - Change money in-game (buy/sell items)
   - Search for new value
   - Repeat until you find the address

### Method 2: Using Frida (Advanced)

```javascript
// frida-script.js
Java.perform(function() {
    // Hook Unity's money system
    var UnityPlayer = Java.use("com.unity3d.player.UnityPlayer");

    // Find money-related methods
    UnityPlayer.currentActivity.getClass().getDeclaredMethods().forEach(function(method) {
        console.log("Method: " + method.getName());
    });
});
```

### Method 3: Reverse Engineering libil2cpp.so

1. Open `libil2cpp.so` in IDA Pro or Ghidra
2. Search for strings related to game stats:
   - "money", "cash", "coins"
   - "energy", "stamina"
   - "hunger", "food"
   - "social", "friendship"

3. Find references to these strings
4. Trace back to find the memory offsets

### Example Memory Access Code

```java
// MemoryAccess.java
public class MemoryAccess {

    private static final String GAME_PACKAGE = "com.ikanasinproduction.cintadicitampi";

    // These offsets need to be found via reverse engineering
    private static final long MONEY_OFFSET = 0x12345678;
    private static final long ENERGY_OFFSET = 0x12345680;
    private static final long HUNGER_OFFSET = 0x12345684;
    private static final long SOCIAL_OFFSET = 0x12345688;
    private static final long TIME_SCALE_OFFSET = 0x12345690;

    public static void setMoney(int amount) {
        try {
            // Method 1: Via Unity API (if accessible)
            // UnityPlayer.currentActivity.runOnUiThread(() -> {
            //     // Access game's money variable
            // });

            // Method 2: Direct memory write (requires root or native code)
            // WriteInt(MONEY_OFFSET, amount);

            // Method 3: Via SharedPreferences (if game uses it)
            SharedPreferences prefs = context.getSharedPreferences("game_prefs", MODE_PRIVATE);
            prefs.edit().putInt("money", amount).apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setStats(int energy, int hunger, int social) {
        try {
            // Write to game's stat variables
            // This depends on how the game stores stats

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setTimeScale(float speed) {
        try {
            // Modify Unity's Time.timeScale
            // Option 1: Via reflection
            // Option 2: Via native code
            // Option 3: Via Unity API if accessible

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

### Alternative: Save File Editing

If memory access is too complex, you can edit save files directly:

1. **Find save file location:**
   ```
   /data/data/com.ikanasinproduction.cintadicitampi/files/
   /sdcard/Android/data/com.ikanasinproduction.cintadicitampi/files/
   ```

2. **Common save file formats:**
   - JSON files
   - XML files
   - Binary files
   - SQLite databases

3. **Example: JSON save editing:**
   ```java
   public void editJsonSave(String filePath) {
       try {
           JSONObject saveData = new JSONObject(new JSONTokener(new FileInputStream(filePath)));

           // Modify values
           saveData.put("money", 999999);
           saveData.put("energy", 100);
           saveData.put("hunger", 100);
           saveData.put("social", 100);

           // Write back
           FileWriter writer = new FileWriter(filePath);
           writer.write(saveData.toString());
           writer.close();

       } catch (Exception e) {
           e.printStackTrace();
       }
   }
   ```

### Recommended Approach

For Citampi Stories specifically, I recommend:

1. **Start with save file editing** (easiest, no root needed)
2. **Then add memory editing** (for real-time changes)
3. **Finally add Unity API integration** (for time scale)

### Testing Your Implementation

1. **Test money editing:**
   - Set money to 999999
   - Check if it appears in-game
   - Buy something to verify it works

2. **Test stats editing:**
   - Set all stats to 100
   - Check if character behaves differently
   - Verify stats don't reset

3. **Test time control:**
   - Set speed to 10x
   - Verify game runs faster
   - Check if animations still work

### Debug Tips

1. **Add logging:**
   ```java
   Log.d("CitampiMod", "Money set to: " + amount);
   Log.d("CitampiMod", "Stats applied: E=" + energy + " H=" + hunger + " S=" + social);
   ```

2. **Check logcat:**
   ```bash
   adb logcat -s CitampiMod
   ```

3. **Verify overlay permission:**
   ```bash
   adb shell appops get com.citampi.modmenu SYSTEM_ALERT_WINDOW
   ```

### Common Issues & Solutions

**Issue: Menu doesn't appear**
- Solution: Check SYSTEM_ALERT_WINDOW permission
- Solution: Verify service is running: `adb shell dumpsys activity services`

**Issue: Changes don't apply**
- Solution: Verify memory offsets are correct
- Solution: Check if game uses different save mechanism
- Solution: Try save file editing instead

**Issue: Game crashes**
- Solution: Add null checks before memory access
- Solution: Validate input values (0-999999999 for money)
- Solution: Add try-catch around all modifications

### Next Steps

1. **Find actual memory offsets** using GameGuardian or Frida
2. **Implement real memory access** in the mod menu
3. **Test on actual device** with the game running
4. **Add error handling** for edge cases
5. **Polish UI** based on user feedback

Good luck with your mod menu! 🎮