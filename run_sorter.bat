@echo off
echo Email Sorter MVP (Java) - Running with sample emails...
echo.

REM Check if Java is available
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java not found. Please install Java 8+ first.
    pause
    exit /b 1
)

REM Check if JAR file exists, if not try to build it
if not exist "email-sorter.jar" (
    echo JAR file not found. Building project...
    call build.bat
    if %errorlevel% neq 0 (
        echo ERROR: Build failed!
        pause
        exit /b 1
    )
)

echo.
echo Running email sorter...
java -jar email-sorter.jar sample_emails

echo.
echo Script completed. Press any key to exit...
pause >nul
