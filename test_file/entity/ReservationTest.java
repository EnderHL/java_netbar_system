package com.example.netbar.test.entity;

import com.example.netbar.entity.Reservation;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Reservation实体类测试
 */
public class ReservationTest {

    @Test
    public void testReservationGetterAndSetter() {
        // 创建Reservation对象
        Reservation reservation = new Reservation();
        
        // 测试setter方法
        Long reservationId = 1L;
        Long userId = 1L;
        Long computerId = 1L;
        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + 3600000); // 1小时后
        Integer status = 1;
        Double totalAmount = 10.0;
        
        reservation.setId(reservationId);
        reservation.setUserId(userId);
        reservation.setComputerId(computerId);
        reservation.setStartTime(startTime);
        reservation.setEndTime(endTime);
        reservation.setStatus(status);
        reservation.setTotalAmount(totalAmount);
        
        // 测试getter方法
        assertEquals(reservationId, reservation.getId());
        assertEquals(userId, reservation.getUserId());
        assertEquals(computerId, reservation.getComputerId());
        assertEquals(startTime, reservation.getStartTime());
        assertEquals(endTime, reservation.getEndTime());
        assertEquals(status, reservation.getStatus());
        assertEquals(totalAmount, reservation.getTotalAmount());
    }
    
    @Test
    public void testReservationEqualsAndHashCode() {
        // 创建两个具有相同ID的Reservation对象
        Reservation reservation1 = new Reservation();
        reservation1.setId(1L);
        reservation1.setUserId(1L);
        
        Reservation reservation2 = new Reservation();
        reservation2.setId(1L);
        reservation2.setUserId(2L);
        
        // 测试equals和hashCode方法
        assertEquals(reservation1, reservation2);
        assertEquals(reservation1.hashCode(), reservation2.hashCode());
        
        // 修改其中一个ID后测试
        reservation2.setId(2L);
        assertNotEquals(reservation1, reservation2);
        assertNotEquals(reservation1.hashCode(), reservation2.hashCode());
    }
    
    @Test
    public void testReservationStatusValues() {
        // 测试预订状态值的正确性
        Reservation reservation = new Reservation();
        
        // 测试各种状态值
        reservation.setStatus(0); // 已取消
        assertEquals(0, reservation.getStatus());
        
        reservation.setStatus(1); // 预订中
        assertEquals(1, reservation.getStatus());
        
        reservation.setStatus(2); // 已完成
        assertEquals(2, reservation.getStatus());
        
        reservation.setStatus(3); // 已超时
        assertEquals(3, reservation.getStatus());
    }
    
    @Test
    public void testReservationToString() {
        Reservation reservation = new Reservation();
        reservation.setId(1L);
        reservation.setUserId(1L);
        reservation.setComputerId(1L);
        
        // 测试toString方法不为null且包含重要信息
        String toStringResult = reservation.toString();
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("id=1"));
    }
}