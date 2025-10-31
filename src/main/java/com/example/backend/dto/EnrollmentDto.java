package com.example.backend.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EnrollmentDto {
    private UUID id;
    private UUID userId;
    private UUID groupId;
    private boolean active;
    private Date enrollmentDate;
}
