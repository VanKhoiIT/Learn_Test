@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BUOI 5 - PRIORITY TEST ^& MULTI-SUITE
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BAI THUC HANH SO 5
echo    TestNG nang cao: Priority Test ^& Multi-suite (Flipkart ^& Snapdeal)
echo ======================================================================
echo.

:: Tim kiem Maven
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

:MENU
cls
echo ======================================================================
echo       DANH SACH BAI THUC HANH BUOI 5 - PRIORITY TEST ^& MULTI-SUITE
echo ======================================================================
echo  [1] Lab 1: Priority Test (Google Search Facebook ^& Verify Title)
echo  [2] Lab 2: Multi-Suite (Flipkart ^& Snapdeal E-commerce)
echo  [3] Chay toan bo Suite Buoi 5 (tat ca cac Lab trong testng.xml)
echo  [0] Thoat
echo ======================================================================
set /p "CHOICE=Nhap lua chon cua ban (0-3): "

if "%CHOICE%"=="1" goto RUN_LAB1
if "%CHOICE%"=="2" goto RUN_LAB2
if "%CHOICE%"=="3" goto RUN_ALL
if "%CHOICE%"=="0" exit /b 0

echo [!] Lua chon khong hop le, vui long chon lai!
pause
goto MENU

:RUN_LAB1
echo.
echo [*] Dang chay Lab 1 (testng_lab1.xml)...
call "%MVN_CMD%" test -DsuiteXmlFile=testng_lab1.xml
goto END

:RUN_LAB2
echo.
echo [*] Dang chay Lab 2 (testng_lab2.xml)...
call "%MVN_CMD%" test -DsuiteXmlFile=testng_lab2.xml
goto END

:RUN_ALL
echo.
echo [*] Dang chay toan bo TestNG Suite trong testng.xml...
call "%MVN_CMD%" test -DsuiteXmlFile=testng.xml
goto END

:END
echo.
echo ======================================================================
echo Hoan tat thuc thi! Bao cao chi tiet tai: target\surefire-reports
echo ======================================================================
pause
goto MENU
