package com.example.backend.controller;

import com.example.backend.dto.EnrollmentDto;
import com.example.backend.entity.Enrollment;
import com.example.backend.service.impl.enrollment.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/enrollment")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @GetMapping("/get")
    public HttpEntity<?> findAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.findAllEnrollments();
        return new ResponseEntity<>(enrollments, HttpStatus.OK);
    }

    @PostMapping("/add")
    public HttpEntity<?> addEnrollment(@RequestBody EnrollmentDto enrollmentDto) {
        try {
            EnrollmentDto enrollment = enrollmentService.createEnrollment(enrollmentDto);
            return new ResponseEntity<>(enrollment, HttpStatus.CREATED);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteEnrollment(@PathVariable UUID id) {
        try {
            enrollmentService.deleteEnrollment(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
