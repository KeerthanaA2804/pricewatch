package com.pricewatch.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false, length = 2000)
    private String productUrl;

    @Column(nullable = false)
    private Double targetPrice;

    @Column
    private Double currentPrice;

    @Column
    private Boolean alertSent = false;

    @Column
    private LocalDateTime createdAt = LocalDateTime.now();
}