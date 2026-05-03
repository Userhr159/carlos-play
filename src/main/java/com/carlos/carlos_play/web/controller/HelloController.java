package com.carlos.carlos_play.web.controller;

import com.carlos.carlos_play.domain.service.PlaziPlayAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final String plataform;
    private final PlaziPlayAiService aiService;

    public HelloController(@Value("${spring.application.name}") String plataform, PlaziPlayAiService aiService) {
        this.plataform = plataform;
        this.aiService = aiService;
    }


    @GetMapping("/hello")
    public String hello(){
        return this.aiService.generateGreeting(plataform);
    }
}
