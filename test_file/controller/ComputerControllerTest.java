package com.example.netbar.test.controller;

import com.example.netbar.entity.Computer;
import com.example.netbar.test.BaseTestConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import java.util.Date;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * ComputerController测试类
 */
public class ComputerControllerTest extends BaseTestConfig {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllComputers() throws Exception {
        // 测试获取所有电脑
        mockMvc.perform(MockMvcRequestBuilders.get("/api/computers")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0));
    }

    @Test
    public void testGetComputerById() throws Exception {
        // 测试通过ID获取电脑
        mockMvc.perform(MockMvcRequestBuilders.get("/api/computers/{id}", 1L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").exists())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.name").value("PC-001"));
    }

    @Test
    public void testGetComputerByIdNotFound() throws Exception {
        // 测试获取不存在的电脑
        mockMvc.perform(MockMvcRequestBuilders.get("/api/computers/{id}", 999L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("电脑不存在"));
    }

    @Test
    public void testGetComputersByZone() throws Exception {
        // 测试按区域获取电脑
        mockMvc.perform(MockMvcRequestBuilders.get("/api/computers/zone/{zoneId}", 1L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0))
                .andExpect(jsonPath("$.data[0].zoneId").value(1));
    }

    @Test
    public void testGetAvailableComputers() throws Exception {
        // 测试获取可用电脑
        Date startTime = new Date(System.currentTimeMillis() + 7200000); // 2小时后
        Date endTime = new Date(startTime.getTime() + 3600000); // 再往后1小时
        
        mockMvc.perform(MockMvcRequestBuilders.get("/api/computers/available")
                .param("startTime", String.valueOf(startTime.getTime()))
                .param("endTime", String.valueOf(endTime.getTime()))
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0));
    }

    @Test
    public void testAddComputer() throws Exception {
        // 测试添加电脑
        Computer newComputer = new Computer();
        newComputer.setName("控制器测试电脑");
        newComputer.setZoneId(1L);
        newComputer.setConfiguration("测试配置");
        newComputer.setStatus(1); // 可用状态
        newComputer.setPricePerHour(10.0);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/computers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newComputer)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("添加成功"))
                .andExpect(jsonPath("$.data").exists());
    }

    @Test
    public void testAddComputerInvalidData() throws Exception {
        // 测试无效的电脑数据 - 缺少必要字段
        Computer invalidComputer = new Computer();
        // 缺少name和zoneId
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/computers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidComputer)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("电脑名称和区域ID不能为空"));
    }

    @Test
    public void testUpdateComputer() throws Exception {
        // 测试更新电脑
        Computer computer = new Computer();
        computer.setId(1L);
        computer.setName("PC-001更新");
        computer.setZoneId(1L);
        computer.setConfiguration("更新后的配置");
        computer.setStatus(1);
        computer.setPricePerHour(12.0);
        
        mockMvc.perform(MockMvcRequestBuilders.put("/api/computers/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(computer)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("更新成功"));
    }

    @Test
    public void testUpdateComputerNotFound() throws Exception {
        // 测试更新不存在的电脑
        Computer computer = new Computer();
        computer.setId(999L);
        computer.setName("不存在的电脑");
        computer.setZoneId(1L);
        
        mockMvc.perform(MockMvcRequestBuilders.put("/api/computers/{id}", 999L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(computer)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("电脑不存在"));
    }

    @Test
    public void testUpdateComputerStatus() throws Exception {
        // 测试更新电脑状态
        mockMvc.perform(MockMvcRequestBuilders.put("/api/computers/{id}/status/{status}", 1L, 0)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("状态更新成功"));
        
        // 恢复状态，避免影响其他测试
        mockMvc.perform(MockMvcRequestBuilders.put("/api/computers/{id}/status/{status}", 1L, 1)
                .accept(MediaType.APPLICATION_JSON));
    }

    @Test
    public void testDeleteComputer() throws Exception {
        // 先添加一台电脑用于测试删除
        Computer testComputer = new Computer();
        testComputer.setName("删除测试电脑");
        testComputer.setZoneId(1L);
        testComputer.setConfiguration("测试配置");
        testComputer.setStatus(1);
        testComputer.setPricePerHour(10.0);
        
        // 添加电脑
        String response = mockMvc.perform(MockMvcRequestBuilders.post("/api/computers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testComputer)))
                .andReturn().getResponse().getContentAsString();
        
        // 解析响应获取电脑ID
        Long computerId = objectMapper.readTree(response).get("data").get("id").asLong();
        
        // 测试删除
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/computers/{id}", computerId)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("删除成功"));
    }

    @Test
    public void testDeleteComputerNotFound() throws Exception {
        // 测试删除不存在的电脑
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/computers/{id}", 999L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("电脑不存在"));
    }

    @Test
    public void testGetComputerStatistics() throws Exception {
        // 测试获取电脑统计信息
        mockMvc.perform(MockMvcRequestBuilders.get("/api/computers/statistics")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0));
    }
}