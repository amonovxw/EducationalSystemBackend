package com.example.backend.service.impl.student;

import com.example.backend.entity.User;
import com.example.backend.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final UserRepo userRepo;

    @Override
    public List<User> getAllStudents() {
        return userRepo.findAll();
    }

    @Override
    public void deleteStudent(UUID id) {
        userRepo.deleteById(id);
    }
}
