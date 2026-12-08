package com.DM.CRM.repository;

import com.DM.CRM.entity.Notification;
import com.DM.CRM.enums.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

/**
 * Every method is scoped by userId: nobody can reach another user's notification.
 */
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    @Query("select n from Notification n where n.userId = :userId "
            + "and (:unreadOnly = false or n.read = false) "
            + "and (:type is null or n.type = :type)")
    Page<Notification> search(@Param("userId") Long userId,
                              @Param("unreadOnly") boolean unreadOnly,
                              @Param("type") NotificationType type,
                              Pageable pageable);

    Optional<Notification> findByIdAndUserId(Long id, Long userId);

    @Query("select count(n) from Notification n where n.userId = :userId and n.read = false")
    long countUnread(@Param("userId") Long userId);

    /** Bulk update. Returns how many rows were marked read. */
    @Modifying(clearAutomatically = true)
    @Query("update Notification n set n.read = true, n.readAt = :now, n.updatedAt = :now "
            + "where n.userId = :userId and n.read = false")
    int markAllRead(@Param("userId") Long userId, @Param("now") Instant now);
}