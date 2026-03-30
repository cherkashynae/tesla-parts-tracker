package com.tesla.parts_tracker.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

@Service
public class ParserService {

    public String searchPart(String query) {
        try {
            // 1. Формуємо запит
            String searchTerm = "Tesla " + query.trim();

            // 2. URL без жодних складних кодувань вручну
            String url = "https://www.olx.ua/uk/list/q-" + searchTerm.replace(" ", "-") + "/";

            // 3. Робимо запит (додаємо тільки User-Agent, щоб сайт нас не відкинув)
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .get();

            // 4. Беремо саму першу ціну на сторінці (включаючи ТОП)
            Element priceElement = doc.select("[data-testid='ad-price']").first();

            if (priceElement == null) {
                return "Нічого не знайдено для: " + searchTerm;
            }

            String finalPrice = priceElement.text();

            return "<div style='text-align: center;'>" +
                    "Знайдено для: <b>" + searchTerm + "</b><br><br>" +
                    "<span style='color: #4CAF50; font-size: 38px; font-weight: bold;'>" + finalPrice + "</span><br><br>" +
                    "<a href='" + url + "' target='_blank' style='color: #002f34; font-weight: bold;'>Відкрити на OLX ↗</a>" +
                    "</div>";

        } catch (Exception e) {
            return "Помилка зв'язку. Спробуйте ще раз.";
        }
    }
}