package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.ClientContactResponse;
import com.DM.CRM.dto.responseDto.ClientResponse;
import com.DM.CRM.dto.responseDto.CommunicationResponse;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.ClientContact;
import com.DM.CRM.entity.Communication;
import com.DM.CRM.entity.User;
import com.DM.CRM.enums.CommunicationType;
import com.DM.CRM.repository.UserRepository;
import com.DM.CRM.util.DateTimeUtil;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response, written by hand, for clients, contacts and communications.
 */
@Component
public class ClientMapper {

    private final UserRepository userRepository;

    public ClientMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ClientResponse toResponse(Client client) {
        String managerName = null;
        if (client.getManagerUserId() != null) {
            managerName = userRepository.findById(client.getManagerUserId()).map(User::getFullName).orElse(null);
        }
        return build(client, managerName);
    }

    /** One query for all manager names instead of one per client. */
    public List<ClientResponse> toResponses(List<Client> clients) {
        Set<Long> managerIds = new HashSet<>();
        for (Client client : clients) {
            if (client.getManagerUserId() != null) {
                managerIds.add(client.getManagerUserId());
            }
        }
        Map<Long, String> names = new HashMap<>();
        if (!managerIds.isEmpty()) {
            for (User user : userRepository.findAllById(managerIds)) {
                names.put(user.getId(), user.getFullName());
            }
        }
        return clients.stream().map(c -> build(c, names.get(c.getManagerUserId()))).toList();
    }

    public ClientContactResponse toResponse(ClientContact contact) {
        return new ClientContactResponse(
                contact.getId(),
                contact.getClientId(),
                contact.getName(),
                contact.getDesignation(),
                contact.getPhone(),
                contact.getEmail(),
                contact.isPrimaryContact());
    }

    public List<ClientContactResponse> toContactResponses(List<ClientContact> contacts) {
        return contacts.stream().map(this::toResponse).toList();
    }

    public CommunicationResponse toResponse(Communication comm) {
        long overdueDays = 0;
        if (comm.getType() == CommunicationType.COMMITMENT && !comm.isDone() && comm.getDueDate() != null) {
            LocalDate today = DateTimeUtil.today();
            if (comm.getDueDate().isBefore(today)) {
                overdueDays = DateTimeUtil.daysBetween(comm.getDueDate(), today);
            }
        }
        return new CommunicationResponse(
                comm.getId(),
                comm.getClientId(),
                comm.getType(),
                comm.getType().getLabel(),
                comm.getVia(),
                comm.getDirection(),
                comm.getCommDate(),
                comm.getTitle(),
                comm.getDetail(),
                comm.getChangeText(),
                comm.getDueDate(),
                comm.isDone(),
                comm.getDoneAt(),
                overdueDays,
                comm.getLoggedByUserId(),
                comm.getLoggedByName(),
                comm.getCreatedAt());
    }

    public List<CommunicationResponse> toCommunicationResponses(List<Communication> rows) {
        return rows.stream().map(this::toResponse).toList();
    }

    private ClientResponse build(Client client, String managerName) {
        return new ClientResponse(
                client.getId(),
                client.getName(),
                client.getIndustry(),
                client.getContactName(),
                client.getPhone(),
                client.getEmail(),
                client.getWebsite(),
                client.getGstin(),
                client.getAddress(),
                client.getCity(),
                client.getState(),
                client.getServiceScope(),
                client.getPaymentMethod(),
                client.getManagerUserId(),
                managerName,
                client.getStatus(),
                client.getStatus().getLabel(),
                client.getClientSince(),
                client.getCreatedAt());
    }
}
