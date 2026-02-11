@echo off
echo Running tests on Chrome only...
mvn clean test "-DsuiteXmlFile=testng-single-browser.xml"
pause
