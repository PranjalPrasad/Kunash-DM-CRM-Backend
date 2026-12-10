package com.DM.CRM.util;

import java.math.BigDecimal;

/** One line as typed: quantity, price per unit (before GST) and GST percent. Input of InvoiceMath. */
public record InvoiceLineInput(BigDecimal quantity, BigDecimal unitPrice, BigDecimal gstPercent) {
}