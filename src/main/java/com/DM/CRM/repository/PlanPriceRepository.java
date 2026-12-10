package com.DM.CRM.repository;

import com.DM.CRM.entity.PlanPrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanPriceRepository extends JpaRepository<PlanPrice, Long> {

    List<PlanPrice> findByPlanIdOrderByEffectiveFromDesc(Long planId);

    /** The price that is valid on this date: the newest one that has already started. */
    Optional<PlanPrice> findFirstByPlanIdAndEffectiveFromLessThanEqualOrderByEffectiveFromDesc(Long planId, LocalDate date);

    /** Fallback for a back-dated start before the plan existed. */
    Optional<PlanPrice> findFirstByPlanIdOrderByEffectiveFromAsc(Long planId);

    /** The next scheduled price change, if any. */
    Optional<PlanPrice> findFirstByPlanIdAndEffectiveFromGreaterThanOrderByEffectiveFromAsc(Long planId, LocalDate date);

    List<PlanPrice> findByPlanIdAndEffectiveFromGreaterThan(Long planId, LocalDate date);
}
