package com.DM.CRM.dto.responseDto;

import java.util.List;

/**
 * Client 360. Client, contacts and communication are real now.
 * products, campaigns, creatives and leads are empty lists until those modules are built;
 * each later module fills its own list.
 */
public record ClientOverviewResponse(
        ClientResponse client,
        List<ClientContactResponse> contacts,
        CommunicationSummaryResponse communication,
        List<CommunicationResponse> recentCommunications,
        List<Object> products,
        List<Object> campaigns,
        List<Object> creatives,
        List<Object> leads) {
}
