package com.example.netbar.service;

import com.example.netbar.entity.Computer;
import com.example.netbar.common.BusinessException;
import java.util.List;
import java.util.Map;

public interface ComputerService {
    // 获取所有电脑
    List<Computer> getAllComputers();
    
    // 根据ID获取电脑
    Computer getComputerById(Long id);
    
    // 获取可用电脑
    List<Computer> getAvailableComputers(Map<String, Object> params);
    
    // 根据分区ID获取电脑
    List<Computer> getComputersByZoneId(Long zoneId);
    
    // 添加电脑
    boolean addComputer(Computer computer);
    
    // 更新电脑
    boolean updateComputer(Computer computer);
    
    // 更新电脑状态
    boolean updateComputerStatus(Long id, Integer status);
    
    // 删除电脑
    boolean deleteComputer(Long id) throws BusinessException;
}