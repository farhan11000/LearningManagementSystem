@echo off
echo ================================================
echo Learning Management System - Application Runner
echo Developed by: Mushtaque Ali, Farhan Ali, Haseeb
echo ================================================

REM Check if compiled classes exist
if not exist "bin\com\lms\Main.class" (
    echo [ERROR] Application not compiled!
    echo Please run compile.bat first to compile the project.
    pause
    exit /b 1
)

echo [INFO] Starting Learning Management System...
echo.

REM Run the application
java -cp bin com.lms.Main

echo.
echo [INFO] Application terminated.
pause
