@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BAI TAP THEM - ORANGEHRM (POM + EXCEL)
echo ======================================================================
echo    BAI TAP THEM - KIEM THU ORANGEHRM (GIONG CAU TRUC TONG_HOP)
echo    Website: https://opensource-demo.orangehrmlive.com/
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
echo           MENU CHAY KIEM THU BAI TAP THEM (ORANGEHRM)
echo ======================================================================
echo  [1] Cau I.1: Login OrangeHRM tu Excel (1 thanh cong, 1 that bai)
echo  [2] Cau I.2: Trang PIM - Chuc nang + Add va Search (01 test case)
echo  [3] Chay toan bo TestNG Suite (testng.xml)
echo  [0] Thoat
echo ======================================================================
set /p "CHOICE=Nhap lua chon cua ban (0-3): "

if "%CHOICE%"=="1" goto RUN_LOGIN
if "%CHOICE%"=="2" goto RUN_PIM
if "%CHOICE%"=="3" goto RUN_ALL
if "%CHOICE%"=="0" exit /b 0

echo [!] Lua chon khong hop le, vui long chon lai!
pause
goto MENU

:RUN_LOGIN
echo.
echo [*] Dang chay LoginTest (Cau I.1)...
call "%MVN_CMD%" test -Dtest=LoginTest
goto END

:RUN_PIM
echo.
echo [*] Dang chay PimEmployeeTest (Cau I.2)...
call "%MVN_CMD%" test -Dtest=PimEmployeeTest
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

