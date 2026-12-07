@echo off
setlocal
REM Update JAVAFX_LIB if your JavaFX SDK is installed in a different folder.
set "JAVAFX_LIB=%USERPROFILE%\Downloads\openjfx-21.0.13.1_windows-x64_bin-sdk (1)\javafx-sdk-21.0.13.1\lib"
if not exist "%JAVAFX_LIB%\javafx.controls.jar" (
  echo JavaFX was not found at:
  echo %JAVAFX_LIB%
  echo.
  echo Edit compile.bat and set JAVAFX_LIB to your JavaFX SDK lib folder.
  pause
  exit /b 1
)
if not exist out mkdir out
javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -d out AuthService.java FileStore.java Models.java MovieBookingApp.java
if errorlevel 1 (
  echo.
  echo Compilation failed. Read the error messages above.
  pause
  exit /b 1
)
echo Compilation successful.
endlocal
