package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.CommunicationDirection;
import com.DM.CRM.enums.CommunicationType;

import java.time.Instant;
import java.time.LocalDate;

/**
 * One timeline row. overdueDays is above 0 only for an open commitment past its due date.
 */
public record CommunicationResponse(
        Long id,
        Long clientId,
        CommunicationType type,
        String typeLabel,
        String via,
        CommunicationDirection direction,
        LocalDate date,
        String title,
        String detail,
        String change,
        LocalDate dueDate,
        boolean done,
        Instant doneAt,
        long overdueDays,
        Long loggedByUserId,
        String loggedBy,
        Instant createdAt) {
}
