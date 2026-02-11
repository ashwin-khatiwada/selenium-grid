@echo off
echo Running smoke tests...
mvn clean test "-DsuiteXmlFile=testng-smoke.xml"
pause
