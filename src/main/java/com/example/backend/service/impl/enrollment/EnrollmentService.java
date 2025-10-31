package com.example.backend.service.impl.enrollment;

import com.example.backend.dto.EnrollmentDto;
import com.example.backend.entity.Enrollment;

import java.util.List;
import java.util.UUID;

public interface EnrollmentService {
    List<Enrollment> findAllEnrollments();

    EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto);

    void deleteEnrollment(UUID enrollmentId);
}
