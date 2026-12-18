@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BUOI 10 - DU AN KIEM THU TOAN DIEN
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BAI THUC HANH SO 10
echo    Kiem thu Shopee (Gio hang), Facebook (Dang ky), OrangeHRM (E2E)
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
echo [*] Dang bien dich va chay toan bo Test Suite trong testng.xml...
echo.
call "%MVN_CMD%" test
echo.
echo ======================================================================
echo Hoan tat kiem thu Buoi 10!
echo ======================================================================
pause

