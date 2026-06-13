package com.pricewatch.backend.repository;

import com.pricewatch.backend.model.Product;
import com.pricewatch.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByUser(User user);
    List<Product> findByAlertSentFalse();
}