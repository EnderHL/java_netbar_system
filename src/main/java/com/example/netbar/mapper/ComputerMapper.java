package com.example.netbar.mapper;

import com.example.netbar.entity.Computer;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface ComputerMapper {
    // 查询所有电脑
    List<Computer> findAll();
    
    // 根据ID查询电脑
    Computer findById(Long id);
    
    // 查询可用电脑
    List<Computer> findAvailable(Map<String, Object> params);
    
    // 根据分区ID查询电脑
    List<Computer> findByZoneId(Long zoneId);
    
    // 根据分区ID统计电脑数量
    int countByZoneId(Long zoneId);
    
    // 插入电脑
    int insert(Computer computer);
    
    // 更新电脑
    int update(Computer computer);
    
    // 更新电脑状态
    int updateStatus(Long id, Integer status);
    
    // 删除电脑
    int delete(Long id);
}