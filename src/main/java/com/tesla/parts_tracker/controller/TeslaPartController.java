package com.tesla.parts_tracker.controller;

import com.tesla.parts_tracker.model.TeslaPart;
import com.tesla.parts_tracker.repository.TeslaPartRepository;
import com.tesla.parts_tracker.service.ParserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Контролер для обробки запитів щодо запчастин Tesla.
 * Забезпечує взаємодію між Фронтендом (браузером) та Сервісами.
 */
@RestController
@RequestMapping("/api/parts")
public class TeslaPartController {

    @Autowired
    private TeslaPartRepository repository;

    @Autowired
    private ParserService parserService;

    /**
     * Отримати список усіх запчастин, що вже є в базі даних H2.
     * URL: GET http://localhost:8081/api/parts
     */
    @GetMapping
    public List<TeslaPart> getAllParts() {
        return repository.findAll();
    }

    /**
     * Додати нову запчастину до бази даних.
     * URL: POST http://localhost:8081/api/parts
     */
    @PostMapping
    public TeslaPart addPart(@RequestBody TeslaPart part) {
        return repository.save(part);
    }


    @GetMapping("/search")
    public String searchParts(@RequestParam String query) {
        // Викликаємо сервіс, який іде на OLX
        return parserService.searchPart(query);
    }
}