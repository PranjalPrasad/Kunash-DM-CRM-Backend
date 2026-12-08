package com.DM.CRM.repository;

import com.DM.CRM.entity.ClientContact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientContactRepository extends JpaRepository<ClientContact, Long> {

    List<ClientContact> findByClientIdOrderByPrimaryContactDescNameAsc(Long clientId);

    List<ClientContact> findByClientId(Long clientId);

    long countByClientId(Long clientId);
}
