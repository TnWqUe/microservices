package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@Setter
@Getter
@ConfigurationProperties(prefix = "accounts")
@Schema(
        name = "AccountsContactInfo",
        description = "Схема для хранения контактной информации по учетным записям"
)
public class AccountsContactInfoDto {

    @Schema(
            description = "Сообщение, указывающее о контактной информации"
    )
    private String message;

    @Schema(
            description = "Детали контактной информации"
    )
    private Map<String,String> contactDetails;
}
