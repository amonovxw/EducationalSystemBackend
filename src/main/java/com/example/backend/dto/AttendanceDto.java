package com.example.backend.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AttendanceDto {
    private UUID attendanceId;
    private LocalDate attendanceDate;
    private boolean active;
}
