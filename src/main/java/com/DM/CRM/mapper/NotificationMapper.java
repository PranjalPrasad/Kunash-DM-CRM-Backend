package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.NotificationResponse;
import com.DM.CRM.entity.Notification;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Entity to response, written by hand.
 */
@Component
public class NotificationMapper {

    public NotificationResponse toResponse(Notification n) {
        return new NotificationResponse(
                n.getId(),
                n.getClientId(),
                n.getType(),
                n.getType().getLabel(),
                n.getTitle(),
                n.getMessage(),
                n.getTargetId(),
                n.getLinkUrl(),
                n.isRead(),
                n.getReadAt(),
                n.getCreatedAt());
    }

    public List<NotificationResponse> toResponses(List<Notification> rows) {
        return rows.stream().map(this::toResponse).toList();
    }
}
