package com.example.service;

import com.example.dto.CoursesDto;

public interface ICoursesService {

    /**
     *
     * @param mobileNumber входной номер телефона
     */
    void createCourse(String mobileNumber);

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные курса по номеру телефона
     */
    CoursesDto fetchCourse(String mobileNumber);

    /**
     *
     * @param coursesDto CoursesDto Object
     * @return boolean указывающее успешно ли обновлены данные курса
     */
    boolean updateCourse(CoursesDto coursesDto);

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return boolean указывающее успешно ли удален курс
     */
    boolean deleteCourse(String mobileNumber);
}
