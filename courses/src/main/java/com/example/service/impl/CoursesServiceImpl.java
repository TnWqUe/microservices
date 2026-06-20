package com.example.service.impl;

import com.example.constants.CoursesConstants;
import com.example.dto.CoursesDto;
import com.example.entity.Courses;
import com.example.exception.CourseAlreadyExistsException;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.CoursesMapper;
import com.example.repository.CoursesRepository;
import com.example.service.ICoursesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CoursesServiceImpl implements ICoursesService {

    private final CoursesRepository coursesRepository;

    /**
     *
     * @param mobileNumber входной номер телефона
     */
    @Override
    public void createCourse(String mobileNumber) {
        Optional<Courses> courses = coursesRepository.findByMobileNumber(mobileNumber);
        if (courses.isPresent()) {
            throw new CourseAlreadyExistsException("Курс уже зарегистрирован с указанным номером телефона " + mobileNumber);
        }
        coursesRepository.saveAndFlush(createNewCourse(mobileNumber));
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные нового курса
     */
    private Courses createNewCourse(String mobileNumber) {
        Courses courses = new Courses();
        long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        courses.setAuditorium(CoursesConstants.AUDITORIUM);
        courses.setDayName(CoursesConstants.WEEK_DAY);
        courses.setDescription(CoursesConstants.DESCRIPTION);
        courses.setMobileNumber(mobileNumber);
        courses.setSemester(CoursesConstants.SEMESTER);
        courses.setTitle(CoursesConstants.TITLE);
        courses.setTimetable(CoursesConstants.TIMETABLE);
        courses.setCourseNumber(Long.toString(randomCardNumber));

        return courses;
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные курса по номеру телефона
     */
    @Override
    public CoursesDto fetchCourse(String mobileNumber) {
        Courses courses = coursesRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Course", "mobileNumber", mobileNumber)
        );
        return CoursesMapper.mapToCourseDto(courses, new CoursesDto());
    }

    /**
     *
     * @param coursesDto CoursesDto Object
     * @return успешно ли обновлены данные курса
     */
    @Override
    public boolean updateCourse(CoursesDto coursesDto) {
        Courses courses = coursesRepository.findByCourseNumber(coursesDto.getCourseNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Course", "CourseNumber", coursesDto.getCourseNumber()));
        CoursesMapper.mapToCourse(coursesDto, courses);
        coursesRepository.save(courses);
        return  true;
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return boolean boolean указывающее успешно ли удален курс
     */
    @Override
    public boolean deleteCourse(String mobileNumber) {
        Courses courses = coursesRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Course", "mobileNumber", mobileNumber)
        );
        coursesRepository.deleteById(courses.getCourseId());
        return true;
    }
}
