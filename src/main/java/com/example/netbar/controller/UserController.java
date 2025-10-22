package com.example.netbar.controller;

import com.example.netbar.common.BusinessException;
import com.example.netbar.common.Result;
import com.example.netbar.entity.User;
import com.example.netbar.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/current")
    public ResponseEntity<?> getCurrentUser(@RequestParam Long userId) {
        User user = userService.getUserById(userId);
        if (user != null) {
            // 隐藏敏感信息
            user.setPassword(null);
            return ResponseEntity.ok(Result.success(user));
        }
        return ResponseEntity.badRequest().body(Result.error("用户不存在"));
    }
    
    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestBody User user) {
        try {
            boolean result = userService.updateUser(user);
            if (result) {
                return ResponseEntity.ok(Result.success("更新成功"));
            }
            return ResponseEntity.badRequest().body(Result.error("更新失败"));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest().body(Result.error(e.getCode(), e.getMessage()));
        }
    }
    
    @PutMapping("/password")
    public ResponseEntity<?> changePassword(@RequestBody Map<String, Object> passwordData) {
        try {
            Long userId = Long.valueOf(passwordData.get("userId").toString());
            String oldPassword = passwordData.get("oldPassword").toString();
            String newPassword = passwordData.get("newPassword").toString();
            
            boolean result = userService.changePassword(userId, oldPassword, newPassword);
            if (result) {
                return ResponseEntity.ok(Result.success("密码修改成功"));
            }
            return ResponseEntity.badRequest().body(Result.error("原密码错误"));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest().body(Result.error(e.getCode(), e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Result.error("参数格式错误"));
        }
    }
}