@echo off
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_251
set PATH=%JAVA_HOME%\bin;%PATH%
echo Building project...
call "C:\Program Files\NetBeans 8.2\java\maven\bin\mvn.bat" clean package

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Build successful!
    echo WAR file: target\JavaDB.war
    echo.
    echo Now deploy manually:
    echo 1. Open http://localhost:4848
    echo 2. Applications - Deploy
    echo 3. Select target\JavaDB.war
    echo 4. Click OK
    echo 5. Open http://localhost:8080/JavaDB/
    echo ========================================
    start http://localhost:4848
) else (
    echo Build failed!
)

pause
