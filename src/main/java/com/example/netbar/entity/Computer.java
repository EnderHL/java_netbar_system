package com.example.netbar.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Computer {
    private Long id;
    private String name;
    private Long zoneId;
    private String configuration;
    private Double pricePerHour;
    private Integer status; // 0-禁用, 1-空闲, 2-使用中, 3-已预订
    private Date createTime;
    private Date updateTime;
}