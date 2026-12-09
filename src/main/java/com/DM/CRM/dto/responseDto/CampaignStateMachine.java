package com.DM.CRM.util;

import com.DM.CRM.enums.CampaignStatus;
import com.DM.CRM.exception.ConflictException;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/**
 * The only place that says which campaign status may follow which:
 * Draft > Waiting for approval > Approved > Scheduled > Active > Paused > Completed.
 * Extra moves: Waiting back to Draft (client asked for changes), Approved or Scheduled back to Waiting
 * (budget or dates changed, so the client approves again), Scheduled back to Approved (schedule removed),
 * Approved straight to Active (publish now), Active or Paused to Completed.
 */
public final class CampaignStateMachine {

    private static final Map<CampaignStatus, Set<CampaignStatus>> ALLOWED = new EnumMap<>(CampaignStatus.class);

    static {
        ALLOWED.put(CampaignStatus.DRAFT, EnumSet.of(CampaignStatus.WAITING_FOR_APPROVAL));
        ALLOWED.put(CampaignStatus.WAITING_FOR_APPROVAL, EnumSet.of(CampaignStatus.APPROVED, CampaignStatus.DRAFT));
        ALLOWED.put(CampaignStatus.APPROVED,
                EnumSet.of(CampaignStatus.SCHEDULED, CampaignStatus.ACTIVE, CampaignStatus.WAITING_FOR_APPROVAL));
        ALLOWED.put(CampaignStatus.SCHEDULED,
                EnumSet.of(CampaignStatus.ACTIVE, CampaignStatus.APPROVED, CampaignStatus.WAITING_FOR_APPROVAL));
        ALLOWED.put(CampaignStatus.ACTIVE, EnumSet.of(CampaignStatus.PAUSED, CampaignStatus.COMPLETED));
        ALLOWED.put(CampaignStatus.PAUSED, EnumSet.of(CampaignStatus.ACTIVE, CampaignStatus.COMPLETED));
        ALLOWED.put(CampaignStatus.COMPLETED, EnumSet.noneOf(CampaignStatus.class));
    }

    private CampaignStateMachine() {
    }

    public static boolean canMove(CampaignStatus from, CampaignStatus to) {
        return ALLOWED.getOrDefault(from, EnumSet.noneOf(CampaignStatus.class)).contains(to);
    }

    /** Throws 409 when the move is not allowed. */
    public static void assertCanMove(CampaignStatus from, CampaignStatus to) {
        if (!canMove(from, to)) {
            throw new ConflictException("A campaign cannot move from " + from.getLabel() + " to " + to.getLabel());
        }
    }
}
