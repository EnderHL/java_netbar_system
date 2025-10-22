package com.example.netbar.test;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

/**
 * 基础测试配置类，所有测试类的父类
 */
@SpringBootTest
@Transactional  // 确保每个测试方法都在事务中运行，测试结束后自动回滚
@ActiveProfiles("test")
public abstract class BaseTestConfig {

    @Autowired
    protected WebApplicationContext webApplicationContext;

    protected MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        // 初始化MockMvc用于Controller测试
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }
}