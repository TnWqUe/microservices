package com.example.service.client;

import com.example.dto.CoursesDto;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;

@Configuration
public class CoursesFallback implements CoursesFeignClient {


    @Override
    public ResponseEntity<CoursesDto> fetchCourseDetails(String correlationId, String mobileNumber) {
        return null;
    }
}
