package com.example.service.client;

import com.example.dto.OlympicRoundsDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class OlympicRoundsFallback implements OlympicRoundsFeignClient {

    @Override
    public ResponseEntity<OlympicRoundsDto> fetchOlympicRoundDetails(String correlationId, String mobileNumber) {
        return null;
    }
}
