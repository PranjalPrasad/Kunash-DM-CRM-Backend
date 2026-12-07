package com.DM.CRM.repository;

import com.DM.CRM.entity.User;
import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    long countByRoleAndStatus(Role role, EntityStatus status);

    @Query("select u from User u where "
            + "(:q is null or lower(u.fullName) like lower(concat('%', :q, '%')) or lower(u.email) like lower(concat('%', :q, '%'))) "
            + "and (:role is null or u.role = :role) "
            + "and (:status is null or u.status = :status)")
    Page<User> search(@Param("q") String q,
                      @Param("role") Role role,
                      @Param("status") EntityStatus status,
                      Pageable pageable);
}
