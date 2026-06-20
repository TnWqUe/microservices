package com.example.repository;

import com.example.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CoursesRepository extends JpaRepository<Courses, Long> {
    Optional<Courses> findByMobileNumber(String mobileNumber);

    Optional<Courses> findByCourseNumber(String courseNumber);
}
