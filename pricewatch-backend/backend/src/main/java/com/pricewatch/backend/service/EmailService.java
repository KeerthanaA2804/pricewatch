package com.pricewatch.backend.service;

import com.pricewatch.backend.model.Product;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendPriceAlert(Product product) {
        SimpleMailMessage message = new SimpleMailMessage();
        
        message.setTo(product.getUser().getEmail());
        message.setSubject("🎉 Price Drop Alert - " + product.getProductName());
        message.setText(
            "Hello " + product.getUser().getName() + "!\n\n" +
            "Great news! The price of " + product.getProductName() + 
            " has dropped!\n\n" +
            "Current Price: ₹" + product.getCurrentPrice() + "\n" +
            "Your Target Price: ₹" + product.getTargetPrice() + "\n\n" +
            "Buy it now: " + product.getProductUrl() + "\n\n" +
            "Happy Shopping! 🛒\n" +
            "PriceWatch Team"
        );

        mailSender.send(message);
        System.out.println("Alert email sent to: " + product.getUser().getEmail());
    }
}