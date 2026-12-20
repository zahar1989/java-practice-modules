@echo off
rem Helper script: defines JAVAC and JAVA variables. Called by other scripts.
set "JAVAC="
for %%I in (javac.exe) do if not "%%~$PATH:I"=="" set "JAVAC=%%~$PATH:I"
if not defined JAVAC if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "JAVAC=%JAVA_HOME%\bin\javac.exe"

set "JAVA="
if defined JAVAC for %%I in ("%JAVAC%") do if exist "%%~dpIjava.exe" set "JAVA=%%~dpIjava.exe"
if not defined JAVA for %%I in (java.exe) do if not "%%~$PATH:I"=="" set "JAVA=%%~$PATH:I"
if not defined JAVA if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
exit /b 0
