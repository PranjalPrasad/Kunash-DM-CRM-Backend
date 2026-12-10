package com.DM.CRM.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * Invoice numbering and defaults (app.invoice.*).
 * A GST invoice number may have at most 16 characters (letters, digits, / and -). The number is
 * prefix/financial-year/running-number, for example INV/2026-27/0001 (16 characters), so keep the prefix to 3 letters.
 */
@ConfigurationProperties(prefix = "app.invoice")
public record InvoiceProperties(
        @DefaultValue("INV") String invoicePrefix,
        @DefaultValue("PI") String proformaPrefix,
        @DefaultValue("15") int dueDays,
        @DefaultValue("998361") String sacCode,
        @DefaultValue("Payment is due by the due date. Please quote the invoice number in your payment reference.") String terms) {
}