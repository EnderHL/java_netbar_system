package com.example.netbar.service;

import com.example.netbar.entity.Reservation;
import com.example.netbar.common.BusinessException;
import java.util.List;
import java.util.Map;

public interface ReservationService {
    // 获取用户的预订记录
    List<Reservation> getUserReservations(Long userId);
    
    // 获取所有预订记录
    List<Reservation> getAllReservations();
    
    // 根据ID获取预订
    Reservation getReservationById(Long id);
    
    // 创建预订
    boolean createReservation(Reservation reservation);
    
    // 取消预订
    boolean cancelReservation(Long id);
    
    // 更新预订状态
    boolean updateReservationStatus(Long id, Integer status);
    
    // 删除预订
    boolean deleteReservation(Long id) throws BusinessException;
    
    // 检查电脑是否可预订
    boolean checkComputerAvailability(Map<String, Object> params);
}