@echo off
REM Build mod
cd /d "C:\FFSB"
call gradlew.bat build --offline

REM Copy jar to MultiMC instance
set "SRC=%CD%\build\libs\ffsb-1.0.0.jar"
set "DEST=C:\MultiMC\instances\sb dev\.minecraft\mods"
set "DEST1=C:\MultiMC\instances\26.31\.minecraft\mods"
set "DEST2=C:\MultiMC\instances\wynn 2\.minecraft\mods"
set "DEST3=C:\MultiMC\instances\wynn 3\.minecraft\mods"
set "DEST4=C:\MultiMC\instances\wynn 4\.minecraft\mods"
set "DEST5=C:\MultiMC\instances\wynn 5\.minecraft\mods"


if exist "%SRC%" (
    copy /y "%SRC%" "%DEST%"
    copy /y "%SRC%" "%DEST1%"
    REM copy /y "%SRC%" "%DEST%"
) else (
    echo ERROR: Could not find "%SRC%"
    pause
    exit /b 1
)

REM Launch MultiMC
start "" "C:\MultiMC\MultiMC.exe" -l "sb dev"
