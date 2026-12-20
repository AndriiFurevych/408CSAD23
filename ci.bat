@echo off
rem Local and CI build for Windows: mvn verify (compile, tests, jar), then run the program
cd /d "%~dp0"
call mvn -B -ntp verify
if %ERRORLEVEL% neq 0 exit /b %ERRORLEVEL%
java -jar target\hello.jar
if %ERRORLEVEL% neq 0 exit /b %ERRORLEVEL%
exit /b 0
