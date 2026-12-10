package com.DM.CRM.repository;

import com.DM.CRM.entity.ClientPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ClientPlanRepository extends JpaRepository<ClientPlan, Long> {

    /** All plan periods of a client, newest start first. */
    List<ClientPlan> findByClientIdOrderByStartDateDesc(Long clientId);

    /** Rows of [planId, number of clients on it today]. */
    @Query("select cp.planId, count(cp) from ClientPlan cp where cp.startDate <= :today "
            + "and (cp.endDate is null or cp.endDate >= :today) group by cp.planId")
    List<Object[]> countCurrentPerPlan(@Param("today") LocalDate today);
}
