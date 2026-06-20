package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(
        name = "Courses",
        description = "Схема для хранения информации о курсах"
)
public class CoursesDto {
    @NotEmpty(message = "Номер мобильного телефона не может быть пустым или содержать нулевое значение")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Номер мобильного телефона должен состоять из 10 цифр")
    @Schema(
            description = "Номер мобильного телефона клиента", example = "4354437687"
    )
    private String mobileNumber;

    @NotEmpty(message = "Номер курса не может быть пустым или содержать нулевое значение")
    @Pattern(regexp="(^$|[0-9]{12})",message = "Номер курса не может быть пустым или содержать нулевое значение must be 12 digits")
    @Schema(
            description = "Номер курса клиента", example = "100646930341"
    )
    private String courseNumber;

    @Schema(
            description = "Название курса", example = "Олимпиадная математика"
    )
    @NotEmpty(message = "Имя не может быть пустым или содержать значение null")
    @Size(max = 100, message = "Длина названия курса должна составлять не более 100 символов")
    private String title;

    @Schema(
            description = "Семестр", example = "Осень"
    )
    @NotEmpty(message = "Семестр не может быть пустым или содержать значение null")
    @Size(max = 5, message = "Длина семестра должна составлять не более 5 символов")
    private String semester;

    @Schema(
            description = "Время занятия", example = "9:20-11:10"
    )
    @NotEmpty(message = "Время занятия не может быть пустым или содержать значение null")
    @Size(max = 15, message = "Время занятия должна составлять не более 15 символов")
    private String timetable;

    @Schema(
            description = "Дата первого занятия", example = "2027-10-10"
    )
    private LocalDate beganOn;

    @Schema(
            description = "День недели", example = "Вторник"
    )
    @NotEmpty(message = "День недели не может быть пустым или содержать значение null")
    @Size(max = 11, message = "День недели должен составлять не более 11 символов")
    private String dayName;

    @Schema(
            description = "Аудитория", example = "М-710"
    )
    @NotEmpty(message = "Аудитория не может быть пустым или содержать значение null")
    @Size(max = 6, message = "Аудитория должна составлять не более 6 символов")
    private String auditorium;

    @Schema(
            description = "Описание", example = "До начала курса повторите линейную алгебру."
    )
    @Size(max = 250, message = "Описание должно составлять не более 250 символов")
    private String description;
}
