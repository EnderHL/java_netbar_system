package com.example.netbar.service.impl;

import com.example.netbar.entity.Zone;
import com.example.netbar.mapper.ComputerMapper;
import com.example.netbar.mapper.ZoneMapper;
import com.example.netbar.service.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ZoneServiceImpl implements ZoneService {
    
    @Autowired
    private ZoneMapper zoneMapper;
    
    @Autowired
    private ComputerMapper computerMapper;
    
    @Override
    public List<Zone> getAllZones() {
        return zoneMapper.findAll();
    }
    
    @Override
    public Zone getZoneById(Long id) {
        return zoneMapper.findById(id);
    }
    
    @Override
    public boolean addZone(Zone zone) {
        zone.setStatus(1); // 默认启用
        return zoneMapper.insert(zone) > 0;
    }
    
    @Override
    public boolean updateZone(Zone zone) {
        return zoneMapper.update(zone) > 0;
    }
    
    @Override
    @Transactional
    public boolean deleteZone(Long id) {
        // 检查分区是否存在
        Zone zone = zoneMapper.findById(id);
        if (zone == null) {
            return false;
        }
        
        // 检查分区下是否有电脑
        int computerCount = computerMapper.countByZoneId(id);
        if (computerCount > 0) {
            return false;
        }
        
        // 执行删除操作
        return zoneMapper.delete(id) > 0;
    }
}