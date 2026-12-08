package com.DM.CRM.repository;

import com.DM.CRM.entity.ApprovalRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApprovalRecordRepository extends JpaRepository<ApprovalRecord, Long> {

    List<ApprovalRecord> findByCreativeIdOrderByIdDesc(Long creativeId);
}