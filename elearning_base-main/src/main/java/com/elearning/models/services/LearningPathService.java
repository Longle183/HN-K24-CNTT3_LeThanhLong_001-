package com.elearning.models.services;

import com.elearning.exceptions.BusinessException;
import com.elearning.models.dto.AddCourseRequest;
import com.elearning.models.entities.Course;
import com.elearning.models.entities.LearningPath;
import com.elearning.models.entities.LearningPathCourse;
import com.elearning.models.entities.User;
import com.elearning.models.entities.UserCourseProgress;
import com.elearning.models.repositories.CourseRepository;
import com.elearning.models.repositories.LearningPathCourseRepository;
import com.elearning.models.repositories.LearningPathRepository;
import com.elearning.models.repositories.UserCourseProgressRepository;
import com.elearning.models.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LearningPathService {

    private final LearningPathRepository learningPathRepository;
    private final LearningPathCourseRepository learningPathCourseRepository;
    private final UserCourseProgressRepository progressRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public void addCourse(Long pathId, AddCourseRequest request) {

        LearningPath learningPath = learningPathRepository.findById(pathId)
                .orElseThrow(() ->
                        new BusinessException(404, "Learning Path not found"));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() ->
                        new BusinessException(404, "Course not found"));

        LearningPathCourse learningPathCourse = new LearningPathCourse();
        learningPathCourse.setLearningPath(learningPath);
        learningPathCourse.setCourse(course);
        learningPathCourse.setStepOrder(request.getStepOrder());

        learningPathCourseRepository.save(learningPathCourse);
    }

    public void completeCourse(Long userId, Long courseId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new BusinessException(404, "User not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new BusinessException(404, "Course not found"));

        UserCourseProgress progress = progressRepository
                .findByUserAndCourse(user, course)
                .orElse(null);

        if (progress == null) {
            progress = new UserCourseProgress();
            progress.setUser(user);
            progress.setCourse(course);
        }

        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());

        progressRepository.save(progress);
    }

    public String accessCourse(Long userId, Long courseId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new BusinessException(404, "User not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new BusinessException(404, "Course not found"));

        LearningPathCourse currentCourse = learningPathCourseRepository
                .findByCourse(course)
                .orElseThrow(() ->
                        new BusinessException(404, "Course is not in Learning Path"));

        if (currentCourse.getStepOrder() == 1) {
            return "Access Granted";
        }

        LearningPathCourse previousCourse = learningPathCourseRepository
                .findByLearningPathAndStepOrder(
                        currentCourse.getLearningPath(),
                        currentCourse.getStepOrder() - 1)
                .orElseThrow(() ->
                        new BusinessException(404, "Previous step not found"));

        UserCourseProgress progress = progressRepository
                .findByUserAndCourse(user, previousCourse.getCourse())
                .orElse(null);

        if (progress == null || !Boolean.TRUE.equals(progress.getCompleted())) {
            throw new BusinessException(
                    403,
                    "Bạn phải hoàn thành Step trước."
            );
        }

        return "Access Granted";
    }
}