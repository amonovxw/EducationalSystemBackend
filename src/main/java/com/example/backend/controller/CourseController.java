package com.example.backend.controller;

import com.example.backend.dto.CourseDto;
import com.example.backend.service.impl.course.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseRepo;


    @GetMapping("/get")
    public HttpEntity<?> getAllCourses() {
        return new ResponseEntity<>(courseRepo.getCourses(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public HttpEntity<?> addCourse(@RequestBody CourseDto courseDto) {
        CourseDto courseDto1 = courseRepo.addCourse(courseDto);
        return new ResponseEntity<>(courseDto1, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public HttpEntity<?> deleteCourse(@PathVariable UUID id) {
        courseRepo.deleteCourse(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/update/{id}")
    public HttpEntity<?> updateCourse(@PathVariable UUID id, @RequestBody CourseDto courseDto) {
        CourseDto courseDto1 = courseRepo.updateCourse(id, courseDto);
        return new ResponseEntity<>(courseDto1, HttpStatus.OK);
    }

}
