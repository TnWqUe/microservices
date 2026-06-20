package com.example.mapper;

import com.example.dto.CoursesDto;
import com.example.entity.Courses;

public class CoursesMapper {

    public static CoursesDto mapToCourseDto(Courses courses, CoursesDto coursesDto) {
        coursesDto.setAuditorium(courses.getAuditorium());
        coursesDto.setTimetable(courses.getTimetable());
        coursesDto.setTitle(courses.getTitle());
        coursesDto.setDescription(courses.getDescription());
        coursesDto.setSemester(courses.getSemester());
        coursesDto.setBeganOn(courses.getBeganOn());
        coursesDto.setDayName(courses.getDayName());
        coursesDto.setMobileNumber(courses.getMobileNumber());
        coursesDto.setCourseNumber(courses.getCourseNumber());

        return coursesDto;
    }

    public static Courses mapToCourse(CoursesDto coursesDto, Courses courses) {
        courses.setMobileNumber(coursesDto.getMobileNumber());
        courses.setCourseNumber(coursesDto.getCourseNumber());
        courses.setTimetable(coursesDto.getTimetable());
        courses.setTitle(coursesDto.getTitle());
        courses.setDescription(coursesDto.getDescription());
        courses.setSemester(coursesDto.getSemester());
        courses.setBeganOn(coursesDto.getBeganOn());
        courses.setDayName(coursesDto.getDayName());
        courses.setAuditorium(coursesDto.getAuditorium());

        return courses;
    }
}
