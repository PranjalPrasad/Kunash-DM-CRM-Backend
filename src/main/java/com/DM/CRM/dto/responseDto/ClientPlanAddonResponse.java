package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;

/** A monthly add-on of a client with its amounts. lineTotal is before GST, lineGst is the GST of this line. */
public record ClientPlanAddonResponse(
        Long addonId,
        String name,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal gstPercent,
        BigDecimal lineTotal,
        BigDecimal lineGst) {
}
