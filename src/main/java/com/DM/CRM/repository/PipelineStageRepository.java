package com.DM.CRM.repository;

import com.DM.CRM.entity.PipelineStage;
import com.DM.CRM.enums.StageKind;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PipelineStageRepository extends JpaRepository<PipelineStage, Long> {

    List<PipelineStage> findAllByOrderBySortOrderAsc();

    /** New leads land here: the first active stage of kind OPEN. */
    Optional<PipelineStage> findFirstByActiveTrueAndKindOrderBySortOrderAsc(StageKind kind);
}
