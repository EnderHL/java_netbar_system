package com.example.netbar.test.service;

import com.example.netbar.entity.Reservation;
import com.example.netbar.service.ReservationService;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ReservationService测试类
 */
public class ReservationServiceTest extends BaseTestConfig {

    @Autowired
    private ReservationService reservationService;

    @Test
    public void testGetById() {
        // 测试通过ID获取预订
        Reservation reservation = reservationService.getById(1L);
        assertNotNull(reservation);
        assertTrue(reservation.getId() > 0);
    }

    @Test
    public void testGetUserReservations() {
        // 测试获取用户预订列表
        List<Reservation> reservations = reservationService.getUserReservations(2L); // 2是普通用户ID
        assertNotNull(reservations);
        assertFalse(reservations.isEmpty());
        
        // 验证所有预订都属于指定用户
        for (Reservation reservation : reservations) {
            assertEquals(2L, reservation.getUserId());
        }
    }

    @Test
    public void testGetAllReservations() {
        // 测试获取所有预订
        List<Reservation> reservations = reservationService.getAllReservations();
        assertNotNull(reservations);
        assertFalse(reservations.isEmpty());
        // 从database_init.sql可以看出至少有2条预订记录
        assertTrue(reservations.size() >= 2);
    }

    @Test
    public void testGetReservationsByStatus() {
        // 测试按状态获取预订
        List<Reservation> activeReservations = reservationService.getReservationsByStatus(1); // 1表示预订中
        assertNotNull(activeReservations);
        assertFalse(activeReservations.isEmpty());
        
        // 验证所有预订都是指定状态
        for (Reservation reservation : activeReservations) {
            assertEquals(1, reservation.getStatus());
        }
    }

    @Test
    public void testCreateReservation() {
        // 测试创建预订
        Reservation newReservation = new Reservation();
        newReservation.setUserId(2L); // 普通用户ID
        newReservation.setComputerId(1L); // 电脑ID
        
        Date startTime = new Date(System.currentTimeMillis() + 7200000); // 2小时后
        Date endTime = new Date(startTime.getTime() + 3600000); // 再往后1小时
        
        newReservation.setStartTime(startTime);
        newReservation.setEndTime(endTime);
        newReservation.setStatus(1); // 预订中
        newReservation.setTotalAmount(10.0);
        
        boolean result = reservationService.createReservation(newReservation);
        assertTrue(result); // 创建成功
        
        // 验证创建成功
        Reservation createdReservation = reservationService.getById(newReservation.getId());
        assertNotNull(createdReservation);
        assertEquals(2L, createdReservation.getUserId());
        assertEquals(1L, createdReservation.getComputerId());
        assertEquals(1, createdReservation.getStatus());
    }

    @Test
    public void testCreateReservationConflict() {
        // 测试创建冲突的预订
        Reservation conflictingReservation = new Reservation();
        conflictingReservation.setUserId(2L);
        conflictingReservation.setComputerId(3L); // 从database_init.sql可以看出这台电脑有预订
        
        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + 3600000); // 1小时后
        
        conflictingReservation.setStartTime(startTime);
        conflictingReservation.setEndTime(endTime);
        conflictingReservation.setStatus(1);
        conflictingReservation.setTotalAmount(10.0);
        
        boolean result = reservationService.createReservation(conflictingReservation);
        assertFalse(result); // 应该创建失败
    }

    @Test
    public void testUpdateReservation() {
        // 测试更新预订
        Reservation reservation = reservationService.getById(1L);
        assertNotNull(reservation);
        
        int newStatus = 2; // 2表示已完成
        reservation.setStatus(newStatus);
        
        boolean result = reservationService.updateReservation(reservation);
        assertTrue(result); // 更新成功
        
        // 验证更新成功
        Reservation updatedReservation = reservationService.getById(1L);
        assertEquals(newStatus, updatedReservation.getStatus());
    }

    @Test
    public void testCancelReservation() {
        // 测试取消预订
        boolean result = reservationService.cancelReservation(1L);
        assertTrue(result); // 取消成功
        
        // 验证取消成功
        Reservation canceledReservation = reservationService.getById(1L);
        assertEquals(0, canceledReservation.getStatus()); // 0表示已取消
        
        // 恢复状态，避免影响其他测试
        canceledReservation.setStatus(1);
        reservationService.updateReservation(canceledReservation);
    }

    @Test
    public void testCompleteReservation() {
        // 测试完成预订
        boolean result = reservationService.completeReservation(1L);
        assertTrue(result); // 完成成功
        
        // 验证完成成功
        Reservation completedReservation = reservationService.getById(1L);
        assertEquals(2, completedReservation.getStatus()); // 2表示已完成
        
        // 恢复状态，避免影响其他测试
        completedReservation.setStatus(1);
        reservationService.updateReservation(completedReservation);
    }

    @Test
    public void testCheckComputerAvailability() {
        // 测试检查电脑可用性
        Date startTime = new Date(System.currentTimeMillis() + 7200000); // 2小时后
        Date endTime = new Date(startTime.getTime() + 3600000); // 再往后1小时
        
        boolean available = reservationService.checkComputerAvailability(1L, startTime, endTime);
        assertTrue(available); // 应该可用
        
        // 测试电脑是否不可用（使用已有的预订时间）
        available = reservationService.checkComputerAvailability(3L, new Date(), new Date(System.currentTimeMillis() + 3600000));
        assertFalse(available); // 从database_init.sql可以看出这台电脑有预订
    }

    @Test
    public void testGetReservationStatistics() {
        // 测试获取预订统计信息
        List<Object[]> statistics = reservationService.getReservationStatistics();
        assertNotNull(statistics);
        assertFalse(statistics.isEmpty());
        
        // 验证返回数据格式
        for (Object[] result : statistics) {
            assertNotNull(result[0]); // 日期
            assertNotNull(result[1]); // 预订数量
            assertNotNull(result[2]); // 总金额
        }
    }

    @Test
    public void testCountTodayReservations() {
        // 测试统计今日预订数量
        int count = reservationService.countTodayReservations();
        assertTrue(count >= 0);
    }

    @Test
    public void testCalculateTotalAmount() {
        // 测试计算预订总金额
        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + 3600000); // 1小时后
        
        double amount = reservationService.calculateTotalAmount(1L, startTime, endTime);
        assertTrue(amount > 0); // 应该大于0
    }
}