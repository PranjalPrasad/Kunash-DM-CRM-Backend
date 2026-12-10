package com.DM.CRM.repository;

import com.DM.CRM.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    List<Plan> findAllByOrderBySortOrderAscIdAsc();

    List<Plan> findByActiveTrueOrderBySortOrderAscIdAsc();
}
