@echo off
echo ===============================
echo   Running REGRESSION Tests
echo ===============================
call mvn clean test -DsuiteXmlFile=testng-regression.xml
echo.
echo Test results available in: test-results/
pause
