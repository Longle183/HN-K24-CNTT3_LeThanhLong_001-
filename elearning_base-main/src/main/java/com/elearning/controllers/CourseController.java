package com.elearning.controllers;


import com.elearning.models.entities.Course;
import com.elearning.models.repositories.CourseRepository;
import com.elearning.models.dto.AddCourseRequest;
import com.elearning.models.services.LearningPathService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseRepository courseRepository;
    private final LearningPathService learningPathService;

    @GetMapping
    public ResponseEntity<com.elearning.advice.ApiResponse<List<Course>>> getAllCourses() {
        return ResponseEntity.ok(com.elearning.advice.ApiResponse.success(courseRepository.findAll(),
                "Fetched all courses successfully"));
    }
}
