package com.example.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class GroupDto {
    private String name;
    private String startDate;
    private String endDate;
    private UUID courseId;
    private UUID teacherId;
}
