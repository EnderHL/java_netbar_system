package com.example.netbar.test.mapper;

import com.example.netbar.entity.Computer;
import com.example.netbar.mapper.ComputerMapper;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ComputerMapper测试类
 */
public class ComputerMapperTest extends BaseTestConfig {

    @Autowired
    private ComputerMapper computerMapper;

    @Test
    public void testFindById() {
        // 测试通过ID查找电脑
        Computer computer = computerMapper.findById(1L);
        assertNotNull(computer);
        assertTrue(computer.getName().startsWith("普通机"));
    }

    @Test
    public void testFindAll() {
        // 测试查找所有电脑
        List<Computer> computers = computerMapper.findAll();
        assertNotNull(computers);
        assertFalse(computers.isEmpty());
        // 从database_init.sql可以看出至少有6台电脑
        assertTrue(computers.size() >= 6);
    }

    @Test
    public void testFindByZoneId() {
        // 测试按分区查找电脑
        List<Computer> computers = computerMapper.findByZoneId(1L); // 1是普通区ID
        assertNotNull(computers);
        assertFalse(computers.isEmpty());
        
        // 验证所有电脑都属于指定分区
        for (Computer computer : computers) {
            assertEquals(1L, computer.getZoneId());
        }
    }

    @Test
    public void testFindAvailable() {
        // 测试查找可用电脑
        List<Computer> availableComputers = computerMapper.findAvailable();
        assertNotNull(availableComputers);
        
        // 验证所有电脑都是可用状态
        for (Computer computer : availableComputers) {
            assertEquals(1, computer.getStatus()); // 1表示空闲状态
        }
    }

    @Test
    public void testInsert() {
        // 测试插入电脑
        Computer newComputer = new Computer();
        newComputer.setName("测试电脑1");
        newComputer.setZoneId(1L); // 属于普通区
        newComputer.setConfiguration("Intel i5, 8GB RAM, GTX 1050");
        newComputer.setPricePerHour(10.0);
        newComputer.setStatus(1); // 空闲状态

        int result = computerMapper.insert(newComputer);
        assertEquals(1, result); // 插入成功返回1
        
        // 验证插入成功
        Computer insertedComputer = computerMapper.findById(newComputer.getId());
        assertNotNull(insertedComputer);
        assertEquals("测试电脑1", insertedComputer.getName());
    }

    @Test
    public void testUpdate() {
        // 测试更新电脑
        Computer computer = computerMapper.findById(1L);
        assertNotNull(computer);
        
        Double newPrice = 15.0;
        computer.setPricePerHour(newPrice);
        
        int result = computerMapper.update(computer);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        Computer updatedComputer = computerMapper.findById(1L);
        assertEquals(newPrice, updatedComputer.getPricePerHour());
    }

    @Test
    public void testUpdateStatus() {
        // 测试更新电脑状态
        long computerId = 1L;
        int newStatus = 2; // 2表示使用中
        
        Map<String, Object> params = Map.of(
            "id", computerId,
            "status", newStatus
        );
        
        int result = computerMapper.updateStatus(params);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        Computer updatedComputer = computerMapper.findById(computerId);
        assertEquals(newStatus, updatedComputer.getStatus());
    }

    @Test
    public void testDelete() {
        // 先插入一台电脑用于测试删除
        Computer testComputer = new Computer();
        testComputer.setName("删除测试电脑");
        testComputer.setZoneId(1L);
        testComputer.setConfiguration("测试配置");
        testComputer.setPricePerHour(10.0);
        testComputer.setStatus(1);
        
        computerMapper.insert(testComputer);
        Computer insertedComputer = computerMapper.findById(testComputer.getId());
        assertNotNull(insertedComputer);
        
        // 测试删除
        int result = computerMapper.delete(insertedComputer.getId());
        assertEquals(1, result); // 删除成功返回1
        
        // 验证删除成功
        Computer deletedComputer = computerMapper.findById(insertedComputer.getId());
        assertNull(deletedComputer);
    }
}