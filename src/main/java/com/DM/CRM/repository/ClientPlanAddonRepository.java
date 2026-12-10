package com.DM.CRM.repository;

import com.DM.CRM.entity.ClientPlanAddon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientPlanAddonRepository extends JpaRepository<ClientPlanAddon, Long> {

    List<ClientPlanAddon> findByClientPlanId(Long clientPlanId);

    void deleteByClientPlanId(Long clientPlanId);
}
