package com.DM.CRM.repository;

import com.DM.CRM.entity.Experiment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperimentRepository extends JpaRepository<Experiment, Long> {

    List<Experiment> findByCampaignIdOrderByIdDesc(Long campaignId);
}
