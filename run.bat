@echo off
REM Java Learning Quest - Windows Compile and Run Script

echo ==========================================
echo    Java Learning Quest - Starting...
echo ==========================================
echo.

REM Check if Java is installed
where javac >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo Error: Java compiler (javac) not found!
    echo Please install Java 11 or higher.
    pause
    exit /b 1
)

REM Compile all Java files
echo Compiling Java files...
javac *.java

if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Compilation successful!
    echo.
    echo Starting Java Learning Quest...
    echo ==========================================
    echo.
    
    REM Run the application
    java JavaLearningApp
) else (
    echo [ERROR] Compilation failed!
    echo Please check the error messages above.
    pause
    exit /b 1
)

pause
