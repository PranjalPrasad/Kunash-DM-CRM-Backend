package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.ExportRequestResponse;
import com.DM.CRM.dto.responseDto.NotificationPrefResponse;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.ExportRequest;
import com.DM.CRM.entity.NotificationPref;
import com.DM.CRM.enums.NotificationType;
import com.DM.CRM.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response, written by hand, for the Settings module.
 */
@Component
public class SettingsMapper {

    private final ClientRepository clientRepository;

    public SettingsMapper(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    /** One line for EVERY NotificationType, in enum order. An event with no saved row shows in-app only. */
    public List<NotificationPrefResponse> toPrefResponses(List<NotificationPref> saved) {
        Map<NotificationType, NotificationPref> byType = new HashMap<>();
        for (NotificationPref pref : saved) {
            byType.put(pref.getType(), pref);
        }
        List<NotificationPrefResponse> result = new ArrayList<>();
        for (NotificationType type : NotificationType.values()) {
            NotificationPref pref = byType.get(type);
            result.add(new NotificationPrefResponse(type, type.getLabel(),
                    pref == null || pref.isInApp(), pref != null && pref.isEmail(), pref != null && pref.isWhatsapp()));
        }
        return result;
    }

    public ExportRequestResponse toExportResponse(ExportRequest request) {
        return toExportResponses(List.of(request)).get(0);
    }

    public List<ExportRequestResponse> toExportResponses(List<ExportRequest> requests) {
        Set<Long> clientIds = new HashSet<>();
        for (ExportRequest request : requests) {
            if (request.getClientId() != null) {
                clientIds.add(request.getClientId());
            }
        }
        Map<Long, String> names = new HashMap<>();
        if (!clientIds.isEmpty()) {
            for (Client client : clientRepository.findAllById(clientIds)) {
                names.put(client.getId(), client.getName());
            }
        }
        List<ExportRequestResponse> result = new ArrayList<>();
        for (ExportRequest request : requests) {
            result.add(new ExportRequestResponse(
                    request.getId(),
                    request.getClientId(),
                    request.getClientId() == null ? null : names.get(request.getClientId()),
                    request.getStatus(),
                    request.getStatus().getLabel(),
                    request.getFileName(),
                    request.getFileSize(),
                    request.getRowCount(),
                    request.getExpiresAt(),
                    request.getErrorMessage(),
                    request.getCreatedAt()));
        }
        return result;
    }
}
