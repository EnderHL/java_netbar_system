package com.example.netbar.service.impl;

import com.example.netbar.entity.Computer;
import com.example.netbar.entity.Reservation;
import com.example.netbar.mapper.ComputerMapper;
import com.example.netbar.mapper.ReservationMapper;
import com.example.netbar.service.ReservationService;
import com.example.netbar.common.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class ReservationServiceImpl implements ReservationService {
    
    @Autowired
    private ReservationMapper reservationMapper;
    
    @Autowired
    private ComputerMapper computerMapper;
    
    @Override
    public List<Reservation> getUserReservations(Long userId) {
        return reservationMapper.findByUserId(userId);
    }
    
    @Override
    public List<Reservation> getAllReservations() {
        return reservationMapper.findAll();
    }
    
    @Override
    public Reservation getReservationById(Long id) {
        return reservationMapper.findById(id);
    }
    
    @Override
    @Transactional
    public boolean createReservation(Reservation reservation) {
        // 检查电脑是否可用
        Map<String, Object> params = Map.of(
            "computerId", reservation.getComputerId(),
            "startTime", reservation.getStartTime(),
            "endTime", reservation.getEndTime()
        );
        
        if (reservationMapper.checkComputerReservation(params) > 0) {
            return false;
        }
        
        // 计算总金额
        Computer computer = computerMapper.findById(reservation.getComputerId());
        if (computer == null || computer.getStatus() != 1) {
            return false;
        }
        
        long hours = (reservation.getEndTime().getTime() - reservation.getStartTime().getTime()) / (1000 * 60 * 60);
        if (hours <= 0) hours = 1;
        reservation.setTotalAmount(hours * computer.getPricePerHour());
        reservation.setStatus(1); // 预订中
        
        // 创建预订并更新电脑状态
        boolean result = reservationMapper.insert(reservation) > 0;
        if (result) {
            computerMapper.updateStatus(reservation.getComputerId(), 3); // 已预订
        }
        
        return result;
    }
    
    @Override
    @Transactional
    public boolean cancelReservation(Long id) {
        Reservation reservation = reservationMapper.findById(id);
        if (reservation != null && reservation.getStatus() == 1) {
            boolean result = reservationMapper.updateStatus(id, 0) > 0;
            if (result) {
                computerMapper.updateStatus(reservation.getComputerId(), 1); // 恢复为空闲
            }
            return result;
        }
        return false;
    }
    
    @Override
    public boolean updateReservationStatus(Long id, Integer status) {
        return reservationMapper.updateStatus(id, status) > 0;
    }
    
    @Override
    @Transactional
    public boolean deleteReservation(Long id) throws BusinessException {
        // 检查预订是否存在
        Reservation reservation = reservationMapper.findById(id);
        if (reservation == null) {
            throw new BusinessException("预订不存在");
        }
        
        // 如果预订状态为"预订中"，则需要先取消预订以释放电脑
        if (reservation.getStatus() == 1) {
            boolean canceled = cancelReservation(id);
            if (!canceled) {
                throw new BusinessException("取消预订失败，无法删除");
            }
        }
        
        // 执行删除操作
        return reservationMapper.delete(id) > 0;
    }
    
    @Override
    public boolean checkComputerAvailability(Map<String, Object> params) {
        return reservationMapper.checkComputerReservation(params) == 0;
    }
}