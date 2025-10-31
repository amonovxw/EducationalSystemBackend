package com.example.backend.service.impl.enrollment;

import com.example.backend.dto.EnrollmentDto;
import com.example.backend.entity.Enrollment;
import com.example.backend.entity.Group;
import com.example.backend.entity.User;
import com.example.backend.repository.EnrollmentRepo;
import com.example.backend.repository.GroupRepo;
import com.example.backend.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepo enrollmentRepo;
    private final UserRepo userRepo;
    private final GroupRepo groupRepo;

    @Override
    public List<Enrollment> findAllEnrollments() {
        return enrollmentRepo.findAll();
    }

    @Override
    public EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto) {
        User user = userRepo.findById(enrollmentDto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        Group group = groupRepo.findById(enrollmentDto.getGroupId()).orElseThrow(() -> new RuntimeException("Group not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setUserId(user);
        enrollment.setActive(enrollmentDto.isActive());
        enrollment.setGroup(group);
        enrollment.setEnrollmentDate(
                enrollmentDto.getEnrollmentDate() != null ? enrollmentDto.getEnrollmentDate() : new Date()
        );

        if (group.getStudents() != null && group.getStudents().contains(user)) {
            group.getStudents().add(user);
        }

        groupRepo.save(group);
        userRepo.save(user);

        Enrollment savedEnrollment = enrollmentRepo.save(enrollment);

        EnrollmentDto response = new EnrollmentDto();
        response.setId(savedEnrollment.getId());
        response.setEnrollmentDate(savedEnrollment.getEnrollmentDate());
        response.setActive(savedEnrollment.isActive());
        response.setActive(savedEnrollment.isActive());
        response.setUserId(savedEnrollment.getUserId().getId());
        response.setGroupId(savedEnrollment.getGroup().getId());
        return response;
    }

    @Override
    public void deleteEnrollment(UUID enrollmentId) {
        enrollmentRepo.deleteById(enrollmentId);
    }
}
