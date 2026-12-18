@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] BUOI 7 - PAGE OBJECT MODEL (POM)
echo ======================================================================
echo    KHOA HOC KIEM THU TU DONG - BAI THUC HANH SO 7
echo    Mo hinh Page Object Model (POM) ^& Page Factory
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
echo     DANH SACH BAI THUC HANH BUOI 7 - PAGE OBJECT MODEL (POM)
echo ======================================================================
echo  [1] Test 1: Dang nhap / Dang xuat OrangeHRM (LoginPage ^& DashboardPage)
echo  [2] Test 2: Dieu huong Maintenance ^& My Info (MaintenancePage, MyInfoPage)
echo  [3] Test 3: Form DemoQA Text Box (TextBoxPage)
echo  [4] Test 4: Dang nhap voi Page Factory (@FindBy - LoginPageFactory)
echo  [5] Chay toan bo Test Suite Buoi 7 (tat ca cac test trong testng.xml)
echo  [0] Thoat
echo ======================================================================
set /p "CHOICE=Nhap lua chon cua ban (0-5): "

if "%CHOICE%"=="1" goto RUN_LOGIN
if "%CHOICE%"=="2" goto RUN_DASHBOARD
if "%CHOICE%"=="3" goto RUN_DEMOQA
if "%CHOICE%"=="4" goto RUN_PAGEFACTORY
if "%CHOICE%"=="5" goto RUN_ALL
if "%CHOICE%"=="0" exit /b 0

echo [!] Lua chon khong hop le, vui long chon lai!
pause
goto MENU

:RUN_LOGIN
echo.
echo [*] Dang chay LoginTest...
call "%MVN_CMD%" test -Dtest=LoginTest
goto END

:RUN_DASHBOARD
echo.
echo [*] Dang chay DashboardNavigationTest...
call "%MVN_CMD%" test -Dtest=DashboardNavigationTest
goto END

:RUN_DEMOQA
echo.
echo [*] Dang chay DemoQATextBoxPOMTest...
call "%MVN_CMD%" test -Dtest=DemoQATextBoxPOMTest
goto END

:RUN_PAGEFACTORY
echo.
echo [*] Dang chay PageFactoryTest...
call "%MVN_CMD%" test -Dtest=PageFactoryTest
goto END

:RUN_ALL
echo.
echo [*] Dang chay toan bo Test Suite trong testng.xml...
call "%MVN_CMD%" test
goto END

:END
echo.
echo ======================================================================
echo Hoan tat thuc thi! Bao cao chi tiet tai: target\surefire-reports
echo ======================================================================
pause
goto MENU
