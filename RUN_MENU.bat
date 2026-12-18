@echo off
chcp 65001 >nul
title [KIEM THU TU DONG] TRUNG TAM DIEU KHIEN CHAY TEST

:MENU
cls
echo ==============================================================================
echo        HE THONG CHAY KIEM THU TU DONG (AUTOMATION TESTING)
echo ==============================================================================
echo.
echo   [1]  Buoi 1   : Thuat toan Java ^& JUnit 5 (22/22 Tests)
echo   [2]  Buoi 2   : Khoi tao trinh duyet Selenium WebDriver
echo   [3]  Buoi 3   : Ham WebDriver, WebElement ^& Locators (OrangeHRM, DemoQA)
echo   [4]  Buoi 4   : Thao tac Checkbox, Radio, Dropdown ^& TestNG
echo   [5]  Buoi 5   : TestNG nang cao (Priority Test ^& Multi-Suite)
echo   [6]  Buoi 6   : Actions, Robot, Alert, Popup Window ^& iFrame
echo   [7]  Buoi 7   : Kien truc Page Object Model (POM) ^& Page Factory
echo   [8]  Buoi 8   : Kiem thu toan dien OrangeHRM (POM + TestNG Listener)
echo   [9]  Buoi 9   : Data-Driven Testing doc ^& ghi Excel (.xlsx)
echo   [10] Buoi 10  : Du an kiem thu E2E (Shopee, Facebook, OrangeHRM)
echo   [11] Tong hop : Bai Giua Ky - AutomationExercise.com (POM + CSV/XLS)
echo.
echo   [A]  Chay tat ca cac buoi co Test Suite (1, 4-10, Tong hop)
echo   [0]  Thoat chuong trinh
echo ==============================================================================
echo.
set "opt="
set /p opt="Vui long nhap lua chon cua ban (0-11 hoac A): "
if not defined opt goto MENU
set "opt=%opt: =%"

if "%opt%"=="1"  ( call "Buoi_1\run_test_buoi1.bat"   & goto MENU )
if "%opt%"=="2"  ( call "Buoi_2\run_test_buoi2.bat"   & goto MENU )
if "%opt%"=="3"  ( call "Buoi_3\run_test_buoi3.bat"   & goto MENU )
if "%opt%"=="4"  ( call "Buoi_4\run_test_buoi4.bat"   & goto MENU )
if "%opt%"=="5"  ( call "Buoi_5\run_test_buoi5.bat"   & goto MENU )
if "%opt%"=="6"  ( call "Buoi_6\run_test_buoi6.bat"   & goto MENU )
if "%opt%"=="7"  ( call "Buoi_7\run_test_buoi7.bat"   & goto MENU )
if "%opt%"=="8"  ( call "Buoi_8\run_test_buoi8.bat"   & goto MENU )
if "%opt%"=="9"  ( call "Buoi_9\run_test_buoi9.bat"   & goto MENU )
if "%opt%"=="10" ( call "Buoi_10\run_test_buoi10.bat" & goto MENU )
if "%opt%"=="11" ( call "Tong_hop\run_test_giuaky.bat" & goto MENU )
if /i "%opt%"=="A" (
    echo [*] Bat dau chay tat ca cac buoi...
    call "Buoi_1\run_test_buoi1.bat"
    call "Buoi_4\run_test_buoi4.bat"
    call "Buoi_5\run_test_buoi5.bat"
    call "Buoi_6\run_test_buoi6.bat"
    call "Buoi_7\run_test_buoi7.bat"
    call "Buoi_8\run_test_buoi8.bat"
    call "Buoi_9\run_test_buoi9.bat"
    call "Buoi_10\run_test_buoi10.bat"
    call "Tong_hop\run_test_giuaky.bat"
    goto MENU
)
if "%opt%"=="0" (
    echo Tam biet!
    exit /b 0
)

echo Lua chon khong hop le! Vui long thu lai.
timeout /t 2 >nul
goto MENU
