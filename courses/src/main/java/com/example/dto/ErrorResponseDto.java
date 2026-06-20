package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "ErrorResponse",
        description = "Схема для хранения информации об ошибке"
)
public class ErrorResponseDto {

    @Schema(
            description = "API-путь, вызываемый клиентом"
    )
    private  String apiPath;

    @Schema(
            description = "Код ошибки, указывающий на произошедшее событие"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Сообщение об ошибке, указывающее на произошедшее событие"
    )
    private  String errorMessage;

    @Schema(
            description = "Время, указывающее на момент возникновения ошибки"
    )
    private LocalDateTime errorTime;

}
