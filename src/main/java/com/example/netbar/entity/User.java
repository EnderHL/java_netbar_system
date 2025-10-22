package com.example.netbar.entity;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String phone;
    private String email;
    private Integer role; // 0-普通用户, 1-管理员
    private Integer status; // 0-禁用, 1-启用
    private Date createTime;
    private Date updateTime;
}