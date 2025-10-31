package com.example.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity(name = "course")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, name = "courseName")
    private String name;

    @Column(nullable = false, name = "aboutCourse")
    private String aboutCourse;

    @Column(nullable = false, name = "coursePrice")
    private int price;

    @Column(nullable = false, name = "courseDuration")
    private int durationCourseOnWeek;
}
