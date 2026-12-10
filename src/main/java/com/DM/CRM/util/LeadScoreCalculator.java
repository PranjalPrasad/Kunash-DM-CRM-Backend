package com.DM.CRM.util;

import com.DM.CRM.entity.Lead;
import com.DM.CRM.enums.LeadSource;
import com.DM.CRM.enums.StageKind;

/**
 * Lead score from 0 to 100. Same inputs always give the same score.
 * Details: valid mobile +20, email +10, city +5, linked campaign +5, Meta form +5 (max 45).
 * Engagement: +10 for each time the lead answered (max 3 times, +30), +25 when interested.
 * Each unanswered attempt in a row takes 5 off. A Won lead is 100 and a Lost lead is 0.
 */
public final class LeadScoreCalculator {

    private static final String EMAIL_PATTERN = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";

    private LeadScoreCalculator() {
    }

    public static int compute(Lead lead, StageKind kind) {
        if (kind == StageKind.WON) {
            return 100;
        }
        if (kind == StageKind.LOST) {
            return 0;
        }
        int score = 0;
        if (PhoneUtil.isValidMobile(lead.getPhone())) {
            score += 20;
        }
        if (lead.getEmail() != null && lead.getEmail().matches(EMAIL_PATTERN)) {
            score += 10;
        }
        if (lead.getCity() != null && !lead.getCity().isBlank()) {
            score += 5;
        }
        if (lead.getCampaignId() != null) {
            score += 5;
        }
        if (lead.getSource() == LeadSource.META_FORM) {
            score += 5;
        }
        score += Math.min(lead.getContactCount(), 3) * 10;
        if (lead.isInterested()) {
            score += 25;
        }
        score -= lead.getAttempts() * 5;
        return Math.max(0, Math.min(100, score));
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_PATTERN);
    }
}
