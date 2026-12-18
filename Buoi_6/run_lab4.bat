@echo off
chcp 65001 >nul
title [BUOI 6] LAB 4 - Popup Window ^& Multiple Tabs (Window Handles)
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BUOI 6: LAB 4
echo    Xu ly Popup Window va chuyen doi qua lai giua cac Tab trinh duyet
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
echo [*] Dang khoi chay Lab 4 (Lab4_PopupWindowTest)...
echo.
call "%MVN_CMD%" test -Dtest=Lab4_PopupWindowTest
echo.
echo ======================================================================
echo Hoan tat chay Lab 4 Buoi 6!
echo ======================================================================
pause

