package com.example.netbar.controller;

import com.example.netbar.common.BusinessException;
import com.example.netbar.common.Result;
import com.example.netbar.entity.Reservation;
import com.example.netbar.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ReservationController {
    
    @Autowired
    private ReservationService reservationService;
    
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
    @GetMapping("/reservations")
    public ResponseEntity<?> getUserReservations(@RequestParam Long userId) {
        List<Reservation> reservations = reservationService.getUserReservations(userId);
        return ResponseEntity.ok(Result.success(reservations));
    }
    
    @PostMapping("/reservations")
    public ResponseEntity<?> createReservation(@RequestBody Map<String, Object> reservationData) {
        try {
            Reservation reservation = new Reservation();
            reservation.setUserId(Long.valueOf(reservationData.get("userId").toString()));
            reservation.setComputerId(Long.valueOf(reservationData.get("computerId").toString()));
            reservation.setStartTime(dateFormat.parse(reservationData.get("startTime").toString()));
            reservation.setEndTime(dateFormat.parse(reservationData.get("endTime").toString()));
            
            boolean result = reservationService.createReservation(reservation);
            if (result) {
                return ResponseEntity.ok(Result.success("预订成功"));
            }
            
            return ResponseEntity.badRequest().body(Result.error("预订失败，该电脑在指定时间已被预订"));
        } catch (ParseException e) {
            return ResponseEntity.badRequest().body(Result.error("时间格式错误"));
        }
    }
    
    @PutMapping("/reservations/{id}/cancel")
    public ResponseEntity<?> cancelReservation(@PathVariable Long id) {
        boolean result = reservationService.cancelReservation(id);
        if (result) {
            return ResponseEntity.ok(Result.success("预订已取消"));
        }
        
        return ResponseEntity.badRequest().body(Result.error("取消失败，该预订无法取消"));
    }
    
    @DeleteMapping("/admin/reservations/{id}")
    public ResponseEntity<?> deleteReservation(@PathVariable Long id) {
        try {
            boolean result = reservationService.deleteReservation(id);
            if (result) {
                return ResponseEntity.ok(Result.success("删除预订成功"));
            }
            return ResponseEntity.badRequest().body(Result.error("删除预订失败"));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest().body(Result.error(e.getCode(), e.getMessage()));
        }
    }
    
    @GetMapping("/admin/reservations")
    public ResponseEntity<?> getAllReservations() {
        List<Reservation> reservations = reservationService.getAllReservations();
        return ResponseEntity.ok(Result.success(reservations));
    }
    
    @PutMapping("/admin/reservations/{id}/status")
    public ResponseEntity<?> updateReservationStatus(@PathVariable Long id, @RequestBody Map<String, Integer> statusData) {
        Integer status = statusData.get("status");
        boolean result = reservationService.updateReservationStatus(id, status);
        if (result) {
            return ResponseEntity.ok(Result.success("状态更新成功"));
        }
        
        return ResponseEntity.badRequest().body(Result.error("状态更新失败"));
    }
    
    @PostMapping("/reservations/check")
    public ResponseEntity<?> checkComputerAvailability(@RequestBody Map<String, Object> checkData) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("computerId", Long.valueOf(checkData.get("computerId").toString()));
            params.put("startTime", dateFormat.parse(checkData.get("startTime").toString()));
            params.put("endTime", dateFormat.parse(checkData.get("endTime").toString()));
            
            boolean available = reservationService.checkComputerAvailability(params);
            Map<String, Boolean> result = new HashMap<>();
            result.put("available", available);
            return ResponseEntity.ok(Result.success(result));
        } catch (ParseException e) {
            return ResponseEntity.badRequest().body(Result.error("时间格式错误"));
        }
    }
}