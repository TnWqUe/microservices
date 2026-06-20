package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Data
@Schema(
        name = "OlympicRounds",
        description = "Схема для хранения информации об олимпиадных турах"
)
public class OlympicRoundsDto {

    @NotEmpty(message = "Номер мобильного телефона не может быть пустым или содержать нулевое значение")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Номер мобильного телефона должен состоять из 10 цифр")
    @Schema(
            description = "Номер мобильного телефона клиента", example = "4354437687"
    )
    private String mobileNumber;

    @NotEmpty(message = "Номер олимпиадного тура не может быть пустым или содержать нулевое значение")
    @Schema(
            description = "Номер олимпиадного тура"
    )
    @Size(max = 100, message = "Длина номера олимпиадного тура должна составлять не более 100 символов")
    private Long olympicRoundNumber;

    @Schema(
            description = "Название олимпиадного тура", example = "Всероссийская студенческая олимпиада по математике"
    )
    @NotEmpty(message = "Название не может быть пустым или содержать значение null")
    @Size(max = 100, message = "Длина названия олимпиадного тура должна составлять не более 100 символов")
    private String name;

    @Schema(
            description = "Ссылка на олимпиадный тур"
    )
    @Size(max = 100, message = "Ссылка на олимпиадный тур должна составлять не более 150 символов")
    private String url;

    @Schema(
            description = "Количество олимпиадных туров"
    )
    @NotEmpty(message = "Количество олимпиадных туров не может быть пустым или содержать нулевое значение")
    private Integer roundQuantity;

    @Schema(
            description = "Номер олимпиадного тура"
    )
    @NotEmpty(message = "Номер олимпиадного тура не может быть пустым или содержать нулевое значение")
    private Integer roundNumber;

    @Schema(
            description = "Дата начала регистрации на тур"
    )
    private LocalDate registrationStart;

    @Schema(
            description = "Дата окончания регистрации на тур"
    )
    private LocalDate registrationEnd;

    @Schema(
            description = "Дата начала тура"
    )
    private LocalDate roundStart;

    @Schema(
            description = "Дата окончания тура"
    )
    private LocalDate roundEnd;

    @Schema(
            description = "Формат"
    )
    @NotEmpty(message = "Формат не может быть пустым или содержать нулевое значение")
    private String format;

    @Schema(
            description = "Уровень"
    )
    @NotEmpty(message = "Уровень не может быть пустым или содержать нулевое значение")
    private String roundLevel;

    @Schema(
            description = "Основной язык"
    )
    @NotEmpty(message = "Основной язык не может быть пустым или содержать нулевое значение")
    private String mainLang;

    @Schema(
            description = "Комментарий"
    )
    private String comment;
}
