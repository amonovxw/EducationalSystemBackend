package com.example.backend.service.impl.course;

import com.example.backend.dto.CourseDto;
import com.example.backend.entity.Course;
import com.example.backend.repository.CourseRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepo courseRepo;

    @Override
    public List<Course> getCourses() {
        return courseRepo.findAll();
    }

    @Override
    public CourseDto addCourse(CourseDto courseDto) {
        Course course = new Course();
        course.setAboutCourse(courseDto.getAboutCourse());
        course.setDurationCourseOnWeek(courseDto.getDurationCourseOnWeek());
        course.setPrice(courseDto.getPrice());
        course.setName(courseDto.getName());

        Course savedCourse = courseRepo.save(course);

        CourseDto result = new CourseDto(savedCourse.getId(), savedCourse.getName(), savedCourse.getAboutCourse(), savedCourse.getDurationCourseOnWeek(), savedCourse.getPrice());
        result.setId(savedCourse.getId());
        result.setAboutCourse(savedCourse.getAboutCourse());
        result.setDurationCourseOnWeek(savedCourse.getDurationCourseOnWeek());
        result.setPrice(savedCourse.getPrice());
        result.setName(savedCourse.getName());
        return result;
    }

    @Override
    public void deleteCourse(UUID id) {
        courseRepo.deleteById(id);
    }

    @Override
    public CourseDto updateCourse(UUID id, CourseDto courseDto) {
        Course course = courseRepo.findById(id).orElseThrow(() -> new RuntimeException("Course not found: " + id));

        course.setName(courseDto.getName());
        course.setAboutCourse(courseDto.getAboutCourse());
        course.setDurationCourseOnWeek(courseDto.getDurationCourseOnWeek());
        course.setPrice(courseDto.getPrice());
        Course updated = courseRepo.save(course);

        return new CourseDto(
                updated.getId(),
                updated.getName(),
                updated.getAboutCourse(),
                updated.getDurationCourseOnWeek(),
                updated.getPrice()
        );

    }
}
