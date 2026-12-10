package com.DM.CRM.util;

import java.math.BigDecimal;
import java.util.List;

/**
 * Result of InvoiceMath.calculate. lines keeps the order of the input lines.
 * Inside the same state: cgst + sgst = gst and igst = 0. Another state: igst = gst and cgst = sgst = 0.
 * tdsAmount is taken on the subtotal (before GST). netPayable = total - tdsAmount.
 */
public record InvoiceTotals(
        List<InvoiceLineAmount> lines,
        BigDecimal subtotal,
        BigDecimal gst,
        BigDecimal cgst,
        BigDecimal sgst,
        BigDecimal igst,
        BigDecimal total,
        BigDecimal tdsAmount,
        BigDecimal netPayable) {
}