package com.DM.CRM.repository;

import com.DM.CRM.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByClientIdOrderByNameAsc(Long clientId);

    List<Category> findByIdIn(Collection<Long> ids);

    long countByParentId(Long parentId);

    /** Same name under the same parent for the same client (parentId null = top level). */
    @Query("select count(c) > 0 from Category c where c.clientId = :clientId "
            + "and lower(c.name) = lower(:name) "
            + "and ((:parentId is null and c.parentId is null) or c.parentId = :parentId) "
            + "and (:excludeId is null or c.id <> :excludeId)")
    boolean nameExists(@Param("clientId") Long clientId,
                       @Param("parentId") Long parentId,
                       @Param("name") String name,
                       @Param("excludeId") Long excludeId);
}
