@echo off
cd /d "%~dp0.."
if exist "out" rmdir /s /q "out"
echo [OK] Build output directory removed.
exit /b 0
