package com.example.netbar.controller;

import com.example.netbar.common.BusinessException;
import com.example.netbar.common.Result;
import com.example.netbar.entity.Zone;
import com.example.netbar.service.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ZoneController {
    
    @Autowired
    private ZoneService zoneService;
    
    @GetMapping("/zones")
    public ResponseEntity<?> getAllZones() {
        List<Zone> zones = zoneService.getAllZones();
        return ResponseEntity.ok(Result.success(zones));
    }
    
    @GetMapping("/zones/{id}")
    public ResponseEntity<?> getZoneById(@PathVariable Long id) {
        Zone zone = zoneService.getZoneById(id);
        if (zone != null) {
            return ResponseEntity.ok(Result.success(zone));
        }
        return ResponseEntity.badRequest().body(Result.error("分区不存在"));
    }
    
    @PostMapping("/admin/zones")
    public ResponseEntity<?> addZone(@RequestBody Zone zone) {
        boolean result = zoneService.addZone(zone);
        if (result) {
            return ResponseEntity.ok(Result.success("分区添加成功"));
        }
        return ResponseEntity.badRequest().body(Result.error("分区添加失败"));
    }
    
    @PutMapping("/admin/zones/{id}")
    public ResponseEntity<?> updateZone(@PathVariable Long id, @RequestBody Zone zone) {
        zone.setId(id);
        boolean result = zoneService.updateZone(zone);
        if (result) {
            return ResponseEntity.ok(Result.success("分区更新成功"));
        }
        return ResponseEntity.badRequest().body(Result.error("分区更新失败"));
    }
    
    @DeleteMapping("/admin/zones/{id}")
    public ResponseEntity<?> deleteZone(@PathVariable Long id) {
        try {
            boolean result = zoneService.deleteZone(id);
            if (result) {
                return ResponseEntity.ok(Result.success("分区删除成功"));
            }
            return ResponseEntity.badRequest().body(Result.error("分区不存在"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Result.error("分区删除失败：该分区下还有电脑存在"));
        }
    }
}