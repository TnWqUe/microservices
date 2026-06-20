package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@Setter
@Getter
@ConfigurationProperties(prefix = "olympic-rounds")
@Schema(
        name = "Контактная информация по олимпиадным турам",
        description = "Схема для хранения контактной информации по олимпиадным турам"
)
public class OlympicRoundsContactInfoDto {

    @Schema(
            description = "Сообщение, указывающее о контактной информации"
    )
    private String message;

    @Schema(
            description = "Детали контактной информации"
    )
    private Map<String,String> contactDetails;
}
