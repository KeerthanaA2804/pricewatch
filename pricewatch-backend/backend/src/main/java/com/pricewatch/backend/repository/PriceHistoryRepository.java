package com.pricewatch.backend.repository;

import com.pricewatch.backend.model.PriceHistory;
import com.pricewatch.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PriceHistoryRepository extends JpaRepository<PriceHistory, Long> {
    List<PriceHistory> findByProductOrderByCheckedAtAsc(Product product);
}