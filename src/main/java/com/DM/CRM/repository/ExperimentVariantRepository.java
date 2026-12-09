package com.DM.CRM.repository;

import com.DM.CRM.entity.ExperimentVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ExperimentVariantRepository extends JpaRepository<ExperimentVariant, Long> {

    List<ExperimentVariant> findByExperimentIdOrderByIdAsc(Long experimentId);

    List<ExperimentVariant> findByExperimentIdInOrderByIdAsc(Collection<Long> experimentIds);
}
