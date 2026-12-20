@echo off
chcp 65001 >nul
setlocal EnableExtensions
cd /d "%~dp0.."
call "%~dp0env.cmd"

if "%~1"=="" (
    echo Usage: scripts\run.cmd ^<class^> [arguments]
    echo Examples:
    echo   scripts\run.cmd Main
    echo   scripts\run.cmd module01.Task03ReverseNumber
    echo   scripts\run.cmd module02.part1.Task4FractionDemo
    exit /b 1
)
if not defined JAVA (
    echo [ERROR] java not found.
    exit /b 1
)
if not exist "out\classes" (
    call "%~dp0build.cmd"
    if errorlevel 1 exit /b 1
)

set "CLASS=%~1"
shift
"%JAVA%" -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp "out\classes" %CLASS% %1 %2 %3 %4 %5 %6 %7 %8 %9
exit /b %ERRORLEVEL%
