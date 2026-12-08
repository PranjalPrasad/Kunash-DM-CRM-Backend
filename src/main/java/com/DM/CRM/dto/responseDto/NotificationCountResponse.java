package com.DM.CRM.dto.responseDto;

/**
 * Unread count for the bell icon. For read-all it is the number of rows that were just marked read.
 */
public record NotificationCountResponse(long count) {
}