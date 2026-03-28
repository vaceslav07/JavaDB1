@echo off
echo Starting GlassFish Server...
cd "C:\Program Files\glassfish-4.1.1\bin"
start asadmin.bat start-domain
echo.
echo Waiting for server to start...
timeout /t 30
echo.
echo GlassFish should be running now.
echo Admin Console: http://localhost:4848
echo.
start http://localhost:4848
pause
