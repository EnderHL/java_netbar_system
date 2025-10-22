package com.example.netbar.service;

import com.example.netbar.common.BusinessException;
import com.example.netbar.entity.User;
import java.util.List;

public interface UserService {
    // 用户登录
    User login(String username, String password) throws BusinessException;
    
    // 用户注册
    boolean register(User user) throws BusinessException;
    
    // 根据ID查询用户
    User getUserById(Long id);
    
    // 查询所有用户
    List<User> getAllUsers();
    
    // 更新用户信息
    boolean updateUser(User user) throws BusinessException;
    
    // 修改密码
    boolean changePassword(Long userId, String oldPassword, String newPassword) throws BusinessException;
    
    // 禁用/启用用户
    boolean updateUserStatus(Long userId, Integer status);
}