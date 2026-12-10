package com.DM.CRM.util;

import com.DM.CRM.enums.InvoiceStatus;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * All invoice money rules in one place, with no database and no Spring, so they are easy to test.
 * GST is worked out line by line and the lines are added up (same as the plan quote in ClientPlanMapper).
 * TDS is cut on the subtotal, before GST.
 * Example: 22,000 + 2 x 3,500 = 29,000. GST 18% = 5,220. Total 34,220. TDS 10% of 29,000 = 2,900. Payable 31,320.
 */
public final class InvoiceMath {

    private static final BigDecimal TWO = new BigDecimal("2");

    private InvoiceMath() {
    }

    public static InvoiceTotals calculate(List<InvoiceLineInput> lines, BigDecimal tdsPercent, boolean intraState) {
        List<InvoiceLineAmount> amounts = new ArrayList<>();
        BigDecimal subtotal = MoneyUtil.ZERO;
        BigDecimal gst = MoneyUtil.ZERO;
        for (InvoiceLineInput line : lines) {
            BigDecimal lineTotal = MoneyUtil.multiply(line.quantity(), line.unitPrice());
            BigDecimal lineGst = MoneyUtil.percentOf(lineTotal, line.gstPercent());
            amounts.add(new InvoiceLineAmount(lineTotal, lineGst));
            subtotal = MoneyUtil.add(subtotal, lineTotal);
            gst = MoneyUtil.add(gst, lineGst);
        }
        BigDecimal cgst = MoneyUtil.ZERO;
        BigDecimal sgst = MoneyUtil.ZERO;
        BigDecimal igst = MoneyUtil.ZERO;
        if (intraState) {
            cgst = MoneyUtil.round(gst.divide(TWO, 2, RoundingMode.HALF_UP));
            sgst = MoneyUtil.subtract(gst, cgst);
        } else {
            igst = gst;
        }
        BigDecimal total = MoneyUtil.add(subtotal, gst);
        BigDecimal tds = tdsPercent == null || tdsPercent.signum() == 0 ? MoneyUtil.ZERO : MoneyUtil.percentOf(subtotal, tdsPercent);
        BigDecimal net = MoneyUtil.subtract(total, tds);
        return new InvoiceTotals(amounts, subtotal, gst, cgst, sgst, igst, total, tds, net);
    }

    /** What is still to be paid. Never below zero (an overpayment shows as 0 balance). */
    public static BigDecimal balance(BigDecimal netPayable, BigDecimal paidAmount) {
        BigDecimal left = MoneyUtil.subtract(netPayable, paidAmount);
        return left.signum() < 0 ? MoneyUtil.ZERO : left;
    }

    /**
     * Status of a sent invoice after its payments are known:
     * fully paid is PAID, otherwise OVERDUE when the due date has passed, otherwise PARTIALLY_PAID or SENT.
     */
    public static InvoiceStatus statusFor(BigDecimal netPayable, BigDecimal paidAmount, LocalDate dueDate, LocalDate today) {
        if (balance(netPayable, paidAmount).signum() == 0) {
            return InvoiceStatus.PAID;
        }
        if (dueDate != null && dueDate.isBefore(today)) {
            return InvoiceStatus.OVERDUE;
        }
        return MoneyUtil.isPositive(paidAmount) ? InvoiceStatus.PARTIALLY_PAID : InvoiceStatus.SENT;
    }
}