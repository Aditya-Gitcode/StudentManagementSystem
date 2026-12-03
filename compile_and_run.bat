@echo off
if not exist out mkdir out
dir /s /b src\*.java > sources.txt
javac -cp "lib\*" -d out @sources.txt
if errorlevel 1 (pause & exit /b)
java -cp "out;lib\*" Main
