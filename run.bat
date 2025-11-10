@echo off
echo ================================
echo    TODO List Application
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
    echo Please check your Java installation and source files.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Starting TODO List Application...
echo.

REM Run the application
java -cp out todo.MainApplication

REM Check if application ran successfully
if %ERRORLEVEL% neq 0 (
    echo.
    echo ERROR: Application failed to start!
    echo Please check your Java installation.
    pause
    exit /b 1
)

echo.
echo Application closed.
pause