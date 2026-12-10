package com.DM.CRM.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * The agency's own details printed on invoices (app.agency.*). Until the Settings module (Step 16) exists these
 * come from application properties or environment variables. state is used to decide CGST+SGST or IGST.
 */
@ConfigurationProperties(prefix = "app.agency")
public record AgencyProperties(
        @DefaultValue("Kunash Media") String name,
        String gstin,
        @DefaultValue("Maharashtra") String state,
        String address,
        String email,
        String phone,
        String bankName,
        String accountName,
        String accountNumber,
        String ifsc,
        String upiId) {
}