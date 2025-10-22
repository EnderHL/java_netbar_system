package com.example.netbar.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Reservation {
    private Long id;
    private Long userId;
    private Long computerId;
    private Date startTime;
    private Date endTime;
    private Integer status; // 0-已取消, 1-预订中, 2-已完成, 3-已超时
    private Double totalAmount;
    private Date createTime;
    private Date updateTime;
}