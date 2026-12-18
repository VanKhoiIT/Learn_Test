@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BUOI 2 - SELENIUM WEBDRIVER
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BAI THUC HANH SO 2
echo    Cai dat ^& Thiet lap moi truong Selenium WebDriver
echo ======================================================================
echo.

:: 1. Tim kiem Maven
set "MVN_CMD=mvn"
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    if exist "C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.9.16\0daed3be3ebd1c706f0e69e8b07c6b73f5cc4ea3dfce72a8d0ec2e849ca2ddb0\bin\mvn.cmd" (
        set "MVN_CMD=C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.9.16\0daed3be3ebd1c706f0e69e8b07c6b73f5cc4ea3dfce72a8d0ec2e849ca2ddb0\bin\mvn.cmd"
    ) else if exist "C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.10.0\2aaba761688b1a6ea5a46e7e5f4d5406ed7a75ee8da95e5e3079863a23461c9b\bin\mvn.cmd" (
        set "MVN_CMD=C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.10.0\2aaba761688b1a6ea5a46e7e5f4d5406ed7a75ee8da95e5e3079863a23461c9b\bin\mvn.cmd"
    ) else (
        echo [LOI] Khong tim thay lenh 'mvn' tren he thong. Vui long kiem tra lai Maven!
        pause
        exit /b 1
    )
)

cd /d "%~dp0"

echo Chon kich ban kiem thu can chay:
echo   [1] Lab 2: Khoi tao trinh duyet Chrome (Google -^> OrangeHRM)
echo   [2] Lab 1: Kiem tra moi truong ^& Hello World !
echo   [3] Lab Mo rong: Dieu huong DemoQA
echo   [4] Chay mac dinh (InitBrowser)
echo.
set "choice="
set /p choice="Nhap lua chon (1-4, mac dinh la 1): "
if not defined choice set "choice=1"
set "choice=%choice: =%"

if "%choice%"=="2" goto RUN_LAB1
if "%choice%"=="3" goto RUN_DEMOQA
if "%choice%"=="4" goto RUN_DEFAULT
goto RUN_LAB2

:RUN_LAB1
echo.
echo [*] Dang chay Lab 1: Hello World...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=SeleniumTest.Lab1_HelloWorld"
goto FINISH

:RUN_DEMOQA
echo.
echo [*] Dang chay Lab Mo rong: DemoQA...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=SeleniumTest.Lab_BoSung_DemoQA"
goto FINISH

:RUN_DEFAULT
echo.
echo [*] Dang chay InitBrowser mac dinh...
call "%MVN_CMD%" exec:java
goto FINISH

:RUN_LAB2
echo.
echo [*] Dang chay Lab 2: Khoi tao trinh duyet Chrome...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=SeleniumTest.Lab2_InitBrowser"
goto FINISH

:FINISH
echo.
echo ======================================================================
echo Hoan tat kiem thu Buoi 2!
echo ======================================================================
pause
