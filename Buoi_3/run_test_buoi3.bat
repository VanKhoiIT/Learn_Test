@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BUOI 3 - LOCATORS ^& XPATH
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BAI THUC HANH SO 3
echo    Ham WebDriver, WebElement ^& Dinh danh Locators (XPath, CSS, ID)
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
echo   [1] Lab 1 ^& Lab 2: OrangeHRM (Login, Dashboard, Maintenance, My Info, Logout) [Mac dinh]
echo   [2] Lab 3: DemoQA Text Box (100%% thuan XPath)
echo   [3] Lab 4.1: Phat nhac 'cry for me' tren YouTube
echo   [4] Lab 4.2: Facebook Login Test
echo.
set "choice="
set /p choice="Nhap lua chon (1-4, mac dinh la 1): "
if not defined choice set "choice=1"
set "choice=%choice: =%"

if "%choice%"=="2" goto RUN_LAB3
if "%choice%"=="3" goto RUN_LAB41
if "%choice%"=="4" goto RUN_LAB42
goto RUN_LAB12

:RUN_LAB3
echo.
echo [*] Dang chay Lab 3: DemoQA Text Box XPath...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=tests.Lab3_DemoQATextBox"
goto FINISH

:RUN_LAB41
echo.
echo [*] Dang chay Lab 4.1: Google Search...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=tests.Lab4_GoogleSearch"
goto FINISH

:RUN_LAB42
echo.
echo [*] Dang chay Lab 4.2: Facebook Login...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=tests.Lab4_FacebookLogin"
goto FINISH

:RUN_LAB12
echo.
echo [*] Dang chay Lab 1 ^& Lab 2: OrangeHRM toan dien...
call "%MVN_CMD%" exec:java "-Dexec.mainClass=tests.Lab1_Lab2_OrangeHRM"
goto FINISH

:FINISH
echo.
echo ======================================================================
echo Hoan tat kiem thu Buoi 3!
echo ======================================================================
pause
