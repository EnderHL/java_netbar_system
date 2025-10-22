package com.example.netbar.test.entity;

import com.example.netbar.entity.Zone;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Zone实体类测试
 */
public class ZoneTest {

    @Test
    public void testZoneGetterAndSetter() {
        // 创建Zone对象
        Zone zone = new Zone();
        
        // 测试setter方法
        Long zoneId = 1L;
        String name = "游戏区";
        String description = "高配游戏电脑";
        Integer status = 1;
        
        zone.setId(zoneId);
        zone.setName(name);
        zone.setDescription(description);
        zone.setStatus(status);
        
        // 测试getter方法
        assertEquals(zoneId, zone.getId());
        assertEquals(name, zone.getName());
        assertEquals(description, zone.getDescription());
        assertEquals(status, zone.getStatus());
    }
    
    @Test
    public void testZoneEqualsAndHashCode() {
        // 创建两个具有相同ID的Zone对象
        Zone zone1 = new Zone();
        zone1.setId(1L);
        zone1.setName("游戏区");
        
        Zone zone2 = new Zone();
        zone2.setId(1L);
        zone2.setName("VIP区");
        
        // 测试equals和hashCode方法
        assertEquals(zone1, zone2);
        assertEquals(zone1.hashCode(), zone2.hashCode());
        
        // 修改其中一个ID后测试
        zone2.setId(2L);
        assertNotEquals(zone1, zone2);
        assertNotEquals(zone1.hashCode(), zone2.hashCode());
    }
    
    @Test
    public void testZoneToString() {
        Zone zone = new Zone();
        zone.setId(1L);
        zone.setName("游戏区");
        
        // 测试toString方法不为null且包含分区名称
        String toStringResult = zone.toString();
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("游戏区"));
    }
}