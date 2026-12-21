# Cara Upload ke GitHub & Build APK

## 🎯 Cara Cepat (Script Otomatis)

**1. Double-click file:** `push-to-github.bat`

**2. Ikuti instruksi di layar:**
   - Script akan mengecek folder `.github`
   - Anda akan diminta paste URL repository GitHub
   - Script akan auto-add, commit, dan push semua file

---

## 📋 Cara Manual (Jika Script Gagal)

### Step 1: Create GitHub Repository

**1. Buka:** https://github.com/new

**2. Isi:**
   - Repository name: `citampi-mod-menu`
   - Description: `Citampi Stories Mod Menu - Money, Stats, Time Control`
   - Public repository (recommended)
   - Pilih: **Add a README file**
   - Pilih: **Add .gitignore**
     - Pilih: **Android**
   - Pilih: **Choose a license**
     - Pilih: **MIT License** (atau skip)

**3. Klik:** **Create repository**

**4. Setelah create, akan muncul:**
   ```
   Clone or download
   ├─ HTTPS
   │  https://github.com/USERNAME/citampi-mod-menu.git
   ├─ SSH
   └─ ...other options
   ```

**5. Copy URL:** `https://github.com/USERNAME/citampi-mod-menu.git`

---

### Step 2: Upload File ke GitHub

**Option A: Via Browser (Simple)**

**1. Buka repository:** `https://github.com/USERNAME/citampi-mod-menu`

**2. Klik:** **uploading an existing file**

**3. Drag & drop folder `CitampiModMenu` ke GitHub**

**4. Scroll ke bawah, isi commit message:**
   ```
   Initial commit: Citampi Mod Menu
   ```

**5. Klik:** **Commit changes**

**6. Tunggu beberapa detik, workflow akan otomatis jalan!**

---

**Option B: Via Command Line (Faster)**

**1. Buka terminal/command prompt di folder project:**
   ```bash
   cd "C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu"
   ```

**2. Initialize git (jika belum):**
   ```bash
   git init
   ```

**3. Add remote:**
   ```bash
   git remote add origin https://github.com/USERNAME/citampi-mod-menu.git
   ```

**4. Add all files:**
   ```bash
   git add .
   ```

**5. Commit:**
   ```bash
   git commit -m "Initial commit: Citampi Mod Menu"
   ```

**6. Push:**
   ```bash
   git push -u origin main
   ```

---

### Step 3: Cek GitHub Actions

**1. Buka:** https://github.com/USERNAME/citampi-mod-menu/actions

**2. Anda akan melihat workflow 'Build Android APK'**

**3. Status akan berubah:**
   ```
   Build Android APK - main
   Status: Running ... (5 menit lalu)
   ```

**4. Tunggu ~5-10 menit**

**5. Status berubah menjadi:**
   ```
   Build Android APK - main
   Status: Completed ✓
   ```

---

### Step 4: Download APK

**1. Di tab Actions, klik workflow yang sudah selesai**

**2. Scroll ke bawah ke bagian 'Artifacts'**

**3. Klik:** `app-debug`

**4. Download file APK**

**5. Install ke Android device:**
   ```bash
   adb install app-debug.apk
   ```
   atau drag & drop ke device

---

## ✅ Checklist

- [ ] Folder `.github` ada di project
- [ ] File `.github/workflows/build-apk.yml` ada
- [ ] Repository GitHub sudah create
- [ ] Project sudah push ke GitHub
- [ ] GitHub Actions sudah jalan
- [ ] Build selesai
- [ ] APK berhasil di-download

---

## 🔧 Troubleshooting

**Jika workflow tidak muncul:**

1. Cek lagi URL repository (harus benar)
2. Cek folder `.github` sudah di-push
3. Refresh halaman Actions
4. Pastikan file `build-apk.yml` ada di `.github/workflows/`

**Jika build gagal:**

1. Buka tab Actions
2. Klik workflow run
3. Buka logs untuk cek error
4. Common issues:
   - Java version issue → cek build.gradle
   - Gradle cache issue → `git rm -r --cached .`
   - Git lupa → `git config user.name` dan `user.email`

**Jika folder `.github` tidak muncul:**

1. Pastikan file ter-upload
2. Cek di GitHub: `.github/workflows/build-apk.yml`
3. Jika tidak ada, upload manual via browser

---

## 🎮 Setelah APK Download

**Install:**
```bash
adb install app-debug.apk
```

**Cara pakai:**
1. Launch app → grant overlay permission
2. Start Citampi Stories game
3. Tap floating 🎮 button
4. Use mod menu!

---

## 📞 Butuh Bantuan?

Jika ada error, cek:
1. **GitHub Actions logs** untuk error detail
2. **Console terminal** untuk git errors
3. **Browser** untuk upload errors

Happy building! 🎮✨