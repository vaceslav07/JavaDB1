@echo off
echo Checking GlassFish status...
call "C:\Program Files\glassfish-4.1.1\bin\asadmin.bat" list-domains | findstr "running" > nul
if %errorlevel% neq 0 (
    echo Starting GlassFish...
    start "GlassFish" "C:\Program Files\glassfish-4.1.1\bin\asadmin.bat" start-domain
    echo Waiting for GlassFish to start...
    timeout /t 30
)

echo.
echo Building project...
call mvn clean package
if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo.
echo Deploying to GlassFish...
call "C:\Program Files\glassfish-4.1.1\bin\asadmin.bat" deploy --force=true target\JavaDB.war

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Deployment successful!
    echo Application URL: http://localhost:8080/JavaDB/
    echo ========================================
    timeout /t 3
    start http://localhost:8080/JavaDB/
) else (
    echo.
    echo ========================================
    echo Deployment failed! Check errors above.
    echo ========================================
)

echo.
echo Press any key to exit...
pause > nul
