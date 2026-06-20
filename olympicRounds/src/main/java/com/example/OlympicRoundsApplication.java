package com.example;

import com.example.dto.OlympicRoundsContactInfoDto;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
        info = @Info(
                title = "Olympic rounds microservice REST API Documentation",
                description = "MPEI olympic rounds microservice REST API Documentation",
                version = "v1"
        )
)
@EnableConfigurationProperties(value = {OlympicRoundsContactInfoDto.class})
public class OlympicRoundsApplication {

	public static void main(String[] args) {
		SpringApplication.run(OlympicRoundsApplication.class, args);
	}

}
