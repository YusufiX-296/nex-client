@echo off
setlocal
cd /d "%~dp0"
echo ==========================================
echo           NEX CLIENT BUILD 1.0.0
echo ==========================================
where java >nul 2>nul
if errorlevel 1 (echo ERROR: Java 21 JDK not found.& pause & exit /b 1)
java -version 2>&1 | findstr /C:"21." >nul
if errorlevel 1 (echo ERROR: Java 21 is required.& pause & exit /b 1)
echo Building NEX Client. First build needs internet access...
call gradlew.bat --no-daemon clean build
if errorlevel 1 (echo BUILD FAILED. Review the error output above.& pause & exit /b 1)
if not exist "build\libs\NEX-Client-1.0.0.jar" (echo ERROR: Expected JAR was not produced.& pause & exit /b 1)
echo SUCCESS: build\libs\NEX-Client-1.0.0.jar
pause
