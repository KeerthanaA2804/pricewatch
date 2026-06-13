package com.pricewatch.backend.service;

import com.pricewatch.backend.model.PriceHistory;
import com.pricewatch.backend.model.Product;
import com.pricewatch.backend.repository.PriceHistoryRepository;
import com.pricewatch.backend.repository.ProductRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PriceCheckScheduler {

    private final ProductRepository productRepository;
    private final PriceHistoryRepository priceHistoryRepository;
    private final PriceScraperService priceScraperService;
    private final EmailService emailService;

    public PriceCheckScheduler(ProductRepository productRepository,
                               PriceHistoryRepository priceHistoryRepository,
                               PriceScraperService priceScraperService,
                               EmailService emailService) {
        this.productRepository = productRepository;
        this.priceHistoryRepository = priceHistoryRepository;
        this.priceScraperService = priceScraperService;
        this.emailService = emailService;
    }

    // Runs every 6 hours automatically
    @Scheduled(fixedRate = 21600000)
    public void checkPrices() {
        System.out.println("⏰ Price check started...");

        List<Product> products = productRepository.findAll();

        for (Product product : products) {
            Double currentPrice = priceScraperService
                    .scrapePrice(product.getProductUrl());

            if (currentPrice != null) {
                // Update current price
                product.setCurrentPrice(currentPrice);
                productRepository.save(product);

                // Save to price history
                PriceHistory history = new PriceHistory();
                history.setProduct(product);
                history.setPrice(currentPrice);
                priceHistoryRepository.save(history);

                System.out.println("✅ " + product.getProductName() 
                    + " → ₹" + currentPrice);

                // Send alert if price dropped below target
                if (currentPrice <= product.getTargetPrice() 
                        && !product.getAlertSent()) {
                    emailService.sendPriceAlert(product);
                    product.setAlertSent(true);
                    productRepository.save(product);
                    System.out.println("📧 Alert sent for: " 
                        + product.getProductName());
                }
            }
        }
        System.out.println("✅ Price check completed!");
    }
}