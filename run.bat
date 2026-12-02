@echo off
cd /d "%~dp0"
java -jar dist\SistemaConstructora.jar
if errorlevel 1 pause
