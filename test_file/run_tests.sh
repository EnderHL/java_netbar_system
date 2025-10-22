#!/bin/bash

# 后端测试执行脚本
# 此脚本用于在Windows环境下运行Maven测试

# 设置中文显示
export LANG="zh_CN.UTF-8"

# 检查Maven是否安装
echo "检查Maven环境..."
mvn --version
if [ $? -ne 0 ]; then
    echo "错误: 未找到Maven。请确保已安装Maven并添加到系统PATH。"
    exit 1
fi

# 检查Java环境
echo "\n检查Java环境..."
java --version
if [ $? -ne 0 ]; then
    echo "错误: 未找到Java。请确保已安装JDK 17+并添加到系统PATH。"
    exit 1
fi

# 清理并运行测试
echo "\n开始运行后端测试..."
mvn clean test

# 检查测试结果
if [ $? -eq 0 ]; then
    echo "\n✅ 所有测试已成功通过！"
else
    echo "\n❌ 测试执行失败，请检查错误信息。"
    exit 1
fi

# 生成测试报告
echo "\n生成详细测试报告..."
mvn surefire-report:report

if [ $? -eq 0 ]; then
    echo "\n测试报告已生成在 target/site/surefire-report.html 目录下"
    echo "\n后端测试执行完成！"
else
    echo "\n生成测试报告失败。"
fi