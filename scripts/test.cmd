@echo off
chcp 65001 >nul
setlocal EnableExtensions EnableDelayedExpansion
cd /d "%~dp0.."

call "%~dp0build.cmd"
if errorlevel 1 exit /b 1

call "%~dp0env.cmd"
if not defined JAVA (
    echo [ERROR] java not found.
    exit /b 1
)

if not exist "out\test-classes" mkdir "out\test-classes"
set "TEST_SOURCES="
for /r "test" %%F in (*.java) do set "TEST_SOURCES=!TEST_SOURCES! "%%F""

"%JAVAC%" -encoding UTF-8 -cp "out\classes" -d "out\test-classes" !TEST_SOURCES!
if errorlevel 1 (
    echo [ERROR] Compilation of tests failed.
    exit /b 1
)

rem stdout.encoding/stderr.encoding are used by JDK 19+, ignored by JDK 8.
"%JAVA%" -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp "out\classes;out\test-classes" AllTests
if errorlevel 1 (
    echo [ERROR] Some tests failed.
    exit /b 1
)
echo [OK] All tests passed.
exit /b 0
