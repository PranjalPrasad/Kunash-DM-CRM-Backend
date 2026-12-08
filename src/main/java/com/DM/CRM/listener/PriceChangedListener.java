package com.DM.CRM.listener;

import com.DM.CRM.dto.requestDto.NotificationRequest;
import com.DM.CRM.entity.ApprovalRecord;
import com.DM.CRM.entity.Creative;
import com.DM.CRM.enums.ApprovalAction;
import com.DM.CRM.enums.AuditCategory;
import com.DM.CRM.enums.CreativeStatus;
import com.DM.CRM.enums.NotificationType;
import com.DM.CRM.event.CreativeOutdatedEvent;
import com.DM.CRM.event.PriceChangedEvent;
import com.DM.CRM.repository.ApprovalRecordRepository;
import com.DM.CRM.repository.CreativeRepository;
import com.DM.CRM.service.AuditService;
import com.DM.CRM.service.NotificationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * The golden rule. When a product price changes, every Approved or Waiting creative of that product becomes
 * OUTDATED, so a live ad can never keep showing a price that is no longer true, and a stale price can never be approved.
 * Runs inside the SAME transaction as ProductService.changePrice(): if this fails, the price change is rolled back too.
 * Drafts and Changes requested are left alone, because the designer is still working on them.
 * For each creative it publishes CreativeOutdatedEvent, which Step 10 turns into a task.
 */
@Component
public class PriceChangedListener {

    private static final List<CreativeStatus> AFFECTED = List.of(CreativeStatus.APPROVED, CreativeStatus.WAITING_FOR_APPROVAL);

    private final CreativeRepository creativeRepository;
    private final ApprovalRecordRepository approvalRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final NotificationService notificationService;
    private final AuditService auditService;

    public PriceChangedListener(CreativeRepository creativeRepository,
                                ApprovalRecordRepository approvalRepository,
                                ApplicationEventPublisher eventPublisher,
                                NotificationService notificationService,
                                AuditService auditService) {
        this.creativeRepository = creativeRepository;
        this.approvalRepository = approvalRepository;
        this.eventPublisher = eventPublisher;
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    @EventListener
    public void onPriceChanged(PriceChangedEvent event) {
        List<Creative> creatives = creativeRepository.findByClientIdAndProductIdAndStatusIn(
                event.clientId(), event.productId(), AFFECTED);
        if (creatives.isEmpty()) {
            return;
        }
        String reason = cut("Price changed: " + event.productName() + " \u20B9" + event.oldPrice().toPlainString()
                + " to \u20B9" + event.newPrice().toPlainString() + ". " + event.reason(), 500);

        for (Creative creative : creatives) {
            creative.setStatus(CreativeStatus.OUTDATED);
            creative.setOutdatedReason(reason);
            creative.setSubmittedAt(null);
            creative.setDecidedByName(null);
            creative.setDecidedAt(null);
            creativeRepository.save(creative);

            ApprovalRecord record = new ApprovalRecord();
            record.setClientId(creative.getClientId());
            record.setCreativeId(creative.getId());
            record.setVersionNo(creative.getCurrentVersion());
            record.setAction(ApprovalAction.MARKED_OUTDATED);
            record.setComment(reason);
            record.setRecordedByAgency(false);
            approvalRepository.save(record);

            auditService.record(AuditCategory.PRICE_CHANGE, creative.getClientId(), creative.getId(),
                    "Creative " + creative.getTitle() + " marked Outdated. " + reason);
            eventPublisher.publishEvent(new CreativeOutdatedEvent(creative.getId(), creative.getClientId(),
                    event.productId(), creative.getTitle(), event.productName(), creative.getCampaignId(), reason));
        }
        notificationService.notifyAgencyTeam(event.clientId(), new NotificationRequest(NotificationType.OUTDATED,
                creatives.size() + " creative(s) outdated: " + cut(event.productName(), 80),
                "The price changed. Upload new versions and get fresh client approval.",
                event.productId(), "creatives.html?status=OUTDATED"));
    }

    private static String cut(String value, int max) {
        return value.length() <= max ? value : value.substring(0, max - 3) + "...";
    }
}