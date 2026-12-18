@echo off
chcp 65001 >nul
title [BAI TAP THEM] CAU I.1 - Login OrangeHRM tu Excel (.xls)
echo ======================================================================
echo    BAI TAP THEM - CAU I.1: LOGIN ORANGEHRM (1 THANH CONG, 1 THAT BAI)
echo    Du lieu lay tu file data\login_data.xls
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
call "%MVN_CMD%" test -Dtest=LoginTest
echo.
echo ======================================================================
echo Hoan tat chay Cau I.1 (LoginTest)!
echo ======================================================================
pause

