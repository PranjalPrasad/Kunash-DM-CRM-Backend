package com.DM.CRM.repository;

import com.DM.CRM.entity.ReportSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface ReportScheduleRepository extends JpaRepository<ReportSchedule, Long> {

    long countByClientId(Long clientId);

    /** allClients = true for the Owner (ids is ignored). Everybody else passes ids (never empty, see ClientScope). */
    @Query("select s from ReportSchedule s where (:allClients = true or s.clientId in :ids) order by s.id desc")
    List<ReportSchedule> findInScope(@Param("allClients") boolean allClients, @Param("ids") Collection<Long> ids);

    /** For ScheduledReportJob (Step 18): active schedules whose run date has come. */
    List<ReportSchedule> findByActiveTrueAndNextRunOnLessThanEqual(LocalDate date);
}
