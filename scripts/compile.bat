@echo off
echo Compiling Java Snake Game...
cd /d "%~dp0"

:: Clean previous builds
if exist "src\*.class" del "src\*.class"

:: Compile all Java files with JNA library (suppressing Windows API warnings)
javac -cp "libs\jna-5.13.0.jar" src\*.java

if %ERRORLEVEL% EQU 0 (
    echo ✅ Compilation successful!
    echo ℹ️  Run the game with: run.bat
    echo ℹ️  Note: Using JNA for Windows API access (C-style input handling)
) else (
    echo ❌ Compilation failed!
    echo ℹ️  Make sure JNA library is present in libs\ folder
    pause
)