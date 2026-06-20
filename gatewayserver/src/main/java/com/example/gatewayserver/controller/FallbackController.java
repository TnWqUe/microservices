package com.example.gatewayserver.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

    @RequestMapping("/contactSupport")
    public Mono<String> contactSupport() {
        return Mono.just("Ошибка возникла. Пожалуйста, попробуйте через некоторое время или свяжитесь со службой поддержки!!!");
    }
}
