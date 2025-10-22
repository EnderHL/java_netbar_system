package com.example.netbar.test.controller;

import com.example.netbar.entity.Zone;
import com.example.netbar.test.BaseTestConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * ZoneController测试类
 */
public class ZoneControllerTest extends BaseTestConfig {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllZones() throws Exception {
        // 测试获取所有分区
        mockMvc.perform(MockMvcRequestBuilders.get("/api/zones")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0));
    }

    @Test
    public void testGetZoneById() throws Exception {
        // 测试通过ID获取分区
        mockMvc.perform(MockMvcRequestBuilders.get("/api/zones/{id}", 1L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").exists())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.name").value("普通区"));
    }

    @Test
    public void testGetZoneByIdNotFound() throws Exception {
        // 测试获取不存在的分区
        mockMvc.perform(MockMvcRequestBuilders.get("/api/zones/{id}", 999L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("分区不存在"));
    }

    @Test
    public void testGetActiveZones() throws Exception {
        // 测试获取激活的分区
        mockMvc.perform(MockMvcRequestBuilders.get("/api/zones/active")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0))
                .andExpect(jsonPath("$.data[0].status").value(1));
    }

    @Test
    public void testAddZone() throws Exception {
        // 测试添加分区
        Zone newZone = new Zone();
        newZone.setName("控制器测试区");
        newZone.setDescription("控制器测试分区描述");
        newZone.setStatus(1); // 激活状态
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/zones")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newZone)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("添加成功"))
                .andExpect(jsonPath("$.data").exists());
    }

    @Test
    public void testAddZoneDuplicateName() throws Exception {
        // 测试添加名称重复的分区
        Zone duplicateZone = new Zone();
        duplicateZone.setName("普通区"); // 已存在的名称
        duplicateZone.setDescription("重复名称测试");
        duplicateZone.setStatus(1);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/zones")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(duplicateZone)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message").value("分区名称已存在"));
    }

    @Test
    public void testAddZoneInvalidData() throws Exception {
        // 测试无效的分区数据 - 缺少名称
        Zone invalidZone = new Zone();
        // 缺少name
        invalidZone.setDescription("缺少名称的分区");
        invalidZone.setStatus(1);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/zones")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidZone)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("分区名称不能为空"));
    }

    @Test
    public void testUpdateZone() throws Exception {
        // 测试更新分区
        Zone zone = new Zone();
        zone.setId(1L);
        zone.setName("普通区更新");
        zone.setDescription("更新后的普通区描述");
        zone.setStatus(1);
        
        mockMvc.perform(MockMvcRequestBuilders.put("/api/zones/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(zone)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("更新成功"));
    }

    @Test
    public void testUpdateZoneNotFound() throws Exception {
        // 测试更新不存在的分区
        Zone zone = new Zone();
        zone.setId(999L);
        zone.setName("不存在的分区");
        zone.setDescription("测试更新不存在的分区");
        zone.setStatus(1);
        
        mockMvc.perform(MockMvcRequestBuilders.put("/api/zones/{id}", 999L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(zone)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("分区不存在"));
    }

    @Test
    public void testUpdateZoneStatus() throws Exception {
        // 测试更新分区状态
        mockMvc.perform(MockMvcRequestBuilders.put("/api/zones/{id}/status/{status}", 1L, 0)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("状态更新成功"));
        
        // 恢复状态，避免影响其他测试
        mockMvc.perform(MockMvcRequestBuilders.put("/api/zones/{id}/status/{status}", 1L, 1)
                .accept(MediaType.APPLICATION_JSON));
    }

    @Test
    public void testDeleteZone() throws Exception {
        // 先添加一个分区用于测试删除
        Zone testZone = new Zone();
        testZone.setName("删除测试区");
        testZone.setDescription("用于测试删除的分区");
        testZone.setStatus(1);
        
        // 添加分区
        String response = mockMvc.perform(MockMvcRequestBuilders.post("/api/zones")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testZone)))
                .andReturn().getResponse().getContentAsString();
        
        // 解析响应获取分区ID
        Long zoneId = objectMapper.readTree(response).get("data").get("id").asLong();
        
        // 测试删除
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/zones/{id}", zoneId)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("删除成功"));
    }

    @Test
    public void testDeleteZoneNotFound() throws Exception {
        // 测试删除不存在的分区
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/zones/{id}", 999L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("分区不存在"));
    }

    @Test
    public void testDeleteZoneWithComputers() throws Exception {
        // 测试删除包含电脑的分区
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/zones/{id}", 1L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message").value("该分区下有电脑，无法删除"));
    }

    @Test
    public void testGetZoneStatistics() throws Exception {
        // 测试获取分区统计信息
        mockMvc.perform(MockMvcRequestBuilders.get("/api/zones/statistics")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").isGreaterThan(0));
    }
}