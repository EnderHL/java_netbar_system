package com.example.netbar.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Zone {
    private Long id;
    private String name;
    private String description;
    private Integer status; // 0-禁用, 1-启用
    private Date createTime;
    private Date updateTime;
}