# Fix GitHub Actions Error - actions/upload-artifact: v3 deprecated

## ❌ Error yang Muncul

```
Error: This request has been automatically failed because it uses a deprecated version of
`actions/upload-artifact: v3`. Learn more about this change in the GitHub Blog:
https://github.blog/changelog/2024-04-16-deprecation-notice-v3-of-the-artifact-actions/
```

## ✅ Sudah Diperbaiki!

File `.github/workflows/build-apk.yml` sudah di-update:
- ✅ `actions/upload-artifact@v3` → `actions/upload-artifact@v4`

---

## 🚀 Cara Push Perubahan ke GitHub

### **Option 1: Via Script (Recommended)**

**1. Double-click:** `push-to-github.bat`

**2. Script akan otomatis:**
   - Add file yang sudah diubah
   - Commit perubahan
   - Push ke GitHub

**3. Workflow akan auto-trigger dan jalan ulang**

---

### **Option 2: Via Browser (Simple)**

**1. Buka repository:** https://github.com/USERNAME/citampi-mod-menu

**2. Di tab 'Code', klik:** **uploading an existing file**

**3. Drag & drop:** `.github/workflows/build-apk.yml`

**4. Scroll ke bawah, edit commit message:**
   ```
   Fix: Update actions/upload-artifact from v3 to v4
   ```

**5. Klik:** **Commit changes**

**6. Workflow akan otomatis jalan ulang**

---

### **Option 3: Via Command Line**

```bash
cd "C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu"

# Add modified file
git add .github/workflows/build-apk.yml

# Commit
git commit -m "Fix: Update actions/upload-artifact from v3 to v4"

# Push
git push origin main
```

---

## 📋 Workflow yang Baru (v4)

```yaml
- name: Upload APK artifact
  uses: actions/upload-artifact@v4  ← VERSI BARU
  with:
    name: app-debug
    path: app/build/outputs/apk/debug/app-debug.apk
    retention-days: 30
```

---

## 🔍 Apa yang Berubah?

| Versi Lama | Versi Baru | Status |
|------------|------------|--------|
| `actions/upload-artifact@v3` | `actions/upload-artifact@v4` | ✅ Deprecated → Fixed |

---

## 📊 Workflow yang Baru Jalan

Setelah push perubahan:

**1. Buka:** https://github.com/USERNAME/citampi-mod-menu/actions

**2. Anda akan melihat:**
   ```
   Build Android APK - main
   Status: Running ... (workflow baru)
   ```

**3. Tunggu ~5-10 menit**

**4. Status berubah menjadi:**
   ```
   Build Android APK - main
   Status: Completed ✓
   ```

**5. Download APK dari:**
   - Tab Actions → klik workflow → scroll ke bawah → klik `app-debug`

---

## ✅ Checklist Setelah Fix

- [ ] File `.github/workflows/build-apk.yml` sudah di-update
- [ ] Perubahan sudah di-push ke GitHub
- [ ] Workflow selesai (status: Completed ✓)
- [ ] APK berhasil di-download
- [ ] APK berhasil di-install

---

## 🎯 Next Steps

**1. Push perubahan:**
   - Double-click `push-to-github.bat`
   - Atau upload file via browser
   - Atau use command line

**2. Tunggu workflow:**
   - Buka tab Actions
   - Tunggu build selesai (~5-10 menit)

**3. Download APK:**
   - Klik workflow selesai
   - Download dari Artifacts

**4. Install dan test:**
   - `adb install app-debug.apk`
   - Jalankan Citampi Stories
   - Test mod menu!

---

## 🔧 Troubleshooting

**Jika workflow masih gagal:**

**Cek 1: Pastikan file sudah di-push**
```bash
# Cek file di GitHub
https://github.com/USERNAME/citampi-mod-menu/blob/main/.github/workflows/build-apk.yml
```

**Cek 2: Refresh halaman Actions**
```
Buka tab Actions → Refresh (F5)
```

**Cek 3: Cek logs**
```
Klik workflow → Buka logs → Cari error
```

**Jika error masih muncul:**
1. Buka file di GitHub
2. Copy content
3. Pastikan di line 29-33:
   ```yaml
   - name: Upload APK artifact
     uses: actions/upload-artifact@v4
   ```

---

## 💡 Tips

**Workflow akan auto-trigger setiap:**
- Push ke branch main
- Manual trigger via GitHub UI

**Retention:**
- APK disimpan 30 hari
- Setelah itu akan hilang

**Build time:**
- Biasanya 5-10 menit
- Lebih cepat jika tidak ada error

---

## 🎮 Setelah APK Download

**Install:**
```bash
adb install app-debug.apk
```

**Cara pakai:**
1. Launch app → grant overlay permission
2. Start Citampi Stories
3. Tap 🎮 button
4. Use mod menu!

---

Happy building! 🎮✨