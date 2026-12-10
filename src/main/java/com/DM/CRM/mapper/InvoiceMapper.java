package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.InvoiceDetailResponse;
import com.DM.CRM.dto.responseDto.InvoiceItemResponse;
import com.DM.CRM.dto.responseDto.InvoiceResponse;
import com.DM.CRM.dto.responseDto.PaymentLinkResponse;
import com.DM.CRM.dto.responseDto.PaymentResponse;
import com.DM.CRM.entity.Invoice;
import com.DM.CRM.entity.InvoiceItem;
import com.DM.CRM.entity.Payment;
import com.DM.CRM.entity.PaymentLink;
import com.DM.CRM.enums.InvoiceStatus;
import com.DM.CRM.repository.InvoiceItemRepository;
import com.DM.CRM.repository.PaymentLinkRepository;
import com.DM.CRM.repository.PaymentRepository;
import com.DM.CRM.util.AmountInWords;
import com.DM.CRM.util.DateTimeUtil;
import com.DM.CRM.util.InvoiceMath;
import com.DM.CRM.util.MoneyUtil;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Entity to response for invoices. The list row (toResponse) runs no query. The detail (toDetail) loads the lines,
 * the payments and the payment links of that one invoice. A cancelled or converted document shows balance 0.
 */
@Component
public class InvoiceMapper {

    private final InvoiceItemRepository itemRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentLinkRepository paymentLinkRepository;

    public InvoiceMapper(InvoiceItemRepository itemRepository,
                         PaymentRepository paymentRepository,
                         PaymentLinkRepository paymentLinkRepository) {
        this.itemRepository = itemRepository;
        this.paymentRepository = paymentRepository;
        this.paymentLinkRepository = paymentLinkRepository;
    }

    public InvoiceResponse toResponse(Invoice i) {
        return new InvoiceResponse(
                i.getId(), i.getClientId(), i.getBillToName(),
                i.getDocType(), i.getDocType().getLabel(),
                i.getNumber(), i.getStatus(), i.getStatus().getLabel(),
                i.getIssueDate(), i.getDueDate(), i.getPeriodFrom(), i.getPeriodTo(),
                i.getSubtotal(), i.getGstAmount(), i.getTotal(),
                i.getTdsPercent(), i.getTdsAmount(), i.getNetPayable(),
                i.getPaidAmount(), balanceOf(i), overdueDaysOf(i),
                i.getConvertedFromId(), i.getConvertedInvoiceId(),
                i.getSentAt(), i.getPaidAt(), i.getCreatedAt());
    }

    public InvoiceDetailResponse toDetail(Invoice i) {
        List<InvoiceItemResponse> items = itemRepository.findByInvoiceIdOrderBySortOrderAsc(i.getId()).stream()
                .map(this::toItem).toList();
        List<PaymentResponse> payments = paymentRepository.findByInvoiceIdOrderByPaidOnAscIdAsc(i.getId()).stream()
                .map(this::toPayment).toList();
        List<PaymentLinkResponse> links = paymentLinkRepository.findByInvoiceIdOrderByIdDesc(i.getId()).stream()
                .map(this::toLink).toList();
        return new InvoiceDetailResponse(
                i.getId(), i.getClientId(), i.getBillToName(),
                i.getDocType(), i.getDocType().getLabel(),
                i.getNumber(), i.getStatus(), i.getStatus().getLabel(),
                i.getIssueDate(), i.getDueDate(), i.getPeriodFrom(), i.getPeriodTo(),
                i.getBillToGstin(), i.getBillToAddress(), i.getBillToState(), i.getBillToEmail(), i.getBillToPhone(),
                i.getSubtotal(), i.getGstAmount(), i.getCgstAmount(), i.getSgstAmount(), i.getIgstAmount(),
                i.getTotal(), i.getTdsPercent(), i.getTdsAmount(), i.getNetPayable(),
                i.getPaidAmount(), balanceOf(i), overdueDaysOf(i),
                AmountInWords.rupees(i.getTotal()),
                i.getNotes(), i.getCancelReason(), i.getCancelledAt(),
                i.getConvertedFromId(), i.getConvertedInvoiceId(),
                i.getSentAt(), i.getPaidAt(), i.getCreatedAt(),
                items, payments, links);
    }

    public InvoiceItemResponse toItem(InvoiceItem it) {
        return new InvoiceItemResponse(it.getId(), it.getSortOrder(), it.getKind(), it.getKind().getLabel(),
                it.getDescription(), it.getSacCode(), it.getQuantity(), it.getUnitPrice(), it.getGstPercent(),
                it.getLineTotal(), it.getGstAmount(), MoneyUtil.add(it.getLineTotal(), it.getGstAmount()));
    }

    public PaymentResponse toPayment(Payment p) {
        return new PaymentResponse(p.getId(), p.getInvoiceId(), p.getAmount(), p.getMode(), p.getMode().getLabel(),
                p.getPaidOn(), p.getReference(), p.getNotes(), p.getExternalId() != null, p.getCreatedAt());
    }

    public PaymentLinkResponse toLink(PaymentLink l) {
        return new PaymentLinkResponse(l.getId(), l.getInvoiceId(), l.getUrl(), l.getAmount(), l.getStatus(),
                l.getStatus().getLabel(), l.getPaidAt(), l.getCreatedAt());
    }

    private static BigDecimal balanceOf(Invoice i) {
        if (i.getStatus() == InvoiceStatus.CANCELLED || i.getStatus() == InvoiceStatus.CONVERTED) {
            return MoneyUtil.ZERO;
        }
        return InvoiceMath.balance(i.getNetPayable(), i.getPaidAmount());
    }

    private static long overdueDaysOf(Invoice i) {
        if (i.getStatus() != InvoiceStatus.OVERDUE) {
            return 0;
        }
        LocalDate today = DateTimeUtil.today();
        return Math.max(0, DateTimeUtil.daysBetween(i.getDueDate(), today));
    }
}