package com.DM.CRM.provider.dto;

import java.time.Instant;
import java.util.Map;

/** One lead as Meta describes it. fields holds the answers, for example full_name, phone_number, email, city. */
public record MetaLeadData(String leadId, String formId, String pageId, Instant createdAt, Map<String, String> fields) {
}
