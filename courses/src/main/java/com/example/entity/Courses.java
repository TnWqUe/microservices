package com.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "courses")
public class Courses extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="course_id", nullable = false)
    private Long courseId;

    @Column(name="mobile_number", nullable = false, length = 15)
    private String mobileNumber;

    @Column(name="course_number", nullable = false, length = 100)
    private String courseNumber;

    @Column(name="title", nullable = false, length = 250)
    private String title;

    @Column(name="semester", nullable = false, length = 5)
    private String semester;

    @Column(name="timetable", nullable = false, length = 15)
    private String timetable;

    @Column(name="began_on")
    private LocalDate beganOn;

    @Column(name="day_name", nullable = false, length = 11)
    private String dayName;

    @Column(name="auditorium", nullable = false, length = 6)
    private String auditorium;

    @Column(name = "description", length = 500)
    private String description;
}
