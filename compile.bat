@echo off
echo ================================
echo   Compiling TODO List App
echo ================================
echo.

REM Create output directory if it doesn't exist
if not exist "out" (
    echo Creating output directory...
    mkdir out
)

REM Compile Java files
echo Compiling Java files...
javac -d out src\todo\*.java

REM Check if compilation was successful
if %ERRORLEVEL% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    pause
    exit /b 1
) else (
    echo.
    echo SUCCESS: Compilation completed!
    echo You can now run the application with: run.bat
)

pause