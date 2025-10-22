package com.example.netbar.mapper;

import com.example.netbar.entity.Reservation;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface ReservationMapper {
    // 根据用户ID查询预订
    List<Reservation> findByUserId(Long userId);
    
    // 查询所有预订
    List<Reservation> findAll();
    
    // 根据ID查询预订
    Reservation findById(Long id);
    
    // 根据电脑ID查询预订
    List<Reservation> findByComputerId(Long computerId);
    
    // 插入预订
    int insert(Reservation reservation);
    
    // 更新预订
    int update(Reservation reservation);
    
    // 更新预订状态
    int updateStatus(Long id, Integer status);
    
    // 删除预订
    int delete(Long id);
    
    // 检查电脑是否在指定时间被预订
    int checkComputerReservation(Map<String, Object> params);
}