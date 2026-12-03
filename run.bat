
@echo off
cd /d "%~dp0"

chcp 65001 >nul

if not exist bin mkdir bin

javac -encoding UTF-8 -d bin src\*.java

if errorlevel 1 (
  echo Compilation failed.
  pause
  exit /b 1
)

java -Dfile.encoding=UTF-8 -cp bin main

pause
