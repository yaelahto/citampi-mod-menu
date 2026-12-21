# 🎮 Citampi Stories Mod Menu - Build APK Otomatis

## ✅ Status: READY TO BUILD!

Project mod menu sudah complete dan siap dibuat APK-nya!

## 🚀 Cara Build APK (3 Pilihan)

### Option 1: GitHub Actions (RECOMMENDED - Otomatis & Gratis) ⭐

**Cara 1: Upload ke GitHub dan Build Otomatis**

1. **Create GitHub Repository:**
   - Buka https://github.com/new
   - Repository name: `citampi-mod-menu`
   - Public repository (recommended)
   - Create repository

2. **Upload Project:**
   - Buka repository yang baru dibuat
   - Klik "uploading an existing file"
   - Drag & drop folder `CitampiModMenu` ke GitHub
   - Klik "Commit changes"

3. **Build APK Otomatis:**
   - GitHub Actions akan otomatis build APK
   - Tunggu ~5-10 menit
   - Download APK dari:
     - Tab "Actions" → pilih workflow run → "app-debug" artifact

4. **Install APK:**
   ```bash
   adb install app-debug.apk
   ```

**Cara 2: Push via Git (Lebih Cepat)**

```bash
# 1. Initialize git
cd "C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu"
git init
git add .
git commit -m "Initial commit: Citampi Mod Menu"

# 2. Add remote repository
git remote add origin https://github.com/USERNAME/citampi-mod-menu.git
git branch -M main
git push -u origin main
```

3. **Build APK:**
   - GitHub akan otomatis build (workflow sudah setup)
   - Download dari GitHub Actions

### Option 2: Online Android Builder (Cepat - Tanpa Install) ⚡

**Pilihan 1: Mobex APK Builder** (Rekomendasi)
- URL: https://www.mobex.app/
- Upload folder `CitampiModMenu`
- Download APK hasil build

**Pilihan 2: Android Online Build**
- URL: https://www.androidonlinebuild.com/
- Upload project
- Download APK

**Pilihan 3: APK Builder**
- URL: https://apkbuilder.com/
- Upload project
- Download APK

### Option 3: Android Studio (Standar - Butuh Install) 📱

1. **Download Android Studio:**
   - URL: https://developer.android.com/studio
   - Install (size ~1GB)

2. **Buka Project:**
   - File → Open
   - Pilih: `C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu`

3. **Build APK:**
   - Build → Make Project (Ctrl+F9)
   - APK di: `app/build/outputs/apk/debug/app-debug.apk`

## 📦 Project Structure

```
CitampiModMenu/
├── .github/
│   └── workflows/
│       └── build-apk.yml  ← Auto-build configuration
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
├── .gitignore
├── build.gradle
├── settings.gradle
├── README.md
├── MEMORY_ACCESS_GUIDE.md
└── QUICK_START.md
```

## 🎯 Features

- 💰 **Money Editor** - Set custom money (0-999,999,999)
- 📊 **Stats Editor** - Energy, Hunger, Social sliders (0-100)
- ⏱️ **Time Control** - 1x, 2x, 5x, 10x, 50x speed
- 🎮 **Floating Overlay** - Draggable button overlay
- 🎨 **Material Design** - Beautiful UI

## 📥 Install APK

**Setelah dapat file APK:**

```bash
# Via ADB
adb install app-debug.apk

# Atau drag & drop ke device
```

**Cara pakai:**
1. Launch app → grant overlay permission
2. Start Citampi Stories game
3. Tap floating 🎮 button
4. Use mod menu controls!

## 🎮 Testing

**Test Checklist:**
- [ ] App launches without crash
- [ ] Overlay permission granted
- [ ] Floating button appears
- [ ] Menu opens when tapping button
- [ ] Money input works
- [ ] Stats sliders work
- [ ] Time speed selector works

## 🔧 Troubleshooting

**Build failed di GitHub Actions?**
- Check workflow logs di GitHub Actions tab
- Ensure all files are committed
- Check build.gradle configuration

**APK tidak install?**
- Check Android version (min SDK 29 required)
- Enable "Install from Unknown Sources"
- Uninstall old version first

**Overlay tidak muncul?**
- Grant "Display over other apps" permission
- Check: Settings → Apps → Citampi Mod Menu → Permissions

## 📚 Documentation

- **README.md** - General overview
- **QUICK_START.md** - Quick build guide
- **MEMORY_ACCESS_GUIDE.md** - Memory offset finding guide
- **MANUAL_BUILD_GUIDE.md** - Detailed build instructions

## ⚡ Quick Start (Saran Saya!)

**Cara Paling Cepat (5 menit):**

1. Buka https://github.com/new
2. Create repo: `citampi-mod-menu`
3. Upload folder `CitampiModMenu` ke GitHub
4. Tunggu ~5 menit untuk build
5. Download APK dari Actions
6. Install dan main!

**Atau langsung gunakan:**
- https://www.mobex.app/ (upload dan download APK)

## 🎉 Ready to Build!

Project sudah complete dan siap dibuat APK! Tinggal pilih salah satu method di atas dan download APK-nya.

**Saya rekomendasikan:**
- 🚀 **GitHub Actions** (gratis, otomatis, reliable)
- ⚡ **Mobex** (paling cepat, tanpa setup)

Mana yang mau Anda gunakan? Saya bisa bantu langkah berikutnya! 🎮✨