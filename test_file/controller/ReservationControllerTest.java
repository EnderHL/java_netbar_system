package com.example.netbar.test.controller;

import com.example.netbar.entity.Reservation;
import com.example.netbar.test.BaseTestConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import java.util.Date;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * ReservationController测试类
 */
public class ReservationControllerTest extends BaseTestConfig {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetUserReservations() throws Exception {
        // 测试获取用户预订列表
        mockMvc.perform(MockMvcRequestBuilders.get("/api/reservations/user/{userId}", 2L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].userId").value(2));
    }

    @Test
    public void testGetUserReservationsWithInvalidId() throws Exception {
        // 测试无效的用户ID
        mockMvc.perform(MockMvcRequestBuilders.get("/api/reservations/user/{userId}", 999L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data").isEmpty());
    }

    @Test
    public void testCreateReservationSuccess() throws Exception {
        // 测试创建预订成功场景
        Reservation newReservation = new Reservation();
        newReservation.setUserId(2L); // 普通用户ID
        newReservation.setComputerId(1L); // 电脑ID
        
        Date startTime = new Date(System.currentTimeMillis() + 7200000); // 2小时后
        Date endTime = new Date(startTime.getTime() + 3600000); // 再往后1小时
        
        newReservation.setStartTime(startTime);
        newReservation.setEndTime(endTime);
        newReservation.setTotalAmount(10.0);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newReservation)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("预订成功"))
                .andExpect(jsonPath("$.data").exists());
    }

    @Test
    public void testCreateReservationConflict() throws Exception {
        // 测试创建冲突的预订
        Reservation conflictingReservation = new Reservation();
        conflictingReservation.setUserId(2L);
        conflictingReservation.setComputerId(3L); // 从database_init.sql可以看出这台电脑有预订
        
        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + 3600000); // 1小时后
        
        conflictingReservation.setStartTime(startTime);
        conflictingReservation.setEndTime(endTime);
        conflictingReservation.setTotalAmount(10.0);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(conflictingReservation)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value(409))
                .andExpect(jsonPath("$.message").value("该电脑在指定时间已被预订"));
    }

    @Test
    public void testCreateReservationInvalidData() throws Exception {
        // 测试无效的预订数据 - 缺少必要字段
        Reservation invalidReservation = new Reservation();
        // 缺少userId和computerId
        invalidReservation.setStartTime(new Date());
        invalidReservation.setEndTime(new Date(System.currentTimeMillis() + 3600000));
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidReservation)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("用户ID和电脑ID不能为空"));
    }

    @Test
    public void testCreateReservationInvalidTimeRange() throws Exception {
        // 测试无效的时间范围 - 结束时间早于开始时间
        Reservation invalidTimeReservation = new Reservation();
        invalidTimeReservation.setUserId(2L);
        invalidTimeReservation.setComputerId(1L);
        
        Date startTime = new Date(System.currentTimeMillis() + 3600000); // 1小时后
        Date endTime = new Date(); // 当前时间
        
        invalidTimeReservation.setStartTime(startTime);
        invalidTimeReservation.setEndTime(endTime);
        invalidTimeReservation.setTotalAmount(10.0);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidTimeReservation)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("结束时间必须晚于开始时间"));
    }

    @Test
    public void testCreateReservationPastTime() throws Exception {
        // 测试预订过去的时间
        Reservation pastTimeReservation = new Reservation();
        pastTimeReservation.setUserId(2L);
        pastTimeReservation.setComputerId(1L);
        
        Date startTime = new Date(System.currentTimeMillis() - 7200000); // 2小时前
        Date endTime = new Date(System.currentTimeMillis() - 3600000); // 1小时前
        
        pastTimeReservation.setStartTime(startTime);
        pastTimeReservation.setEndTime(endTime);
        pastTimeReservation.setTotalAmount(10.0);
        
        mockMvc.perform(MockMvcRequestBuilders.post("/api/reservations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pastTimeReservation)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("开始时间不能小于当前时间"));
    }

    @Test
    public void testGetReservationById() throws Exception {
        // 测试通过ID获取预订
        mockMvc.perform(MockMvcRequestBuilders.get("/api/reservations/{id}", 1L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("查询成功"))
                .andExpect(jsonPath("$.data").exists())
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    public void testGetReservationByIdNotFound() throws Exception {
        // 测试获取不存在的预订
        mockMvc.perform(MockMvcRequestBuilders.get("/api/reservations/{id}", 999L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("预订不存在"));
    }

    @Test
    public void testCancelReservation() throws Exception {
        // 测试取消预订
        mockMvc.perform(MockMvcRequestBuilders.put("/api/reservations/{id}/cancel", 2L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("取消成功"));
    }

    @Test
    public void testCompleteReservation() throws Exception {
        // 测试完成预订
        mockMvc.perform(MockMvcRequestBuilders.put("/api/reservations/{id}/complete", 2L)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("完成成功"));
    }
}