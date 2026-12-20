@echo off
setlocal
set MVN_CMD=C:\Users\Leopard\AppData\Local\Programs\apache-maven\apache-maven-3.9.9\bin\mvn.cmd
if exist "%MVN_CMD%" (
    call "%MVN_CMD%" %*
) else (
    mvn %*
)
