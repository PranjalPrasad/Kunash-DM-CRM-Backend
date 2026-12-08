package com.DM.CRM.repository;
import com.DM.CRM.entity.UserClientAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface UserClientAccessRepository extends JpaRepository<UserClientAccess, Long> {

    List<UserClientAccess> findByUserId(Long userId);

    List<UserClientAccess> findByUserIdIn(Collection<Long> userIds);

    boolean existsByUserIdAndClientId(Long userId, Long clientId);

    /** Client ids of one staff user. */
    @Query("select a.clientId from UserClientAccess a where a.userId = :userId")
    List<Long> findClientIdsByUserId(@Param("userId") Long userId);

    void deleteByUserId(Long userId);

    /** Step 7: staff users assigned to one client (to notify them). */
    @Query("select a.userId from UserClientAccess a where a.clientId = :clientId")
    List<Long> findUserIdsByClientId(@Param("clientId") Long clientId);
}