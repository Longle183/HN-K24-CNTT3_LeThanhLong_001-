package com.elearning.models.repositories;

import com.elearning.models.entities.Course;
import com.elearning.models.entities.LearningPath;
import com.elearning.models.entities.LearningPathCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LearningPathCourseRepository extends JpaRepository<LearningPathCourse, Long> {

    Optional<LearningPathCourse> findByCourse(Course course);

    Optional<LearningPathCourse> findByLearningPathAndStepOrder(
            LearningPath learningPath,
            Integer stepOrder
    );
}