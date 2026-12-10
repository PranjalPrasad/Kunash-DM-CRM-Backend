package com.DM.CRM.repository;

import com.DM.CRM.entity.Addon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddonRepository extends JpaRepository<Addon, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    List<Addon> findAllByOrderByNameAsc();

    List<Addon> findByActiveTrueOrderByNameAsc();
}
