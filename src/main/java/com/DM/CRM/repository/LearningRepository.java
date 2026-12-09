package com.DM.CRM.repository;

import com.DM.CRM.entity.Learning;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearningRepository extends JpaRepository<Learning, Long> {

    Page<Learning> findByClientIdOrderByIdDesc(Long clientId, Pageable pageable);
}
