package com.example.netbar.test.entity;

import com.example.netbar.entity.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * User实体类测试
 */
public class UserTest {

    @Test
    public void testUserGetterAndSetter() {
        // 创建User对象
        User user = new User();
        
        // 测试setter方法
        Long userId = 1L;
        String username = "testuser";
        String password = "testpassword";
        String nickname = "测试用户";
        String phone = "13800138000";
        String email = "test@example.com";
        Integer role = 0;
        Integer status = 1;
        
        user.setId(userId);
        user.setUsername(username);
        user.setPassword(password);
        user.setNickname(nickname);
        user.setPhone(phone);
        user.setEmail(email);
        user.setRole(role);
        user.setStatus(status);
        
        // 测试getter方法
        assertEquals(userId, user.getId());
        assertEquals(username, user.getUsername());
        assertEquals(password, user.getPassword());
        assertEquals(nickname, user.getNickname());
        assertEquals(phone, user.getPhone());
        assertEquals(email, user.getEmail());
        assertEquals(role, user.getRole());
        assertEquals(status, user.getStatus());
    }
    
    @Test
    public void testUserEqualsAndHashCode() {
        // 创建两个具有相同ID的User对象
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("testuser");
        
        User user2 = new User();
        user2.setId(1L);
        user2.setUsername("differentuser");
        
        // 测试equals和hashCode方法
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
        
        // 修改其中一个ID后测试
        user2.setId(2L);
        assertNotEquals(user1, user2);
        assertNotEquals(user1.hashCode(), user2.hashCode());
    }
    
    @Test
    public void testUserToString() {
        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        
        // 测试toString方法不为null且包含用户名
        String toStringResult = user.toString();
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("testuser"));
    }
}