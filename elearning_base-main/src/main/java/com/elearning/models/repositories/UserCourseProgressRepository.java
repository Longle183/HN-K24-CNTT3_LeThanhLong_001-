package com.elearning.models.repositories;

import com.elearning.models.entities.Course;
import com.elearning.models.entities.User;
import com.elearning.models.entities.UserCourseProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserCourseProgressRepository extends JpaRepository<UserCourseProgress, Long> {

    Optional<UserCourseProgress> findByUserAndCourse(
            User user,
            Course course
    );
}