package com.example.netbar.service.impl;

import com.example.netbar.entity.Computer;
import com.example.netbar.entity.Reservation;
import com.example.netbar.mapper.ComputerMapper;
import com.example.netbar.mapper.ReservationMapper;
import com.example.netbar.service.ComputerService;
import com.example.netbar.common.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class ComputerServiceImpl implements ComputerService {
    
    @Autowired
    private ComputerMapper computerMapper;
    
    @Autowired
    private ReservationMapper reservationMapper;
    
    @Override
    public List<Computer> getAllComputers() {
        return computerMapper.findAll();
    }
    
    @Override
    public Computer getComputerById(Long id) {
        return computerMapper.findById(id);
    }
    
    @Override
    public List<Computer> getAvailableComputers(Map<String, Object> params) {
        return computerMapper.findAvailable(params);
    }
    
    @Override
    public List<Computer> getComputersByZoneId(Long zoneId) {
        return computerMapper.findByZoneId(zoneId);
    }
    
    @Override
    public boolean addComputer(Computer computer) {
        computer.setStatus(1); // 默认空闲
        return computerMapper.insert(computer) > 0;
    }
    
    @Override
    public boolean updateComputer(Computer computer) {
        return computerMapper.update(computer) > 0;
    }
    
    @Override
    public boolean updateComputerStatus(Long id, Integer status) {
        return computerMapper.updateStatus(id, status) > 0;
    }
    
    @Override
    @Transactional
    public boolean deleteComputer(Long id) throws BusinessException {
        // 检查电脑是否存在
        Computer computer = computerMapper.findById(id);
        if (computer == null) {
            throw new BusinessException("电脑不存在");
        }
        
        // 检查电脑是否有未完成的预订（状态为1-预订中）
        List<Reservation> reservations = reservationMapper.findByComputerId(id);
        for (Reservation reservation : reservations) {
            if (reservation != null && reservation.getStatus() == 1) { // 1-预订中
                throw new BusinessException("该电脑存在未完成的预订，无法删除");
            }
        }
        
        // 执行删除操作
        return computerMapper.delete(id) > 0;
    }
}