package com.DM.CRM.repository;

import com.DM.CRM.entity.ExportJob;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExportJobRepository extends JpaRepository<ExportJob, Long> {

    /** The downloads of one user, newest first. createdBy is the user id (see BaseEntity). */
    List<ExportJob> findByCreatedByOrderByIdDesc(Long userId, Pageable pageable);
}
