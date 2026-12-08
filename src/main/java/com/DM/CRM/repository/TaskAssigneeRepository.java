package com.DM.CRM.repository;

import com.DM.CRM.entity.User;
import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.Role;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Who can be given a task. Only queries, so the existing user repositories stay untouched.
 */
public interface TaskAssigneeRepository extends Repository<User, Long> {

    /** Active staff of one role assigned to a client, for example the client's designer. Lowest id first. */
    @Query("select a.userId from UserClientAccess a, User u where a.clientId = :clientId and u.id = a.userId "
            + "and u.role = :role and u.status = :status order by a.userId")
    List<Long> findAssignedUserIds(@Param("clientId") Long clientId,
                                   @Param("role") Role role,
                                   @Param("status") EntityStatus status);
}