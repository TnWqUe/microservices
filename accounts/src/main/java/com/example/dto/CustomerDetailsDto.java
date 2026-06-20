package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "CustomerDetails",
        description = "Схема для хранения информации о деталях клиента (аккаунте, курсах, этапов олимпиад)"
)
public class CustomerDetailsDto {

    @Schema(
            description = "Имя клиента", example = "Eazy Bytes"
    )
    @NotEmpty(message = "Имя не может быть пустым или содержать значение null")
    @Size(min = 5, max = 30, message = "Длина имени клиента должна составлять от 5 до 30 символов")
    private String name;

    @Schema(
            description = "Адрес электронной почты клиента", example = "tutor@eazybytes.com"
    )
    @NotEmpty(message = "Адрес электронной почты не может быть пустым или содержать нулевое значение")
    @Email(message = "Адрес электронной почты должен быть допустимым значением")
    private String email;

    @Schema(
            description = "Номер мобильного телефона клиента", example = "9345432123"
    )
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Номер мобильного телефона должен состоять из 10 цифр")
    private String mobileNumber;

    @Schema(
            description = "Детали аккаунта клиента"
    )
    private AccountsDto accountsDto;

    @Schema(
            description = "Детали курсов клиента"
    )
    private CoursesDto coursesDto;

    @Schema(
            description = "Детали туров олимпиад, в которых участник клиент"
    )
    private OlympicRoundsDto olympicRoundsDto;
}
