package com.tesla.parts_tracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Веб-контролер для відображення головної сторінки стартапу.
 * Використовує анотацію @Controller, щоб повертати HTML-шаблон.
 */
@Controller
public class WebController {

    /**
     * Обробляє запит на головну сторінку (/).
     * Повертає назву файлу "index", який лежить у src/main/resources/templates.
     */
    @GetMapping("/")
    public String home() {
        return "index";
    }
}