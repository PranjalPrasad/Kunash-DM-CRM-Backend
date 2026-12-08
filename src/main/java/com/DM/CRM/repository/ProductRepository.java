package com.DM.CRM.repository;

import com.DM.CRM.entity.Product;
import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.ProductType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    long countByCategoryId(Long categoryId);

    boolean existsByClientIdAndNameIgnoreCase(Long clientId, String name);

    boolean existsByClientIdAndNameIgnoreCaseAndIdNot(Long clientId, String name, Long id);

    /**
     * Products of ONE client (always filtered by clientId).
     * status null = every status except ARCHIVED. Ask for ARCHIVED explicitly to see archived products.
     */
    @Query("select p from Product p where p.clientId = :clientId "
            + "and (:q is null or lower(p.name) like lower(concat('%', :q, '%'))) "
            + "and (:categoryId is null or p.categoryId = :categoryId) "
            + "and (:type is null or p.type = :type) "
            + "and ((:status is null and p.status <> com.DM.CRM.enums.EntityStatus.ARCHIVED) or p.status = :status)")
    Page<Product> search(@Param("clientId") Long clientId,
                         @Param("q") String q,
                         @Param("categoryId") Long categoryId,
                         @Param("type") ProductType type,
                         @Param("status") EntityStatus status,
                         Pageable pageable);
}
