package com.tesla.parts_tracker.service;

import com.tesla.parts_tracker.model.TeslaPart;
import com.tesla.parts_tracker.repository.TeslaPartRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PartService {
    private final TeslaPartRepository repository;

    public PartService(TeslaPartRepository repository) {
        this.repository = repository;
    }

    public List<TeslaPart> getMyTeslaParts() {
        return repository.findAll();
    }

    // Тут логіка: якщо ціна впала на 10%, сайт міг би надсилати повідомлення
    public String checkPriceAlert(Double currentPrice, Double targetPrice) {
        if (currentPrice <= targetPrice) {
            return "Час купувати! Ціна знизилась.";
        }
        return "Очікуємо кращої ціни.";
    }
}