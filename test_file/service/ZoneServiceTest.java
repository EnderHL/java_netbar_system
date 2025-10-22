package com.example.netbar.test.service;

import com.example.netbar.entity.Zone;
import com.example.netbar.service.ZoneService;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ZoneService测试类
 */
public class ZoneServiceTest extends BaseTestConfig {

    @Autowired
    private ZoneService zoneService;

    @Test
    public void testGetById() {
        // 测试通过ID获取分区
        Zone zone = zoneService.getById(1L); // 1是普通区ID
        assertNotNull(zone);
        assertEquals("普通区", zone.getName());
    }

    @Test
    public void testGetByName() {
        // 测试通过名称获取分区
        Zone zone = zoneService.getByName("普通区");
        assertNotNull(zone);
        assertEquals(1L, zone.getId());
    }

    @Test
    public void testGetAll() {
        // 测试获取所有分区
        List<Zone> zones = zoneService.getAll();
        assertNotNull(zones);
        assertFalse(zones.isEmpty());
        // 从database_init.sql可以看出至少有3个分区
        assertTrue(zones.size() >= 3);
    }

    @Test
    public void testGetActive() {
        // 测试获取激活的分区
        List<Zone> activeZones = zoneService.getActive();
        assertNotNull(activeZones);
        assertFalse(activeZones.isEmpty());
        
        // 验证所有分区都是激活状态
        for (Zone zone : activeZones) {
            assertEquals(1, zone.getStatus());
        }
    }

    @Test
    public void testAdd() {
        // 测试添加分区
        Zone newZone = new Zone();
        newZone.setName("测试区");
        newZone.setDescription("测试分区描述");
        newZone.setStatus(1); // 激活状态
        
        boolean result = zoneService.add(newZone);
        assertTrue(result); // 添加成功
        
        // 验证添加成功
        Zone addedZone = zoneService.getByName("测试区");
        assertNotNull(addedZone);
        assertEquals("测试分区描述", addedZone.getDescription());
    }

    @Test
    public void testUpdate() {
        // 测试更新分区
        Zone zone = zoneService.getById(1L);
        assertNotNull(zone);
        
        String newDescription = "更新后的普通区描述";
        zone.setDescription(newDescription);
        
        boolean result = zoneService.update(zone);
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        Zone updatedZone = zoneService.getById(1L);
        assertEquals(newDescription, updatedZone.getDescription());
    }

    @Test
    public void testUpdateStatus() {
        // 测试更新分区状态
        boolean result = zoneService.updateStatus(1L, 0); // 0表示禁用
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        Zone updatedZone = zoneService.getById(1L);
        assertEquals(0, updatedZone.getStatus());
        
        // 恢复状态，避免影响其他测试
        zoneService.updateStatus(1L, 1);
    }

    @Test
    public void testDelete() {
        // 先添加一个分区用于测试删除
        Zone testZone = new Zone();
        testZone.setName("删除测试区");
        testZone.setDescription("删除测试分区描述");
        testZone.setStatus(1);
        
        zoneService.add(testZone);
        Zone addedZone = zoneService.getByName("删除测试区");
        assertNotNull(addedZone);
        
        // 测试删除
        boolean result = zoneService.delete(addedZone.getId());
        assertTrue(result); // 删除成功
        
        // 验证删除成功
        Zone deletedZone = zoneService.getById(addedZone.getId());
        assertNull(deletedZone);
    }

    @Test
    public void testExistsByName() {
        // 测试分区名称是否存在
        boolean exists = zoneService.existsByName("普通区");
        assertTrue(exists);
        
        boolean notExists = zoneService.existsByName("不存在的分区");
        assertFalse(notExists);
    }

    @Test
    public void testHasComputers() {
        // 测试分区是否有电脑
        boolean hasComputers = zoneService.hasComputers(1L); // 1是普通区ID，应该有电脑
        assertTrue(hasComputers);
        
        // 对于新添加的分区，应该没有电脑
        Zone newZone = new Zone();
        newZone.setName("无电脑区");
        newZone.setDescription("没有电脑的分区");
        newZone.setStatus(1);
        
        zoneService.add(newZone);
        Zone addedZone = zoneService.getByName("无电脑区");
        
        boolean noComputers = zoneService.hasComputers(addedZone.getId());
        assertFalse(noComputers);
        
        // 清理测试数据
        zoneService.delete(addedZone.getId());
    }
}