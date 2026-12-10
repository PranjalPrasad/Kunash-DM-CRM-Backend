package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.AddonBillingType;

import java.math.BigDecimal;

/** An add-on. price is in INR, before GST. */
public record AddonResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        AddonBillingType billingType,
        String billingTypeLabel,
        BigDecimal gstPercent,
        boolean active) {
}
