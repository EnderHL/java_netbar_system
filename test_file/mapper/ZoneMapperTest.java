package com.example.netbar.test.mapper;

import com.example.netbar.entity.Zone;
import com.example.netbar.mapper.ZoneMapper;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ZoneMapper测试类
 */
public class ZoneMapperTest extends BaseTestConfig {

    @Autowired
    private ZoneMapper zoneMapper;

    @Test
    public void testFindById() {
        // 测试通过ID查找分区
        Zone zone = zoneMapper.findById(1L); // 1是普通区ID
        assertNotNull(zone);
        assertEquals("普通区", zone.getName());
    }

    @Test
    public void testFindByName() {
        // 测试通过名称查找分区
        Zone zone = zoneMapper.findByName("普通区");
        assertNotNull(zone);
        assertEquals(1L, zone.getId());
    }

    @Test
    public void testFindAll() {
        // 测试查找所有分区
        List<Zone> zones = zoneMapper.findAll();
        assertNotNull(zones);
        assertFalse(zones.isEmpty());
        // 从database_init.sql可以看出至少有3个分区
        assertTrue(zones.size() >= 3);
    }

    @Test
    public void testFindActive() {
        // 测试查找激活的分区
        List<Zone> activeZones = zoneMapper.findActive();
        assertNotNull(activeZones);
        assertFalse(activeZones.isEmpty());
        
        // 验证所有分区都是激活状态
        for (Zone zone : activeZones) {
            assertEquals(1, zone.getStatus()); // 1表示启用状态
        }
    }

    @Test
    public void testInsert() {
        // 测试插入分区
        Zone newZone = new Zone();
        newZone.setName("测试区");
        newZone.setDescription("测试分区描述");
        newZone.setStatus(1); // 启用状态

        int result = zoneMapper.insert(newZone);
        assertEquals(1, result); // 插入成功返回1
        
        // 验证插入成功
        Zone insertedZone = zoneMapper.findById(newZone.getId());
        assertNotNull(insertedZone);
        assertEquals("测试区", insertedZone.getName());
    }

    @Test
    public void testUpdate() {
        // 测试更新分区
        Zone zone = zoneMapper.findById(1L);
        assertNotNull(zone);
        
        String newDescription = "更新后的普通区描述";
        zone.setDescription(newDescription);
        
        int result = zoneMapper.update(zone);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        Zone updatedZone = zoneMapper.findById(1L);
        assertEquals(newDescription, updatedZone.getDescription());
    }

    @Test
    public void testUpdateStatus() {
        // 测试更新分区状态
        long zoneId = 1L;
        int newStatus = 0; // 0表示禁用
        
        int result = zoneMapper.updateStatus(zoneId, newStatus);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        Zone updatedZone = zoneMapper.findById(zoneId);
        assertEquals(newStatus, updatedZone.getStatus());
        
        // 恢复状态，避免影响其他测试
        zoneMapper.updateStatus(zoneId, 1);
    }

    @Test
    public void testDelete() {
        // 先插入一个分区用于测试删除
        Zone testZone = new Zone();
        testZone.setName("删除测试区");
        testZone.setDescription("删除测试分区描述");
        testZone.setStatus(1);
        
        zoneMapper.insert(testZone);
        Zone insertedZone = zoneMapper.findById(testZone.getId());
        assertNotNull(insertedZone);
        
        // 测试删除
        int result = zoneMapper.delete(insertedZone.getId());
        assertEquals(1, result); // 删除成功返回1
        
        // 验证删除成功
        Zone deletedZone = zoneMapper.findById(insertedZone.getId());
        assertNull(deletedZone);
    }
}