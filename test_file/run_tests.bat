@echo off

REM 后端测试执行脚本
REM 此脚本用于在Windows环境下运行Maven测试

REM 设置中文显示
chcp 65001 >nul

REM 检查Maven是否安装
echo 检查Maven环境...
mvn --version
if %errorlevel% neq 0 (
    echo 错误: 未找到Maven。请确保已安装Maven并添加到系统PATH。
    pause
    exit /b 1
)

REM 检查Java环境
echo.
echo 检查Java环境...
java --version
if %errorlevel% neq 0 (
    echo 错误: 未找到Java。请确保已安装JDK 17+并添加到系统PATH。
    pause
    exit /b 1
)

REM 清理并运行测试
echo.
echo 开始运行后端测试...
mvn clean test

REM 检查测试结果
if %errorlevel% equ 0 (
    echo.
echo ✅ 所有测试已成功通过！
) else (
    echo.
echo ❌ 测试执行失败，请检查错误信息。
    pause
    exit /b 1
)

REM 生成测试报告
echo.
echo 生成详细测试报告...
mvn surefire-report:report

if %errorlevel% equ 0 (
    echo.
echo 测试报告已生成在 target\site\surefire-report.html 目录下
    echo.
echo 后端测试执行完成！
) else (
    echo.
echo 生成测试报告失败。
)

pause