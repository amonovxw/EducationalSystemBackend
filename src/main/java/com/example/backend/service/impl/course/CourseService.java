package com.example.backend.service.impl.course;

import com.example.backend.dto.CourseDto;
import com.example.backend.entity.Course;

import java.util.List;
import java.util.UUID;

public interface CourseService {
    List<Course> getCourses();

    CourseDto addCourse(CourseDto courseDto);

    void deleteCourse(UUID id);

    CourseDto updateCourse(UUID id, CourseDto courseDto);
}
