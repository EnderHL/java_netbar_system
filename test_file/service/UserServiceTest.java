package com.example.netbar.test.service;

import com.example.netbar.entity.User;
import com.example.netbar.service.UserService;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * UserService测试类
 */
public class UserServiceTest extends BaseTestConfig {

    @Autowired
    private UserService userService;

    @Test
    public void testGetById() {
        // 测试通过ID获取用户
        User user = userService.getById(2L); // 2是普通用户ID
        assertNotNull(user);
        assertEquals("user", user.getUsername());
        assertEquals("普通用户", user.getRole());
    }

    @Test
    public void testGetByUsername() {
        // 测试通过用户名获取用户
        User user = userService.getByUsername("user");
        assertNotNull(user);
        assertEquals(2L, user.getId());
        assertEquals("普通用户", user.getRole());
    }

    @Test
    public void testGetAll() {
        // 测试获取所有用户
        List<User> users = userService.getAll();
        assertNotNull(users);
        assertFalse(users.isEmpty());
        // 从database_init.sql可以看出至少有2个用户
        assertTrue(users.size() >= 2);
    }

    @Test
    public void testLogin() {
        // 测试登录功能 - 正确的用户名和密码
        User user = userService.login("user", "user123");
        assertNotNull(user);
        assertEquals(2L, user.getId());
        assertEquals("普通用户", user.getRole());
        
        // 测试登录功能 - 错误的用户名
        User invalidUser = userService.login("nonexistent", "password");
        assertNull(invalidUser);
        
        // 测试登录功能 - 错误的密码
        User invalidPassword = userService.login("user", "wrongpassword");
        assertNull(invalidPassword);
    }

    @Test
    public void testRegister() {
        // 测试注册功能
        User newUser = new User();
        newUser.setUsername("testuser");
        newUser.setPassword("test123");
        newUser.setNickname("测试用户");
        newUser.setPhone("13800138000");
        newUser.setEmail("test@example.com");
        newUser.setRole("普通用户");
        
        boolean result = userService.register(newUser);
        assertTrue(result);
        
        // 验证注册成功
        User registeredUser = userService.getByUsername("testuser");
        assertNotNull(registeredUser);
        assertEquals("测试用户", registeredUser.getNickname());
        assertEquals("13800138000", registeredUser.getPhone());
        assertEquals("test@example.com", registeredUser.getEmail());
    }

    @Test
    public void testRegisterDuplicateUsername() {
        // 测试注册重复用户名
        User duplicateUser = new User();
        duplicateUser.setUsername("user"); // 已存在的用户名
        duplicateUser.setPassword("test123");
        duplicateUser.setNickname("重复用户");
        
        boolean result = userService.register(duplicateUser);
        assertFalse(result); // 应该注册失败
    }

    @Test
    public void testUpdate() {
        // 测试更新用户
        User user = userService.getById(2L);
        assertNotNull(user);
        
        String newNickname = "更新后的用户昵称";
        user.setNickname(newNickname);
        
        boolean result = userService.update(user);
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        User updatedUser = userService.getById(2L);
        assertEquals(newNickname, updatedUser.getNickname());
    }

    @Test
    public void testUpdatePassword() {
        // 测试更新密码
        boolean result = userService.updatePassword(2L, "newpassword");
        assertTrue(result); // 更新成功
        
        // 验证密码更新成功
        User user = userService.login("user", "newpassword");
        assertNotNull(user);
        
        // 恢复密码，避免影响其他测试
        userService.updatePassword(2L, "user123");
    }

    @Test
    public void testDelete() {
        // 先注册一个用户用于测试删除
        User testUser = new User();
        testUser.setUsername("deleteuser");
        testUser.setPassword("delete123");
        testUser.setNickname("删除测试用户");
        
        userService.register(testUser);
        User registeredUser = userService.getByUsername("deleteuser");
        assertNotNull(registeredUser);
        
        // 测试删除
        boolean result = userService.delete(registeredUser.getId());
        assertTrue(result); // 删除成功
        
        // 验证删除成功
        User deletedUser = userService.getById(registeredUser.getId());
        assertNull(deletedUser);
    }

    @Test
    public void testExistsByUsername() {
        // 测试用户名是否存在
        boolean exists = userService.existsByUsername("user");
        assertTrue(exists);
        
        boolean notExists = userService.existsByUsername("nonexistent");
        assertFalse(notExists);
    }

    @Test
    public void testExistsByPhone() {
        // 测试手机号是否存在
        boolean exists = userService.existsByPhone("13800138001"); // 从database_init.sql获取
        assertTrue(exists);
        
        boolean notExists = userService.existsByPhone("13800138999");
        assertFalse(notExists);
    }
}