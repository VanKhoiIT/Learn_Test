@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BAI GIUA KY - AUTOMATIONEXERCISE.COM (POM)
echo ======================================================================
echo    BAI THI GIUA KY - KIEM THU TU DONG (POM + DATA-DRIVEN CSV/XLS)
echo    Website: https://automationexercise.com
echo ======================================================================
echo.

set "MVN_CMD=mvn"
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    if exist "C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.9.16\0daed3be3ebd1c706f0e69e8b07c6b73f5cc4ea3dfce72a8d0ec2e849ca2ddb0\bin\mvn.cmd" (
        set "MVN_CMD=C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.9.16\0daed3be3ebd1c706f0e69e8b07c6b73f5cc4ea3dfce72a8d0ec2e849ca2ddb0\bin\mvn.cmd"
    ) else if exist "C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.10.0\2aaba761688b1a6ea5a46e7e5f4d5406ed7a75ee8da95e5e3079863a23461c9b\bin\mvn.cmd" (
        set "MVN_CMD=C:\Users\ADMIN\.m2\wrapper\dists\apache-maven-3.10.0\2aaba761688b1a6ea5a46e7e5f4d5406ed7a75ee8da95e5e3079863a23461c9b\bin\mvn.cmd"
    ) else (
        echo [LOI] Khong tim thay lenh 'mvn' tren he thong!
        pause
        exit /b 1
    )
)

cd /d "%~dp0"

:MENU
cls
echo ======================================================================
echo        MENU CHAY KIEM THU BAI GIUA KY (AUTOMATIONEXERCISE.COM)
echo ======================================================================
echo  [1] Test 1: Register, Login, Logout User (du lieu .csv va .xls)
echo  [2] Test 2: Xac minh All Products ^& Product Detail Page
echo  [3] Test 3: Chuc nang tim kiem san pham (Search Product)
echo  [4] Chay toan bo Test Suite Giua Ky (testng.xml)
echo  [0] Thoat
echo ======================================================================
set /p "CHOICE=Nhap lua chon cua ban (0-4): "

if "%CHOICE%"=="1" goto RUN_AUTH
if "%CHOICE%"=="2" goto RUN_PRODUCTS
if "%CHOICE%"=="3" goto RUN_SEARCH
if "%CHOICE%"=="4" goto RUN_ALL
if "%CHOICE%"=="0" exit /b 0

echo [!] Lua chon khong hop le, vui long chon lai!
pause
goto MENU

:RUN_AUTH
echo.
echo [*] Dang chay AuthTest (Register / Login / Logout tu CSV ^& XLS)...
call "%MVN_CMD%" test -Dtest=AuthTest
goto END

:RUN_PRODUCTS
echo.
echo [*] Dang chay ProductDetailTest (All Products ^& Product Detail)...
call "%MVN_CMD%" test -Dtest=ProductDetailTest
goto END

:RUN_SEARCH
echo.
echo [*] Dang chay SearchProductTest (Tim kiem san pham)...
call "%MVN_CMD%" test -Dtest=SearchProductTest
goto END

:RUN_ALL
echo.
echo [*] Dang chay toan bo TestNG Suite trong testng.xml...
call "%MVN_CMD%" test
goto END

:END
echo.
echo ======================================================================
echo Hoan tat thuc thi! Bao cao chi tiet tai: target\surefire-reports
echo ======================================================================
pause
goto MENU

