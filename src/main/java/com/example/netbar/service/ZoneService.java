package com.example.netbar.service;

import com.example.netbar.entity.Zone;
import java.util.List;

public interface ZoneService {
    // 获取所有分区
    List<Zone> getAllZones();
    
    // 根据ID获取分区
    Zone getZoneById(Long id);
    
    // 添加分区
    boolean addZone(Zone zone);
    
    // 更新分区
    boolean updateZone(Zone zone);
    
    // 删除分区
    boolean deleteZone(Long id);
}