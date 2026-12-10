package com.DM.CRM.service;

import com.DM.CRM.entity.Invoice;
import com.DM.CRM.entity.Payment;
import com.DM.CRM.entity.PaymentLink;
import com.DM.CRM.enums.AuditCategory;
import com.DM.CRM.enums.InvoiceDocType;
import com.DM.CRM.enums.InvoiceStatus;
import com.DM.CRM.enums.PaymentLinkStatus;
import com.DM.CRM.enums.PaymentMode;
import com.DM.CRM.event.PaymentReceivedEvent;
import com.DM.CRM.exception.ConflictException;
import com.DM.CRM.exception.NotFoundException;
import com.DM.CRM.exception.ValidationException;
import com.DM.CRM.repository.InvoiceRepository;
import com.DM.CRM.repository.PaymentLinkRepository;
import com.DM.CRM.repository.PaymentRepository;
import com.DM.CRM.util.DateTimeUtil;
import com.DM.CRM.util.InvoiceMath;
import com.DM.CRM.util.MoneyUtil;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Optional;

/**
 * The one place where money is booked on an invoice. Used by the manual "record payment" screen and by the Razorpay
 * webhook, so both follow the same rules. It does NOT check who is calling: the caller (PaymentService) checks the
 * role and the client access, and the webhook has no user at all (the signature is its only door).
 *
 * Rules: the invoice row is locked first. A payment with an externalId that is already saved returns the saved one
 * (a webhook sent twice books the money once). A manual payment cannot be more than the balance. A webhook payment
 * is always booked (the money has arrived), so allowOverpay = true there. When the balance reaches 0 the invoice
 * becomes Paid and its open payment links are cancelled. Each call runs in its own transaction when called from a
 * non-transactional caller, so a refused payment never leaves a half-saved state.
 */
@Component
@Transactional
public class PaymentRecorder {

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentLinkRepository paymentLinkRepository;
    private final AuditService auditService;
    private final ApplicationEventPublisher eventPublisher;

    public PaymentRecorder(InvoiceRepository invoiceRepository,
                           PaymentRepository paymentRepository,
                           PaymentLinkRepository paymentLinkRepository,
                           AuditService auditService,
                           ApplicationEventPublisher eventPublisher) {
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.paymentLinkRepository = paymentLinkRepository;
        this.auditService = auditService;
        this.eventPublisher = eventPublisher;
    }

    public Payment record(Long invoiceId, BigDecimal amount, PaymentMode mode, LocalDate paidOn, String reference,
                          String externalId, String notes, boolean allowOverpay) {
        Invoice invoice = invoiceRepository.findByIdForUpdate(invoiceId)
                .orElseThrow(() -> new NotFoundException("Invoice not found"));
        if (externalId != null) {
            Optional<Payment> already = paymentRepository.findByExternalId(externalId);
            if (already.isPresent()) {
                return already.get();
            }
        }
        if (invoice.getDocType() != InvoiceDocType.INVOICE) {
            throw new ValidationException("A payment can only be recorded on a tax invoice. Convert the proforma first");
        }
        InvoiceStatus status = invoice.getStatus();
        if (status == InvoiceStatus.DRAFT) {
            throw new ConflictException("Send the invoice before recording a payment");
        }
        if (status == InvoiceStatus.CANCELLED) {
            throw new ConflictException("This invoice is cancelled");
        }
        if (status == InvoiceStatus.PAID) {
            throw new ConflictException("This invoice is already fully paid");
        }
        LocalDate today = DateTimeUtil.today();
        if (paidOn.isAfter(today)) {
            throw new ValidationException("The payment date cannot be in the future");
        }
        BigDecimal money = MoneyUtil.round(amount);
        BigDecimal balance = InvoiceMath.balance(invoice.getNetPayable(), invoice.getPaidAmount());
        if (!allowOverpay && money.compareTo(balance) > 0) {
            throw new ValidationException("The payment is more than the balance of " + balance.toPlainString());
        }

        Payment payment = new Payment();
        payment.setClientId(invoice.getClientId());
        payment.setInvoiceId(invoice.getId());
        payment.setAmount(money);
        payment.setMode(mode);
        payment.setPaidOn(paidOn);
        payment.setReference(blankToNull(reference));
        payment.setExternalId(externalId);
        payment.setNotes(blankToNull(notes));
        Payment saved = paymentRepository.save(payment);

        BigDecimal paidTotal = MoneyUtil.nz(paymentRepository.sumByInvoiceId(invoice.getId()));
        invoice.setPaidAmount(paidTotal);
        InvoiceStatus next = InvoiceMath.statusFor(invoice.getNetPayable(), paidTotal, invoice.getDueDate(), today);
        invoice.setStatus(next);
        boolean fullyPaid = next == InvoiceStatus.PAID;
        if (fullyPaid) {
            invoice.setPaidAt(Instant.now());
            for (PaymentLink link : paymentLinkRepository.findByInvoiceIdAndStatus(invoice.getId(), PaymentLinkStatus.CREATED)) {
                link.setStatus(PaymentLinkStatus.CANCELLED);
                paymentLinkRepository.save(link);
            }
        }
        invoiceRepository.save(invoice);

        BigDecimal balanceAfter = InvoiceMath.balance(invoice.getNetPayable(), paidTotal);
        auditService.record(AuditCategory.BILLING, invoice.getClientId(), invoice.getId(),
                "Payment of \u20B9" + money.toPlainString() + " (" + mode.getLabel() + ") recorded on " + invoice.getNumber()
                        + ". Balance \u20B9" + balanceAfter.toPlainString()
                        + (fullyPaid ? ". Invoice is now Paid" : ""));
        eventPublisher.publishEvent(new PaymentReceivedEvent(invoice.getId(), invoice.getClientId(), saved.getId(),
                invoice.getNumber(), money, mode, balanceAfter, fullyPaid));
        return saved;
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}