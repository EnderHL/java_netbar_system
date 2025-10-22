package com.example.netbar.test.mapper;

import com.example.netbar.entity.Reservation;
import com.example.netbar.mapper.ReservationMapper;
import com.example.netbar.test.BaseTestConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Date;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ReservationMapper测试类
 */
public class ReservationMapperTest extends BaseTestConfig {

    @Autowired
    private ReservationMapper reservationMapper;

    @Test
    public void testFindById() {
        // 测试通过ID查找预订
        Reservation reservation = reservationMapper.findById(1L);
        assertNotNull(reservation);
        assertTrue(reservation.getId() > 0);
    }

    @Test
    public void testFindByUserId() {
        // 测试按用户ID查找预订
        List<Reservation> reservations = reservationMapper.findByUserId(2L); // 2是测试用户ID
        assertNotNull(reservations);
        assertFalse(reservations.isEmpty());
        
        // 验证所有预订都属于指定用户
        for (Reservation reservation : reservations) {
            assertEquals(2L, reservation.getUserId());
        }
    }

    @Test
    public void testFindByComputerId() {
        // 测试按电脑ID查找预订
        List<Reservation> reservations = reservationMapper.findByComputerId(3L); // 3是测试电脑ID
        assertNotNull(reservations);
        assertFalse(reservations.isEmpty());
        
        // 验证所有预订都属于指定电脑
        for (Reservation reservation : reservations) {
            assertEquals(3L, reservation.getComputerId());
        }
    }

    @Test
    public void testFindAll() {
        // 测试查找所有预订
        List<Reservation> reservations = reservationMapper.findAll();
        assertNotNull(reservations);
        assertFalse(reservations.isEmpty());
        // 从database_init.sql可以看出至少有2条预订记录
        assertTrue(reservations.size() >= 2);
    }

    @Test
    public void testInsert() {
        // 测试插入预订
        Reservation newReservation = new Reservation();
        newReservation.setUserId(2L); // 测试用户ID
        newReservation.setComputerId(1L); // 测试电脑ID
        
        Date startTime = new Date();
        Date endTime = new Date(startTime.getTime() + 3600000); // 1小时后
        
        newReservation.setStartTime(startTime);
        newReservation.setEndTime(endTime);
        newReservation.setStatus(1); // 预订中
        newReservation.setTotalAmount(10.0);

        int result = reservationMapper.insert(newReservation);
        assertEquals(1, result); // 插入成功返回1
        
        // 验证插入成功
        Reservation insertedReservation = reservationMapper.findById(newReservation.getId());
        assertNotNull(insertedReservation);
        assertEquals(2L, insertedReservation.getUserId());
        assertEquals(1L, insertedReservation.getComputerId());
    }

    @Test
    public void testUpdate() {
        // 测试更新预订
        Reservation reservation = reservationMapper.findById(1L);
        assertNotNull(reservation);
        
        int newStatus = 2; // 2表示已完成
        reservation.setStatus(newStatus);
        
        int result = reservationMapper.update(reservation);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        Reservation updatedReservation = reservationMapper.findById(1L);
        assertEquals(newStatus, updatedReservation.getStatus());
    }

    @Test
    public void testUpdateStatus() {
        // 测试更新预订状态
        long reservationId = 1L;
        int newStatus = 3; // 3表示已超时
        
        int result = reservationMapper.updateStatus(reservationId, newStatus);
        assertEquals(1, result); // 更新成功返回1
        
        // 验证更新成功
        Reservation updatedReservation = reservationMapper.findById(reservationId);
        assertEquals(newStatus, updatedReservation.getStatus());
        
        // 恢复状态，避免影响其他测试
        reservationMapper.updateStatus(reservationId, 1);
    }

    @Test
    public void testDelete() {
        // 先插入一个预订用于测试删除
        Reservation testReservation = new Reservation();
        testReservation.setUserId(2L);
        testReservation.setComputerId(1L);
        testReservation.setStartTime(new Date());
        testReservation.setEndTime(new Date(System.currentTimeMillis() + 3600000));
        testReservation.setStatus(1);
        testReservation.setTotalAmount(10.0);
        
        reservationMapper.insert(testReservation);
        Reservation insertedReservation = reservationMapper.findById(testReservation.getId());
        assertNotNull(insertedReservation);
        
        // 测试删除
        int result = reservationMapper.delete(insertedReservation.getId());
        assertEquals(1, result); // 删除成功返回1
        
        // 验证删除成功
        Reservation deletedReservation = reservationMapper.findById(insertedReservation.getId());
        assertNull(deletedReservation);
    }
    
    @Test
    public void testCheckComputerReservation() {
        // 测试检查电脑预订冲突
        Map<String, Object> params = Map.of(
            "computerId", 3L, // 从database_init.sql可以看出这台电脑有预订
            "startTime", new Date(),
            "endTime", new Date(System.currentTimeMillis() + 3600000)
        );
        
        int count = reservationMapper.checkComputerReservation(params);
        assertTrue(count >= 1); // 应该至少有一个冲突的预订
    }
}