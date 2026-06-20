package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@Setter
@Getter
@ConfigurationProperties(prefix = "courses")
@Schema(
        name = "Контактная информация по курсам",
        description = "Схема для хранения контактной информации по курсам"
)
public class CoursesContactInfoDto {

    @Schema(
            description = "Сообщение, указывающее о контактной информации"
    )
    private String message;

    @Schema(
            description = "Детали контактной информации"
    )
    private Map<String,String> contactDetails;
}
