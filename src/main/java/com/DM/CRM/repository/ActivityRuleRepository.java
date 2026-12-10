package com.DM.CRM.repository;

import com.DM.CRM.entity.ActivityRule;
import com.DM.CRM.enums.ActivityType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ActivityRuleRepository extends JpaRepository<ActivityRule, Long> {

    Optional<ActivityRule> findByActivityType(ActivityType activityType);

    List<ActivityRule> findAllByOrderByIdAsc();
}
