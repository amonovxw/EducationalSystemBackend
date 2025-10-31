package com.example.backend.controller;

import com.example.backend.dto.AttendanceDto;
import com.example.backend.service.impl.attendance.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/get")
    public HttpEntity<?> findAllAttendance() {
        attendanceService.findAllAttendance();
        return new ResponseEntity<>(attendanceService.findAllAttendance(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public HttpEntity<?> addAttendance(@RequestBody AttendanceDto attendanceDto) {
        try {
            AttendanceDto attendance = attendanceService.createAttendance(attendanceDto);
            return new ResponseEntity<>(attendance, HttpStatus.CREATED);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
