package com.example.netbar.mapper;

import com.example.netbar.entity.Zone;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ZoneMapper {
    // 查询所有分区
    List<Zone> findAll();
    
    // 根据ID查询分区
    Zone findById(Long id);
    
    // 插入分区
    int insert(Zone zone);
    
    // 更新分区
    int update(Zone zone);
    
    // 删除分区
    int delete(Long id);
}