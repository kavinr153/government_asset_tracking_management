@echo off
echo Starting Government Asset Tracking Backend...
set MAVEN_HOME=%~dp0maven\apache-maven-3.9.6
set PATH=%MAVEN_HOME%\bin;%PATH%
cd backend
call mvn spring-boot:run
echo.
echo ============================================
echo Process exited with code: %ERRORLEVEL%
echo ============================================
echo.
pause
