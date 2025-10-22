package com.example.netbar.mapper;

import com.example.netbar.entity.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserMapper {
    // 根据用户名查询用户
    User findByUsername(String username);
    
    // 根据ID查询用户
    User findById(Long id);
    
    // 查询所有用户
    List<User> findAll();
    
    // 插入用户
    int insert(User user);
    
    // 更新用户
    int update(User user);
    
    // 删除用户
    int delete(Long id);
}