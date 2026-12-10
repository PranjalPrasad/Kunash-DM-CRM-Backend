package com.DM.CRM.util;

import java.math.BigDecimal;

/** Worked-out amounts of one line. lineTotal is before GST. */
public record InvoiceLineAmount(BigDecimal lineTotal, BigDecimal gstAmount) {
}