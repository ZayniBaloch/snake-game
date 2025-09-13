@echo off
echo Starting Java Snake Game...
cd /d "%~dp0"

:: Check if compiled classes exist
if not exist "src\SimpleSnake.class" (
    echo ⚠️  Game not compiled! Running compilation first...
    call compile.bat
    echo.
)

:: Run the game with JNA library and required JVM flags (suppress Windows API warnings)
echo 🐍 Launching Snake Game...
echo ℹ️  Use WASD keys to control the snake
echo ℹ️  Press Ctrl+C to quit
echo ℹ️  Using JNA for Windows C++ API access (C-style input handling)
echo.

java -cp "src;libs\jna-5.13.0.jar" --enable-native-access=ALL-UNNAMED SimpleSnake

echo.
echo 👋 Thanks for playing!
pause