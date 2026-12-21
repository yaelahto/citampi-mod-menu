@echo off
chcp 65001 >nul
echo ========================================
echo   Citampi Mod Menu - Push to GitHub
echo ========================================
echo.

cd /d "C:\Users\octol\Downloads\Project Game\Citampi\CitampiModMenu"

echo Step 1: Check if .github folder exists...
if not exist ".github" (
    echo ERROR: .github folder not found!
    pause
    exit /b 1
)
echo ✓ .github folder found
echo.

echo Step 2: Initialize Git (if not already)...
if not exist ".git" (
    echo Initializing git repository...
    git init
    echo ✓ Git initialized
) else (
    echo ✓ Git already initialized
)
echo.

echo Step 3: Add GitHub remote URL...
echo.
echo Silakan create repository di: https://github.com/new
echo Repository name: citampi-mod-menu
echo Make it PUBLIC (recommended)
echo.
echo Setelah create, copy repository URL dan paste di bawah:
echo.
set /p githubUrl="GitHub Repository URL: "

if "%githubUrl%"=="" (
    echo ERROR: No URL provided!
    pause
    exit /b 1
)

git remote add origin %githubUrl%
echo ✓ Remote added: %githubUrl%
echo.

echo Step 4: Add all files to git...
git add .
echo ✓ All files added
echo.

echo Step 5: Create initial commit...
git commit -m "Initial commit: Citampi Mod Menu with GitHub Actions workflow"
echo ✓ Commit created
echo.

echo Step 6: Push to GitHub...
git push -u origin main

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo   SUCCESS! Project pushed to GitHub!
    echo ========================================
    echo.
    echo 🎉 Workflow akan otomatis jalan sekarang!
    echo.
    echo 📋 Next Steps:
    echo 1. Buka: https://github.com/USERNAME/citampi-mod-menu/actions
    echo 2. Pilih workflow 'Build Android APK'
    echo 3. Tunggu ~5-10 menit untuk build
    echo 4. Download APK dari Artifacts
    echo.
) else (
    echo.
    echo ERROR: Push failed!
    echo Error code: %ERRORLEVEL%
    echo.
    echo Pastikan:
    echo 1. URL repository benar
    echo 2. Anda sudah login ke GitHub (git config user.name dan user.email)
    echo 3. Repository sudah create
    echo.
)

pause