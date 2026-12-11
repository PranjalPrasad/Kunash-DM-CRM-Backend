package com.DM.CRM.repository;

import com.DM.CRM.entity.NotificationPref;
import com.DM.CRM.enums.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationPrefRepository extends JpaRepository<NotificationPref, Long> {

    Optional<NotificationPref> findByType(NotificationType type);
}
