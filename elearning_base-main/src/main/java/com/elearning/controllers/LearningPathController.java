package com.elearning.controllers;

import com.elearning.advice.ApiResponse;
import com.elearning.models.dto.AddCourseRequest;
import com.elearning.models.services.LearningPathService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class LearningPathController {

    private final LearningPathService learningPathService;

    @PostMapping("/api/admin/path/{pathId}/courses")
    public ResponseEntity<ApiResponse<Object>> addCourse(
            @PathVariable Long pathId,
            @RequestBody AddCourseRequest request) {

        learningPathService.addCourse(pathId, request);

        return ResponseEntity.ok(
                ApiResponse.success(null, "Course added successfully")
        );
    }

    @PostMapping("/api/student/course/{courseId}/complete")
    public ResponseEntity<ApiResponse<Object>> completeCourse(
            @PathVariable Long courseId,
            @RequestParam Long userId) {

        learningPathService.completeCourse(userId, courseId);

        return ResponseEntity.ok(
                ApiResponse.success(null, "Course completed successfully")
        );
    }

    @GetMapping("/api/student/course/{courseId}")
    public ResponseEntity<ApiResponse<String>> accessCourse(
            @PathVariable Long courseId,
            @RequestParam Long userId) {

        String result = learningPathService.accessCourse(userId, courseId);

        return ResponseEntity.ok(
                ApiResponse.success(result, "Access granted")
        );
    }
}