package com.example.netbar.test.mapper;

import com.example.netbar.entity.User;
import com.example.netbar.mapper.UserMapper;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * UserMapper测试类
 */
public class UserMapperTest extends BaseTestConfig {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindById() {
        // 测试通过ID查找用户
        User user = userMapper.findById(1L); // 1是管理员ID（从database_init.sql可以看出）
        assertNotNull(user);
        assertEquals("admin", user.getUsername());
        assertEquals(1, user.getRole()); // 管理员角色
    }

    @Test
    public void testFindByUsername() {
        // 测试通过用户名查找用户
        User user = userMapper.findByUsername("admin");
        assertNotNull(user);
        assertEquals(1L, user.getId());
        assertEquals(1, user.getRole()); // 管理员角色
    }

    @Test
    public void testFindAll() {
        // 测试查找所有用户
        List<User> users = userMapper.findAll();
        assertNotNull(users);
        assertFalse(users.isEmpty());
        // 从database_init.sql可以看出至少有3个用户（admin、user1、user2）
        assertTrue(users.size() >= 3);
    }

    @Test
    public void testInsert() {
        // 测试插入用户
        User newUser = new User();
        newUser.setUsername("testuser3");
        newUser.setPassword("testpassword");
        newUser.setNickname("测试用户3");
        newUser.setPhone("13800138003");
        newUser.setRole(0); // 普通用户
        newUser.setStatus(1); // 启用

        int result = userMapper.insert(newUser);
        assertEquals(1, result); // 插入成功返回1
        
        // 验证插入成功
        User insertedUser = userMapper.findByUsername("testuser3");
        assertNotNull(insertedUser);
        assertEquals("测试用户3", insertedUser.getNickname());
    }

    @Test
    public void testUpdate() {
        // 测试更新用户
        User user = userMapper.findById(1L);
        assertNotNull(user);
        
        String newNickname = "系统管理员更新";
        user.setNickname(newNickname);
        
        int result = userMapper.update(user);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        User updatedUser = userMapper.findById(1L);
        assertEquals(newNickname, updatedUser.getNickname());
    }

    @Test
    public void testDelete() {
        // 先插入一个用户用于测试删除
        User testUser = new User();
        testUser.setUsername("deletetest");
        testUser.setPassword("testpassword");
        testUser.setNickname("删除测试用户");
        testUser.setRole(0);
        testUser.setStatus(1);
        
        userMapper.insert(testUser);
        User insertedUser = userMapper.findByUsername("deletetest");
        assertNotNull(insertedUser);
        
        // 测试删除
        int result = userMapper.delete(insertedUser.getId());
        assertEquals(1, result); // 删除成功返回1
        
        // 验证删除成功
        User deletedUser = userMapper.findById(insertedUser.getId());
        assertNull(deletedUser);
    }
}