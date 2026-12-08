package com.DM.CRM.repository;
import com.DM.CRM.entity.ProductPriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductPriceHistoryRepository extends JpaRepository<ProductPriceHistory, Long> {

    /** Newest change first. */
    List<ProductPriceHistory> findByProductIdOrderByIdDesc(Long productId);
}
