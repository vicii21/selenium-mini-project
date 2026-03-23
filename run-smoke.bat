@echo off
echo ===============================
echo   Running SMOKE Tests
echo ===============================
call mvn clean test -DsuiteXmlFile=testng-smoke.xml
echo.
echo Test results available in: test-results/
pause
