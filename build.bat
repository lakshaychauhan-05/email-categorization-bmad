@echo off
echo Building Email Sorter MVP (Java)...
echo.

REM Check if Java is available
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java not found. Please install Java 8+ first.
    pause
    exit /b 1
)

REM Check if javac is available
javac -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java compiler not found. Please install Java JDK 8+ first.
    pause
    exit /b 1
)

echo Creating output directory...
if not exist "out" mkdir out

echo Compiling Java source files...
javac -d out src\main\java\com\emailcategorizer\*.java

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo.
echo Creating JAR file...
cd out
jar cfm ..\email-sorter.jar ..\manifest.txt com\emailcategorizer\*.class
cd ..

echo.
echo Build completed successfully!
echo JAR file: email-sorter.jar
echo.
pause
