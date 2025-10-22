package com.example.netbar.controller;

import com.example.netbar.common.BusinessException;
import com.example.netbar.common.Result;
import com.example.netbar.entity.Computer;
import com.example.netbar.service.ComputerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ComputerController {
    
    @Autowired
    private ComputerService computerService;
    
    @GetMapping("/computers")
    public ResponseEntity<?> getAllComputers() {
        List<Computer> computers = computerService.getAllComputers();
        return ResponseEntity.ok(Result.success(computers));
    }
    
    @GetMapping("/computers/available")
    public ResponseEntity<?> getAvailableComputers(
            @RequestParam(required = false) Long zoneId,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime) {
        
        Map<String, Object> params = new HashMap<>();
        if (zoneId != null) params.put("zoneId", zoneId);
        if (startTime != null) params.put("startTime", startTime);
        if (endTime != null) params.put("endTime", endTime);
        
        List<Computer> computers = computerService.getAvailableComputers(params);
        return ResponseEntity.ok(Result.success(computers));
    }
    
    @GetMapping("/computers/zone/{zoneId}")
    public ResponseEntity<?> getComputersByZoneId(@PathVariable Long zoneId) {
        List<Computer> computers = computerService.getComputersByZoneId(zoneId);
        return ResponseEntity.ok(Result.success(computers));
    }
    
    @PostMapping("/admin/computers")
    public ResponseEntity<?> addComputer(@RequestBody Computer computer) {
        boolean result = computerService.addComputer(computer);
        if (result) {
            return ResponseEntity.ok(Result.success("电脑添加成功"));
        }
        return ResponseEntity.badRequest().body(Result.error("电脑添加失败"));
    }
    
    @PutMapping("/admin/computers/{id}")
    public ResponseEntity<?> updateComputer(@PathVariable Long id, @RequestBody Computer computer) {
        computer.setId(id);
        boolean result = computerService.updateComputer(computer);
        if (result) {
            return ResponseEntity.ok(Result.success("电脑更新成功"));
        }
        return ResponseEntity.badRequest().body(Result.error("电脑更新失败"));
    }
    
    @DeleteMapping("/admin/computers/{id}")
    public ResponseEntity<?> deleteComputer(@PathVariable Long id) {
        try {
            boolean result = computerService.deleteComputer(id);
            if (result) {
                return ResponseEntity.ok(Result.success("电脑删除成功"));
            }
            return ResponseEntity.badRequest().body(Result.error("电脑删除失败"));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest().body(Result.error(e.getCode(), e.getMessage()));
        }
    }
}