package com.pricewatch.backend.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Service;

@Service
public class PriceScraperService {

    public Double scrapePrice(String url) {
        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/108.0.0.0 Safari/537.36")
                    .timeout(10000)
                    .get();

            // Try Amazon price selector
            Element priceElement = doc.selectFirst(".a-price-whole");

            if (priceElement != null) {
                String priceText = priceElement.text()
                        .replace(",", "")
                        .replace(".", "")
                        .trim();
                return Double.parseDouble(priceText);
            }

        } catch (Exception e) {
            System.out.println("Scraping error: " + e.getMessage());
        }
        return null;
    }
}