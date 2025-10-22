package com.example.netbar.test.service;

import com.example.netbar.entity.Computer;
import com.example.netbar.service.ComputerService;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ComputerService测试类
 */
public class ComputerServiceTest extends BaseTestConfig {

    @Autowired
    private ComputerService computerService;

    @Test
    public void testGetById() {
        // 测试通过ID获取电脑
        Computer computer = computerService.getById(1L); // 1是电脑ID
        assertNotNull(computer);
        assertEquals("PC-001", computer.getName());
        assertEquals(1L, computer.getZoneId()); // 属于普通区
    }

    @Test
    public void testGetAll() {
        // 测试获取所有电脑
        List<Computer> computers = computerService.getAll();
        assertNotNull(computers);
        assertFalse(computers.isEmpty());
        // 从database_init.sql可以看出至少有3台电脑
        assertTrue(computers.size() >= 3);
    }

    @Test
    public void testGetByZoneId() {
        // 测试按区域ID获取电脑
        List<Computer> computers = computerService.getByZoneId(1L); // 1是普通区ID
        assertNotNull(computers);
        assertFalse(computers.isEmpty());
        
        // 验证所有电脑都属于指定区域
        for (Computer computer : computers) {
            assertEquals(1L, computer.getZoneId());
        }
    }

    @Test
    public void testGetAvailable() {
        // 测试获取可用电脑
        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + 3600000); // 1小时后
        
        List<Computer> availableComputers = computerService.getAvailable(startTime, endTime);
        assertNotNull(availableComputers);
        assertFalse(availableComputers.isEmpty());
    }

    @Test
    public void testGetByStatus() {
        // 测试按状态获取电脑
        List<Computer> activeComputers = computerService.getByStatus(1); // 1表示可用
        assertNotNull(activeComputers);
        assertFalse(activeComputers.isEmpty());
        
        // 验证所有电脑都是可用状态
        for (Computer computer : activeComputers) {
            assertEquals(1, computer.getStatus());
        }
    }

    @Test
    public void testAdd() {
        // 测试添加电脑
        Computer newComputer = new Computer();
        newComputer.setName("测试电脑");
        newComputer.setZoneId(1L);
        newComputer.setConfiguration("测试配置");
        newComputer.setStatus(1); // 可用状态
        newComputer.setPricePerHour(10.0);
        
        boolean result = computerService.add(newComputer);
        assertTrue(result); // 添加成功
        
        // 验证添加成功
        List<Computer> computers = computerService.getAll();
        boolean found = computers.stream()
                .anyMatch(c -> "测试电脑".equals(c.getName()));
        assertTrue(found);
    }

    @Test
    public void testUpdate() {
        // 测试更新电脑
        Computer computer = computerService.getById(1L);
        assertNotNull(computer);
        
        String newConfiguration = "更新后的配置";
        computer.setConfiguration(newConfiguration);
        
        boolean result = computerService.update(computer);
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        Computer updatedComputer = computerService.getById(1L);
        assertEquals(newConfiguration, updatedComputer.getConfiguration());
    }

    @Test
    public void testUpdateStatus() {
        // 测试更新电脑状态
        boolean result = computerService.updateStatus(1L, 0); // 0表示不可用
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        Computer updatedComputer = computerService.getById(1L);
        assertEquals(0, updatedComputer.getStatus());
        
        // 恢复状态，避免影响其他测试
        computerService.updateStatus(1L, 1);
    }

    @Test
    public void testUpdatePrice() {
        // 测试更新电脑价格
        double newPrice = 15.0;
        boolean result = computerService.updatePrice(1L, newPrice);
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        Computer updatedComputer = computerService.getById(1L);
        assertEquals(newPrice, updatedComputer.getPricePerHour());
        
        // 恢复价格，避免影响其他测试
        computerService.updatePrice(1L, 10.0);
    }

    @Test
    public void testDelete() {
        // 先添加一台电脑用于测试删除
        Computer testComputer = new Computer();
        testComputer.setName("删除测试电脑");
        testComputer.setZoneId(1L);
        testComputer.setConfiguration("测试配置");
        testComputer.setStatus(1);
        testComputer.setPricePerHour(10.0);
        
        computerService.add(testComputer);
        List<Computer> computers = computerService.getAll();
        Computer addedComputer = computers.stream()
                .filter(c -> "删除测试电脑".equals(c.getName()))
                .findFirst()
                .orElse(null);
        assertNotNull(addedComputer);
        
        // 测试删除
        boolean result = computerService.delete(addedComputer.getId());
        assertTrue(result); // 删除成功
        
        // 验证删除成功
        Computer deletedComputer = computerService.getById(addedComputer.getId());
        assertNull(deletedComputer);
    }

    @Test
    public void testIsComputerAvailable() {
        // 测试电脑是否可用
        Date startTime = new Date(System.currentTimeMillis() + 7200000); // 2小时后
        Date endTime = new Date(startTime.getTime() + 3600000); // 再往后1小时
        
        boolean available = computerService.isComputerAvailable(1L, startTime, endTime);
        assertTrue(available); // 应该可用
        
        // 测试电脑是否不可用（使用已有的预订时间）
        available = computerService.isComputerAvailable(3L, new Date(), new Date(System.currentTimeMillis() + 3600000));
        assertFalse(available); // 从database_init.sql可以看出这台电脑有预订
    }

    @Test
    public void testGetComputerCountByZone() {
        // 测试获取各区域电脑数量
        List<Object[]> countByZone = computerService.getComputerCountByZone();
        assertNotNull(countByZone);
        assertFalse(countByZone.isEmpty());
        
        // 验证返回数据格式
        for (Object[] result : countByZone) {
            assertNotNull(result[0]); // 区域ID
            assertNotNull(result[1]); // 区域名称
            assertNotNull(result[2]); // 电脑数量
        }
    }
}