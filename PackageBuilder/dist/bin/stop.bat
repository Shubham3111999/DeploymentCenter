@echo off
echo Stopping Sample App...

taskkill /FI "WINDOWTITLE eq SampleApp*" /T /F

echo Application stopped.
pause