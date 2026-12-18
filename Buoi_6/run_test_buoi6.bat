@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BUOI 6 - ACTIONS, ROBOT, ALERT, POPUP, IFRAME
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BAI THUC HANH SO 6
echo    Actions class, Robot class, Alert, Popup Window ^& iFrame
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
echo    DANH SACH BAI THUC HANH BUOI 6 - ACTIONS, ROBOT, ALERT, POPUP, IFRAME
echo ======================================================================
echo  [1] Lab 1: Actions Class (Right Click, Double Click, Drag ^& Drop)
echo  [2] Lab 2: Robot Class (Mo phong ban phim phan cung, Clipboard)
echo  [3] Lab 3: JavaScript Alert (Simple Alert, Confirm, Prompt Alert)
echo  [4] Lab 4: Popup Window ^& Multiple Tabs (Window Handles)
echo  [5] Lab 5: Xu ly iFrame (Dem frame, switch to frame, defaultContent)
echo  [6] Chay toan bo Test Suite Buoi 6 (tat ca 5 Lab trong testng.xml)
echo  [0] Thoat
echo ======================================================================
set /p "CHOICE=Nhap lua chon cua ban (0-6): "

if "%CHOICE%"=="1" goto RUN_LAB1
if "%CHOICE%"=="2" goto RUN_LAB2
if "%CHOICE%"=="3" goto RUN_LAB3
if "%CHOICE%"=="4" goto RUN_LAB4
if "%CHOICE%"=="5" goto RUN_LAB5
if "%CHOICE%"=="6" goto RUN_ALL
if "%CHOICE%"=="0" exit /b 0

echo [!] Lua chon khong hop le, vui long chon lai!
pause
goto MENU

:RUN_LAB1
echo.
echo [*] Dang chay Lab 1 (Lab1_ActionsClassTest)...
call "%MVN_CMD%" test -Dtest=Lab1_ActionsClassTest
goto END

:RUN_LAB2
echo.
echo [*] Dang chay Lab 2 (Lab2_RobotClassTest)...
call "%MVN_CMD%" test -Dtest=Lab2_RobotClassTest
goto END

:RUN_LAB3
echo.
echo [*] Dang chay Lab 3 (Lab3_AlertHandlingTest)...
call "%MVN_CMD%" test -Dtest=Lab3_AlertHandlingTest
goto END

:RUN_LAB4
echo.
echo [*] Dang chay Lab 4 (Lab4_PopupWindowTest)...
call "%MVN_CMD%" test -Dtest=Lab4_PopupWindowTest
goto END

:RUN_LAB5
echo.
echo [*] Dang chay Lab 5 (Lab5_IFrameHandlingTest)...
call "%MVN_CMD%" test -Dtest=Lab5_IFrameHandlingTest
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
