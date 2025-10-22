package com.example.netbar.test.entity;

import com.example.netbar.entity.Computer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Computer实体类测试
 */
public class ComputerTest {

    @Test
    public void testComputerGetterAndSetter() {
        // 创建Computer对象
        Computer computer = new Computer();
        
        // 测试setter方法
        Long computerId = 1L;
        String name = "测试电脑";
        Long zoneId = 1L;
        String configuration = "Intel i5, 8GB RAM, GTX 1050";
        Double pricePerHour = 10.0;
        Integer status = 1;
        
        computer.setId(computerId);
        computer.setName(name);
        computer.setZoneId(zoneId);
        computer.setConfiguration(configuration);
        computer.setPricePerHour(pricePerHour);
        computer.setStatus(status);
        
        // 测试getter方法
        assertEquals(computerId, computer.getId());
        assertEquals(name, computer.getName());
        assertEquals(zoneId, computer.getZoneId());
        assertEquals(configuration, computer.getConfiguration());
        assertEquals(pricePerHour, computer.getPricePerHour());
        assertEquals(status, computer.getStatus());
    }
    
    @Test
    public void testComputerEqualsAndHashCode() {
        // 创建两个具有相同ID的Computer对象
        Computer computer1 = new Computer();
        computer1.setId(1L);
        computer1.setName("电脑1");
        
        Computer computer2 = new Computer();
        computer2.setId(1L);
        computer2.setName("电脑2");
        
        // 测试equals和hashCode方法
        assertEquals(computer1, computer2);
        assertEquals(computer1.hashCode(), computer2.hashCode());
        
        // 修改其中一个ID后测试
        computer2.setId(2L);
        assertNotEquals(computer1, computer2);
        assertNotEquals(computer1.hashCode(), computer2.hashCode());
    }
    
    @Test
    public void testComputerToString() {
        Computer computer = new Computer();
        computer.setId(1L);
        computer.setName("测试电脑");
        
        // 测试toString方法不为null且包含电脑名称
        String toStringResult = computer.toString();
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("测试电脑"));
    }
}