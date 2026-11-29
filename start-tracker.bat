@echo off
cd /d "%~dp0"
title Game Deal Tracker

if not exist "target\game-deal-tracker-0.0.1-SNAPSHOT.jar" (
    echo First-time setup: Building the application...
    call mvnw.cmd clean package -DskipTests
)

echo Starting Game Deal Tracker...
start "" cmd /c "timeout /t 4 /nobreak >nul && start http://localhost:8080"
java -jar target\game-deal-tracker-0.0.1-SNAPSHOT.jar
pause