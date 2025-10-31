package com.example.backend.service.impl.attendance;

import com.example.backend.dto.AttendanceDto;
import com.example.backend.entity.Attendance;
import com.example.backend.repository.AttendanceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepo attendanceRepo;

    @Override
    public List<Attendance> findAllAttendance() {
        return attendanceRepo.findAll();
    }

    @Override
    public AttendanceDto createAttendance(AttendanceDto attendanceDto) {
        Attendance attendance = new Attendance();
        attendance.setEnrollmentDate(
                attendanceDto.getAttendanceDate() != null
                        ? attendanceDto.getAttendanceDate()
                        : LocalDate.now()
        );
        attendance.setActive(attendanceDto.isActive());

        Attendance saved = attendanceRepo.save(attendance);

        AttendanceDto response = new AttendanceDto();
        response.setAttendanceId(saved.getEnrollmentId().getId());
        response.setAttendanceDate(saved.getEnrollmentDate());
        response.setActive(saved.isActive());

        return response;
    }
}
