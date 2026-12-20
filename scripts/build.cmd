@echo off
chcp 65001 >nul
setlocal EnableExtensions EnableDelayedExpansion
cd /d "%~dp0.."
call "%~dp0env.cmd"

if not defined JAVAC (
    echo [ERROR] javac not found. Install JDK 8 or newer and add its bin folder
    echo         to PATH or set JAVA_HOME environment variable.
    exit /b 1
)

if not exist "out\classes" mkdir "out\classes"
set "SOURCES="
for /r "src" %%F in (*.java) do set "SOURCES=!SOURCES! "%%F""

"%JAVAC%" -encoding UTF-8 -d "out\classes" !SOURCES!
if errorlevel 1 (
    echo [ERROR] Compilation of source code failed.
    exit /b 1
)
echo [OK] Source code compiled: out\classes
exit /b 0
