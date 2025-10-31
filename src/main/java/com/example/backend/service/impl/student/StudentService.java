package com.example.backend.service.impl.student;

import com.example.backend.entity.User;

import java.util.List;
import java.util.UUID;

public interface StudentService {
    List<User> getAllStudents();

    void deleteStudent(UUID id);
}
