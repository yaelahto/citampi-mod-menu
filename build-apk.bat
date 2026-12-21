@echo off
setlocal enabledelayedexpansion

echo === Citampi Mod Menu - APK Builder ===
echo.

set PROJECT_DIR=%~dp0
set BUILD_DIR=%PROJECT_DIR%build
set CLASSES_DIR=%BUILD_DIR%\classes
set APK_DIR=%BUILD_DIR%\apk

echo Project directory: %PROJECT_DIR%
echo Build directory: %BUILD_DIR%
echo.

:: Clean previous build
if exist "%BUILD_DIR%" (
    echo Cleaning previous build...
    rmdir /s /q "%BUILD_DIR%"
)

:: Create build directories
echo Creating build directories...
mkdir "%CLASSES_DIR%"
mkdir "%APK_DIR%"
mkdir "%APK_DIR%\res\layout"
mkdir "%APK_DIR%\res\values"
mkdir "%APK_DIR%\res\mipmap-hdpi"

:: Compile Java sources
echo.
echo Compiling Java sources...
set SRC_DIR=%PROJECT_DIR%app\src\main\java
set JAVAC="C:\Program Files\Common Files\Oracle\Java\javapath\javac.exe"

:: Find all Java files
for /r "%SRC_DIR%" %%f in (*.java) do (
    echo   Compiling: %%f
    %JAVAC% -d "%CLASSES_DIR%" -source 1.8 -target 1.8 "%%f"
    if errorlevel 1 (
        echo ERROR: Compilation failed for %%f
        pause
        exit /b 1
    )
)

echo.
echo ✓ Java compilation complete

:: Copy resources
echo.
echo Copying resources...
xcopy "%PROJECT_DIR%app\src\main\res\layout\*" "%APK_DIR%\res\layout\" /y /q
xcopy "%PROJECT_DIR%app\src\main\res\values\*" "%APK_DIR%\res\values\" /y /q
xcopy "%PROJECT_DIR%app\src\main\res\mipmap-hdpi\*" "%APK_DIR%\res\mipmap-hdpi\" /y /q

:: Copy AndroidManifest
copy "%PROJECT_DIR%app\src\main\AndroidManifest.xml" "%APK_DIR%\AndroidManifest.xml" /y

echo ✓ Resources copied

:: Copy compiled classes
echo.
echo Packaging classes...
xcopy "%CLASSES_DIR%\*" "%APK_DIR%\classes\" /y /s /q 2>nul

echo ✓ Classes packaged

echo.
echo === Build Complete ===
echo.
echo Build structure created at: %BUILD_DIR%
echo.
echo To create actual APK file, you need:
echo   1. Android SDK build-tools (aapt, aapt2, d8, zipalign)
echo   2. Or use Android Studio to build
echo   3. Or install Gradle and run 'gradle assembleDebug'
echo.
echo Manual APK creation steps:
echo   - Use aapt2 to compile resources
echo   - Use d8 to convert .class to .dex
echo   - Package everything into APK using zipalign
echo.
pause