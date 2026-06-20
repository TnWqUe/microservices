package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(
        name = "Response",
        description = "Схема для хранения информации об успешном ответе"
)
@Data @AllArgsConstructor
public class ResponseDto {

    @Schema(
            description = "Код состояния в ответе"
    )
    private String statusCode;

    @Schema(
            description = "Сообщение о состоянии в ответе"
    )
    private String statusMsg;

}
