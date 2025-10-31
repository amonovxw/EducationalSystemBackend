package com.example.backend.service.impl.attendance;

import com.example.backend.dto.AttendanceDto;
import com.example.backend.entity.Attendance;

import java.util.List;

public interface AttendanceService {
    List<Attendance> findAllAttendance();

    AttendanceDto createAttendance(AttendanceDto attendanceDto);
}
