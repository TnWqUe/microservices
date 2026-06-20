package com.example.service.client;

import com.example.dto.OlympicRoundsDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "olympicRounds", fallback = OlympicRoundsFallback.class)
public interface OlympicRoundsFeignClient {

    @GetMapping(value = "/api/fetch", consumes = "application/json")
    public ResponseEntity<OlympicRoundsDto> fetchOlympicRoundDetails(@RequestHeader("example-correlation-id")
                                                                         String correlationId, @RequestParam String mobileNumber);
}
