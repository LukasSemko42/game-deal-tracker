@echo off
title Game Deal Tracker
echo Starting Game Deal Tracker...
start "" cmd /c "timeout /t 4 /nobreak >nul && start http://localhost:8080"
java -jar target\game-deal-tracker-0.0.1-SNAPSHOT.jar
pause